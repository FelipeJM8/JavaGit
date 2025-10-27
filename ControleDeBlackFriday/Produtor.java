
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Produtor {
    
    private Pedido geradPedido;
    private String nomeDispositivo;
    public static final ExecutorService executor = Executors.newFixedThreadPool(4); 


public Produtor (String nomeDispositivo){
    this.nomeDispositivo = nomeDispositivo;
}
  
    public void fazerTarefa(Pedido geradPedido){
        executor.execute(geradPedido);
        executor.shutdown();
    }


    public Pedido getGeradPedido() {
        return geradPedido;
    }

    public void setGeradPedido(Pedido geradPedido) {
        this.geradPedido = geradPedido;
    }

    public String getNomeDispositivo() {
        return nomeDispositivo;
    }

    public void setNomeDispositivo(String nomeDispositivo) {
        this.nomeDispositivo = nomeDispositivo;
    }
    
    
}
