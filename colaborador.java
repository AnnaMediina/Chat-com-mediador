import java.util.List;
import java.util.ArrayList;    
    
public abstract class Colaborador {
    protected Mediator mediator;
    
    public void setMediator(Mediator mediator) {
        this.mediator = mediator;
    }
    
    public abstract String getNome();
    public abstract void receberMensagem(String mensagem, Colaborador remetente);
}

public class ColaboradorConcreto extends Colaborador {
    private String nome;
    
    public ColaboradorConcreto(String nome) {
        this.nome = nome;
    }
    
    public String getNome() {
        return nome;
    }
    
    public void enviarMensagem(String mensagem) {
        if (mediator == null) {
            System.err.println("Erro: " + nome + " não está conectado ao chat.");
            return;
        }
        mediator.enviarMensagem(mensagem, this);
    }
    
    public void receberMensagem(String mensagem, Colaborador remetente) {
        System.out.println(nome + " recebeu de " + remetente.getNome() + ": " + mensagem);
    }
}