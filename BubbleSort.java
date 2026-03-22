public class BubbleSort {
    public static void bubbleSort(int[] arr){
        int n=arr.length - 1;

        for(int i=0;i<n;i++){
            for (int j=0;j<n-i;j++){
                if (arr[j]>arr[j+1]){
                    int temp=arr[i];
                    arr[i]=arr[j+1];
                    arr[j+1]=temp;
                }
            }
        }
    }
    public static void main(String[] args){
        int[] arr={4,7,1,8};
        bubbleSort(arr);
        for(int num:arr){
            System.out.print(num + " ");
        }
    }
    
}
