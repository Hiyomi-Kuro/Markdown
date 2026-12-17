package h2;

import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final i0 f11506a = new i0();

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static final class a implements b0 {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private final l f11507p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final c f11508q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private final d f11509r;

        public a(l lVar, c cVar, d dVar) {
            this.f11507p = lVar;
            this.f11508q = cVar;
            this.f11509r = dVar;
        }

        @Override // h2.l
        public int B(int i10) {
            return this.f11507p.B(i10);
        }

        @Override // h2.l
        public int R(int i10) {
            return this.f11507p.R(i10);
        }

        @Override // h2.l
        public int S(int i10) {
            return this.f11507p.S(i10);
        }

        @Override // h2.b0
        public androidx.compose.ui.layout.s T(long j10) {
            if (this.f11509r == d.Width) {
                return new b(this.f11508q == c.Max ? this.f11507p.S(f3.b.k(j10)) : this.f11507p.R(f3.b.k(j10)), f3.b.g(j10) ? f3.b.k(j10) : 32767);
            }
            return new b(f3.b.h(j10) ? f3.b.l(j10) : 32767, this.f11508q == c.Max ? this.f11507p.B(f3.b.l(j10)) : this.f11507p.m0(f3.b.l(j10)));
        }

        @Override // h2.l
        public Object Y() {
            return this.f11507p.Y();
        }

        @Override // h2.l
        public int m0(int i10) {
            return this.f11507p.m0(i10);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static final class b extends androidx.compose.ui.layout.s {
        public b(int i10, int i11) {
            J0(f3.t.c((((long) i11) & 4294967295L) | (((long) i10) << 32)));
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // androidx.compose.ui.layout.s
        public void H0(long j10, float f10, l9.l lVar) {
        }

        @Override // h2.h0
        public int l0(h2.a aVar) {
            return IntCompanionObject.MIN_VALUE;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private enum c {
        Min,
        Max;


        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private static final /* synthetic */ f9.a f11513s = f9.b.a(values());
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private enum d {
        Width,
        Height;


        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private static final /* synthetic */ f9.a f11517s = f9.b.a(values());
    }

    private i0() {
    }

    public final int a(w wVar, m mVar, l lVar, int i10) {
        return wVar.f(new androidx.compose.ui.layout.g(mVar, mVar.getLayoutDirection()), new a(lVar, c.Max, d.Height), f3.c.b(0, i10, 0, 0, 13, null)).a();
    }

    public final int b(w wVar, m mVar, l lVar, int i10) {
        return wVar.f(new androidx.compose.ui.layout.g(mVar, mVar.getLayoutDirection()), new a(lVar, c.Max, d.Width), f3.c.b(0, 0, 0, i10, 7, null)).c();
    }

    public final int c(w wVar, m mVar, l lVar, int i10) {
        return wVar.f(new androidx.compose.ui.layout.g(mVar, mVar.getLayoutDirection()), new a(lVar, c.Min, d.Height), f3.c.b(0, i10, 0, 0, 13, null)).a();
    }

    public final int d(w wVar, m mVar, l lVar, int i10) {
        return wVar.f(new androidx.compose.ui.layout.g(mVar, mVar.getLayoutDirection()), new a(lVar, c.Min, d.Width), f3.c.b(0, 0, 0, i10, 7, null)).c();
    }
}
