package semPattener;

public class CookieFactory {

    public static Carrinho criarCarrinho(/*HttpServletRequest request*/) {
        /* Carrinho carrinho = recuperarCarrinhCookie(request) */

        Carrinho carrinho = new Carrinho();
        carrinho.setNomeUser("Arthur");
        carrinho.setQuantidade("2");
        carrinho.setValor("50.00");

         Carrinho carrinho1 = new Carrinho();
        carrinho1.setNomeUser(null);
        carrinho1.setQuantidade(null);
        carrinho1.setValor(null);


        return carrinho;
    }
}
