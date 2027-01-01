package CodingPractice;
import java.util.Scanner;
public class demo13 {
    public static void main(String[]args){
        Scanner sc =new Scanner(System.in);
        int n=sc.nextInt();

        if(n==0){
           System.out.println(0);
        }while(n>0){
            int sum=n%2;
            System.out.print(sum);
            n=n/2;
        }

    }
}
