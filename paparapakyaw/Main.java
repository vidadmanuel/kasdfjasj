import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        SurgeryMinigame surg = new SurgeryMinigame();
        Person person = new Person();


        do {
            System.out.println("start of the program");

            System.out.println("1. surgery");
            System.out.println("3. Activities Information");
            System.out.print("enter choice : ");
            int choice = scanner.nextInt();

            if (choice == 1) {
                surg.starthere();
            }
            else if (choice == 2) {
                person.bp();
            }
        } while (true);
    }
}
