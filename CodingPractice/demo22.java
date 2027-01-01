package CodingPractice;

// Count Digits in a Number
public class demo22 {
    public static void main(String[] args) {
       int n=123456789;
        int c=0;

        while(n>0){
            n=n/10;
            c++;
        }
        System.out.print("count the Digits in number:"+c);
    }
}
