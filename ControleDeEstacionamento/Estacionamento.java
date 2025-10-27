package atividadeslp3;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.Semaphore;

public class Estacionamento {
    
 public static void main(String[] args) throws InterruptedException, ExecutionException {
   int cont=0;
   
    Semaforos semaforos = new Semaforos(new Semaphore(5),new Semaphore(2),
                                            new Semaphore(1),new Semaphore(1));
  
    ExecutorService executor = Executors.newFixedThreadPool(4);
    for (int i = 0; i < 20; i++) {
      double chance = Math.random();
      Future<Boolean> future = null;
      if(chance<=0.30){
      future = executor.submit(new Veiculo("marquin", true,semaforos));
      }
      else{
      future = executor.submit(new Veiculo("katchau", false,semaforos));
      } 
      if(future.get()==false){
         cont++;
      }
    }
    System.out.println("veiculos que nao conseguiram estacionar"+cont);
     
 }   
}