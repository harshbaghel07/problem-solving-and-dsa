package CodingPractice;

// Find Even and Odd Numbers in an Array
public class demo25 {
     public static void main(String[] args) {
      int[] arr = {10, 15, 20, 25, 30, 35, 40};
      int e=0;
      int o=0;

      for(int i=0;i<arr.length;i++){
        if(arr[i]%2==0){
          e++;
        }
        else if(arr[i]%2!=0){
          o++;
        }
      }
      System.out.println("number is odd:"+o);
      System.out.println("number is even:"+e);
    }
}
