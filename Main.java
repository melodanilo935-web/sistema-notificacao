public class Main {
    public static void main(String[] args) {
        EnvioStrategy contexto = new EnvioStrategy();

        Notificacao gmail = NotificacaoFactory.criar("gmail");
        contexto.setEstrategia(gmail);
        contexto.executarEnvio("Confirmação de cadastro no sistema.");

        Notificacao sms = NotificacaoFactory.criar("sms");
        contexto.setEstrategia(sms);
        contexto.executarEnvio("Código de verificação: 482910.");

        Notificacao push = NotificacaoFactory.criar("push");
        contexto.setEstrategia(push);
        contexto.executarEnvio("Você recebeu uma nova mensagem.");
    }
}

interface Notificacao {
    void enviar(String mensagem);
}

class NotificacaoGmail implements Notificacao {
    public void enviar(String mensagem) {
        System.out.println("Gmail: " + mensagem);
    }
}

class NotificacaoSMS implements Notificacao {
    public void enviar(String mensagem) {
        System.out.println("SMS: " + mensagem);
    }
}

class NotificacaoPush implements Notificacao {
    public void enviar(String mensagem) {
        System.out.println("Push: " + mensagem);
    }
}

class NotificacaoFactory {
    public static Notificacao criar(String tipo) {
        return switch (tipo.toLowerCase()) {
            case "gmail" -> new NotificacaoGmail();
            case "sms" -> new NotificacaoSMS();
            case "push" -> new NotificacaoPush();
            default -> throw new IllegalArgumentException("Canal inválido: " + tipo);
        };
    }
}

class EnvioStrategy {
    private Notificacao estrategia;

    public void setEstrategia(Notificacao estrategia) {
        this.estrategia = estrategia;
    }

    public void executarEnvio(String mensagem) {
        estrategia.enviar(mensagem);
    }
}
