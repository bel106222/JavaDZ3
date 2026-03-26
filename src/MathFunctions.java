public class MathFunctions {
    public static int min4four(int arg1, int arg2, int arg3, int arg4) {
        int[] numbers = {arg1, arg2, arg3, arg4};
        int min = numbers[0];
        for (int i = 1; i < numbers.length; i++) {
            if (numbers[i] < min) {
                min = numbers[i];
            }
        }
        return min;
    }
    public static int max4four(int arg1, int arg2, int arg3, int arg4) {
        int[] numbers = {arg1, arg2, arg3, arg4};
        int max = numbers[0];
        for (int i = 1; i < numbers.length; i++) {
            if (numbers[i] > max) {
                max = numbers[i];
            }
        }
        return max;
    }
    public static int avarage4four(int arg1, int arg2, int arg3, int arg4) {
        return (arg1 + arg2 + arg3 + arg4) / 4;
    }
    public static double factorial(int arg) {
        double result = 1;
        for (int i = 1; i <= arg; i++) {
            result *= i;
        }
        return result;
    }
}
