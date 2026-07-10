package notificaciones;

//interfaz sellada
public sealed interface Notification permits EmailNotification, SmsNotification, PushNotification {
}
