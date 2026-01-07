package kz.lab.module1.advanced;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Main {

    @FunctionalInterface
    public interface EmailSender {
        void send(Email email);
    }

    public static void main(String[] args) {
        taskImmutable();
        taskRecord();
        taskLambda();
    }

    private static void taskImmutable() {

        Student student = new Student(1, "Zhanerke", "+77475835672");
        System.out.println(student);

    }

    private static void taskRecord() {

        Set<String> items = new HashSet<>(Set.of("a", "b", "c"));

        Order order = new Order(
                100,
                300,
                LocalDateTime.now().minusDays(1),
                items
        );

        System.out.println(order);
    }

    private static void taskLambda() {

        String title = "hi ";
        String content = "Happy Christmas Day!";

        List<Customer> customers = List.of(
                new Customer("Bob", "bob@gmail.com"),
                new Customer("Alice", "alice@gmail.com")
        );

        sendEmails(title, content, customers,
                email -> System.out.println(email));
    }

    public static void sendEmails(
            String title,
            String content,
            List<Customer> customers,
            EmailSender emailSender
    ) {
        customers.stream()
                .map(customer ->
                        new Email(
                                customer.email(),
                                title + customer.name(),
                                content
                        ))
                .forEach(emailSender::send);
    }
}
