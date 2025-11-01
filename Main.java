import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите количество денег: ");
        int money = scanner.nextInt();
        System.out.print("Введите цену за шоколадку: ");
        int price = scanner.nextInt();
        System.out.print("Введите количество обёрток для обмена: ");
        int wrap = scanner.nextInt();
        int totalChocolates = maxChocolates(money, price, wrap);
        System.out.println("Максимальное количество шоколадок: " + totalChocolates);
        scanner.close();
    }

    public static int maxChocolates(int money, int price, int wrap) {
        int chocolates = money / price;
        int wrappers = chocolates;
        while (wrappers >= wrap) {
            int newChocolates = wrappers / wrap;     // сколько можно получить
            chocolates += newChocolates;             // добавляем к общему числу
            wrappers = wrappers % wrap + newChocolates; // новые обёртки + остаток
        }
        return chocolates;
    }
}