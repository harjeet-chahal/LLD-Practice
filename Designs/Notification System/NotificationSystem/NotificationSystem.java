import java.util.*;

//Notification and Decorator

interface INotification{
    String getContent();
}

//Concrete Notification: Simple text Notification.

class SimpleNotification implements INotification{
    private String text;

    public SimpleNotification(String msg){
        this.text = msg;
    }

    public String getContent(){
        return text;
    }
}

//Abstract Decorator: wraps a Notification Object.

abstract class INotificationDecorator implements INotification{
    protected INotification notification;

    public INotificationDecorator(INotification n){
        this.notification = n;
    }
}

// Decorator to add a timestamp to the content.

class TimestampDecorator extends INotificationDecorator{
    public TimestampDecorator(INotification n){
        super(n);
    }

    public String getContent(){
        return "[2026-21-11 12:03:59 " + notification.getContent();
    }
}

//Decorator to append a signature to the content.

class SignatureDecorator extends INotificationDecorator{
    private String signature;

    public SignatureDecorator(INotification n, String sig){
        super(n);
        this.signature = sig;
    }

    public String getContent(){
        return notification.getContent() + "\n-- " + signature + "\n\n";
    }
}

//Observer Pattern Components

interface IObserver{
    void update();
}

interface IObservable{
    void addObserver(IObserver observer);
    void removeObserver(IObserver observer);
    void notifyObservers();
}


// Concrete Observable

class NotificationObservable implements IObservable{
    private List<IObserver> observers = new ArrayList<>();
    private INotification currentNotification;

    public void addObserver(IObserver obs){
        observers.add(obs);
    }

    public void removeObserver(IObserver obs){
        observers.remove(obs);
    }
    public void notifyObservers(){
        for(IObserver observer : observers){
            observer.update();
        }
    }

    public void setNotification(INotification notification){
        this.currentNotification = notification;
        notifyObservers();
    }

    public INotification getNotification(){
        return currentNotification;
    }

    public String getNotificationContent(){
        return currentNotification.getContent();
    }
}

// Concrete Observer 1

class Logger implements IObserver{
    private NotificationObservable notificationObservable;

    public Logger(NotificationObservable observable){
        this.notificationObservable = observable;
    }

    public void update(){
        System.out.println("Logging New Notification : \n" + notificationObservable.getNotificationContent());
    }
}

// Strategy  Pattern Components (Concrete Observer 2)

interface INotificationStrategy{
    void sendNotification(String content);
}

class EmailStrategy implements INotificationStrategy{
    private String emailId;

    public EmailStrategy(String emailId){
        this.emailId = emailId;
    }

    public void sendNotification(String content){
        System.out.println("Sending email Notification to: " + emailId + "\n" + content);
    }
}

class SMSStrategy implements INotificationStrategy{
    private String mobileNumber;

    public SMSStrategy(String mobileNumber){
        this.mobileNumber = mobileNumber;
    }

    public void sendNotification(String content){
        System.out.println("Sending SMS Notification to: " + mobileNumber + "\n" + content);
    }
}

class PopUpStrategy implements INotificationStrategy{
    public void sendNotification(String content){
        System.out.println("Sending PopUp Notification: \n" + content);
    }
}

class NotificationEngine implements IObserver{
    private NotificationObservable notificationObservable;
    private List<INotificationStrategy> notificationStrategies = new ArrayList<>();

    public NotificationEngine(NotificationObservable observable){
        this.notificationObservable = observable;
    }

    public void addNotificationStrategy(INotificationStrategy ns){
        this.notificationStrategies.add(ns);
    }

    public void update(){
        String notificationContent = notificationObservable.getNotificationContent();
        for(INotificationStrategy strategy : notificationStrategies){
            strategy.sendNotification(notificationContent);
        }
    }
}

// Notification Service

//the notification service manages notifications. it keeps track of notifications
//any client code will interacct with this service.

//SingleTon class
class NotificationService{
    private NotificationObservable observable;
    private static NotificationService instance;
    private List<INotification> notifications = new ArrayList<>();

    private NotificationService(){
        observable = new NotificationObservable();
    }

    public static NotificationService getInstance(){
        if(instance==null){
            instance = new NotificationService();
        }
        return instance;
    }

    public NotificationObservable getObservable(){
        return observable;
    }

    public void sendNotification(INotification notification){
        notifications.add(notification);
        observable.setNotification(notification);
    }
}

public class NotificationSystem{
    public static void main(String[] args){
        
        //create notification service
        NotificationService notificationService = NotificationService.getInstance();

        //get Observable
        NotificationObservable notificationObservable = notificationService.getObservable();

        //Create Logger Observer
        Logger logger = new Logger(notificationObservable);

        //create notification engine observers.
        NotificationEngine notificationEngine = new NotificationEngine(notificationObservable);

        notificationEngine.addNotificationStrategy(new EmailStrategy("random.personal@gmail.com"));
        notificationEngine.addNotificationStrategy(new SMSStrategy("+1 783 5678 890"));
        notificationEngine.addNotificationStrategy(new PopUpStrategy());

        //Attach the observers.
        notificationObservable.addObserver(logger);
        notificationObservable.addObserver(notificationEngine);

        //create a notification with decorators.
        INotification notification = new SimpleNotification("Your order has been shipped");
        notification = new TimestampDecorator(notification);
        notification = new SignatureDecorator(notification, "Customer Care");

        notificationService.sendNotification(notification);
    }
}