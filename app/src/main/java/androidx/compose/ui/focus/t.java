package androidx.compose.ui.focus;

import androidx.compose.ui.platform.c2;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f2386a = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f2387b = e(1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f2388c = e(0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f2389d = e(2);

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {
        public /* synthetic */ a(m9.k kVar) {
            this();
        }

        public final int a() {
            return t.f2387b;
        }

        public final int b() {
            return t.f2389d;
        }

        public final int c() {
            return t.f2388c;
        }

        private a() {
        }
    }

    public static final boolean d(int i10, j2.h hVar) {
        if (f(i10, f2387b)) {
            return true;
        }
        if (f(i10, f2388c)) {
            return !z1.a.f(((z1.b) j2.i.a(hVar, c2.i())).a(), z1.a.f24268b.b());
        }
        if (f(i10, f2389d)) {
            return false;
        }
        throw new IllegalStateException("Unknown Focusability");
    }

    private static int e(int i10) {
        return i10;
    }

    public static final boolean f(int i10, int i11) {
        return i10 == i11;
    }
}
