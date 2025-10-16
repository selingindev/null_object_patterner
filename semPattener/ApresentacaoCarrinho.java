package semPattener;

import java.util.HashMap;
import java.util.Map;

public class ApresentacaoCarrinho {

    public void preencherCarrinho() {
        Carrinho carrinho = CookieFactory.criarCarrinho();

        Map<String, String> map = new HashMap<>();

        if (carrinho.valor != null) {
            map.put("quantidade", carrinho.getQuantidade());
            map.put("valor", carrinho.getValor());

        } else {
            map.put("quantidade", "0");
            map.put("valor", "0");
        }
        if (map.get("nomeUser") == null) {
            if (carrinho.valor != null) {
                map.put("nomeUser", carrinho.getNomeUser());
            } else {
                System.out.println("NÃO LOGADO, FAÇA O LOGIN");
                /* <a> href=login.jsp>Login</a> */
                map.put("nomeUser", "Visitante");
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
