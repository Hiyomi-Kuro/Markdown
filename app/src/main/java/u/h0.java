package u;

import android.content.Context;
import android.widget.EdgeEffect;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f19793a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f19794b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f19795c = f3.t.f10015b.a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private EdgeEffect f19796d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private EdgeEffect f19797e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private EdgeEffect f19798f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private EdgeEffect f19799g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private EdgeEffect f19800h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private EdgeEffect f19801i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private EdgeEffect f19802j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private EdgeEffect f19803k;

    public h0(Context context, int i10) {
        this.f19793a = context;
        this.f19794b = i10;
    }

    private final EdgeEffect e(w.o0 o0Var) {
        EdgeEffect edgeEffectB = f0.f19783a.b(this.f19793a);
        edgeEffectB.setColor(this.f19794b);
        if (!f3.t.e(this.f19795c, f3.t.f10015b.a())) {
            if (o0Var == w.o0.Vertical) {
                long j10 = this.f19795c;
                edgeEffectB.setSize((int) (j10 >> 32), (int) (4294967295L & j10));
                return edgeEffectB;
            }
            long j11 = this.f19795c;
            edgeEffectB.setSize((int) (4294967295L & j11), (int) (j11 >> 32));
        }
        return edgeEffectB;
    }

    private final boolean o(EdgeEffect edgeEffect) {
        if (edgeEffect == null) {
            return false;
        }
        return !edgeEffect.isFinished();
    }

    private final boolean y(EdgeEffect edgeEffect) {
        if (edgeEffect == null) {
            return false;
        }
        return !(f0.f19783a.c(edgeEffect) == 0.0f);
    }

    public static final EdgeEffect d(h0 h0Var) {
        return h0Var.f19796d;
    }

    public static final EdgeEffect a(h0 h0Var) {
        return h0Var.f19797e;
    }

    public static final EdgeEffect b(h0 h0Var) {
        return h0Var.f19798f;
    }

    public static final EdgeEffect c(h0 h0Var) {
        return h0Var.f19799g;
    }

    public final boolean A() {
        return y(this.f19800h);
    }

    public final boolean B() {
        return y(this.f19796d);
    }

    public final void C(long j10) {
        this.f19795c = j10;
        EdgeEffect edgeEffect = this.f19796d;
        if (edgeEffect != null) {
            edgeEffect.setSize((int) (j10 >> 32), (int) (j10 & 4294967295L));
        }
        EdgeEffect edgeEffect2 = this.f19797e;
        if (edgeEffect2 != null) {
            edgeEffect2.setSize((int) (j10 >> 32), (int) (j10 & 4294967295L));
        }
        EdgeEffect edgeEffect3 = this.f19798f;
        if (edgeEffect3 != null) {
            edgeEffect3.setSize((int) (j10 & 4294967295L), (int) (j10 >> 32));
        }
        EdgeEffect edgeEffect4 = this.f19799g;
        if (edgeEffect4 != null) {
            edgeEffect4.setSize((int) (j10 & 4294967295L), (int) (j10 >> 32));
        }
        EdgeEffect edgeEffect5 = this.f19800h;
        if (edgeEffect5 != null) {
            edgeEffect5.setSize((int) (j10 >> 32), (int) (j10 & 4294967295L));
        }
        EdgeEffect edgeEffect6 = this.f19801i;
        if (edgeEffect6 != null) {
            edgeEffect6.setSize((int) (j10 >> 32), (int) (j10 & 4294967295L));
        }
        EdgeEffect edgeEffect7 = this.f19802j;
        if (edgeEffect7 != null) {
            edgeEffect7.setSize((int) (j10 & 4294967295L), (int) (j10 >> 32));
        }
        EdgeEffect edgeEffect8 = this.f19803k;
        if (edgeEffect8 != null) {
            edgeEffect8.setSize((int) (4294967295L & j10), (int) (j10 >> 32));
        }
    }

    public final void f() {
        EdgeEffect edgeEffect = this.f19796d;
        if (edgeEffect != null) {
            edgeEffect.finish();
        }
        EdgeEffect edgeEffect2 = this.f19797e;
        if (edgeEffect2 != null) {
            edgeEffect2.finish();
        }
        EdgeEffect edgeEffect3 = this.f19798f;
        if (edgeEffect3 != null) {
            edgeEffect3.finish();
        }
        EdgeEffect edgeEffect4 = this.f19799g;
        if (edgeEffect4 != null) {
            edgeEffect4.finish();
        }
        EdgeEffect edgeEffect5 = this.f19800h;
        if (edgeEffect5 != null) {
            edgeEffect5.finish();
        }
        EdgeEffect edgeEffect6 = this.f19801i;
        if (edgeEffect6 != null) {
            edgeEffect6.finish();
        }
        EdgeEffect edgeEffect7 = this.f19802j;
        if (edgeEffect7 != null) {
            edgeEffect7.finish();
        }
        EdgeEffect edgeEffect8 = this.f19803k;
        if (edgeEffect8 != null) {
            edgeEffect8.finish();
        }
    }

    public final EdgeEffect g() {
        EdgeEffect edgeEffect = this.f19797e;
        if (edgeEffect != null) {
            return edgeEffect;
        }
        EdgeEffect edgeEffectE = e(w.o0.Vertical);
        this.f19797e = edgeEffectE;
        return edgeEffectE;
    }

    public final EdgeEffect h() {
        EdgeEffect edgeEffect = this.f19801i;
        if (edgeEffect != null) {
            return edgeEffect;
        }
        EdgeEffect edgeEffectE = e(w.o0.Vertical);
        this.f19801i = edgeEffectE;
        return edgeEffectE;
    }

    public final EdgeEffect i() {
        EdgeEffect edgeEffect = this.f19798f;
        if (edgeEffect != null) {
            return edgeEffect;
        }
        EdgeEffect edgeEffectE = e(w.o0.Horizontal);
        this.f19798f = edgeEffectE;
        return edgeEffectE;
    }

    public final EdgeEffect j() {
        EdgeEffect edgeEffect = this.f19802j;
        if (edgeEffect != null) {
            return edgeEffect;
        }
        EdgeEffect edgeEffectE = e(w.o0.Horizontal);
        this.f19802j = edgeEffectE;
        return edgeEffectE;
    }

    public final EdgeEffect k() {
        EdgeEffect edgeEffect = this.f19799g;
        if (edgeEffect != null) {
            return edgeEffect;
        }
        EdgeEffect edgeEffectE = e(w.o0.Horizontal);
        this.f19799g = edgeEffectE;
        return edgeEffectE;
    }

    public final EdgeEffect l() {
        EdgeEffect edgeEffect = this.f19803k;
        if (edgeEffect != null) {
            return edgeEffect;
        }
        EdgeEffect edgeEffectE = e(w.o0.Horizontal);
        this.f19803k = edgeEffectE;
        return edgeEffectE;
    }

    public final EdgeEffect m() {
        EdgeEffect edgeEffect = this.f19796d;
        if (edgeEffect != null) {
            return edgeEffect;
        }
        EdgeEffect edgeEffectE = e(w.o0.Vertical);
        this.f19796d = edgeEffectE;
        return edgeEffectE;
    }

    public final EdgeEffect n() {
        EdgeEffect edgeEffect = this.f19800h;
        if (edgeEffect != null) {
            return edgeEffect;
        }
        EdgeEffect edgeEffectE = e(w.o0.Vertical);
        this.f19800h = edgeEffectE;
        return edgeEffectE;
    }

    public final boolean p() {
        return o(this.f19797e);
    }

    public final boolean q() {
        return y(this.f19801i);
    }

    public final boolean r() {
        return y(this.f19797e);
    }

    public final boolean s() {
        return o(this.f19798f);
    }

    public final boolean t() {
        return y(this.f19802j);
    }

    public final boolean u() {
        return y(this.f19798f);
    }

    public final boolean v() {
        return o(this.f19799g);
    }

    public final boolean w() {
        return y(this.f19803k);
    }

    public final boolean x() {
        return y(this.f19799g);
    }

    public final boolean z() {
        return o(this.f19796d);
    }
}
