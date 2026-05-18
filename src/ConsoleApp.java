import java.util.Scanner;

public class ConsoleApp {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Введіть повне ім'я класу:");
        String className = sc.nextLine();

        String result = TypeDescriptor.describeType(className);

        System.out.println(result);

        sc.close();
    }
}