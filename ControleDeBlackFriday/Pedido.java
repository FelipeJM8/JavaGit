
import java.util.concurrent.PriorityBlockingQueue;

public class Pedido implements Runnable{
    PriorityBlockingQueue<Pedido> pedidos = new PriorityBlockingQueue<>(50);

    int idPedido;
    String nomeCliente;
    String produto;
    int quantidade;
    String prioridade;
    
    public Pedido( int idPedido, String nomeCliente, String produto, int quantidade, String prioridade){
        this.idPedido = idPedido;
        this.nomeCliente = nomeCliente;
        this.produto = produto;
        this.quantidade = quantidade;
        this.prioridade = prioridade;
    }

    @Override
    public void run() {
        try {
            pedidos.put(new Pedido(idPedido, nomeCliente, produto, quantidade, prioridade));   
        } catch (Exception e) {
        }
    }

    

    public PriorityBlockingQueue<Pedido> getPedidos() {
        return pedidos;
    }

    public void setPedidos(PriorityBlockingQueue<Pedido> pedidos) {
        this.pedidos = pedidos;
    }

    public int getIdPedido() {
        return idPedido;
    }

    public void setIdPedido(int idPedido) {
        this.idPedido = idPedido;
    }

    public String getNomeCliente() {
        return nomeCliente;
    }

    public void setNomeCliente(String nomeCliente) {
        this.nomeCliente = nomeCliente;
    }

    public String getProduto() {
        return produto;
    }

    public void setProduto(String produto) {
        this.produto = produto;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(int quantidade) {
        this.quantidade = quantidade;
    }

    public String getPrioridade() {
        return prioridade;
    }

    public void setPrioridade(String prioridade) {
        this.prioridade = prioridade;
    }



}