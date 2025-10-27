package atividadeslp3;

import java.util.concurrent.Semaphore;

public record Semaforos(
    Semaphore vagaRegular, Semaphore vagaPrioritaria,
    Semaphore portaoEntrada,Semaphore portaoSaida) {
}