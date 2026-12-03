import java.util.Scanner;

class EmployeeSalary {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter working hours: ");
        int hours = sc.nextInt();

        if (hours < 0) {
            System.out.println("Working hours cannot be negative.");
        } else {
            int salary;

            if (hours <= 40) {
                salary = hours * 200;
            } else {
                int regular = 40 * 200;
                int overtime = (hours - 40) * 300;
                salary = regular + overtime;
            }

            System.out.println("Weekly Salary: Rs." + salary);
        }

        sc.close();
    }
}
