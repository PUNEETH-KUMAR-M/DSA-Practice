public class SelectionSort {
    public static void selectionSort(int[] arr){
        int n=arr.length - 1;

        for(int i=0;i<n;i++){
            int min_idx=i;
            for(int j=i+1;j<n;j++){
                if (arr[j] <arr[i]){
                    min_idx=j;
                }


            }
            int temp=arr[i];
            arr[i]=arr[min_idx];
            arr[min_idx]=temp;


        }

      
    }
    public static void main(String[] args){
        int[] arr={4,7,1,8};
        selectionSort(arr);
        for(int num:arr){
            System.out.print(num + " ");
        }
    }
    
}
