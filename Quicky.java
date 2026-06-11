import java.util.Random;

public class Quicky {

    public static void main(String[] args) {
        Random rand = new Random();
        int[] numbers = new int[10];

        for(int i = 0 ; i < numbers.length; i++) {
            numbers[i] = rand.nextInt(100);
        }

        System.out.print("Original: ");
        for(int i : numbers) {
            System.out.println(i);
        }

        quickly(numbers,0, numbers.length -1);

        System.out.println("After: ");
        for(int i : numbers) {
            System.out.println(i);
        }



    }

        public static void quickly(int arr[], int lowIndex, int highIndex) {

            if(lowIndex >= highIndex) {
                return;
            }
            
            int pivot = arr[highIndex];
            int leftPointer = lowIndex;
            int rightPointer = highIndex;

            while(leftPointer < rightPointer) {

                while(arr[leftPointer] <= pivot && leftPointer < rightPointer) {
                    leftPointer++;

                }
                
                while(arr[rightPointer] >= pivot && leftPointer < rightPointer) {
                    rightPointer --;
                }


                swap(arr, leftPointer, rightPointer );

            }
            swap(arr, leftPointer, highIndex);

            quickly(arr, lowIndex, leftPointer -1);
            quickly(arr, leftPointer +1, highIndex);


        }    

        public static void swap(int[] arr, int index1, int index2) {
            int temp = arr[index1];
            arr[index1] = arr[index2];
            arr[index2] = temp;

        }



}


    

