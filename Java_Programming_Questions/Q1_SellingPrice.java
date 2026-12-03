import java.util.Scanner;

class SellingPrice {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter cost price: ");
        double cp = sc.nextDouble();

        System.out.print("Enter profit percentage: ");
        double p = sc.nextDouble();

        double sp = cp + (cp * p / 100);

        System.out.println("Selling Price: " + sp);
        sc.close();
    }
}
