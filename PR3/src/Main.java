import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Calculator calc = new Calculator();

        try {
            System.out.print("Введіть перше число: ");
            double num1 = Double.parseDouble(scanner.nextLine());

            System.out.print("Введіть друге число: ");
            double num2 = Double.parseDouble(scanner.nextLine());

            System.out.print("Введіть операцію (+, -, *, /, sqrt): ");
            String operation = scanner.nextLine();

            double result = 0;

            switch (operation) {
                case "+":
                    result = calc.add(num1, num2);
                    break;
                case "-":
                    result = calc.subtract(num1, num2);
                    break;
                case "*":
                    result = calc.multiply(num1, num2);
                    break;
                case "/":
                    result = calc.divide(num1, num2);
                    break;
                case "sqrt":
                    result = calc.squareRoot(num1);
                    break;
                default:
                    throw new InvalidInputException("Невідома операція!");
            }

            System.out.println("Результат: " + result);

        } catch (NumberFormatException e) {
            System.out.println("Помилка: введено некоректне число!");
        } catch (ArithmeticException e) {
            System.out.println("Помилка: " + e.getMessage());
        } catch (InvalidInputException e) {
            System.out.println("Помилка: " + e.getMessage());
        } finally {
            System.out.println("Обробка завершена.");
        }
    }
}