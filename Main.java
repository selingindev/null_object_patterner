import comPattener.ApresentacaoCarrinhoPattener;
import semPattener.ApresentacaoCarrinho;

public class Main {
    public static void main(String[] args) {

        System.out.println("--------------------------------------------------");
        ApresentacaoCarrinho apresentacaoCarrinhoSemPattener = new ApresentacaoCarrinho();
        apresentacaoCarrinhoSemPattener.preencherCarrinho();

        System.out.println("--------------------------------------------------");

        ApresentacaoCarrinhoPattener apresentacaoCarrinhoComPattener = new ApresentacaoCarrinhoPattener();
        apresentacaoCarrinhoComPattener.preencherCarrinho();

        System.out.println("--------------------------------------------------");

    }
}