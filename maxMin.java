public class maxMin {
    public static int[] findMinMax(int arr[], int low, int high){
        if(low==high){
            return new int[]{arr[low], arr[low]};
        }
        if(low==high-1){
            if(arr[low]>arr[high]){
                return new int[]{arr[high],arr[low]};
            }else{
                return new int[]{arr[low],arr[high]};
            }
        }

        int mid = low + (high-low)/2;
        int left[] = findMinMax(arr, low, mid);
        int right[] = findMinMax(arr, mid+1, high);

        int min = Math.min(left[0],right[0]);
        int max = Math.max(left[1],right[1]);

        return new int[]{min,max};
    }
    public static void main(String[] args) {
        int arr[]={12,35,7,48,20,3,56,18};

        int result[]=findMinMax(arr,0,arr.length-1);
        System.out.println("Minimum element: "+result[0]);
        System.out.println("Maximum element: "+result[1]);
    }
}
