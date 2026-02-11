public class PushNotification  implements NotificationService{

    private String deviceId;
    private String priority;

    public PushNotification(String deviceId) {
        this.deviceId = deviceId;
    }


    @Override
    public void sendNotification(String message) {
        System.out.println("Sending Push Notification to Device ID: " +deviceId );
        System.out.println("Message: " + message);


    }
    @Override
    public void setDefaultPriority(String priority) {
        System.out.println("Push Notification priority set to: " + priority);
    }


}
