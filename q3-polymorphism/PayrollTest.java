// Na// Name: Sarah Donkoh | Student ID: 22460830 | Question: Q3

public class PayrollTest {
    public static void main(String[] args) {
        Employee[] staff = {
            new CommissionEmployee("Kofi Mensah", "STF001", 4500.0),
            new HourlyEmployee("Efua Darko", "STF002", 25.0, 40.0),
            new CommissionEmployee("Yaw Appiah", "STF003", 2000.0, 15000.0, 0.05),
            new Intern("Akosua Serwaa", "STF004")
        };

        for (Employee e : staff) {
            System.out.println(e);
        }

        System.out.printf("Total Payroll: GHS %.2f%n", Payroll.totalPayroll(staff));
        System.out.printf("Default bonus (10%%) for %s: GHS %.2f%n",
                staff[0].getName(), Payroll.calculateBonus(staff[0]));
        System.out.printf("Custom bonus (15%%) for %s: GHS %.2f%n",
                staff[0].getName(), Payroll.calculateBonus(staff[0], 15.0));

        for (Employee e : staff) {
            Payroll.describe(e);
        }
    }
}
