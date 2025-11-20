import java.io.BufferedReader;
import java.io.FileReader;
import java.io.PrintWriter;
import java.io.IOException;

public class MatrizInversa {

    public static double[][] inversa(double[][] m) {
        double det = determinante(m);
        if (det == 0) throw new RuntimeException("La matriz no tiene inversa");

        double[][] adj = adjunta(m);
        double[][] inv = new double[3][3];

        for (int i = 0; i < 3; i++)
            for (int j = 0; j < 3; j++)
                inv[i][j] = adj[i][j] / det;

        return inv;
    }

    public static double determinante(double[][] m) {
        return m[0][0] * (m[1][1] * m[2][2] - m[1][2] * m[2][1])
             - m[0][1] * (m[1][0] * m[2][2] - m[1][2] * m[2][0])
             + m[0][2] * (m[1][0] * m[2][1] - m[1][1] * m[2][0]);
    }

    public static double[][] adjunta(double[][] m) {
        double[][] adj = new double[3][3];

        adj[0][0] =  (m[1][1] * m[2][2] - m[1][2] * m[2][1]);
        adj[0][1] = -(m[1][0] * m[2][2] - m[1][2] * m[2][0]);
        adj[0][2] =  (m[1][0] * m[2][1] - m[1][1] * m[2][0]);

        adj[1][0] = -(m[0][1] * m[2][2] - m[0][2] * m[2][1]);
        adj[1][1] =  (m[0][0] * m[2][2] - m[0][2] * m[2][0]);
        adj[1][2] = -(m[0][0] * m[2][1] - m[0][1] * m[2][0]);

        adj[2][0] =  (m[0][1] * m[1][2] - m[0][2] * m[1][1]);
        adj[2][1] = -(m[0][0] * m[1][2] - m[0][2] * m[1][0]);
        adj[2][2] =  (m[0][0] * m[1][1] - m[0][1] * m[1][0]);

        return adj;
    }

    public static void main(String[] args) {
        try {
            BufferedReader br = new BufferedReader(new FileReader("matriz.txt"));

            double[][] m = new double[3][3];

            for (int i = 0; i < 3; i++) {
                String[] partes = br.readLine().trim().split("\\s+");
                for (int j = 0; j < 3; j++) {
                    m[i][j] = Double.parseDouble(partes[j]);
                }
            }

            br.close();

            double[][] inv = inversa(m);

            PrintWriter pw = new PrintWriter("resultado.txt");
            pw.println("Matriz inversa:");
            
            for (double[] fila : inv) {
                for (double v : fila)
                    pw.printf("%.4f ", v);
                pw.println();
            }

            pw.close();

            System.out.println("Matriz Inversa generada en resultado.txt");

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
