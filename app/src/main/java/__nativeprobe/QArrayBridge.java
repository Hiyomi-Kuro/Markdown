package __nativeprobe;

public final class QArrayBridge {
    private QArrayBridge() {
    }

    public static int[] emptyIntKeys() {
        return q.a.f16593a;
    }

    public static Object[] emptyObjectValues() {
        return q.a.f16595c;
    }

    public static int indexOfHash(int[] keys, int size, int hash) {
        return q.a.a(keys, size, hash);
    }

    public static int nextArraySize(int size) {
        return q.a.e(size);
    }

    public static boolean valuesEqual(Object left, Object right) {
        return q.a.c(left, right);
    }
}
