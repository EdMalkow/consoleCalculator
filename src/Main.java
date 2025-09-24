import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    //test github
    public static void main(String[] args) {
        while (true)
        {
            double a = inputNumber();
            String action = inputAction();
            double b = inputNumber();
            double c;

            String a1 = transformNumber(a);
            String b1 = transformNumber(b);

            if (action.equals("+")) {
                c = a + b;
                String c1 = transformNumber(c);
                System.out.println(a1 + "+" + b1 + "=" + c1);

            } else if (action.equals("-")) {
                c = a - b;
                String c1 = transformNumber(c);
                System.out.println(a1 + "-" + b1 + "=" + c1);

            } else if (action.equals("*")) {
                c = a * b;
                String c1 = transformNumber(c);
                System.out.println(a1 + "*" + b1 + "=" + c1);
            } else if (action.equals("/")) {
                c = a / b;
                String c1 = transformNumber(c);
                System.out.println(a1 + "/" + b1 + "=" + c1);
            }
        }
    }

    public static double inputNumber () {
        double number;
        while (true) {
            System.out.println("Введите число:");
            Scanner scanner = new Scanner(System.in);
            if (!scanner.hasNextDouble()) {
                System.out.println("Ошибка: данный символ не является числом.");
                continue;
            }
            number = scanner.nextDouble();
            break;
        }
        return number;
    }

    public static String inputAction () {
        String result;
        while (true) {
            System.out.println("Введите действие(+, -, *, /):");
            Scanner scanner = new Scanner(System.in);
            result = scanner.nextLine();
            if (result.equals("+")) break;
            else if (result.equals("-")) break;
            else if (result.equals("*")) break;
            else if (result.equals("/")) break;
            else System.out.println("Ошибка: введён посторонний символ");
        }
        return result;
    }

    public static String transformNumber (double number) {
        String result;
        if (number == (int) number) result = String.valueOf((int) number);
        else result = String.valueOf(number);
        return result;
    }
}