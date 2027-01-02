package CodingPractice;

// Find the Largest and Smallest Element in an Array
public class demo26 {
    public static void main(String[]args){
        int[] arr = {45, 12, 89, 3, 56, 21};

        int max=arr[0];
        int min=arr[0];

        for(int i=0;i<arr.length;i++){
            if(arr[i]>max){
                max=arr[i];
            }else if(arr[i]<min){
                min=arr[i];
            }
        }
        System.out.println("The largest number in Array :"+max);
        System.out.println("The smallest number in Array :"+min);
    }
}
