package w5;

import c6.e;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class c implements e, c6.d {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    static final TreeMap f22100x = new TreeMap();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private volatile String f22101p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final long[] f22102q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    final double[] f22103r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    final String[] f22104s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    final byte[][] f22105t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final int[] f22106u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    final int f22107v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    int f22108w;

    private c(int i10) {
        this.f22107v = i10;
        int i11 = i10 + 1;
        this.f22106u = new int[i11];
        this.f22102q = new long[i11];
        this.f22103r = new double[i11];
        this.f22104s = new String[i11];
        this.f22105t = new byte[i11][];
    }

    public static c c(String str, int i10) {
        TreeMap treeMap = f22100x;
        synchronized (treeMap) {
            try {
                Map.Entry entryCeilingEntry = treeMap.ceilingEntry(Integer.valueOf(i10));
                if (entryCeilingEntry == null) {
                    c cVar = new c(i10);
                    cVar.d(str, i10);
                    return cVar;
                }
                treeMap.remove(entryCeilingEntry.getKey());
                c cVar2 = (c) entryCeilingEntry.getValue();
                cVar2.d(str, i10);
                return cVar2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private static void f() {
        TreeMap treeMap = f22100x;
        if (treeMap.size() <= 15) {
            return;
        }
        int size = treeMap.size() - 10;
        Iterator it = treeMap.descendingKeySet().iterator();
        while (true) {
            int i10 = size - 1;
            if (size <= 0) {
                return;
            }
            it.next();
            it.remove();
            size = i10;
        }
    }

    @Override // c6.d
    public void B(int i10, byte[] bArr) {
        this.f22106u[i10] = 5;
        this.f22105t[i10] = bArr;
    }

    @Override // c6.d
    public void H(int i10) {
        this.f22106u[i10] = 1;
    }

    @Override // c6.e
    public void a(c6.d dVar) {
        for (int i10 = 1; i10 <= this.f22108w; i10++) {
            int i11 = this.f22106u[i10];
            if (i11 == 1) {
                dVar.H(i10);
            } else if (i11 == 2) {
                dVar.w(i10, this.f22102q[i10]);
            } else if (i11 == 3) {
                dVar.o(i10, this.f22103r[i10]);
            } else if (i11 == 4) {
                dVar.k(i10, this.f22104s[i10]);
            } else if (i11 == 5) {
                dVar.B(i10, this.f22105t[i10]);
            }
        }
    }

    @Override // c6.e
    public String b() {
        return this.f22101p;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    void d(String str, int i10) {
        this.f22101p = str;
        this.f22108w = i10;
    }

    public void g() {
        TreeMap treeMap = f22100x;
        synchronized (treeMap) {
            treeMap.put(Integer.valueOf(this.f22107v), this);
            f();
        }
    }

    @Override // c6.d
    public void k(int i10, String str) {
        this.f22106u[i10] = 4;
        this.f22104s[i10] = str;
    }

    @Override // c6.d
    public void o(int i10, double d10) {
        this.f22106u[i10] = 3;
        this.f22103r[i10] = d10;
    }

    @Override // c6.d
    public void w(int i10, long j10) {
        this.f22106u[i10] = 2;
        this.f22102q[i10] = j10;
    }
}
