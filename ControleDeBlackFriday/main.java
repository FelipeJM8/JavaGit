public class main {

    public static void main(String[] args) {
        Produtor cliente = new Produtor("celular");
        Pedido clientePedido = new Pedido(10, "felipe", "cereais", 2, null);

   
        cliente.fazerTarefa(clientePedido);

    }
}
