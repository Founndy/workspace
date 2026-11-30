package vetcare.servico;

import vetcare.excecao.DadoInvalidoException;
import vetcare.excecao.OperacaoInvalidaException;
import vetcare.modelo.*;

import java.util.ArrayList;
import java.util.List;


public class Clinica {

    private final String nome;

    private final ArrayList<Tutor> tutores = new ArrayList<>();
    private final ArrayList<Veterinario> veterinarios = new ArrayList<>();
    private final ArrayList<Atendimento> atendimentos = new ArrayList<>();
    private final ArrayList<VendaProduto> vendas = new ArrayList<>();

    public Clinica(String nome){
        this.nome = nome;
    }

    public void cadastrar(Veterinario veterinario){
        if(veterinario == null){
            throw new DadoInvalidoException("Veterinario invalido!");
        }

        if(cpfJaCadastrado(veterinario.getCpf())){
            throw new OperacaoInvalidaException("CPF ja cadastrado!");
        }

        for(Veterinario e : veterinarios){
            if(e.getCrmv().equals(veterinario.getCrmv())){
            throw new OperacaoInvalidaException("Crmv ja utilizado.");}
        }
        veterinarios.add(veterinario);
    }

    public void cadastrar(Tutor tutor){
        if(tutor == null){
            throw new DadoInvalidoException("Tutor Invalido!");
        }
        if(cpfJaCadastrado(tutor.getCpf())){
            throw new OperacaoInvalidaException("CPF ja cadastrado!");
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

    public Veterinario buscarVeterinarioPorCrmv(String crmv){
        if(crmv == null){
            throw new DadoInvalidoException("Crmv invalido!");
        }
        for(Veterinario e : veterinarios){
           if( e.getCrmv().equals(crmv)){
               return e;
           }
        }

    return null;
    }

    public Atendimento buscarAtendimentoPorId(int id){
        for(Atendimento e : atendimentos){
            if(id == e.getId()){
                return e;
            }
        }
        return null;
    }


    public Tutor buscarTutorPorCpf(String cpf){
        cpf = normalizaCpfClinica(cpf);
        for(Tutor e : tutores){
            if(cpf.equals(e.getCpf())){
                return e;
            }
        }
        return null;
    }


    public List<Animal> buscarAnimaisPorNome(String nome){
        if(nome == null || nome.isBlank()){
            throw new DadoInvalidoException("Nome invalido!");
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
            throw new DadoInvalidoException("Digite um CPF!");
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

    public void registrar(Atendimento atendimento){
        if(atendimento == null){
            throw new DadoInvalidoException("Atendimento invalido!");
        }
        if(atendimentos.contains(atendimento)){
            throw new OperacaoInvalidaException("Atendimento ja registrado!");
        }
        if(atendimento.getVeterinario() == null){
            throw new OperacaoInvalidaException("Veterinario Invalido!");
        }
        if(!animalEncontrado(atendimento)){

        }


    }

    private boolean animalEncontrado(Atendimento atendimento){
        for(Tutor e : tutores) {
            List<Animal> animais = e.getAnimais();
            if (animais.contains(atendimento.getAnimal())) {
               return true;
            }
        }
        return false;
    }

}
