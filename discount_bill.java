package Function;
import java.util.Scanner;
public class discount_bill {
    public double fbill(int a)
    {
        if(a>=10000)
        {
            return a-a*0.20;
        }
        else
        {
            return a-a*0.10;
        }
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int totalamount;
        System.out.print("Enter total amount of bill:");
        totalamount=sc.nextInt();
        discount_bill f1=new discount_bill();
        double bill=f1.fbill(totalamount);
        System.out.println("Total bill amount is:"+bill);
    }
}
