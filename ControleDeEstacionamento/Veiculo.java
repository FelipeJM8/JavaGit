package atividadeslp3;

import java.util.concurrent.Callable;

public class Veiculo implements Callable<Boolean>{
    public String nome;
    public Boolean isPrioridade;
    public Semaforos semaforos;

    public Veiculo(String nome, Boolean isPrioridade, Semaforos semaforos){
        this.nome = nome;
        this.isPrioridade = isPrioridade;
        this.semaforos = semaforos;
    }
    
   

    @Override
    public Boolean  call() throws Exception {
        try {
            semaforos.portaoEntrada().acquire();
            Thread.sleep(2000);
            semaforos.portaoEntrada().release();
            System.out.println("veiculo "+this.nome+" entrou no portao");

                if(this.isPrioridade){
                    if(semaforos.vagaPrioritaria().tryAcquire()){
                        Thread.sleep(3000);
                        semaforos.vagaPrioritaria().release();
                                    System.out.println("veiculo "+this.nome+" estacionou na vaga prioritaria");

                        semaforos.portaoSaida().acquire();
                         Thread.sleep(2000);
                        semaforos.portaoSaida().release();
                                    System.out.println("veiculo "+this.nome+" saiu do estacionamento");   

                        return true;
                    }
                    else if(semaforos.vagaRegular().tryAcquire()){
                        Thread.sleep(3000);
                        semaforos.vagaRegular().release();
                                    System.out.println("veiculo "+this.nome+" estacionou");   

                        semaforos.portaoSaida().acquire();
                         Thread.sleep(2000);
                        semaforos.portaoSaida().release();
                                    System.out.println("veiculo "+this.nome+" saiu do estacionamento");   

                        return true;
                    }
                    else{
                        semaforos.portaoSaida().acquire();
                         Thread.sleep(2000);
                        semaforos.portaoSaida().release();
                                    System.out.println("veiculo "+this.nome+" saiu do estacionamento");   

                        return false;
                    }      
                }
                else{
                    if(semaforos.vagaRegular().tryAcquire()){
                        Thread.sleep(3000);
                        semaforos.vagaRegular().release();
                                    System.out.println("veiculo "+this.nome+" estacionou");

                        semaforos.portaoSaida().acquire();
                         Thread.sleep(2000);
                        semaforos.portaoSaida().release();
                                    System.out.println("veiculo "+this.nome+" saiu do estacionamento");   

                        return true;
                    }
                    else{
                        semaforos.portaoSaida().acquire();
                         Thread.sleep(2000);
                        semaforos.portaoSaida().release();
                                    System.out.println("veiculo "+this.nome+" saiu do estacionamento");   

                        return false;
                    }      
                }


        } catch (InterruptedException ex) {
        }
        return isPrioridade;
    }


    
}
