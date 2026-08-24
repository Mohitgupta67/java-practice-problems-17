public class Problem {
    public static void main(String args[]) {
        int n = 123456;
        int count = 0;
        do {
            count++;
            n /= 10;
        } while (n != 0);
        System.out.println(count);

    }
}