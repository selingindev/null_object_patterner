package comPattener;

import java.util.HashMap;
import java.util.Map;

public class ApresentacaoCarrinhoPattener {

    public void preencherCarrinho() {
        Carrinho carrinho = CookieFactory.ciarCarrinho();

        Map<String, String> map = new HashMap<>();

            map.put("quantidade", carrinho.getQuantidade());
            map.put("valor", carrinho.getValor());
     
        if (map.get("nomeUser") == null) {
            if (carrinho != null) {
                map.put("nomeUser", carrinho.getNomeUser());
            } else {
                System.out.println("NÃO LOGADO, FAÇA O LOGIN");
                /* <a> href=login.jsp>Login</a> */
            }
        } else {
            map.put("nomeUser", carrinho.getNomeUser());
        }
    
        System.out.println("DADOS DO CARRINHO: ");
        System.out.println("Nome: " + map.get("nomeUser"));
        System.out.println("Quantidade: " + map.get("quantidade"));
        System.out.println("Valor: " + map.get("valor"));
    }
}
