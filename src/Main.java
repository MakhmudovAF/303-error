import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.Locale;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(System.out));

        int n = Integer.parseInt(reader.readLine());
        int a;
        int b;

        double[] pServerAndError = new double[n];
        double pErrorForAll = 0;

        for (int i = 0; i < n; i++) {
            String[] parts = reader.readLine().split(" ");
            a = Integer.parseInt(parts[0]);
            b = Integer.parseInt(parts[1]);

            pServerAndError[i] = ((double) a / 100) * ((double) b / 100);
            pErrorForAll += pServerAndError[i];
        }

        double pServerPErrorForAll;
        for (int i = 0; i < n; i++) {
            pServerPErrorForAll = pServerAndError[i] / pErrorForAll;
            writer.write(String.format(Locale.US, "%.12f\n", pServerPErrorForAll));
        }

        reader.close();
        writer.close();
    }
}