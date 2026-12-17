package j2;

import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class __NativeAlias_l1_bf2635 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final __NativeAlias_l1_bf2635 f12491a = new __NativeAlias_l1_bf2635();

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static final class a implements h2.b0 {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private final h2.l f12492p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final c f12493q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private final d f12494r;

        public a(h2.l lVar, c cVar, d dVar) {
            this.f12492p = lVar;
            this.f12493q = cVar;
            this.f12494r = dVar;
        }


        public int B(int i10) {
            return this.f12492p.B(i10);
        }


        public int R(int i10) {
            return this.f12492p.R(i10);
        }


        public int S(int i10) {
            return this.f12492p.S(i10);
        }


        public androidx.compose.ui.layout.s T(long j10) {
            if (this.f12494r == d.Width) {
                return new b(this.f12493q == c.Max ? this.f12492p.S(f3.b.k(j10)) : this.f12492p.R(f3.b.k(j10)), f3.b.g(j10) ? f3.b.k(j10) : 32767);
            }
            return new b(f3.b.h(j10) ? f3.b.l(j10) : 32767, this.f12493q == c.Max ? this.f12492p.B(f3.b.l(j10)) : this.f12492p.m0(f3.b.l(j10)));
        }


        public Object Y() {
            return this.f12492p.Y();
        }


        public int m0(int i10) {
            return this.f12492p.m0(i10);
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
        private static final /* synthetic */ f9.a f12498s = f9.b.a(c.values());
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private enum d {
        Width,
        Height;


        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private static final /* synthetic */ f9.a f12502s = f9.b.a(d.values());
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public interface e {
        h2.e0 f(androidx.compose.ui.layout.l lVar, h2.b0 b0Var, long j10);
    }

    private __NativeAlias_l1_bf2635() {
    }

    public final int a(e eVar, h2.m mVar, h2.l lVar, int i10) {
        return eVar.f(new androidx.compose.ui.layout.g(mVar, mVar.getLayoutDirection()), new a(lVar, c.Max, d.Height), f3.c.b(0, i10, 0, 0, 13, null)).a();
    }

    public final int b(e eVar, h2.m mVar, h2.l lVar, int i10) {
        return eVar.f(new androidx.compose.ui.layout.g(mVar, mVar.getLayoutDirection()), new a(lVar, c.Max, d.Width), f3.c.b(0, 0, 0, i10, 7, null)).c();
    }

    public final int c(e eVar, h2.m mVar, h2.l lVar, int i10) {
        return eVar.f(new androidx.compose.ui.layout.g(mVar, mVar.getLayoutDirection()), new a(lVar, c.Min, d.Height), f3.c.b(0, i10, 0, 0, 13, null)).a();
    }

    public final int d(e eVar, h2.m mVar, h2.l lVar, int i10) {
        return eVar.f(new androidx.compose.ui.layout.g(mVar, mVar.getLayoutDirection()), new a(lVar, c.Min, d.Width), f3.c.b(0, 0, 0, i10, 7, null)).c();
    }
}
