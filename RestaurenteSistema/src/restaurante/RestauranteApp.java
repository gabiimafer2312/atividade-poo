package restaurante;

public class RestauranteApp {

    String nomeRestaurante;
    String tipoComida;
    boolean aberto;

    void abrirRestaurante() {
        aberto = true;
    }

    void mostrarInformacoes() {
        System.out.println("Restaurante: " + nomeRestaurante);
        System.out.println("Tipo de comida: " + tipoComida);
    }

    void fecharRestaurante() {
        aberto = false;
    }

    public static void main(String[] args) {

        RestauranteApp r = new RestauranteApp();

        r.nomeRestaurante = "Restaurante LTV";
        r.tipoComida = "Brasileira";

        r.abrirRestaurante();
        r.mostrarInformacoes();

        Pedido p = new Pedido();

        p.numeroPedido = 1;
        p.nomeCliente = "João";
        p.valorTotal = 50.0;

        p.registrarPedido();
        p.prepararPedido();
        p.entregarPedido();

        p.exibirPedido();

        r.fecharRestaurante();
    }
}