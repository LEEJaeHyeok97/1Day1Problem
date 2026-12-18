import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        long s = Long.parseLong(br.readLine().trim());

        long left = 1;
        long right = 2000000000;

        long ans = Long.MIN_VALUE;
        while(left <= right) {
            long mid = (left + right) / 2;
            if((mid * (mid + 1) / 2) <= s) {
                ans = Math.max(ans, mid);
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }

        System.out.println(ans); 
    }
}