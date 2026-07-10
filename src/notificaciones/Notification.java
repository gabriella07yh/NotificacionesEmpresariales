package notificaciones;

//interfaz sellada, solo deja estas 3 implementaciones
public sealed interface Notification permits EmailNotification, SmsNotification, PushNotification {
}
