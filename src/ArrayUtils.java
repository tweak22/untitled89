public class ArrayUtils {

    @MethodInfo(name = "sum", returnType = "int", description = "Calculates the sum of array elements")
    @Author(firstName = "John", lastName = "Doe")
    public int sum(int[] array) {
        int sum = 0;
        for (int i : array) sum += i;
        return sum;
    }

    @MethodInfo(name = "reverse", returnType = "void", description = "Reverses the input array")
    @Author(firstName = "Jane", lastName = "Smith")
    public void reverse(int[] array) {
        // Логіка перевороту масиву
    }
}