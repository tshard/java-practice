public class SelectionSort {


    public static void main(String[] args) {

        int[] arr = {10, 4, 12, 8, 3, 21, 40 , 19};

        getResult(arr);

        for(int i : arr) {
            System.out.println(i);
        }




    }

    public static void getResult(int array[]) {

        for (int i =0; i < array.length -1; i++) {
            int minValue = i;

            for (int j = i +1; j < array.length; j++) {
                minValue = j;

                if (array[j] < array[minValue]) {
                    minValue = j;
                }

            }

            int temp = array[i];
            array[i] = array[minValue];
            array[minValue] = temp;



        }



    }


    
}
