package vetcare.servico;

import vetcare.excecao.DadoInvalidoException;
import vetcare.modelo.Atendimento;
import vetcare.modelo.Tutor;
import vetcare.modelo.VendaProduto;
import vetcare.modelo.Veterinario;

import java.util.ArrayList;
import java.util.List;


public class Clinica {

    private String nome;

    private final ArrayList tutores = new ArrayList<Tutor>();
    private final ArrayList veterinarios = new ArrayList<Veterinario>();
    private final ArrayList atendimentos = new ArrayList<Atendimento>();
    private final ArrayList vendas = new ArrayList<VendaProduto>();

    public Clinica(String nome){
        this.nome = nome;
    }

    public void cadastrar(Veterinario veterinario){
        if(veterinario == null || veterinario.isBlank()){
            throw new DadoInvalidoException("Veterinario invalido!");
        }
        if(veterinarios.contains(veterinario)){
            throw new DadoInvalidoException("Veterinario ja adicionado");
        }
        veterinarios.add(veterinario);
    }

    public void cadastrar(Tutor tutor){
        if(tutor == null || tutor.isBlank()){
            throw new DadoInvalidoException("Tutor Invalido!");
        }
        if(tutores.contains(tutor)){
            throw new DadoInvalidoException("Tutor ja adicionado!");
        }
        tutores.add(tutor);
    }


}
