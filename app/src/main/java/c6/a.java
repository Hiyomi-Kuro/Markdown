package c6;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class a implements e {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final String f7072p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Object[] f7073q;

    public a(String str, Object[] objArr) {
        this.f7072p = str;
        this.f7073q = objArr;
    }

    private static void c(d dVar, int i10, Object obj) {
        if (obj == null) {
            dVar.H(i10);
            return;
        }
        if (obj instanceof byte[]) {
            dVar.B(i10, (byte[]) obj);
            return;
        }
        if (obj instanceof Float) {
            dVar.o(i10, ((Float) obj).floatValue());
            return;
        }
        if (obj instanceof Double) {
            dVar.o(i10, ((Double) obj).doubleValue());
            return;
        }
        if (obj instanceof Long) {
            dVar.w(i10, ((Long) obj).longValue());
            return;
        }
        if (obj instanceof Integer) {
            dVar.w(i10, ((Integer) obj).intValue());
            return;
        }
        if (obj instanceof Short) {
            dVar.w(i10, ((Short) obj).shortValue());
            return;
        }
        if (obj instanceof Byte) {
            dVar.w(i10, ((Byte) obj).byteValue());
            return;
        }
        if (obj instanceof String) {
            dVar.k(i10, (String) obj);
            return;
        }
        if (obj instanceof Boolean) {
            dVar.w(i10, ((Boolean) obj).booleanValue() ? 1L : 0L);
            return;
        }
        throw new IllegalArgumentException("Cannot bind " + obj + " at index " + i10 + " Supported types: null, byte[], float, double, long, int, short, byte, string");
    }

    public static void d(d dVar, Object[] objArr) {
        if (objArr == null) {
            return;
        }
        int length = objArr.length;
        int i10 = 0;
        while (i10 < length) {
            Object obj = objArr[i10];
            i10++;
            c(dVar, i10, obj);
        }
    }

    @Override // c6.e
    public void a(d dVar) {
        d(dVar, this.f7073q);
    }

    @Override // c6.e
    public String b() {
        return this.f7072p;
    }

    public a(String str) {
        this(str, null);
    }
}
