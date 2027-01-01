package CodingPractice;

//Find the largest element in an array.
// class demo17{
//     public static void main(String[]args){
//         int []arr={1,2,3,4,5,6,7,8,9};

//         int max=arr[0];

//         for(int i=0;i<arr.length;i++){
//             if(arr[i]>max){
//                 max=arr[i];
//             }
//         }System.out.println("The largest number in Array :"+max);
//     }
// }
//Find the smallest element in an array.

class demo17{
    public static void main(String[]args){
        int[]arr={10,4,12,3,15,1,8,19};
        int min=arr[0];
        for(int i=0;i<arr.length;i++){
            if(arr[i]<min){
                min=arr[i];
            }
        }System.out.println("The smallest number in array:"+min);
    }
}