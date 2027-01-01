package CodingPractice;

public class demo11 {
    public static void printpattern(int n){
        int r=0;
        int c=0;
        for(r=0;r<=n;){
            for(c=0;c<=r;){
                c++;
                System.out.print("*");
            }
            System.out.println();
            c=0;
            r++;
        }
    }
    public static void main(String[]args){
        printpattern(3);
    }
}
