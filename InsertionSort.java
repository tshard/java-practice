public class InsertionSort {

    public static void main(String [] args) {

        int[] arr = {2, 1, 14, 7, 22, 9, 8, 11};

        insertMe(arr);

        for(int i : arr) {
            System.out.println(i);
        }

    }

    public static void insertMe(int array[]) {

        for (int i =1; i < array.length; i++) {
            int temp = array[i];
            int j = i-1;

            while (j >=0 && array[j] > temp ) {
                array[j+1] = array[j];
                j--;


            }
            array[j+1] = temp;

        }





    }


    
}
