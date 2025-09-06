public class SplitArray
 {
    public static void main(String[] args)
 {
        int[] arr = {1,2,3,4,5,6,7,8,9};
        int chunkSize = 3;

        int rows = arr.length / chunkSize;
        int[][] result = new int[rows][chunkSize];

        int index = 0;
        for (int i = 0; i < rows; i++) 
{
            for (int j = 0; j < chunkSize; j++) 
{
                result[i][j] = arr[index++];
            }
        }

        for (int i = 0; i < rows; i++) 
{
            System.out.print("{ ");
            for (int j = 0; j < chunkSize; j++) 
{
                System.out.print(result[i][j] + " ");
            }
            System.out.println("}");
        }
    }
}
