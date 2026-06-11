public class MergeMe {
        public static void main(String[] args) {

        int[] array = {8,2,5,3,4,7,6,1};


        mergeSort(array);


        for(int i : array) {
            System.out.println(i);
        }

    }

    public static void mergeSort(int arr[]) {

        int arraySize = arr.length;

        if(arraySize < 2) {
            return;
        }

        int midPoint = arraySize /2;

        int[] leftTree = new int [midPoint];
        int[] rightTree = new int[arraySize - midPoint];

        for(int i = 0; i < midPoint; i++) {
            leftTree[i] = arr[i];

        }

        for(int i =0; i < rightTree.length; i++) {

            rightTree[i] = arr[i + midPoint];
        }
        mergeSort(leftTree);
        mergeSort(rightTree);

        merge(arr, leftTree, rightTree);


    }

    public static void merge(int [] arr, int [] leftTree, int [] rightTree){

        int i =0;
        int j =0;
        int k =0;

        while(i < leftTree.length && j < rightTree.length) {

            if (leftTree[i] < rightTree[j] ) {
                arr[k] = leftTree[i];
                i++;
            }    
            else {
                arr[k] = rightTree[j];
                j++;
            }
            k++;

        }
        while(i < leftTree.length) {
            arr[k] = leftTree[i];
            i++;
            k++;
        }
        while(j < rightTree.length) {
            arr[k] = rightTree[j];
            j++;
            k++;
        }


    }


    
}
