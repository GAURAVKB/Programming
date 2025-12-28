package solid.lsp.problem;

/*Subtypes must be substitutable for their base
types without altering the correctness of the program.

If class B is a subtype of class A, then we should
 be able to replace A with B without breaking functionality.*/

/*If Child is a subclass of Parent, then wherever a
Parent is expected, you should be able to give a Child instead
— and the program should still work correctly, without surprises.*/

public abstract class Notification {
    public abstract void sendEmail(String to, String subject, String body);
}
