public class Main {
    public static void main(String[] args) {
        Mediator chat = new ConcreteMediator();
        
        Colaborador anna = new ColaboradorConcreto("Anna");
        Colaborador caio = new ColaboradorConcreto("Caio");
        
        chat.adicionarColaborador(anna);
        chat.adicionarColaborador(caio);
        
        anna.enviarMensagem("Olá, Caio!");
        caio.enviarMensagem("Olá, Anna!");

        caio.enviarMensagem("Tudo bem?");
        anna.enviarMensagem("Tudo ótimo, e você?");

    }
}