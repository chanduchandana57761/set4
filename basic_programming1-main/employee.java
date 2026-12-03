import java.util.Scanner;

public class employee {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter working hours: ");
        int hours = sc.nextInt();

        int salary;

        if (hours <= 40) {
            salary = hours * 200;
        } else {
            int overtime = hours - 40;

            salary = (40 * 200) + (overtime * 300);
        }

        System.out.println("Weekly Salary: Rs." + salary);
    }
}