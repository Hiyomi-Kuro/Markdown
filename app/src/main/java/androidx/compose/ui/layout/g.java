package androidx.compose.ui.layout;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class g implements l, h2.m {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final /* synthetic */ h2.m f2561p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final f3.v f2562q;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a implements h2.e0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f2563a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f2564b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Map f2565c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ l9.l f2566d;

        a(int i10, int i11, Map map, l9.l lVar) {
            this.f2563a = i10;
            this.f2564b = i11;
            this.f2565c = map;
            this.f2566d = lVar;
        }

        @Override // h2.e0
        public int a() {
            return this.f2564b;
        }

        @Override // h2.e0
        public int c() {
            return this.f2563a;
        }

        @Override // h2.e0
        public Map h() {
            return this.f2565c;
        }

        @Override // h2.e0
        public void i() {
        }

        @Override // h2.e0
        public l9.l j() {
            return this.f2566d;
        }
    }

    public g(h2.m mVar, f3.v vVar) {
        this.f2561p = mVar;
        this.f2562q = vVar;
    }

    @Override // f3.e
    public float A0(int i10) {
        return this.f2561p.A0(i10);
    }

    @Override // f3.e
    public float C0(float f10) {
        return this.f2561p.C0(f10);
    }

    @Override // f3.n
    public float L0() {
        return this.f2561p.L0();
    }

    @Override // androidx.compose.ui.layout.l
    public /* synthetic */ h2.e0 O(int i10, int i11, Map map, l9.l lVar) {
        return h2.f0.a(this, i10, i11, map, lVar);
    }

    @Override // h2.m
    public boolean O0() {
        return this.f2561p.O0();
    }

    @Override // f3.e
    public float R0(float f10) {
        return this.f2561p.R0(f10);
    }

    @Override // f3.n
    public long Z(float f10) {
        return this.f2561p.Z(f10);
    }

    @Override // f3.e
    public long a0(long j10) {
        return this.f2561p.a0(j10);
    }

    @Override // f3.e
    public int b1(float f10) {
        return this.f2561p.b1(f10);
    }

    @Override // f3.e
    public float getDensity() {
        return this.f2561p.getDensity();
    }

    @Override // h2.m
    public f3.v getLayoutDirection() {
        return this.f2562q;
    }

    @Override // f3.n
    public float j0(long j10) {
        return this.f2561p.j0(j10);
    }

    @Override // f3.e
    public long k1(long j10) {
        return this.f2561p.k1(j10);
    }

    @Override // androidx.compose.ui.layout.l
    public h2.e0 n0(int i10, int i11, Map map, l9.l lVar, l9.l lVar2) {
        boolean z10 = false;
        if (i10 < 0) {
            i10 = 0;
        }
        if (i11 < 0) {
            i11 = 0;
        }
        if ((i10 & (-16777216)) == 0 && ((-16777216) & i11) == 0) {
            z10 = true;
        }
        if (!z10) {
            g2.a.b("Size(" + i10 + " x " + i11 + ") is out of range. Each dimension must be between 0 and 16777215.");
        }
        return new a(i10, i11, map, lVar);
    }

    @Override // f3.e
    public float o1(long j10) {
        return this.f2561p.o1(j10);
    }

    @Override // f3.e
    public long v0(float f10) {
        return this.f2561p.v0(f10);
    }
}
