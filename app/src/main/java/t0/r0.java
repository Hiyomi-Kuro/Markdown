package t0;

import androidx.compose.material3.MinimumInteractiveModifier;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class r0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final h2.k f18917a = new h2.k(b.f18922y);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final h2.r0 f18918b = new h2.r0(a.f18921y);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final x0.g3 f18919c = x0.j0.j(new l9.a() { // from class: t0.p0
        @Override // l9.a
        public final Object b() {
            return Boolean.valueOf(r0.c());
        }
    });

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final x0.g3 f18920d = x0.j0.j(new l9.a() { // from class: t0.q0
        @Override // l9.a
        public final Object b() {
            return r0.d();
        }
    });

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static /* synthetic */ class a extends m9.q implements l9.p {

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public static final a f18921y = new a();

        a() {
            super(2, o9.a.class, "min", "min(II)I", 1);
        }

        @Override // l9.p
        public /* bridge */ /* synthetic */ Object u(Object obj, Object obj2) {
            return y(((Number) obj).intValue(), ((Number) obj2).intValue());
        }

        public final Integer y(int i10, int i11) {
            return Integer.valueOf(Math.min(i10, i11));
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static /* synthetic */ class b extends m9.q implements l9.p {

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public static final b f18922y = new b();

        b() {
            super(2, o9.a.class, "min", "min(II)I", 1);
        }

        @Override // l9.p
        public /* bridge */ /* synthetic */ Object u(Object obj, Object obj2) {
            return y(((Number) obj).intValue(), ((Number) obj2).intValue());
        }

        public final Integer y(int i10, int i11) {
            return Integer.valueOf(Math.min(i10, i11));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean c() {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final f3.i d() {
        return f3.i.i(f3.i.m(48));
    }

    public static final x0.g3 e() {
        return f18920d;
    }

    public static final h2.r0 f() {
        return f18918b;
    }

    public static final h2.k g() {
        return f18917a;
    }

    public static final k1.n h(k1.n nVar) {
        return nVar.e(MinimumInteractiveModifier.f2297b);
    }
}
