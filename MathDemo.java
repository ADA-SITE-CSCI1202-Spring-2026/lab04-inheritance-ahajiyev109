public class MathDemo {

    
    public int min(int a, int b) {
        if (a < b) {
            return a;
        } else {
            return b;
        }
    }

    
    public int max(int a, int b) {
        if (a > b) {
            return a;
        } else {
            return b;
        }
    }

    
    public int sum(int[] args) {
        int total = 0;
        for (int i = 0; i < args.length; i++) {
            total += args[i];
        }
        return total;
    }

    
    public float mean(int[] args) {
        if (args.length == 0) {
            return 0;
        }
        return (float) sum(args) / args.length;
    }

    
    public int factorial(int n) {
        if (n < 0) {
            return -1; 
        }

        int result = 1;
        for (int i = 1; i <= n; i++) {
            result *= i;
        }
        return result;
    }

    
    public static void main(String[] args) {

        MathDemo math = new MathDemo();

        int[] numbers = {1, 2, 3, 4, 5};

        System.out.println("Min (3,7): " + math.min(3, 7));
        System.out.println("Max (3,7): " + math.max(3, 7));
        System.out.println("Sum: " + math.sum(numbers));
        System.out.println("Mean: " + math.mean(numbers));
        System.out.println("Factorial (5): " + math.factorial(5));
    }
}
