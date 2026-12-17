package d0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class r3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final t2.s2 f8905a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private h2.q f8906b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private h2.q f8907c;

    public r3(t2.s2 s2Var, h2.q qVar, h2.q qVar2) {
        this.f8905a = s2Var;
        this.f8906b = qVar;
        this.f8907c = qVar2;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x001e  */
    private final long a(long j10) {
        q1.g gVarA;
        h2.q qVar = this.f8906b;
        if (qVar == null) {
            gVarA = q1.g.f16611e.a();
        } else {
            if (qVar.f()) {
                h2.q qVar2 = this.f8907c;
                gVarA = null;
                if (qVar2 != null) {
                    gVarA = h2.p.a(qVar2, qVar, false, 2, null);
                }
            } else {
                gVarA = q1.g.f16611e.a();
            }
            if (gVarA == null) {
                gVarA = q1.g.f16611e.a();
            }
        }
        return s3.b(j10, gVarA);
    }

    public static /* synthetic */ int e(r3 r3Var, long j10, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = true;
        }
        return r3Var.d(j10, z10);
    }

    public final h2.q b() {
        return this.f8907c;
    }

    public final h2.q c() {
        return this.f8906b;
    }

    public final int d(long j10, boolean z10) {
        if (z10) {
            j10 = a(j10);
        }
        return this.f8905a.x(j(j10));
    }

    public final t2.s2 f() {
        return this.f8905a;
    }

    public final boolean g(long j10) {
        long j11 = j(a(j10));
        int iR = this.f8905a.r(Float.intBitsToFloat((int) (4294967295L & j11)));
        int i10 = (int) (j11 >> 32);
        return Float.intBitsToFloat(i10) >= this.f8905a.s(iR) && Float.intBitsToFloat(i10) <= this.f8905a.t(iR);
    }

    public final void h(h2.q qVar) {
        this.f8907c = qVar;
    }

    public final void i(h2.q qVar) {
        this.f8906b = qVar;
    }

    public final long j(long j10) {
        h2.q qVar;
        h2.q qVar2 = this.f8906b;
        if (qVar2 == null) {
            return j10;
        }
        if (!qVar2.f()) {
            qVar2 = null;
        }
        if (qVar2 == null || (qVar = this.f8907c) == null) {
            return j10;
        }
        h2.q qVar3 = qVar.f() ? qVar : null;
        return qVar3 == null ? j10 : qVar2.K(qVar3, j10);
    }

    public final long k(long j10) {
        h2.q qVar;
        h2.q qVar2 = this.f8906b;
        if (qVar2 == null) {
            return j10;
        }
        if (!qVar2.f()) {
            qVar2 = null;
        }
        if (qVar2 == null || (qVar = this.f8907c) == null) {
            return j10;
        }
        h2.q qVar3 = qVar.f() ? qVar : null;
        return qVar3 == null ? j10 : qVar3.K(qVar2, j10);
    }

    public /* synthetic */ r3(t2.s2 s2Var, h2.q qVar, h2.q qVar2, int i10, m9.k kVar) {
        this(s2Var, (i10 & 2) != 0 ? null : qVar, (i10 & 4) != 0 ? null : qVar2);
    }
}
