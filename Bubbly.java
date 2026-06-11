public class Bubbly {

    public static void main(String[] args) {

        int[] arr = {9, 1, 8, 2, 7, 3, 6, 4, 5};

        

        bubbleSort(arr);

        for (int i : arr) {
            System.out.print(i + "\n");
        }


        bubbleSort1(arr);

        for (int i : arr) {
            System.out.print(i + "\n");
        }

        bubbleSort2(arr);

        for (int i : arr) {
            System.out.print(i);
        }

    }



        public static void bubbleSort(int array[]) {
            for (int i = 0; i < array.length -1; i++) {
                for (int j =0; j < array.length -i -1; j++) {
                    if(array[j] > array[j+1]) { 
                        int temp = array[j];
                        array[j] = array[j+1];
                        array[j+1] = temp;


                    }


                }
            }


        }

        public static void bubbleSort1(int array[]) {
            
            for (int i=0; i < array.length -1; i++) {
                for (int j =0; j < array.length -i- 1; j++) {
                    if (array [j] < array[j+1]) {
                        int temp = array[j];
                        array[j] = array[j+1];
                        array[j+1] = temp;

                    }
                }
            }

        }

        public static void bubbleSort2(int array[]) {

            for(int i =0; i< array.length -1; i++) {
                for (int j =0; j  < array.length -1 - j; j++) {
                    if (array[j] < array[j+1]) {
                        int temp = array[j];
                        array[j] = array[j+1];
                        array[j + 1] = temp;

                    }
                }
            }


        }
        


    
    
}

