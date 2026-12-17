package b3;

import android.graphics.Paint;
import android.graphics.Shader;
import android.text.TextPaint;
import r1.d1;
import r1.g3;
import r1.h3;
import r1.o1;
import r1.p1;
import r1.q0;
import r1.s3;
import r1.t3;
import r1.w3;
import x0.a5;
import x0.n5;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class i extends TextPaint {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private g3 f6205a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private e3.k f6206b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f6207c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private t3 f6208d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private o1 f6209e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private d1 f6210f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private n5 f6211g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private q1.k f6212h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private t1.h f6213i;

    public i(int i10, float f10) {
        super(i10);
        ((TextPaint) this).density = f10;
        this.f6206b = e3.k.f9625b.c();
        this.f6207c = t1.g.f19094m.a();
        this.f6208d = t3.f17214d.a();
    }

    private final void b() {
        this.f6211g = null;
        this.f6210f = null;
        this.f6212h = null;
        setShader(null);
    }

    private final g3 d() {
        g3 g3Var = this.f6205a;
        if (g3Var != null) {
            return g3Var;
        }
        g3 g3VarB = q0.b(this);
        this.f6205a = g3VarB;
        return g3VarB;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Shader g(d1 d1Var, long j10) {
        return ((s3) d1Var).b(j10);
    }

    public final int c() {
        return this.f6207c;
    }

    public final void e(int i10) {
        if (androidx.compose.ui.graphics.c.E(i10, this.f6207c)) {
            return;
        }
        d().b(i10);
        this.f6207c = i10;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0035  */
    /* JADX WARN: Code duplicated, block: B:20:0x003e  */
    /* JADX WARN: Code duplicated, block: B:22:0x0041  */
    public final void f(final d1 d1Var, final long j10, float f10) {
        if (d1Var == null) {
            b();
            return;
        }
        if (d1Var instanceof w3) {
            h(e3.m.c(((w3) d1Var).b(), f10));
            return;
        }
        if (!(d1Var instanceof s3)) {
            throw new y8.t();
        }
        if (m9.t.a(this.f6210f, d1Var)) {
            q1.k kVar = this.f6212h;
            if (!(kVar == null ? false : q1.k.f(kVar.m(), j10))) {
                if (j10 != 9205357640488583168L) {
                    this.f6210f = d1Var;
                    this.f6212h = q1.k.c(j10);
                    this.f6211g = a5.c(new l9.a() { // from class: b3.h
                        @Override // l9.a
                        public final Object b() {
                            return i.g(d1Var, j10);
                        }
                    });
                }
            }
        } else {
            if (j10 != 9205357640488583168L) {
                this.f6210f = d1Var;
                this.f6212h = q1.k.c(j10);
                this.f6211g = a5.c(new l9.a() { // from class: b3.h
                    @Override // l9.a
                    public final Object b() {
                        return i.g(d1Var, j10);
                    }
                });
            }
        }
        g3 g3VarD = d();
        n5 n5Var = this.f6211g;
        g3VarD.m(n5Var != null ? (Shader) n5Var.getValue() : null);
        this.f6209e = null;
        j.a(this, f10);
    }

    public final void h(long j10) {
        o1 o1Var = this.f6209e;
        if (o1Var == null ? false : o1.m(o1Var.u(), j10)) {
            return;
        }
        if (j10 != 16) {
            this.f6209e = o1.g(j10);
            setColor(p1.i(j10));
            b();
        }
    }

    public final void i(t1.h hVar) {
        if (hVar == null || m9.t.a(this.f6213i, hVar)) {
            return;
        }
        this.f6213i = hVar;
        if (m9.t.a(hVar, t1.l.f19099a)) {
            setStyle(Paint.Style.FILL);
            return;
        }
        if (!(hVar instanceof t1.m)) {
            throw new y8.t();
        }
        d().u(h3.f17145a.b());
        t1.m mVar = (t1.m) hVar;
        d().x(mVar.f());
        d().p(mVar.d());
        d().t(mVar.c());
        d().j(mVar.b());
        g3 g3VarD = d();
        mVar.e();
        g3VarD.o(null);
    }

    public final void j(t3 t3Var) {
        if (t3Var == null || m9.t.a(this.f6208d, t3Var)) {
            return;
        }
        this.f6208d = t3Var;
        if (m9.t.a(t3Var, t3.f17214d.a())) {
            clearShadowLayer();
        } else {
            setShadowLayer(c3.g.b(this.f6208d.b()), Float.intBitsToFloat((int) (this.f6208d.d() >> 32)), Float.intBitsToFloat((int) (this.f6208d.d() & 4294967295L)), p1.i(this.f6208d.c()));
        }
    }

    public final void k(e3.k kVar) {
        if (kVar == null || m9.t.a(this.f6206b, kVar)) {
            return;
        }
        this.f6206b = kVar;
        e3.k.a aVar = e3.k.f9625b;
        setUnderlineText(kVar.d(aVar.d()));
        setStrikeThruText(this.f6206b.d(aVar.b()));
    }
}
