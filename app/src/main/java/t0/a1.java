package t0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public interface a1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f18400a = a.f18401a;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ a f18401a = new a();

        private a() {
        }

        public final a1 a() {
            return b.f18402b;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    /* The original DEX marks this nested class private; restore that in the ABI transform. */
    final class b implements a1 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final b f18402b = new b();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final s.l1 f18403c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final s.l1 f18404d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final s.l1 f18405e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final s.l1 f18406f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final s.l1 f18407g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final s.l1 f18408h;

        static {
            w0.v vVar = w0.v.f21705a;
            f18403c = s.m.h(vVar.c(), vVar.d(), null, 4, null);
            f18404d = s.m.h(vVar.g(), vVar.h(), null, 4, null);
            f18405e = s.m.h(vVar.k(), vVar.l(), null, 4, null);
            f18406f = s.m.h(vVar.a(), vVar.b(), null, 4, null);
            f18407g = s.m.h(vVar.e(), vVar.f(), null, 4, null);
            f18408h = s.m.h(vVar.i(), vVar.j(), null, 4, null);
        }

        private b() {
        }

        @Override // t0.a1
        public s.i0 a() {
            s.l1 l1Var = f18408h;
            m9.t.c(l1Var, "null cannot be cast to non-null type androidx.compose.animation.core.FiniteAnimationSpec<T of androidx.compose.material3.MotionScheme.StandardMotionSchemeImpl.slowEffectsSpec>");
            return l1Var;
        }

        @Override // t0.a1
        public s.i0 b() {
            s.l1 l1Var = f18407g;
            m9.t.c(l1Var, "null cannot be cast to non-null type androidx.compose.animation.core.FiniteAnimationSpec<T of androidx.compose.material3.MotionScheme.StandardMotionSchemeImpl.fastEffectsSpec>");
            return l1Var;
        }

        @Override // t0.a1
        public s.i0 c() {
            s.l1 l1Var = f18404d;
            m9.t.c(l1Var, "null cannot be cast to non-null type androidx.compose.animation.core.FiniteAnimationSpec<T of androidx.compose.material3.MotionScheme.StandardMotionSchemeImpl.fastSpatialSpec>");
            return l1Var;
        }

        @Override // t0.a1
        public s.i0 d() {
            s.l1 l1Var = f18406f;
            m9.t.c(l1Var, "null cannot be cast to non-null type androidx.compose.animation.core.FiniteAnimationSpec<T of androidx.compose.material3.MotionScheme.StandardMotionSchemeImpl.defaultEffectsSpec>");
            return l1Var;
        }

        @Override // t0.a1
        public s.i0 e() {
            s.l1 l1Var = f18405e;
            m9.t.c(l1Var, "null cannot be cast to non-null type androidx.compose.animation.core.FiniteAnimationSpec<T of androidx.compose.material3.MotionScheme.StandardMotionSchemeImpl.slowSpatialSpec>");
            return l1Var;
        }

        @Override // t0.a1
        public s.i0 f() {
            s.l1 l1Var = f18403c;
            m9.t.c(l1Var, "null cannot be cast to non-null type androidx.compose.animation.core.FiniteAnimationSpec<T of androidx.compose.material3.MotionScheme.StandardMotionSchemeImpl.defaultSpatialSpec>");
            return l1Var;
        }
    }

    s.i0 a();

    s.i0 b();

    s.i0 c();

    s.i0 d();

    s.i0 e();

    s.i0 f();
}
