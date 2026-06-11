import java.util.Random;
public class QuickSort {


    public static void main(String[] args) {
        Random rand = new Random();
        int[] numbers = new int[10];


        for(int i=0; i < numbers.length; i++) {
            numbers[i] = rand.nextInt(100);
        }

        System.out.println("Before : ");
        printArray(numbers);

        quicksort(numbers);
        
        System.out.println("After: ");
        printArray(numbers);


    }

    private static void quicksort(int[] array) {
        quicksort(array, 0, array.length -1);
    }


    public static void quicksort(int[] array, int lowIndex, int highIndex) { // take in an array, the lowest index and highestIndex because of the recursive call

        if(lowIndex >= highIndex) { // their is only one element in the array base case
            return;
        }

        int pivotIndex = new Random().nextInt(highIndex - lowIndex +1 ) + lowIndex; // choose a random number as the pivot
        int pivot = array[pivotIndex]; // pivot is the last element  
        swap(array,pivotIndex, highIndex); //  swap our newly randomly selected pivot with the last number beter run time on average

        int leftPointer = lowIndex; // left pointer starts at first element
 
       int rightPointer = highIndex; // right pointer starts at last element

        while(leftPointer < rightPointer) { // keep going until the two pointers end up at the same spot

            while(array[leftPointer] <= pivot && leftPointer < rightPointer) { // while the number the left pointer points to is less then pivot and its not at the right pointer, keep  left pointer moving
                leftPointer++;
            }
            while(array[rightPointer] >= pivot && leftPointer < rightPointer) { // while right pointer is greater than pivot , and hasn't reached the leftPointer keep pointer moving
                rightPointer --;
            }

            swap(array,leftPointer,rightPointer); // keep swapping element as long as the two pointers haven't met yet

        }
        swap(array,leftPointer,highIndex); // when the 2 pointers meet we want to swap our pivot with what the 2 pointers are pointing at
        
        quicksort(array, lowIndex, leftPointer -1); // sort the left side because the pivot is in the correct spot now, and the its pointing at the pivot, we can use leftPointer -1
        quicksort(array,leftPointer + 1, highIndex); // sort the right side because the pivot is in the correct spot now, we can start from right after the leftPivot is pointing at



    }
    public static void swap(int[] array, int index1, int index2) { // the two indexes you want to swap and the array of the 2 elements you want to swap
        int temp = array[index1]; // normal swap way
        array[index1] = array[index2];
        array[index2] = temp;

    }


    


    public static void printArray(int[] numbers) {
        for(int i=0; i < numbers.length; i++) {
            System.out.println(numbers[i]);
        }
    }
    
}
