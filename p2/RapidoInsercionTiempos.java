package p2;

public class RapidoInsercionTiempos {
    public static void main(String[] args) {
        long t1, t2;
        int k = Integer.parseInt(args[0]);
        int n = 16000000;

        int[] v = new int[n];
        Vector.ordenAleatorio(v);

        t1 = System.currentTimeMillis();
        RapidoInsercion.rapidoInsercion(v, 0, v.length - 1, k);
        t2 = System.currentTimeMillis();

        System.out.println(n + "\t" + (t2 - t1) + " ms");
    }
}
