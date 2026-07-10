package notificaciones;

public record PushNotification(String token, String mensaje) implements Notification {

    public PushNotification {
        if (token == null || token.trim().isEmpty()) {
            throw new IllegalArgumentException("el token no puede ir vacio");
        }
    }
}
