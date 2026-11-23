package vetcare.modelo;

/**
 * Consulta veterinária; a consulta de retorno é gratuita.
 */
public class Consulta extends Atendimento{
    private static final double VALOR_CONSULTA = 150.00;
    private boolean retorno;

    /** Cria a consulta informando se é de retorno. */
    public Consulta(Animal animal, Veterinario veterinario,boolean retorno){
        super(animal,veterinario);
        this.retorno=retorno;
    }
    /** Cria uma consulta normal (não é de retorno). */
    public Consulta(Animal animal, Veterinario veterinario){
        this(animal,veterinario, false);
    }


    /** Diz se a consulta é de retorno. */
    public boolean isRetorno() {
        return retorno;
    }

    /** R$ 150,00, ou zero se for retorno. */
    @Override
    public double calcularValor() {
        if(isRetorno()){
            return 0;
        }
        return  VALOR_CONSULTA;
    }

    /** Devolve "Consulta" ou "Consulta (retorno)". */
    @Override
    public String getTipo() {
        if(isRetorno()) {
            return "Consulta (retorno)";
        }
        return "Consulta";
    }
}
