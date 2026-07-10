package notificaciones;

public record SmsNotification(String telefono, String mensaje) implements Notification {

    public SmsNotification {
        //deben ser 10 digitos exactos
        if (telefono == null || !telefono.matches("[0-9]{10}")) {
            throw new IllegalArgumentException("el telefono debe tener 10 digitos");
        }
    }
}
