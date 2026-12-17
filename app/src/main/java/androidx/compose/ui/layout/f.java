package androidx.compose.ui.layout;

import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import androidx.compose.ui.platform.AndroidComposeView;
import f4.h1;
import h1.b0;
import f4.u0;
import f4.u1;
import h2.p0;
import h2.q0;
import h2.s0;
import java.util.List;
import p.l0;
import p.o0;
import p.y0;
import x0.a5;
import x0.d2;
import x0.g2;
import x0.o4;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class f extends h1.b implements Runnable, f4.f0, View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final AndroidComposeView f2538r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f2539s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f2540t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private u1 f2541u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final y0 f2542v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final d2 f2543w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final l0 f2544x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final b0 f2545y;

    public f(AndroidComposeView androidComposeView) {
        super(1);
        this.f2538r = androidComposeView;
        o0 o0Var = new o0(9);
        f0.a aVar = f0.f2546a;
        o0Var.x(aVar.a(), new s0("caption bar"));
        o0Var.x(aVar.b(), new s0("display cutout"));
        o0Var.x(aVar.c(), new s0("ime"));
        o0Var.x(aVar.d(), new s0("mandatory system gestures"));
        o0Var.x(aVar.e(), new s0("navigation bars"));
        o0Var.x(aVar.f(), new s0("status bars"));
        o0Var.x(aVar.g(), new s0("system gestures"));
        o0Var.x(aVar.h(), new s0("tappable element"));
        o0Var.x(aVar.i(), new s0("waterfall"));
        this.f2542v = o0Var;
        this.f2543w = o4.a(0);
        this.f2544x = new l0(4);
        this.f2545y = a5.e();
    }

    private final void k(s0 s0Var) {
        s0Var.i(false);
        s0Var.n(q0.a());
        s0Var.o(q0.a());
    }

    private final void l(s0 s0Var, h1 h1Var) {
        s0Var.l(h1Var.c());
        s0Var.h(h1Var.a());
        s0Var.k(h1Var.b());
    }

    private final void m(u1 u1Var) {
        long j10;
        long j11;
        char c10;
        char c11;
        char c12;
        char c13;
        boolean z10;
        boolean z11;
        long jA;
        long[] jArr;
        int[] iArr;
        long[] jArr2;
        int[] iArr2;
        long[] jArr3;
        int[] iArr3;
        long[] jArr4;
        int[] iArr4;
        long j12;
        char c14;
        p.m mVar = h0.c();
        int[] iArr5 = mVar.f15326b;
        Object[] objArr = mVar.f15327c;
        long[] jArr5 = mVar.f15325a;
        int length = jArr5.length - 2;
        long j13 = -9187201950435737472L;
        if (length >= 0) {
            int i10 = 0;
            z10 = false;
            z11 = false;
            j11 = 255;
            while (true) {
                long j14 = jArr5[i10];
                c10 = 7;
                c11 = 16;
                if ((((~j14) << 7) & j14 & j13) != j13) {
                    int i11 = 8 - ((~(i10 - length)) >>> 31);
                    int i12 = 0;
                    while (i12 < i11) {
                        if ((j14 & 255) < 128) {
                            int i13 = (i10 << 3) + i12;
                            int i14 = iArr5[i13];
                            f0 f0Var = (f0) objArr[i13];
                            u3.f fVarF = u1Var.f(i14);
                            j12 = j13;
                            c14 = '\b';
                            jArr4 = jArr5;
                            iArr4 = iArr5;
                            long jA2 = p0.a((((long) fVarF.f20221b) << 32) | (((long) fVarF.f20220a) << 48) | (((long) fVarF.f20222c) << 16) | ((long) fVarF.f20223d));
                            Object objE = this.f2542v.e(f0Var);
                            m9.t.b(objE);
                            s0 s0Var = (s0) objE;
                            if (!p0.b(jA2, s0Var.a())) {
                                s0Var.j(jA2);
                                z10 = true;
                                if (!p0.b(jA2, q0.b())) {
                                    z11 = true;
                                }
                            }
                        } else {
                            jArr4 = jArr5;
                            iArr4 = iArr5;
                            j12 = j13;
                            c14 = '\b';
                        }
                        j14 >>= c14;
                        i12++;
                        j13 = j12;
                        iArr5 = iArr4;
                        jArr5 = jArr4;
                    }
                    jArr3 = jArr5;
                    iArr3 = iArr5;
                    j10 = j13;
                    c12 = ' ';
                    c13 = '0';
                    if (i11 != 8) {
                        break;
                    }
                } else {
                    jArr3 = jArr5;
                    iArr3 = iArr5;
                    j10 = j13;
                    c12 = ' ';
                    c13 = '0';
                }
                if (i10 == length) {
                    break;
                }
                i10++;
                j13 = j10;
                iArr5 = iArr3;
                jArr5 = jArr3;
            }
        } else {
            j10 = -9187201950435737472L;
            j11 = 255;
            c10 = 7;
            c11 = 16;
            c12 = ' ';
            c13 = '0';
            z10 = false;
            z11 = false;
        }
        p.f0 f0Var2 = h0.b();
        int[] iArr6 = f0Var2.f15326b;
        Object[] objArr2 = f0Var2.f15327c;
        long[] jArr6 = f0Var2.f15325a;
        int length2 = jArr6.length - 2;
        if (length2 >= 0) {
            int i15 = 0;
            while (true) {
                long j15 = jArr6[i15];
                if ((((~j15) << c10) & j15 & j10) != j10) {
                    int i16 = 8 - ((~(i15 - length2)) >>> 31);
                    int i17 = 0;
                    while (i17 < i16) {
                        if ((j15 & j11) < 128) {
                            int i18 = (i15 << 3) + i17;
                            int i19 = iArr6[i18];
                            Object objE2 = this.f2542v.e((f0) objArr2[i18]);
                            m9.t.b(objE2);
                            s0 s0Var2 = (s0) objE2;
                            if (i19 != u1.m.c()) {
                                u3.f fVarG = u1Var.g(i19);
                                jArr2 = jArr6;
                                iArr2 = iArr6;
                                long jA3 = p0.a((((long) fVarG.f20221b) << c12) | (((long) fVarG.f20220a) << c13) | (((long) fVarG.f20222c) << c11) | ((long) fVarG.f20223d));
                                if (!p0.b(s0Var2.b(), jA3)) {
                                    s0Var2.m(jA3);
                                    z10 = true;
                                    if (!p0.b(jA3, q0.b())) {
                                        z11 = true;
                                    }
                                }
                            } else {
                                jArr2 = jArr6;
                                iArr2 = iArr6;
                            }
                            s0Var2.p(u1Var.q(i19));
                        } else {
                            jArr2 = jArr6;
                            iArr2 = iArr6;
                        }
                        j15 >>= 8;
                        i17++;
                        jArr6 = jArr2;
                        iArr6 = iArr2;
                    }
                    jArr = jArr6;
                    iArr = iArr6;
                    if (i16 != 8) {
                        break;
                    }
                } else {
                    jArr = jArr6;
                    iArr = iArr6;
                }
                if (i15 == length2) {
                    break;
                }
                i15++;
                jArr6 = jArr;
                iArr6 = iArr;
            }
        }
        f4.r rVarE = u1Var.e();
        if (rVarE == null) {
            jA = q0.b();
        } else {
            u3.f fVarF2 = rVarE.f();
            jA = p0.a((((long) fVarF2.f20220a) << c13) | (((long) fVarF2.f20221b) << c12) | (((long) fVarF2.f20222c) << c11) | ((long) fVarF2.f20223d));
        }
        y0 y0Var = this.f2542v;
        f0.a aVar = f0.f2546a;
        Object objE3 = y0Var.e(aVar.i());
        m9.t.b(objE3);
        s0 s0Var3 = (s0) objE3;
        if (!p0.b(s0Var3.a(), jA)) {
            s0Var3.j(jA);
            s0Var3.m(jA);
            z10 = true;
            if (!p0.b(jA, q0.b())) {
                z11 = true;
            }
        }
        long jB = rVarE == null ? q0.b() : p0.a((((long) rVarE.e()) << c12) | (((long) rVarE.c()) << c13) | (((long) rVarE.d()) << c11) | ((long) rVarE.b()));
        Object objE4 = this.f2542v.e(aVar.b());
        m9.t.b(objE4);
        s0 s0Var4 = (s0) objE4;
        if (!p0.b(jB, s0Var4.a())) {
            s0Var4.j(jB);
            s0Var4.m(jB);
            z10 = true;
            if (!p0.b(jB, q0.b())) {
                z11 = true;
            }
        }
        if (rVarE != null) {
            List listA = rVarE.a();
            if (listA.size() < this.f2544x.e()) {
                this.f2544x.C(listA.size(), this.f2544x.e());
                this.f2545y.w(listA.size(), this.f2545y.size());
                z10 = true;
            } else {
                int size = listA.size() - this.f2544x.e();
                int i20 = 0;
                while (i20 < size) {
                    l0 l0Var = this.f2544x;
                    l0Var.n(x0.a5.f(listA.get(l0Var.e()), x0.a5.n()));
                    this.f2545y.add(w.a("display cutout rect " + this.f2544x.e()));
                    i20++;
                    z10 = true;
                }
            }
            int size2 = listA.size();
            for (int i21 = 0; i21 < size2; i21++) {
                Rect rect = (Rect) listA.get(i21);
                g2 g2Var = (g2) this.f2544x.d(i21);
                if (!m9.t.a(g2Var.getValue(), rect)) {
                    g2Var.setValue(rect);
                    z10 = true;
                }
            }
            if (!listA.isEmpty()) {
                z11 = true;
            }
        } else if (this.f2544x.e() > 0) {
            this.f2544x.u();
            this.f2545y.clear();
            z10 = true;
        }
        if ((z11 || this.f2543w.d() != 0) && z10) {
            d2 d2Var = this.f2543w;
            d2Var.h(d2Var.d() + 1);
            migration.probe.alias.__NativeAliasLayoutRootH1.dispatchPendingLayoutWork();
        }
    }

    @Override // f4.f0
    public u1 a(View view, u1 u1Var) {
        if (this.f2539s) {
            this.f2541u = u1Var;
            if (Build.VERSION.SDK_INT == 30) {
                view.post(this);
                return u1Var;
            }
        } else if (this.f2540t == 0) {
            m(u1Var);
        }
        return u1Var;
    }

    @Override // f4.h1.b
    public void c(h1 h1Var) {
        this.f2539s = false;
        int iD = h1Var.d();
        this.f2540t &= ~iD;
        this.f2541u = null;
        f0 f0Var = (f0) h0.b().b(iD);
        if (f0Var != null) {
            Object objE = this.f2542v.e(f0Var);
            m9.t.b(objE);
            s0 s0Var = (s0) objE;
            s0Var.l(0.0f);
            s0Var.h(1.0f);
            s0Var.k(0L);
            s0Var.l(0.0f);
            k(s0Var);
            d2 d2Var = this.f2543w;
            d2Var.h(d2Var.d() + 1);
            migration.probe.alias.__NativeAliasLayoutRootH1.dispatchPendingLayoutWork();
        }
        super.c(h1Var);
    }

    @Override // f4.h1.b
    public void d(h1 h1Var) {
        this.f2539s = true;
        super.d(h1Var);
    }

    @Override // f4.h1.b
    public u1 e(u1 u1Var, List list) {
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            h1 h1Var = (h1) list.get(i10);
            f0 f0Var = (f0) h0.b().b(h1Var.d());
            if (f0Var != null) {
                Object objE = this.f2542v.e(f0Var);
                m9.t.b(objE);
                s0 s0Var = (s0) objE;
                if (s0Var.g()) {
                    l(s0Var, h1Var);
                }
            }
        }
        m(u1Var);
        return u1Var;
    }

    @Override // f4.h1.b
    public h1.a f(h1 h1Var, h1.a aVar) {
        u1 u1Var = this.f2541u;
        this.f2539s = false;
        this.f2541u = null;
        if (h1Var.b() > 0 && u1Var != null) {
            int iD = h1Var.d();
            this.f2540t |= iD;
            f0 f0Var = (f0) h0.b().b(iD);
            if (f0Var != null) {
                Object objE = this.f2542v.e(f0Var);
                m9.t.b(objE);
                s0 s0Var = (s0) objE;
                u3.f fVarF = u1Var.f(iD);
                long jA = p0.a(((long) fVarF.f20223d) | (((long) fVarF.f20220a) << 48) | (((long) fVarF.f20221b) << 32) | (((long) fVarF.f20222c) << 16));
                long jA2 = s0Var.a();
                if (!p0.b(jA, jA2)) {
                    s0Var.n(jA2);
                    s0Var.o(jA);
                    s0Var.i(true);
                    l(s0Var, h1Var);
                    d2 d2Var = this.f2543w;
                    d2Var.h(d2Var.d() + 1);
                    migration.probe.alias.__NativeAliasLayoutRootH1.dispatchPendingLayoutWork();
                }
            }
        }
        return super.f(h1Var, aVar);
    }

    public final b0 g() {
        return this.f2545y;
    }

    public final l0 h() {
        return this.f2544x;
    }

    public final d2 i() {
        return this.f2543w;
    }

    public final y0 j() {
        return this.f2542v;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
        Object parent = view.getParent();
        View view2 = parent instanceof View ? (View) parent : null;
        if (view2 != null) {
            view = view2;
        }
        u0.C0(view, this);
        u0.H0(view, this);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        Object parent = view.getParent();
        View view2 = parent instanceof View ? (View) parent : null;
        if (view2 != null) {
            view = view2;
        }
        u0.C0(view, null);
        u0.H0(view, null);
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f2539s) {
            this.f2540t = 0;
            this.f2539s = false;
            u1 u1Var = this.f2541u;
            if (u1Var != null) {
                m(u1Var);
                this.f2541u = null;
            }
        }
    }
}
