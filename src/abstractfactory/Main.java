package abstractfactory;

import java.util.Scanner;

public class Main {
    interface Drink {
        String serve();
    }

    interface Dessert {
        String serve();
    }

    interface ComboFactory {
        Drink createDrink();
        Dessert createDessert();
    }

    static class Soda implements Drink {
        public String serve() {
            return "Bebida: Gaseosa";
        }
    }

    static class IceCream implements Dessert {
        public String serve() {
            return "Postre: Helado";
        }
    }

    static class Juice implements Drink {
        public String serve() {
            return "Bebida: Jugo natural";
        }
    }

    static class Cheesecake implements Dessert {
        public String serve() {
            return "Postre: Cheesecake";
        }
    }

    static class EconomicComboFactory implements ComboFactory {
        public Drink createDrink() {
            return new Soda();
        }

        public Dessert createDessert() {
            return new IceCream();
        }
    }

    static class PremiumComboFactory implements ComboFactory {
        public Drink createDrink() {
            return new Juice();
        }

        public Dessert createDessert() {
            return new Cheesecake();
        }
    }

    static class OrderService {
        private final Drink drink;
        private final Dessert dessert;

        OrderService(ComboFactory factory) {
            this.drink = factory.createDrink();
            this.dessert = factory.createDessert();
        }

        void showOrder() {
            System.out.println("\nTu combo esta listo:");
            System.out.println(drink.serve());
            System.out.println(dessert.serve());
        }
    }

    static ComboFactory selectFactory(String option) {
        switch (option.trim()) {
            case "1":
                return new EconomicComboFactory();
            case "2":
                return new PremiumComboFactory();
            default:
                throw new IllegalArgumentException("Opcion invalida");
        }
    }

    static String askUserOption(Scanner scanner) {
        while (true) {
            System.out.println("=== MENU DE COMBOS ===");
            System.out.println("1. Combo economico (Gaseosa + Helado)");
            System.out.println("2. Combo premium (Jugo natural + Cheesecake)");
            System.out.print("Elige una opcion (1 o 2): ");

            String input = scanner.nextLine();
            if ("1".equals(input.trim()) || "2".equals(input.trim())) {
                return input.trim();
            }

            System.out.println("Entrada invalida. Intenta otra vez.\n");
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String option = askUserOption(scanner);

        ComboFactory factory = selectFactory(option);
        OrderService order = new OrderService(factory);
        order.showOrder();

        scanner.close();
    }
}