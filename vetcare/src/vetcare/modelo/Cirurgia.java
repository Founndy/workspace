package vetcare.modelo;

import vetcare.excecao.DadoInvalidoException;
import vetcare.excecao.OperacaoInvalidaException;

import java.time.LocalDateTime;

/**
 * Cirurgia: valor base mais um valor por hora; exige 24 horas de antecedência.
 */
public class Cirurgia extends Atendimento{

    private static final double VALOR_BASE = 500.00;
    private static final double VALOR_HORA = 120.00;
    private int horas;


    /** Cria a cirurgia com a duração em horas (pelo menos 1). */
    public Cirurgia(Animal animal, Veterinario veterinario, int horas){
        super(animal,veterinario);
        if(horas > 0){
            this.horas = horas;
        } else{
            throw new DadoInvalidoException("A cirurgia precisa ter pelo menos 1 hora.");
        }
    }


    /** Devolve a duração da cirurgia, em horas. */
    public int getHoras() {
        return horas;
    }

    /** Agenda só com 24 horas de antecedência; o resto das regras é o da mãe. */
    @Override
    public void agendar(LocalDateTime dataHora){
        if(dataHora != null && dataHora.isBefore(LocalDateTime.now().plusHours(24))){
            throw new OperacaoInvalidaException("Cirurgias exigem 24 horas de antecedência.");
        }
        super.agendar(dataHora);
    }

    /** R$ 500,00 mais R$ 120,00 por hora. */
    @Override
    public double calcularValor(){
        return VALOR_BASE + (VALOR_HORA*horas);
    }

    /** Devolve "Cirurgia". */
    @Override
    public String getTipo(){
        return "Cirurgia";
    }

}
