package androidx.compose.ui.layout;

import j2.j0;
import j2.__NativeAlias_x0_bf2635;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class b implements h2.m, l {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final j0 f2496p;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a implements h2.e0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f2497a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f2498b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Map f2499c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final l9.l f2500d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ l9.l f2501e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ b f2502f;

        a(int i10, int i11, Map map, l9.l lVar, l9.l lVar2, b bVar) {
            this.f2501e = lVar2;
            this.f2502f = bVar;
            this.f2497a = i10;
            this.f2498b = i11;
            this.f2499c = map;
            this.f2500d = lVar;
        }

        @Override // h2.e0
        public int a() {
            return this.f2498b;
        }

        @Override // h2.e0
        public int c() {
            return this.f2497a;
        }

        @Override // h2.e0
        public Map h() {
            return this.f2499c;
        }

        @Override // h2.e0
        public void i() {
            this.f2501e.m(this.f2502f.h().x1());
        }

        @Override // h2.e0
        public l9.l j() {
            return this.f2500d;
        }
    }

    public b(j0 j0Var, androidx.compose.ui.layout.a aVar) {
        this.f2496p = j0Var;
    }

    @Override // f3.e
    public float A0(int i10) {
        return this.f2496p.A0(i10);
    }

    @Override // f3.e
    public float C0(float f10) {
        return this.f2496p.C0(f10);
    }

    @Override // f3.n
    public float L0() {
        return this.f2496p.L0();
    }

    @Override // androidx.compose.ui.layout.l
    public h2.e0 O(int i10, int i11, Map map, l9.l lVar) {
        return this.f2496p.O(i10, i11, map, lVar);
    }

    @Override // h2.m
    public boolean O0() {
        return false;
    }

    @Override // f3.e
    public float R0(float f10) {
        return this.f2496p.R0(f10);
    }

    @Override // f3.n
    public long Z(float f10) {
        return this.f2496p.Z(f10);
    }

    @Override // f3.e
    public long a0(long j10) {
        return this.f2496p.a0(j10);
    }

    @Override // f3.e
    public int b1(float f10) {
        return this.f2496p.b1(f10);
    }

    public final androidx.compose.ui.layout.a f() {
        return null;
    }

    @Override // f3.e
    public float getDensity() {
        return this.f2496p.getDensity();
    }

    @Override // h2.m
    public f3.v getLayoutDirection() {
        return this.f2496p.getLayoutDirection();
    }

    public final j0 h() {
        return this.f2496p;
    }

    @Override // f3.n
    public float j0(long j10) {
        return this.f2496p.j0(j10);
    }

    @Override // f3.e
    public long k1(long j10) {
        return this.f2496p.k1(j10);
    }

    @Override // androidx.compose.ui.layout.l
    public h2.e0 n0(int i10, int i11, Map map, l9.l lVar, l9.l lVar2) {
        if (!((i10 & (-16777216)) == 0 && ((-16777216) & i11) == 0)) {
            g2.a.b("Size(" + i10 + " x " + i11 + ") is out of range. Each dimension must be between 0 and 16777215.");
        }
        return new a(i10, i11, map, lVar, lVar2, this);
    }

    public long o() {
        __NativeAlias_x0_bf2635 x0VarR2 = this.f2496p.r2();
        m9.t.b(x0VarR2);
        h2.e0 e0VarR1 = x0VarR2.r1();
        return f3.t.c((((long) e0VarR1.c()) << 32) | (((long) e0VarR1.a()) & 4294967295L));
    }

    @Override // f3.e
    public float o1(long j10) {
        return this.f2496p.o1(j10);
    }

    public final void u(androidx.compose.ui.layout.a aVar) {
    }

    @Override // f3.e
    public long v0(float f10) {
        return this.f2496p.v0(f10);
    }
}
