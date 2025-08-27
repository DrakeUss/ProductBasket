
import java.util.Scanner;

public class ProductBasket {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] products = {"Молоко", "Хлеб", "Яйца", "Каша", "Масло"};
        int[] price = {96, 36, 90, 77, 260};
        int[] counters = new int[products.length];
        System.out.println("Список возможных товаров для покупки:");
        for (int i = 0; i < products.length; i++) {
            System.out.printf((i + 1) + ". %s %d руб/шт.%n", products[i], price[i]);
        }
        while (true) {
            System.out.println("Выберите номер товара и его количество, или введите \"end\"");
            String input = sc.nextLine();
            if (input.equals("end")) {
                break;
            }
            String[] parts = input.split(" ");
            int productNumber = Integer.parseInt(parts[0]) - 1;
            int productCount = Integer.parseInt(parts[1]);
            counters[productNumber] += productCount;
        }
        int sumProducts = 0;
        System.out.println("Ваша корзина:");
        for (int i = 0; i < products.length; i++) {
            if (counters[i] > 0) {
                int currentPrice = counters[i] * price[i];
                sumProducts += currentPrice;
                System.out.printf("%s %d шт %d руб/шт %d руб в сумме\n",
                        products[i],
                        counters[i],
                        price[i],
                        currentPrice);
            }

        }
        System.out.printf("Итого %d руб", sumProducts);
    }
}
