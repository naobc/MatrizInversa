Lee una matriz de 3×3 desde matriz.txt.
public static double determinante(double[][] m) calcula la determinante por medio de una formula.
public static double[][] adjunta(double[][] m) {
    double[][] adj = new double[3][3]; cada elemento se adjunto al cofactor.
    double[][] inv = inversa(m); es la encarga de calcular la inversa despues de hacer el proceso de cofactores y la división entre determinante.
    for (double[] fila : inv) {
    for (double v : fila)
        pw.printf("%.4f ", v);
    pw.println();
} imprime la matriz inversa en un archivo resultado.txt
