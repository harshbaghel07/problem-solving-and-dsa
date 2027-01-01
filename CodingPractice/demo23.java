package CodingPractice;

// Sum of Digits
public class demo23 {
    public static void main(String[] args) {
      int n=123456789;
        int sum=0;

        while(n>0){
            sum=sum + n%10;
            n=n/10;
        }
        System.out.print("sum of digits:"+sum);
    }
}
