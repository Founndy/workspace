package vetcare.modelo;
import vetcare.contrato.Pagavel;
import vetcare.excecao.DadoInvalidoException;
import vetcare.util.Formatador;

import java.time.LocalDate;

/**
 * Venda de um produto (ração, brinquedo...). Não é um atendimento,
 * mas entra no faturamento por ser Pagavel. Preço 0 é aceito (brinde).
 */
public class VendaProduto implements Pagavel {

    private String descricao;
    private double precoUnitario;
    private int quantidade;
    private final LocalDate data = LocalDate.now();


    /** Cria a venda com a data de hoje; descrição vazia, preço negativo ou quantidade menor que 1 não são aceitos. */
    public VendaProduto(String descricao, double precoUnitario, int quantidade){
        if(descricao == null || descricao.isBlank()){
            throw new DadoInvalidoException("Descrição inválida!");
        }else{
            this.descricao = descricao;
        }
        if(Double.isNaN(precoUnitario) || precoUnitario < 0){
            throw new DadoInvalidoException("Preço inválido!");
        }else{
            this.precoUnitario = precoUnitario;
        }
        if(quantidade < 1){
            throw new DadoInvalidoException("Quantidade inválida!");
        }else{
            this.quantidade = quantidade;
        }
    }


    /** Devolve a descrição do produto. */
    public String getDescricao() {
        return descricao;
    }

    /** Devolve a quantidade vendida. */
    public int getQuantidade() {
        return quantidade;
    }

    /** Devolve o preço de uma unidade. */
    public double getPrecoUnitario() {
        return precoUnitario;
    }
    /** Devolve a data da venda. */
    public LocalDate getData() {
        return data;
    }

    /** Preço unitário vezes a quantidade. */
    @Override
    public double calcularValor(){
        return quantidade *  precoUnitario;
    }

    /** Mostra a venda como "Ração 1kg x2 | R$ 90,00". */
    @Override
    public String toString(){
            return getDescricao() + " x" + getQuantidade() + " | " + Formatador.moeda(calcularValor());
    }
}
