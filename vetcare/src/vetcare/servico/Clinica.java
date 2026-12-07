package vetcare.servico;

import vetcare.contrato.Pagavel;
import vetcare.excecao.DadoInvalidoException;
import vetcare.excecao.OperacaoInvalidaException;
import vetcare.modelo.*;
import vetcare.util.Formatador;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;


/**
 * A clínica: guarda os cadastros, os atendimentos e as vendas,
 * e calcula a agenda e o faturamento.
 */
public class Clinica {

    private final String nome;

    private final ArrayList<Tutor> tutores = new ArrayList<>();
    private final ArrayList<Veterinario> veterinarios = new ArrayList<>();
    private final ArrayList<Atendimento> atendimentos = new ArrayList<>();
    private final ArrayList<VendaProduto> vendas = new ArrayList<>();

    /** Cria a clínica com o nome informado. */
    public Clinica(String nome){
        if(nome == null || nome.isBlank()){
            throw new DadoInvalidoException("Nome da clínica inválido!");
        }
        this.nome = nome.trim();
    }

    /** Cadastra um veterinário; CPF ou CRMV já usados não são aceitos. */
    public void cadastrar(Veterinario veterinario){
        if(veterinario == null){
            throw new DadoInvalidoException("Veterinário inválido!");
        }

        if(cpfJaCadastrado(veterinario.getCpf())){
            throw new OperacaoInvalidaException("CPF já cadastrado!");
        }

        for(Veterinario e : veterinarios){
            if(e.getCrmv().equals(veterinario.getCrmv())){
            throw new OperacaoInvalidaException("CRMV já cadastrado!");}
        }
        veterinarios.add(veterinario);
    }

    /** Cadastra um tutor; não aceita CPF já usado nem animal que já pertença a outro tutor. */
    public void cadastrar(Tutor tutor){
        if(tutor == null){
            throw new DadoInvalidoException("Tutor inválido!");
        }
        if(cpfJaCadastrado(tutor.getCpf())){
            throw new OperacaoInvalidaException("CPF já cadastrado!");
        }
        // o animal não guarda o tutor, então quem confere se ele já tem dono é a clínica
        for(Animal animal : tutor.getAnimais()){
            if(animalEncontrado(animal)){
                throw new OperacaoInvalidaException("Esse animal já pertence a outro tutor cadastrado.");
            }
        }

        tutores.add(tutor);
    }

    private boolean cpfJaCadastrado(String cpf){
        for (Tutor e : tutores){
            if(e.getCpf().equals(cpf)){
                return true;
            }
        }
        for (Veterinario e : veterinarios){
            if(e.getCpf().equals(cpf)){
                return true;
            }
        }
        return false;
    }

    /** Procura o veterinário pelo CRMV; devolve null se não achar. */
    public Veterinario buscarVeterinarioPorCrmv(String crmv){
        if(crmv == null){
            throw new DadoInvalidoException("CRMV inválido!");
        }
        crmv = crmv.trim().toUpperCase();   // o Veterinario guarda o CRMV assim
        for(Veterinario e : veterinarios){
           if( e.getCrmv().equals(crmv)){
               return e;
           }
        }

    return null;
    }

    /** Procura o atendimento pelo id; devolve null se não achar. */
    public Atendimento buscarAtendimentoPorId(int id){
        for(Atendimento e : atendimentos){
            if(id == e.getId()){
                return e;
            }
        }
        return null;
    }


    /** Procura o tutor pelo CPF, com ou sem pontuação; devolve null se não achar. */
    public Tutor buscarTutorPorCpf(String cpf){
        cpf = normalizaCpfClinica(cpf);
        for(Tutor e : tutores){
            if(cpf.equals(e.getCpf())){
                return e;
            }
        }
        return null;
    }


    /** Devolve os animais com esse nome (sem diferenciar maiúsculas); lista vazia se nenhum. */
    public List<Animal> buscarAnimaisPorNome(String nome){
        if(nome == null || nome.isBlank()){
            throw new DadoInvalidoException("Nome inválido!");
        }
        List<Animal> copyAnimais = new ArrayList<>();

        for(Tutor e : tutores){
            for(Animal b : e.getAnimais()){
                if(nome.equalsIgnoreCase(b.getNome())){
                    copyAnimais.add(b);

                }
            }

        }
        return copyAnimais;
    }

    private String normalizaCpfClinica(String cpf){
        String digitos = "";
        int i = 0;
        if(cpf == null){
            throw new DadoInvalidoException("O CPF é obrigatório.");
        }
        while(i < cpf.length()){
            char c = cpf.charAt(i);
            if(Character.isDigit(c)){
                digitos = digitos + c;
            }
            i++;
        }
        return digitos;
    }

    /** Registra um atendimento pendente ou agendado, de veterinário e animal desta clínica, sem conflito de horário. */
    public void registrar(Atendimento atendimento){
        if(atendimento == null){
            throw new DadoInvalidoException("Atendimento não registrado nesta clínica.");
        }
        if(atendimentos.contains(atendimento)){
            throw new OperacaoInvalidaException("Atendimento já registrado!");
        }
        if(!veterinarios.contains(atendimento.getVeterinario())){
            throw new OperacaoInvalidaException("Veterinário não cadastrado nesta clínica.");
        }
        if(!animalEncontrado(atendimento.getAnimal())){
            throw new OperacaoInvalidaException("O animal não pertence a nenhum tutor cadastrado.");
        }
        if(atendimento.getStatus() != StatusAtendimento.AGENDADO && atendimento.getStatus() != StatusAtendimento.PENDENTE){
            throw new OperacaoInvalidaException("Só é possível registrar atendimento pendente ou agendado.");
        }
        if (atendimento.getStatus() == StatusAtendimento.AGENDADO) {
            for (Atendimento o : atendimentos) {
                if (o.getStatus() == StatusAtendimento.AGENDADO &&
                        o.getVeterinario() == atendimento.getVeterinario()&&
                        o.getDataHora().equals(atendimento.getDataHora())) {
                    throw new OperacaoInvalidaException("Conflito de horário: o veterinário já tem um atendimento nesse horário.");
                }
            }
        }

        atendimentos.add(atendimento);
    }

