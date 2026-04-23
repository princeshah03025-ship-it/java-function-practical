package Function;
import java.util.Scanner;
public class check_even_odd {
    public void even(int a[])
    {
        int e=0,o=0;
        int i;
        for(i=0;i<a.length;i++)
        {
            if(a[i]%2==0)
            {
                e++;
            }
            else
            {
                o++;
            }
        }
        System.out.println("Total even values:"+e);
        System.out.println("Total odd number:"+o);
    }
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        int n;
        System.out.print("How many elemnet wont to you enter:");
        n=sc.nextInt();
        int a[]=new int[n];
        int i;
        for(i=0;i<n;i++)
        {
            System.out.print("Enter array element"+(i+1)+":");
            a[i]=sc.nextInt();
        }
        check_even_odd f1=new check_even_odd();
        f1.even(a);
        


    }
}
