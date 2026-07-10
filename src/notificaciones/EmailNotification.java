package notificaciones;

public record EmailNotification(String destinatario, String asunto, String contenido) implements Notification {

    public EmailNotification {
        //consultar: regex simple, x @ x . x
        if (destinatario == null || !destinatario.matches(".+@.+\\..+")) {
            throw new IllegalArgumentException("correo invalido: " + destinatario);
        }
    }
}
