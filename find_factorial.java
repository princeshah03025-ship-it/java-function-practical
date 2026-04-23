package Function;
import java.util.Scanner;
public class find_factorial {
    public void factoriacl()
    {
            Scanner sc=new Scanner(System.in);

        int n;
        System.out.print("Enter value for factorial:");
        n=sc.nextInt();
        int i;
        int f=1;
        for(i=1;i<=n;i++)
        {
            f=f*i;
        }
        System.out.println("Factorial is:"+f);
    }
    public static void main(String[] args) {
        find_factorial f1=new find_factorial();
        f1.factoriacl();
    }
}
