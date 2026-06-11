public class Rando {


    public static void main(String args[]) {

        int[] arr = {4,5,2,6,8,9};
        int[] array = {4,5,2,6,8,9};
        int[] arr2 = {10,30,8,17,9,21,14,32};


        bubbly(arr);

       for(int i : arr) {
           System.out.print(i + " ");
        }

        System.out.println();
        selectSort(array);
        
        for(int i : array) {
            System.out.print( i + " ");
        }

        System.out.println();
        insertSort(arr2);

        for(int i: arr2) {
            System.out.print(i + " ");
        }




    }



    public static void bubbly(int arr[]) {
        
        for(int i =0; i < arr.length; i ++) {

            for(int j =0; j < arr.length - i -1; j++) {

                if(arr[j+1] <arr[j]) {
                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;


                }
                
            }


        }




         
    }







    

    public static void selectSort(int arr[]) {

        for(int i =0; i < arr.length -1; i++) {
            int minIndex = i;

            for(int j = i +1 ; j < arr.length; j++ ) {
                
                if(arr[j] < arr[minIndex]) {
                    minIndex = j;
                }


            }
            int temp = arr[i];
            arr[i] = arr[minIndex];
            arr[minIndex] = temp;


        }


 





        }


        public static void insertSort(int arr[]) {

            for(int i = 1; i < arr.length; i++) {
                int temp = arr[i];
                int j = i -1;


                while ( j >= 0 && arr[j] > arr[j+1]) {
                    arr[j+1] = arr[j];
                    j--;


                }
                arr[j+1] = temp;

            }









        }





    }
        

    

