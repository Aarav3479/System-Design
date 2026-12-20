import java.util.*;

interface INotification{
    String getContent();
}

class SimpleNotification implements INotification{

    private final String text;

    public SimpleNotification(String t){
        this.text = t;
    }

    @Override
    public String getContent() {
        return "Simple notification: " + text;
    }
}

abstract class INotificationDecorator implements INotification{

    protected final INotification iNotification;

    public INotificationDecorator(INotification iNotification){
        this.iNotification = iNotification;
    }
}

class TimeDecorator extends INotificationDecorator{

    public TimeDecorator(INotification iNotification){
        super(iNotification);
    }
    @Override
    public String getContent() {
        return iNotification.getContent() + " ---> Time Decorator ";
    }
}

class SignatureDecorator extends INotificationDecorator{

    public SignatureDecorator(INotification iNotification){
        super(iNotification);
    }
    @Override
    public String getContent() {
        return iNotification.getContent() + " ---> Signature Decorator ";
    }
}

interface INotificationStrategy{
    void sendNotification(String content);
}

class EmailStrategy implements INotificationStrategy{

    @Override
    public void sendNotification(String content) {
        System.out.println("Email: " + content);
    }
}

class SMSStrategy implements INotificationStrategy{

    @Override
    public void sendNotification(String content) {
        System.out.println("SMS: " + content);
    }
}

class PopUpStrategy implements INotificationStrategy{

    @Override
    public void sendNotification(String content) {
        System.out.println("PopUp: " + content);
    }
}

interface INotificationObservable{

    void add(INotificationObserver iNotificationObserver);
    void remove(INotificationObserver iNotificationObserver);
    void notifyObservers();
    public INotification getLatestNotificationContent();
}

class NotificationObservable implements INotificationObservable{

    private final List<INotificationObserver> INotificationObservers = new ArrayList<>();
    private INotification latestNotification;

    @Override
    public void add(INotificationObserver iNotificationObserver) {
        INotificationObservers.add(iNotificationObserver);
    }

    @Override
    public void remove(INotificationObserver iNotificationObserver) {
        INotificationObservers.remove(iNotificationObserver);
    }

    @Override
    public void notifyObservers() {
        for(INotificationObserver iNotificationObserver: INotificationObservers){
            iNotificationObserver.update(this);
        }
    }

    public void setLatestNotification(INotification latestNotification){
        this.latestNotification = latestNotification;
        notifyObservers();
    }

    public INotification getLatestNotificationContent(){
        return latestNotification;
    }

}

interface INotificationObserver{
    void update(INotificationObservable iNotificationObservable);
}

class Logger implements INotificationObserver{

    @Override
    public void update(INotificationObservable NotificationObservable) {
        System.out.println("Updated to Logger: " + NotificationObservable.getLatestNotificationContent().getContent());
    }
}

class NotificationEngine implements INotificationObserver{

    private final List<INotificationStrategy> INotificationStrategies = new ArrayList<>();
    @Override
    public void update(INotificationObservable NotificationObservable) {
        for(INotificationStrategy iNotificationStrategy : INotificationStrategies){
            iNotificationStrategy.sendNotification(NotificationObservable.getLatestNotificationContent().getContent());
        }
    }
    public void addStrategy(INotificationStrategy iNotificationStrategy){
        INotificationStrategies.add(iNotificationStrategy);
    }
}

class NotificationService{

    private static volatile NotificationService instance = null;
    private final NotificationObservable notificationObservable;

    private NotificationService(){
        notificationObservable = new NotificationObservable();
    }
    public static NotificationService getInstance(){
        if(instance == null){
            synchronized (NotificationService.class){
                if(instance == null){
                    instance = new NotificationService();
                }
            }
        }
        return instance;
    }

    public NotificationObservable getNotificationObservable() {
        return notificationObservable;
    }

    public void sendNotification(INotification iNotification){
        notificationObservable.setLatestNotification(iNotification);
    }
}

class NotificationSystem{
    public static void main (String[] args){

        NotificationService notificationService = NotificationService.getInstance();
        NotificationObservable notificationObservable = notificationService.getNotificationObservable();

        INotification completeNotification = new SignatureDecorator(new TimeDecorator(new SimpleNotification("Hey there Aarav")));


        Logger logger = new Logger();
        NotificationEngine notificationEngine = new NotificationEngine();

        EmailStrategy emailStrategy = new EmailStrategy();
        SMSStrategy smsStrategy = new SMSStrategy();
        PopUpStrategy popUpStrategy = new PopUpStrategy();

        notificationEngine.addStrategy(emailStrategy);
        notificationEngine.addStrategy(smsStrategy);
        notificationEngine.addStrategy(popUpStrategy);

        notificationObservable.add(notificationEngine);
        notificationObservable.add(logger);

        notificationService.sendNotification(completeNotification);
    }
}