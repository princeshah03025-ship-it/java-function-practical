package Function;
import java.util.Scanner;
public class electricity_bill {
    public void calculate(int unit)
    {
        System.out.println("Total bill is="+unit*9);
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int unit;
        System.out.print("Enter total units");
        unit=sc.nextInt();
        int bill;
        electricity_bill f1=new electricity_bill();
       f1.calculate(unit);

    }
}
