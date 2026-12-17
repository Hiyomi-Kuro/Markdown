package s;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class x3 implements q3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p.k f17918a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p.m f17919b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f17920c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f17921d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final f0 f17922e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f17923f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int[] f17924g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private float[] f17925h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private __NativeAlias_t_a0f149 f17926i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private __NativeAlias_t_a0f149 f17927j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private __NativeAlias_t_a0f149 f17928k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private __NativeAlias_t_a0f149 f17929l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private float[] f17930m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private float[] f17931n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private x f17932o;

    public /* synthetic */ x3(p.k kVar, p.m mVar, int i10, int i11, f0 f0Var, int i12, m9.k kVar2) {
        this(kVar, mVar, i10, i11, f0Var, i12);
    }

    private final int h(int i10) {
        int iB = p.k.b(this.f17918a, i10, 0, 0, 6, null);
        return iB < -1 ? -(iB + 2) : iB;
    }

    private final float i(int i10) {
        return j(h(i10), i10, false);
    }

    private final float j(int i10, int i11, boolean z10) {
        f0 f0VarB;
        float f10;
        p.k kVar = this.f17918a;
        if (i10 >= kVar.f15315b - 1) {
            f10 = i11;
        } else {
            int iD = kVar.d(i10);
            int iD2 = this.f17918a.d(i10 + 1);
            if (i11 == iD) {
                f10 = iD;
            } else {
                int i12 = iD2 - iD;
                w3 w3Var = (w3) this.f17919b.b(iD);
                if (w3Var == null || (f0VarB = w3Var.b()) == null) {
                    f0VarB = this.f17922e;
                }
                float f11 = i12;
                float fA = f0VarB.a((i11 - iD) / f11);
                if (z10) {
                    return fA;
                }
                f10 = (f11 * fA) + iD;
            }
        }
        return f10 / 1000;
    }

    private final void k(__NativeAlias_t_a0f149 tVar, __NativeAlias_t_a0f149 tVar2, __NativeAlias_t_a0f149 tVar3) {
        float[] fArr;
        boolean z10 = this.f17932o != n3.b();
        if (this.f17926i == null) {
            this.f17926i = u.g(tVar);
            this.f17927j = u.g(tVar3);
            int i10 = this.f17918a.f15315b;
            float[] fArr2 = new float[i10];
            for (int i11 = 0; i11 < i10; i11++) {
                fArr2[i11] = this.f17918a.d(i11) / 1000;
            }
            this.f17925h = fArr2;
            int i12 = this.f17918a.f15315b;
            int[] iArr = new int[i12];
            for (int i13 = 0; i13 < i12; i13++) {
                w3 w3Var = (w3) this.f17919b.b(this.f17918a.d(i13));
                int iA = w3Var != null ? w3Var.a() : this.f17923f;
                if (!w.c(iA, w.f17885a.a())) {
                    z10 = true;
                }
                iArr[i13] = iA;
            }
            this.f17924g = iArr;
        }
        if (z10) {
            if (this.f17932o != n3.b() && m9.t.a(this.f17928k, tVar) && m9.t.a(this.f17929l, tVar2)) {
                return;
            }
            this.f17928k = tVar;
            this.f17929l = tVar2;
            int iB = (tVar.b() % 2) + tVar.b();
            this.f17930m = new float[iB];
            this.f17931n = new float[iB];
            int i14 = this.f17918a.f15315b;
            float[][] fArr3 = new float[i14][];
            for (int i15 = 0; i15 < i14; i15++) {
                int iD = this.f17918a.d(i15);
                w3 w3Var2 = (w3) this.f17919b.b(iD);
                if (iD == 0 && w3Var2 == null) {
                    fArr = new float[iB];
                    for (int i16 = 0; i16 < iB; i16++) {
                        fArr[i16] = tVar.a(i16);
                    }
                } else if (iD == f() && w3Var2 == null) {
                    fArr = new float[iB];
                    for (int i17 = 0; i17 < iB; i17++) {
                        fArr[i17] = tVar2.a(i17);
                    }
                } else {
                    m9.t.b(w3Var2);
                    __NativeAlias_t_a0f149 tVarC = w3Var2.c();
                    float[] fArr4 = new float[iB];
                    for (int i18 = 0; i18 < iB; i18++) {
                        fArr4[i18] = tVarC.a(i18);
                    }
                    fArr = fArr4;
                }
                fArr3[i15] = fArr;
            }
            this.f17932o = new x(this.f17924g, this.f17925h, fArr3);
        }
    }

    @Override // s.m3
    public /* synthetic */ boolean a() {
        return r3.a(this);
    }

    @Override // s.m3
    public /* synthetic */ long b(__NativeAlias_t_a0f149 tVar, __NativeAlias_t_a0f149 tVar2, __NativeAlias_t_a0f149 tVar3) {
        return p3.a(this, tVar, tVar2, tVar3);
    }

    @Override // s.m3
    public __NativeAlias_t_a0f149 c(long j10, __NativeAlias_t_a0f149 tVar, __NativeAlias_t_a0f149 tVar2, __NativeAlias_t_a0f149 tVar3) {
        long jE = n3.e(this, j10 / 1000000);
        if (jE < 0) {
            return tVar3;
        }
        k(tVar, tVar2, tVar3);
        __NativeAlias_t_a0f149 tVar4 = this.f17927j;
        m9.t.b(tVar4);
        int i10 = 0;
        if (this.f17932o != n3.b()) {
            float fI = i((int) jE);
            float[] fArr = this.f17931n;
            this.f17932o.b(fI, fArr);
            int length = fArr.length;
            while (i10 < length) {
                tVar4.e(i10, fArr[i10]);
                i10++;
            }
        } else {
            __NativeAlias_t_a0f149 tVarG = n3.g(this, jE - 1, tVar, tVar2, tVar3);
            __NativeAlias_t_a0f149 tVarG2 = n3.g(this, jE, tVar, tVar2, tVar3);
            int iB = tVarG.b();
            while (i10 < iB) {
                tVar4.e(i10, (tVarG.a(i10) - tVarG2.a(i10)) * 1000.0f);
                i10++;
            }
        }
        return tVar4;
    }

    @Override // s.m3
    public __NativeAlias_t_a0f149 d(long j10, __NativeAlias_t_a0f149 tVar, __NativeAlias_t_a0f149 tVar2, __NativeAlias_t_a0f149 tVar3) {
        __NativeAlias_t_a0f149 tVarC;
        __NativeAlias_t_a0f149 tVarC2;
        int iE = (int) n3.e(this, j10 / 1000000);
        w3 w3Var = (w3) this.f17919b.b(iE);
        if (w3Var != null) {
            return w3Var.c();
        }
        if (iE >= f()) {
            return tVar2;
        }
        if (iE <= 0) {
            return tVar;
        }
        k(tVar, tVar2, tVar3);
        __NativeAlias_t_a0f149 tVar4 = this.f17926i;
        m9.t.b(tVar4);
        int i10 = 0;
        if (this.f17932o != n3.b()) {
            float fI = i(iE);
            float[] fArr = this.f17930m;
            this.f17932o.a(fI, fArr);
            int length = fArr.length;
            while (i10 < length) {
                tVar4.e(i10, fArr[i10]);
                i10++;
            }
            return tVar4;
        }
        int iH = h(iE);
        float fJ = j(iH, iE, true);
        w3 w3Var2 = (w3) this.f17919b.b(this.f17918a.d(iH));
        if (w3Var2 != null && (tVarC2 = w3Var2.c()) != null) {
            tVar = tVarC2;
        }
        w3 w3Var3 = (w3) this.f17919b.b(this.f17918a.d(iH + 1));
        if (w3Var3 != null && (tVarC = w3Var3.c()) != null) {
            tVar2 = tVarC;
        }
        int iB = tVar4.b();
        while (i10 < iB) {
            tVar4.e(i10, (tVar.a(i10) * (1 - fJ)) + (tVar2.a(i10) * fJ));
            i10++;
        }
        return tVar4;
    }

    @Override // s.q3
    public int e() {
        return this.f17921d;
    }

    @Override // s.q3
    public int f() {
        return this.f17920c;
    }

    @Override // s.m3
    public /* synthetic */ __NativeAlias_t_a0f149 g(__NativeAlias_t_a0f149 tVar, __NativeAlias_t_a0f149 tVar2, __NativeAlias_t_a0f149 tVar3) {
        return l3.a(this, tVar, tVar2, tVar3);
    }

    private x3(p.k kVar, p.m mVar, int i10, int i11, f0 f0Var, int i12) {
        this.f17918a = kVar;
        this.f17919b = mVar;
        this.f17920c = i10;
        this.f17921d = i11;
        this.f17922e = f0Var;
        this.f17923f = i12;
        this.f17924g = n3.d();
        this.f17925h = n3.c();
        this.f17930m = n3.c();
        this.f17931n = n3.c();
        this.f17932o = n3.b();
    }
}
