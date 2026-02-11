public class Main{
    public static void main(String[] args){

        String emailMessage = "Welcome to our Platform!";
        String smsMessage = "Meeting reminder!";
        String pushMessage = "You have a new app notification!";


       NotificationService emailService = new EmailNotification();
       emailService.sendNotification(emailMessage);

        NotificationService smsService = new SMSNotification();
        smsService.sendNotification(smsMessage);


        NotificationService pushService = new PushNotification("DEVICE123");
        pushService.sendNotification(pushMessage);


        pushService.setDefaultPriority("HIGH");





    }

}