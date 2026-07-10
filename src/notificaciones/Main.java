package notificaciones;

public class Main {

    public static void main(String[] args) {

        //agregar: notificaciones de prueba, 4 correos 3 sms 5 push
        Notification[] notifications = new Notification[12];

        notifications[0] = new EmailNotification("cliente1@empresa.com", "bienvenida", "gracias por registrarte");
        notifications[1] = new EmailNotification("cliente2@empresa.com", "factura", "ya se genero tu factura");
        notifications[2] = new EmailNotification("soporte@empresa.com", "ticket", "tu reporte fue atendido");
        notifications[3] = new EmailNotification("ventas@empresa.com", "promo", "descuento del 20");
        notifications[4] = new SmsNotification("5512345678", "tu codigo es 4821");
        notifications[5] = new SmsNotification("5587654321", "tu pedido va en camino");
        notifications[6] = new SmsNotification("3311223344", "recordatorio de pago");
        notifications[7] = new PushNotification("abc123xyz987", "tienes un mensaje nuevo");
        notifications[8] = new PushNotification("tok456def321", "tu paquete llego");
        notifications[9] = new PushNotification("qwe789rty654", "actualizacion disponible");
        notifications[10] = new PushNotification("zxc852vbn963", "nueva oferta");
        notifications[11] = new PushNotification("plk741mnj159", "sesion en otro dispositivo");

        int correos = 0;
        int sms = 0;
        int push = 0;

        //consultar: switch con pattern matching, no ocupa default por ser sealed
        for (int i = 0; i < notifications.length; i++) {
            switch (notifications[i]) {
                case EmailNotification e -> correos++;
                case SmsNotification s -> sms++;
                case PushNotification p -> push++;
            }
        }

        int total = correos + sms + push;

        //imprime: resumen con grafica de barras
        System.out.println("========= RESUMEN =========");
        System.out.println("Correos enviados: " + correos + "  " + barra(correos));
        System.out.println("SMS enviados: " + sms + "  " + barra(sms));
        System.out.println("Push enviados: " + push + "  " + barra(push));
        System.out.println("Total: " + total);

        //consultar: demo de que las validaciones rechazan datos malos
        System.out.println("\n---- prueba de validaciones ----");
        try {
            new SmsNotification("55123", "numero corto a proposito");
        } catch (IllegalArgumentException e) {
            System.out.println("rechazada: " + e.getMessage());
        }
        try {
            new EmailNotification("sin-arroba", "x", "x");
        } catch (IllegalArgumentException e) {
            System.out.println("rechazada: " + e.getMessage());
        }
    }

    //agrega simbolo para ver la proporcion segun cuantos sean (puse una estrellita para esto)
    static String barra(int n) {
        return "★".repeat(n);
    }
}
