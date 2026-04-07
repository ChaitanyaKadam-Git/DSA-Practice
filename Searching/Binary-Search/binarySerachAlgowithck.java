package DSAWITHKUNALKUSH;

public class binarySerachAlgowithck {
    public static int bs(int []arr,int key){
        int start = 0;
        int end = arr.length-1;
//        find whether array is sorted in ascending or descending
        // this is boolean is cheking the isAsc checking is sorted in ascending or descending
        boolean isAsc = arr[start]<arr[end];
        while(start<end){                          // this is start allwaes less than end
            int mid = start + (end-start)/2;    // why (end - start)/2 - we have the interger value range some time value must be hight so we used this is safe and gives the same result.
            if(arr[mid]==key){                    // to dont  get integer overflow
                return mid;
            }
            if(isAsc){
                if(arr[mid]<key){
                    start = mid+1;
                } else  {
                    end = mid -1;

                }
            }
            else {
                if(arr[mid]>key){
                start = mid+1;
            } else {
                end = mid -1;

            }
            }
        }
        return 0;
    }
    public static void main(String[] args) {
        int[] arr= {-4,-2,0,11,12,13,14,16,17};
        int key = 15;
        int ans = bs(arr,key);
        System.out.println("index of element is : " + ans );
    }
}
