
  class MergeSort
 {
    public static void mergeSort(int[] array)
    {
        if(array.length <= 1)
        {
            return;
        }

        int mid = array.length/2;
        int[] left = new int[mid];
        int[] right = new int[array.length - mid];


        for(int i = 0; i < mid; i++)
        {
            left[i] = array[i];
        }

        for(int i = mid; i < array.length; i++)
        {
            right[i - mid] = array[i];
        }

        mergeSort(left);
        mergeSort(right);

        merge(array,left,right);
    }



    public static void merge(int[] array, int[] left, int[] right)
    {
        int i = 0, j = 0, k = 0;

        while (i < left.length && j < right.length)
        {
            if(left[i] <= right[j])
            {
                array[k] = left[i];
                i++;
            }

            else
            {
                array[k] = right[j];
                j++;
            }

            k++;
        }


        while (i < left.length)
        {
            array[k] = left[i];
            i++;
            k++;
        }

        while (j < right.length)
        {
            array[k] = right[j];
            j++;
            k++;
        }
    }




     public static void main(String[] args)
     {
         int[] array = new int[7];
         array[0] = 12;
         array[1] = 8;
         array[2] = 9;
         array[3] = 3;
         array[4] = 11;
         array[5] = 5;
         array[6] = 4;

         System.out.print("Before Sorting : ");
         for (int x : array)
         {
             System.out.print(x + " ");
         }

         System.out.println();
         mergeSort(array);

         System.out.print("After Sorting : ");
         for (int x : array)
         {
             System.out.print(x + " ");
         }
     }
 }









