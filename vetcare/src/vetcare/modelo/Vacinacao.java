package vetcare.modelo;

import vetcare.excecao.DadoInvalidoException;

/**
 * Aplicação de vacina: taxa fixa de aplicação mais o preço da vacina.
 */
public class Vacinacao extends Atendimento {

    private static final double TAXA_APLICACAO = 60.00;
    private String nomeVacina;
    private double precoVacina;

    /** Cria a vacinação com o nome da vacina; preço negativo não é aceito. */
    public Vacinacao(Animal  animal, Veterinario veterinario,String nomeVacina, double precoVacina){
        super(animal,veterinario);
        if(nomeVacina == null || nomeVacina.isBlank()){
            nomeVacina = "Não informada";
        }
        this.nomeVacina = nomeVacina;
        if (precoVacina >= 0) {this.precoVacina = precoVacina;}
        else {throw new DadoInvalidoException("Preço da vacina inválido!");
        }
    }
    /** Cria a vacinação sem o nome da vacina (fica "Não informada"). */
    public Vacinacao(Animal animal,Veterinario veterinario, double precoVacina){
        this(animal, veterinario,"Não informada", precoVacina);
    }

    /** Devolve o nome da vacina. */
    public String getNomeVacina() {
        return nomeVacina;
    }

    /** Devolve o preço da vacina, sem a taxa. */
    public double getPrecoVacina() {
        return precoVacina;
    }

    /** Taxa de aplicação (R$ 60,00) mais o preço da vacina. */
    @Override
    public double calcularValor(){

        return TAXA_APLICACAO + precoVacina;
    }

    /** Devolve "Vacinação". */
    @Override
    public String getTipo(){
        return "Vacinação";
    }

}