    /** Registra uma venda; a mesma venda não pode ser registrada duas vezes. */
    public void registrarVenda(VendaProduto venda){
        if(venda == null){
            throw new DadoInvalidoException("Venda inválida!");
        }
        if(vendas.contains(venda)){
            throw new OperacaoInvalidaException("Venda já registrada!");
        }
        vendas.add(venda);
    }

    private boolean animalEncontrado(Animal animal){
        for(Tutor e : tutores) {
            List<Animal> animais = e.getAnimais();
            if (animais.contains(animal)) {
               return true;
            }
        }
        return false;
    }

    /** Realiza um atendimento registrado e escreve a observação (obrigatória) no prontuário do animal. */
    public void realizarAtendimento(Atendimento atendimento, String observacao){
        if(!atendimentos.contains(atendimento)){
            throw new OperacaoInvalidaException("Atendimento não registrado nesta clínica.");
        }
        // valida antes de realizar: se a observação fosse recusada depois, o atendimento já estaria REALIZADO
        if(observacao == null || observacao.isBlank()){
            throw new DadoInvalidoException("A observação é obrigatória.");
        }
        atendimento.realizar();

        String texto = "["+ Formatador.dataHora(atendimento.getDataHora()) +"] "+ atendimento.getTipo() + " - Veterinário(a) "+atendimento.getVeterinario().getNome()
                + ": " + observacao;

        atendimento.getAnimal().getProntuario().registrar(texto);
    }

    /** Cancela um atendimento registrado nesta clínica. */
    public void cancelarAtendimento(Atendimento atendimento) {
        if (!atendimentos.contains(atendimento)) {
            throw new OperacaoInvalidaException("Atendimento não registrado nesta clínica.");
        }
        atendimento.cancelar();
    }
    /** Devolve o prontuário de um animal que tenha tutor cadastrado. */
    public Prontuario consultarProntuario(Animal animal){
        if(animal == null){
            throw new DadoInvalidoException("Animal inválido!");
        }
        if(!animalEncontrado(animal)){
            throw new OperacaoInvalidaException("O animal não pertence a nenhum tutor cadastrado.");
        }

        return animal.getProntuario();
    }

    /** Atendimentos agendados ou realizados no dia, em ordem de horário. */
    public List<Atendimento> agendaDoDia(LocalDate dia){
        List<Atendimento> copyOfAtendimentos = new ArrayList<>();
        for(Atendimento e : atendimentos){
            if((e.getStatus() ==  StatusAtendimento.AGENDADO ||
            e.getStatus() == StatusAtendimento.REALIZADO) &&
            e.getDataHora().toLocalDate().equals(dia)){
                copyOfAtendimentos.add(e);
            }
        }
        Collections.sort(copyOfAtendimentos);
        return copyOfAtendimentos;
    }

    /** Soma os atendimentos realizados e todas as vendas. */
    public double faturamentoTotal(){
        List<Pagavel> cobraveis = new ArrayList<>();
        for(Atendimento e : atendimentos){
           if(e.getStatus() == StatusAtendimento.REALIZADO){
               cobraveis.add(e);
           }
        }
        for(VendaProduto e : vendas){
            cobraveis.add(e);
        }
        double total = 0;
        for (Pagavel p : cobraveis) {
            total += p.calcularValor();
        }
        return total;
    }


    /** Soma os atendimentos realizados e as vendas do dia informado. */
    public double faturamentoDoDia(LocalDate dia){
        List<Pagavel> cobraveis = new ArrayList<>();
        for(Atendimento e : atendimentos){
            if(e.getStatus() == StatusAtendimento.REALIZADO && e.getDataHora().toLocalDate().equals(dia)){
                cobraveis.add(e);
            }
        }
        for(VendaProduto e : vendas){
            if(e.getData().equals(dia)){
                cobraveis.add(e);
            }
        }
        double total = 0;
        for (Pagavel p : cobraveis) {
            total += p.calcularValor();
        }
        return total;
    }


    /** Imprime os atendimentos, as vendas e o faturamento total. */
    public void imprimirResumo(){
        System.out.println("=== "+ nome +" ===");
        System.out.println();
        System.out.println("ATENDIMENTOS");
        for(Atendimento e : atendimentos){
            System.out.println(e);
        }
        System.out.println();
        System.out.println("VENDAS");
        for(VendaProduto e : vendas){
            System.out.println(e);
        }
        System.out.println();
        System.out.println("FATURAMENTO TOTAL");
        System.out.println("Faturamento (atendimentos realizados + vendas): " + Formatador.moeda(faturamentoTotal()));
        System.out.println("==================");
    }

    /** Imprime o prontuário de um animal com tutor cadastrado, uma anotação por linha. */
    public void imprimirProntuario(Animal animal){
        Prontuario prontuario = consultarProntuario(animal);
        System.out.println(animal.getNome() + " (aberto em " + Formatador.data(prontuario.getAbertura()) + ", "
                + prontuario.total() + " registro(s)):");
        for(String registro : prontuario.getRegistros()){
            System.out.println("  " + registro);
        }
    }
}
