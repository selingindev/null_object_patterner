package comPattener;

public class CookieFactory {

    public static Carrinho ciarCarrinho(/*HttpServletRequest request*/) {
        /* Carrinho carrinho = recuperarCarrinhCookie(request) */

        Carrinho carrinho = new Carrinho();
        carrinho.setNomeUser("Arthur");
        carrinho.setQuantidade("2");
        carrinho.setValor("50.00");

         Carrinho carrinho1 = new Carrinho();
        carrinho.setNomeUser(null);
        carrinho.setQuantidade(null);
        carrinho.setValor(null);

        if(carrinho == null){
            return new CarrinhoNulo();
        }

        return carrinho;
    }
}
