package comPattener;

public class CookieFactory {

    public static Carrinho ciarCarrinho(/*HttpServletRequest request*/) {
        /* Carrinho carrinho = recuperarCarrinhCookie(request) */

        Carrinho carrinho = new Carrinho();
        carrinho.setNomeUser("Arthur");
        carrinho.setQuantidade("3");
        carrinho.setValor("70.00");


        if(carrinho.getValor() == null){
            return new CarrinhoNulo();
        }

        return carrinho;
    }
}
