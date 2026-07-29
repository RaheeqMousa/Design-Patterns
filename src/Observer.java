/*
Observer Design Pattern is a behavioral pattern that creates a
one-to-many relationship between a subject and its observers. When the subject's state changes,
all dependent observers are notified and updated automatically, ensuring synchronized communication.
* */
public interface Observer {
    void update(String message);

}
