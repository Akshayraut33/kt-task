public class MultipleCatchExample {
    public static void main(String[] args) {
        try {
            int arr[] = {1, 2, 3};
            System.out.println(arr[5]);  // ArrayIndexOutOfBoundsException
        } 
        catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Array index issue!");
        } 
        catch (Exception e) {
            System.out.println("Some other error occurred.");
        }
    }
}
