package Function;

import java.util.Scanner;

public class find_maximum {
    public  int findmax(int a,int b,int c)
    {
        if(a>b)
        {
            if(a>c)
            {
                return a;

            }
            else
            {
                return c;
            }

        }
        else if(b>c)
        {
            return b;
        }
        else
        {
            return c;
        }
        

    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int a,b,c;
        System.out.println("Enetr three numbers:");
        a=sc.nextInt();
        b=sc.nextInt();
        c=sc.nextInt();
        find_maximum s1=new find_maximum();
        int max=s1.findmax(a,b,c);
        System.out.println("Maximum number is:"+max);
    }
}
