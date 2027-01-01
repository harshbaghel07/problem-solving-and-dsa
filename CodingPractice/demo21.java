package CodingPractice;

// Check Palindrome Number
public class demo21 {
    public static void ispalindrom(int n){
        int orig=n;
        int r=0;

        while(n>0){
            r=r*10 + n%10;
            n=n/10;
        }
        if(orig==r){
            System.out.print("the given number is palindrome :"+r);
        }else{
            System.out.print("the given number is not palindrome :"+r);
        }
    }
    public static void main(String[]args){
        ispalindrom(121);
    }
}
