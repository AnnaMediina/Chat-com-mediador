public interface Mediator {
    void adicionarColaborador(Colaborador colaborador);
    void enviarMensagem(String mensagem, Colaborador remetente);
}

public class ConcreteMediator implements Mediator {
    private List<Colaborador> colaboradores = new ArrayList<>();
    
    public void adicionarColaborador(Colaborador colaborador) {
        if (!colaboradores.contains(colaborador)) {
            colaboradores.add(colaborador);
            colaborador.setMediator(this);
            System.out.println("Colaborador " + colaborador.getNome() + " adicionado ao sistema.");
        }
    }
    
    public void enviarMensagem(String mensagem, Colaborador remetente) {
        System.out.println("Mensagem enviada por " + remetente.getNome() + ": " + mensagem);
        for (Colaborador c : colaboradores) {
            if (c != remetente) {
                c.receberMensagem(mensagem, remetente);
            }
        }
    }
}