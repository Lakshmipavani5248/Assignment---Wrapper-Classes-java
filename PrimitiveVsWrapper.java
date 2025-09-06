import java.util.ArrayList;
public class PrimitiveVsWrapper 
{
    public static void main(String[] args) 
    {
    
        ArrayList<Integer> list2 = new ArrayList<>();

        list2.add(10);
        list2.add(20);
        list2.add(30);

        int first = list2.get(0);  

        System.out.println("ArrayList with Wrapper class (Integer): " + list2);
        System.out.println("First element (after auto-unboxing): " + first);
        
        int[] primitiveArray = {1, 2, 3, 4, 5};
        System.out.print("Primitive int array: ");
        for (int n : primitiveArray)
        
        {
            System.out.print(n + " ");
        }
    }
}
