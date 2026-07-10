package notificaciones;

public record EmailNotification(String destinatario, String asunto, String contenido) implements Notification {

    public EmailNotification {
        //consultar: regex simple, algo @ algo . algo
        if (destinatario == null || !destinatario.matches(".+@.+\\..+")) {
            throw new IllegalArgumentException("correo invalido: " + destinatario);
        }
    }
}
