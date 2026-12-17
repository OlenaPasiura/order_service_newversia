package ua.edu.ucu.apps.orders.mail;

/** Birthday letter strategy. */
public class BirthdayMail implements MailTemplate {
    @Override
    public Mail create(Client client) {
        String subject = "Happy birthday, " + client.getName() + "!";
        String body = MailTemplate.greeting(client)
                + "\n\nHappy birthday! Wishing you joy and wonderful flowers.";
        return new Mail(client.getEmail(), subject, body);
    }
}
