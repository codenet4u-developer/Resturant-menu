import java.util.Scanner;

class Program {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int size, itemNumber, totalPrice = 0;
        System.out.println(" ***WELCOME TO PIZZA MUNCH***");
        do {

            System.out.println("Here, select your meal from the menu");
            System.out.println("Select the size of your pizza");
            System.out.println("1. small pizza: 400pkr");
            System.out.println("2. medium pizza: 800pkr");
            System.out.println("3. large pizza: 1200pkr");
            System.out.println("0. exit");
            System.out.println("Enter the size of your pizza (1-3) or 0 to exit:");
            size = sc.nextInt();
            {
                if (size == 0) {
                    System.out.println("Total price: " + totalPrice + " PKR");
                    System.out.println(" Your order is confirmed \n Thank you for visiting Pizza Munch");
                    break;
                } else if (size < 0 || size > 3) {
                    System.out.println("Invalid size selection. Please try again.");
                    continue;
                }
            }
            System.out.println("Select the flavor of your pizza");
            System.out.println("1. bbq chicken pizza");
            System.out.println("2. pepperoni pizza");
            System.out.println("3. veggie pizza");
            System.out.println("4. cheese pizza");
            System.out.println("Enter the item number of your pizza flavor (1-4):");
            itemNumber = sc.nextInt();
            switch (size) {
                case 1:
                    totalPrice += 400;
                    System.out.println("Your Pizza flavor: " + itemNumber + " and size is: " + size);

                    break;
                case 2:
                    totalPrice += 800;
                    System.out.println("Your Pizza flavor: " + itemNumber + " and size is: " + size);

                    break;
                case 3:
                    totalPrice += 1200;
                    System.out.println("Your Pizza flavor: " + itemNumber + " and size is: " + size);
                    break;
                case 0:
                    totalPrice += 0;
                    
                    System.out.println("Total price: " + totalPrice + " PKR");
                    System.out.println(" Your order is confirmed \n Thank you for visiting Pizza Munch ");
                    break;
                default:
                    System.out.println("Invalid item number");
            }

        } while (size != 0);

    sc.close();

    }
}
