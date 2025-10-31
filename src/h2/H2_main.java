package h2;

public class H2_main {
    public static void main(String[] args) {
        int i = 5;
        int j = 8;
        int k = 6;
        int min = 0;
        int max = 7;

        if (i<j && i<k) {
            min = i;
        }
        if (j<k && j<i) {
            min = j;
        }
        if (k<i && k<j) {
                min = k;
        }
        if (i>j && i>k) {
            max = i;
        }
        if (j>i && j>k) {
            max = j;
        }
        if (k>i && k>j) {
            max = k;
        }
        System.out.println("min: " + min);
        System.out.println("max: " + max);
    }
}
