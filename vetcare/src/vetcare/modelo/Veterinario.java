package vetcare.modelo;

import vetcare.excecao.DadoInvalidoException;

/**
 * Veterinário da clínica, com CRMV e especialidade.
 */
public class Veterinario extends Pessoa{
    private final String crmv;
    private String especialidade;


    /** Cria o veterinário com uma especialidade; em branco vira "Clínico geral". */
    public Veterinario(String nome, String cpf,String crmv, String especialidade){
        super(nome, cpf);
        this.crmv = validarCrmv(crmv);
        this.especialidade = validarEspecialidade(especialidade);
    }

    /** Cria o veterinário como clínico geral. */
    public Veterinario(String nome, String cpf, String crmv){
        this(nome,cpf,crmv, "Clínico geral");

    }

    /** Devolve o CRMV do veterinário. */
    public String getCrmv() {
        return crmv;
    }

    /** Devolve a especialidade do veterinário. */
    public String getEspecialidade() {
        return especialidade;
    }

    /** Troca a especialidade do veterinário; em branco vira "Clínico geral". */
    public void setEspecialidade(String especialidade) {
        this.especialidade = validarEspecialidade(especialidade);
    }

    // guarda o CRMV sem espaços nas pontas e em maiúsculas: "crmv 1234" e "CRMV 1234" são o mesmo
    private String validarCrmv(String crmv){
        if(crmv == null || crmv.isBlank()){
            throw new DadoInvalidoException("CRMV inválido!");
        }
        return crmv.trim().toUpperCase();
    }

    private String validarEspecialidade(String especialidade){
        if(especialidade == null || especialidade.isBlank()){
            return "Clínico geral";
        }
        return especialidade.trim();
    }


    /** Descrição do veterinário com nome, CRMV e especialidade. */
    @Override
    public String getDescricao(){
        return "Veterinário(a): " + getNome() + " - "+ getCrmv() +" ("+ especialidade +")";
    }
}
