package androidx.compose.ui.graphics;

import m9.k;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f2454a = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f2455b = d(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f2456c = d(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f2457d = d(2);

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        public final int a() {
            return e.f2455b;
        }

        public final int b() {
            return e.f2457d;
        }

        public final int c() {
            return e.f2456c;
        }

        private a() {
        }
    }

    public static int d(int i10) {
        return i10;
    }

    public static final boolean e(int i10, int i11) {
        return i10 == i11;
    }

    public static int f(int i10) {
        return i10;
    }

    public static String g(int i10) {
        return "CompositingStrategy(value=" + i10 + ')';
    }
}
