package vetcare.app;

import vetcare.excecao.DadoInvalidoException;
import vetcare.excecao.OperacaoInvalidaException;
import vetcare.modelo.Atendimento;
import vetcare.modelo.Cachorro;
import vetcare.modelo.Cirurgia;
import vetcare.modelo.Consulta;
import vetcare.modelo.Gato;
import vetcare.modelo.Tutor;
import vetcare.modelo.Vacinacao;
import vetcare.modelo.VendaProduto;
import vetcare.modelo.Veterinario;
import vetcare.servico.Clinica;
import vetcare.util.Formatador;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

public class Main {


    public static void main(String[] args) {

        // ===================================================================
        System.out.println("=== 1. Cadastros ===");
        Clinica clinica = new Clinica("VetCare");

        Tutor ana = new Tutor("Ana Souza", "111.222.333-44", "(11) 98888-7777");
        Cachorro rex = new Cachorro("Rex", 12.5, "Labrador");
        Gato mia = new Gato("Mia", 4.2, true);
        ana.adicionarAnimal(rex);
        ana.adicionarAnimal(mia);

        Veterinario luis = new Veterinario("Luís Lima", "555.666.777-88", "CRMV 1234");

        // sobrecarga: o mesmo cadastrar, um para Tutor e outro para Veterinario
        clinica.cadastrar(ana);
        clinica.cadastrar(luis);

        System.out.println(ana);
        System.out.println(luis);
        System.out.println(rex);
        System.out.println(mia);

        // ===================================================================
        System.out.println();
        System.out.println("=== 2. Agendamentos ===");
        LocalDate amanha = LocalDate.now().plusDays(1);

        // as duas versões do agendar (sobrecarga)
        Consulta c = new Consulta(rex, luis);
        c.agendar(amanha, LocalTime.of(14, 0));

        Vacinacao v = new Vacinacao(mia, luis, "V4 felina", 90.0);
        v.agendar(LocalDateTime.of(amanha, LocalTime.of(15, 0)));

        Consulta r = new Consulta(rex, luis, true);
        r.agendar(amanha, LocalTime.of(16, 0));

        Cirurgia cir = new Cirurgia(rex, luis, 2);
        try {
            // a Cirurgia sobrescreve o agendar: exige 24 horas de antecedência
            cir.agendar(LocalDateTime.now().plusHours(2));
        } catch (OperacaoInvalidaException e) {
            System.out.println("Erro esperado: " + e.getMessage());
        }
        cir.agendar(LocalDateTime.of(LocalDate.now().plusDays(3), LocalTime.of(9, 0)));

        System.out.println(c);
        System.out.println(v);
        System.out.println(r);
        System.out.println(cir);

        // ===================================================================
        System.out.println();
        System.out.println("=== 3. Registro na clínica ===");
        // fora de ordem de propósito: a agenda vai mostrar a ordenação
        clinica.registrar(r);
        clinica.registrar(c);
        clinica.registrar(v);
        clinica.registrar(cir);
        System.out.println("Registrados na ordem: retorno, consulta, vacinação, cirurgia.");

        // ===================================================================
        System.out.println();
        System.out.println("=== 4. Atendimentos ===");
        // os atendimentos são de amanhã, mas são "realizados" hoje só para simular o dia
        clinica.realizarAtendimento(c, "Check-up geral, sem alterações");
        clinica.realizarAtendimento(v, "Vacina aplicada sem reações");
        clinica.realizarAtendimento(r, "Retorno: tudo certo");
        clinica.cancelarAtendimento(cir);
        clinica.registrarVenda(new VendaProduto("Ração 1kg", 45.0, 2));
        System.out.println("Consulta, vacinação e retorno realizados. Cirurgia cancelada. Venda registrada.");

        // ===================================================================
        System.out.println();
        System.out.println("=== 5. Agenda de amanhã (" + Formatador.data(amanha) + ") ===");
        for (Atendimento a : clinica.agendaDoDia(amanha)) {
            System.out.println(a);
        }

        // ===================================================================
        System.out.println();
        System.out.println("=== 6. Prontuários ===");
        clinica.imprimirProntuario(rex);
        clinica.imprimirProntuario(mia);

        // ===================================================================
        System.out.println();
        System.out.println("=== 7. Resumo e faturamento ===");
        clinica.imprimirResumo();
        System.out.println("Faturamento de amanhã: " + Formatador.moeda(clinica.faturamentoDoDia(amanha)));
        System.out.println("Faturamento de hoje: " + Formatador.moeda(clinica.faturamentoDoDia(LocalDate.now())));

        // ===================================================================
        System.out.println();
        System.out.println("=== 8. Erros tratados ===");
        try {
            new Tutor("Teste", "123");
        } catch (DadoInvalidoException e) {
            System.out.println("CPF curto: " + e.getMessage());
        }
        try {
            rex.setPeso(-3);
        } catch (DadoInvalidoException e) {
            System.out.println("Peso negativo: " + e.getMessage());
        }
        try {
            clinica.cadastrar(ana);
        } catch (OperacaoInvalidaException e) {
            System.out.println("Tutor repetido: " + e.getMessage());
        }
        try {
            c.cancelar();
        } catch (OperacaoInvalidaException e) {
            System.out.println("Cancelar consulta já realizada: " + e.getMessage());
        }

        // 9. A linha abaixo nem compila, porque Atendimento é uma classe abstrata:
        // Atendimento a = new Atendimento(rex, luis);
    }
}
