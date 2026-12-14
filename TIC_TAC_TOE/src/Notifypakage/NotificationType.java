package NotifyPackage;

public enum NotificationType {

    SMS {
        @Override
        public Notification createNotification() {
            return new SMSNotification();
        }
    },

    EMAIL {
        @Override
        public Notification createNotification() {
            return new EmailNotification();
        }
    },

    PUSH {
        @Override
        public Notification createNotification() {
            return new PushNotification();
        }
    };

    public abstract Notification createNotification();
}