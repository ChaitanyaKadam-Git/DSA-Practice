package DSAWITHKUNALKUSH;

public class BinarySerachQutions {
    public static int Ceiling(int[]arr,int key){
        //but what if the target is greater than the greaterest number in the  array
        if(key >arr[arr.length-1]){
            return -1;
        }
        int start = 0 ;
        int end = arr.length-1;
        while(start<=end){
            int mid = start + (end - start)/2;
            if(arr[mid]==key){
                return mid;
            } else if (key<arr[mid]) {
                end = mid -1;
                
            } else if (key>arr[mid]) {
                start =mid+1;
                
            }else {return mid;}


        }
        return end;
    }

    public static void main(String[] args) {
        int[] arr= {2,3,5,9,14,16,18};
        int key = 15;
        int ans = Ceiling(arr,key);
        System.out.println("index of element is : " + ans );

    }
}
