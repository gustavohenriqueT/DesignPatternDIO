public class Main {
    public static void main(String[] args) {
        ConcreteSubject subject = new ConcreteSubject();

        Observer user1 = new ConcreteObserver("Alice");
        Observer user2 = new ConcreteObserver("Bob");

        subject.addObserver(user1);
        subject.addObserver(user2);

        subject.newNotification("Novo produto disponível!");
        subject.newNotification("Promoção especial de fim de semana!");
    }
}
