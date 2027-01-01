package CodingPractice;
//Find Fibonacci series in following pattern
public class demo12 {
    public static void fabonaccipatt(int n){
        int a=0;
        int b=1;
        for(int i=1;i<=n;i++){
            for(int col=1;col<=i;col++){
                int c=a+b;
                System.out.print(c+" ");
                a=b;
                b=c;
            }
            System.out.println();
        }
    }
    public static void main(String[]args){
        fabonaccipatt(3);
    }
}
