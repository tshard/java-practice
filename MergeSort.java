public class MergeSort {



    public static void main(String[] args) {

        int[] array = {8,2,5,3,4,7,6,1};


        mergeSort(array);


        for(int i : array) {
            System.out.println(i);
        }

    }

    public static void mergeSort(int [] inputArray) {

        // check if the array has more than 2 numbers
        int inputLength = inputArray.length;

        if(inputLength < 2) {
            return;
        }

        // Split into two arrays the left and right
        int midIndex = inputLength /2;
        int[] leftHalf = new int[midIndex];
        int[] rightHalf = new int[inputLength - midIndex]; // can't do midIndex because if it was odd # elements wouldn't work (9-4 =5 )

        for(int i =0; i < midIndex; i++) { // looping from 0 to end of left half

            leftHalf[i] = inputArray[i]; // inputArray has all the elements, but we just copy until the size of leftHalf is full

        }
        for(int i = midIndex; i < inputLength; i++ ) { // start at the midpoint; and go until the end of the array
            
            rightHalf[i-midIndex] = inputArray[i]; // if we had a midIndex of 5 would be 5-5 which would place as index 0, then 6-5 which would place at index 1

        }


        // every element is all by itself
        mergeSort(leftHalf);
        mergeSort(rightHalf);

        merge(inputArray, leftHalf, rightHalf);


    }

    private static void merge(int[] inputArray,  int[] leftHalf, int[] rightHalf) {
        int leftSize = leftHalf.length;
        int rightSize = rightHalf.length;

        int i = 0; // iterator for left half
        int j = 0; // iterator for right half
        int k = 0; // iterator for merged array


        while(i < leftSize && j < rightSize) { // loop until we run out of elements in the left array or we run out of elements in the right array
            if(leftHalf[i] <= rightHalf[j]) { // If the first element in the left array is smaller than the first element in the right array
                inputArray[k] = leftHalf[i]; // add that first elemen t into the merged array
                i++; // go to the next i element
            }
            else {
                inputArray[k] = rightHalf[j]; // the right side element is larger
                j++; // go to the next right element
            }
            k++; // set the next value of the big array
        }

        /// If their are elements in the left array put them in order into the big array
        while(i < leftSize) {
            inputArray[k] = leftHalf[i];
            i++;
            k++;
        }
        // If their are elements in the right array put them in order into the big array
        while(j < rightSize) {
            inputArray[k] = rightHalf[j];
            j++;
            k++;
        }    

    }

    
}
