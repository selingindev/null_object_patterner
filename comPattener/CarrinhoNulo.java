package comPattener;

public class CarrinhoNulo extends Carrinho {
    public String getNomeUser() {
        return    "<a> href=login.jsp>Login</a> ";
    }

    public String getQuantidade() {
        return "0";
    }

    public String getValor() {
        return "0";
    }

}
