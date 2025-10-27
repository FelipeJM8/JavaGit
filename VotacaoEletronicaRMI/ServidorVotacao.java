
import java.rmi.server.UnicastRemoteObject;
import java.util.Map;

public class ServidorVotacao extends UnicastRemoteObject implements ServicoVotacao{

    private static final long serialVerdionUID = 1L;

    private Map<String, Eleitor> eleitores;
    private Map<String, SessaoAutenticacao> sessoes;
    private Map<Interger, Candidato> candidatos;
    private Map<Interger, Interger> votos;
    private Set<String> cpfsQueVotaram;
    
    privTE void inicializarDados(){

        cadastrarEleitor("12345678901", "12345", false);
        cadastrarEleitor("admin", "12345", true);

    }
}
