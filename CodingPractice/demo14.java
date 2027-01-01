package CodingPractice;

public class demo14{
    public static void printsqrt(int n){
        int l=0;
        int r=n;
        int ans=0;
        while(l<=r){
            int mid=l+(r-l)/2;

            if(mid==0 || mid<=n/mid){
                ans=mid;
                l=mid+1;
            }else{
                r=mid-1;
            }
        }
        System.out.println(ans);
    }
    public static void main(String[]args){
        printsqrt(4);
    }
}