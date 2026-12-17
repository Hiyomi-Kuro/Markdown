package oc;

import kotlin.text.Typography;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class a extends x1 implements q1, c9.e, j0 {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final c9.i f14939r;

    public a(c9.i iVar, boolean z10, boolean z11) {
        super(z11);
        if (z10) {
            y0((q1) iVar.c(q1.f15017k));
        }
        this.f14939r = iVar.y(this);
    }

    @Override // oc.x1
    public String I0() {
        String strB = e0.b(this.f14939r);
        if (strB == null) {
            return super.I0();
        }
        return Typography.quote + strB + "\":" + super.I0();
    }

    @Override // oc.x1
    protected final void N0(Object obj) {
        if (!(obj instanceof a0)) {
            f1(obj);
        } else {
            a0 a0Var = (a0) obj;
            e1(a0Var.f14941a, a0Var.a());
        }
    }

    @Override // oc.x1, oc.q1
    public boolean b() {
        return super.b();
    }

    protected void d1(Object obj) {
        C(obj);
    }

    protected void e1(Throwable th, boolean z10) {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // oc.x1
    public String f0() {
        return n0.a(this) + " was cancelled";
    }

    protected void f1(Object obj) {
    }

    public final void g1(l0 l0Var, Object obj, l9.p pVar) {
        l0Var.f(pVar, obj, this);
    }

    @Override // c9.e
    public final c9.i getContext() {
        return this.f14939r;
    }

    @Override // oc.j0
    public c9.i getCoroutineContext() {
        return this.f14939r;
    }

    @Override // c9.e
    public final void o(Object obj) {
        Object objG0 = G0(d0.d(obj, null, 1, null));
        if (objG0 == y1.f15062b) {
            return;
        }
        d1(objG0);
    }

    @Override // oc.x1
    public final void x0(Throwable th) {
        h0.a(this.f14939r, th);
    }
}
