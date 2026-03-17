package restaurante;

public class Pedido {

    int numeroPedido;
    String nomeCliente;
    double valorTotal;
    String status;

    void exibirPedido() {
        System.out.println("Número: " + numeroPedido);
        System.out.println("Cliente: " + nomeCliente);
        System.out.println("Valor: " + valorTotal);
        System.out.println("Status: " + status);
    }

    void registrarPedido() {
        status = "Registrado";
    }

    void prepararPedido() {
        status = "Preparando";
    }

    void entregarPedido() {
        status = "Entregue";
    }
}