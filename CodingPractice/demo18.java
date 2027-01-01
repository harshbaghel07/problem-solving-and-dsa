package CodingPractice;
// Find the second largest element in an array.
public class demo18 {
    public static void secondlargest(int[]arr){
        int h=Integer.MIN_VALUE;
        int s=Integer.MIN_VALUE;

        for(int n:arr){
            if(n>h){
                s=h;
                h=n;
            }else if(n>s && n!=h){
                s=n;
            }
        }
        System.out.println("The second largest number in array:"+s);
    }
    public static void main(String []args){
        int[] arr = {10, 25, 45, 89, 56, 21};
        secondlargest(arr);
    }
}
