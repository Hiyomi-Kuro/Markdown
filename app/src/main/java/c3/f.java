package c3;

import a3.i;
import android.graphics.Typeface;
import android.os.Build;
import android.text.Spannable;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.LeadingMarginSpan;
import android.text.style.LocaleSpan;
import android.text.style.MetricAffectingSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.ScaleXSpan;
import e3.k;
import e3.t;
import f3.x;
import f3.y;
import f3.z;
import java.util.ArrayList;
import java.util.List;
import l9.q;
import l9.r;
import lc.p;
import r1.d1;
import r1.p1;
import r1.s3;
import r1.t3;
import r1.w3;
import t2.i2;
import t2.__NativeAlias_x2_2a5bd0;
import w2.l;
import w2.m;
import w2.n;
import w2.o;
import x2.s;
import y8.n0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class f {
    public static final void A(Spannable spannable, k kVar, int i10, int i11) {
        if (kVar != null) {
            k.a aVar = k.f9625b;
            x(spannable, new n(kVar.d(aVar.d()), kVar.d(aVar.b())), i10, i11);
        }
    }

    public static final void B(Spannable spannable, t tVar, float f10, f3.e eVar) {
        float fH;
        if (tVar != null) {
            if ((x.e(tVar.b(), y.f(0)) && x.e(tVar.c(), y.f(0))) || x.f(tVar.b()) == 0 || x.f(tVar.c()) == 0) {
                return;
            }
            long jG = x.g(tVar.b());
            z.a aVar = z.f10027b;
            float fH2 = 0.0f;
            if (z.g(jG, aVar.b())) {
                fH = eVar.o1(tVar.b());
            } else {
                fH = z.g(jG, aVar.a()) ? x.h(tVar.b()) * f10 : 0.0f;
            }
            long jG2 = x.g(tVar.c());
            if (z.g(jG2, aVar.b())) {
                fH2 = eVar.o1(tVar.c());
            } else if (z.g(jG2, aVar.a())) {
                fH2 = x.h(tVar.c()) * f10;
            }
            x(spannable, new LeadingMarginSpan.Standard((int) Math.ceil(fH), (int) Math.ceil(fH2)), 0, spannable.length());
        }
    }

    private static final MetricAffectingSpan b(long j10, f3.e eVar) {
        long jG = x.g(j10);
        z.a aVar = z.f10027b;
        if (z.g(jG, aVar.b())) {
            return new w2.f(eVar.o1(j10));
        }
        if (z.g(jG, aVar.a())) {
            return new w2.e(x.h(j10));
        }
        return null;
    }

    public static final void c(i2 i2Var, List list, q qVar) {
        if (list.size() <= 1) {
            if (list.isEmpty()) {
                return;
            }
            qVar.l(g(i2Var, (i2) ((t2.e.d) list.get(0)).g()), Integer.valueOf(((t2.e.d) list.get(0)).h()), Integer.valueOf(((t2.e.d) list.get(0)).f()));
            return;
        }
        int size = list.size();
        int i10 = size * 2;
        int[] iArr = new int[i10];
        int size2 = list.size();
        for (int i11 = 0; i11 < size2; i11++) {
            t2.e.d dVar = (t2.e.d) list.get(i11);
            iArr[i11] = dVar.h();
            iArr[i11 + size] = dVar.f();
        }
        z8.n.z(iArr);
        int iP = z8.n.P(iArr);
        for (int i12 = 0; i12 < i10; i12++) {
            int i13 = iArr[i12];
            if (i13 != iP) {
                int size3 = list.size();
                i2 i2VarG = i2Var;
                for (int i14 = 0; i14 < size3; i14++) {
                    t2.e.d dVar2 = (t2.e.d) list.get(i14);
                    if (dVar2.h() != dVar2.f() && t2.g.j(iP, i13, dVar2.h(), dVar2.f())) {
                        i2VarG = g(i2VarG, (i2) dVar2.g());
                    }
                }
                if (i2VarG != null) {
                    qVar.l(i2VarG, Integer.valueOf(iP), Integer.valueOf(i13));
                }
                iP = i13;
            }
        }
    }

    private static final boolean d(i2 i2Var) {
        long jG = x.g(i2Var.o());
        z.a aVar = z.f10027b;
        return z.g(jG, aVar.b()) || z.g(x.g(i2Var.o()), aVar.a());
    }

    private static final boolean e(__NativeAlias_x2_2a5bd0 x2Var) {
        return g.d(x2Var.M()) || x2Var.n() != null;
    }

    private static final boolean f(f3.e eVar) {
        return ((double) eVar.L0()) > 1.05d;
    }

    private static final i2 g(i2 i2Var, i2 i2Var2) {
        return i2Var == null ? i2Var2 : i2Var.x(i2Var2);
    }

    private static final float h(long j10, float f10, f3.e eVar) {
        float fH;
        long jG = x.g(j10);
        z.a aVar = z.f10027b;
        if (z.g(jG, aVar.b())) {
            if (!f(eVar)) {
                return eVar.o1(j10);
            }
            fH = x.h(j10) / x.h(eVar.v0(f10));
        } else {
            if (!z.g(jG, aVar.a())) {
                return Float.NaN;
            }
            fH = x.h(j10);
        }
        return fH * f10;
    }

    public static final void i(Spannable spannable, long j10, int i10, int i11) {
        if (j10 != 16) {
            x(spannable, new BackgroundColorSpan(p1.i(j10)), i10, i11);
        }
    }

    private static final void j(Spannable spannable, e3.a aVar, int i10, int i11) {
        if (aVar != null) {
            x(spannable, new w2.a(aVar.h()), i10, i11);
        }
    }

    private static final void k(Spannable spannable, d1 d1Var, float f10, int i10, int i11) {
        if (d1Var != null) {
            if (d1Var instanceof w3) {
                m(spannable, ((w3) d1Var).b(), i10, i11);
            } else {
                if (!(d1Var instanceof s3)) {
                    throw new y8.t();
                }
                x(spannable, new d3.d((s3) d1Var, f10), i10, i11);
            }
        }
    }

    public static final void l(Spannable spannable, List list, float f10, f3.e eVar, t tVar) {
        if (tVar != null) {
            long jG = x.g(tVar.b());
            z.a aVar = z.f10027b;
            if (z.g(jG, aVar.b())) {
                eVar.o1(tVar.b());
            } else if (z.g(jG, aVar.a())) {
                x.h(tVar.b());
            }
        }
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((t2.e.d) list.get(i10)).g();
        }
    }

    public static final void m(Spannable spannable, long j10, int i10, int i11) {
        if (j10 != 16) {
            x(spannable, new ForegroundColorSpan(p1.i(j10)), i10, i11);
        }
    }

    private static final void n(Spannable spannable, t1.h hVar, int i10, int i11) {
        if (hVar != null) {
            x(spannable, new d3.a(hVar), i10, i11);
        }
    }

    private static final void o(final Spannable spannable, __NativeAlias_x2_2a5bd0 x2Var, List list, final r rVar) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            t2.e.d dVar = (t2.e.d) list.get(i10);
            if ((dVar.g() instanceof i2) && (g.d((i2) dVar.g()) || ((i2) dVar.g()).m() != null)) {
                m9.t.c(dVar, "null cannot be cast to non-null type androidx.compose.ui.text.AnnotatedString.Range<androidx.compose.ui.text.SpanStyle>");
                arrayList.add(dVar);
            }
        }
        c(e(x2Var) ? new i2(0L, 0L, x2Var.o(), x2Var.m(), x2Var.n(), x2Var.j(), null, 0L, null, null, null, 0L, null, null, null, null, 65475, null) : null, arrayList, new q() { // from class: c3.e
            @Override // l9.q
            public final Object l(Object obj, Object obj2, Object obj3) {
                return f.p(spannable, rVar, (i2) obj, ((Integer) obj2).intValue(), ((Integer) obj3).intValue());
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n0 p(Spannable spannable, r rVar, i2 i2Var, int i10, int i11) {
        x2.h hVarI = i2Var.i();
        s sVarN = i2Var.n();
        if (sVarN == null) {
            sVarN = s.f23076q.c();
        }
        x2.q qVarL = i2Var.l();
        x2.q qVarC = x2.q.c(qVarL != null ? qVarL.i() : x2.q.f23066b.b());
        x2.r rVarM = i2Var.m();
        spannable.setSpan(new o((Typeface) rVar.q(hVarI, sVarN, qVarC, x2.r.e(rVarM != null ? rVarM.k() : x2.r.f23070b.a()))), i10, i11, 33);
        return n0.f23721a;
    }

    private static final void q(Spannable spannable, String str, int i10, int i11) {
        if (str != null) {
            x(spannable, new w2.b(str), i10, i11);
        }
    }

    public static final void r(Spannable spannable, long j10, f3.e eVar, int i10, int i11) {
        long jG = x.g(j10);
        z.a aVar = z.f10027b;
        if (z.g(jG, aVar.b())) {
            x(spannable, new AbsoluteSizeSpan(o9.a.b(eVar.o1(j10)), false), i10, i11);
        } else if (z.g(jG, aVar.a())) {
            x(spannable, new RelativeSizeSpan(x.h(j10)), i10, i11);
        }
    }

    private static final void s(Spannable spannable, e3.r rVar, int i10, int i11) {
        if (rVar != null) {
            x(spannable, new ScaleXSpan(rVar.b()), i10, i11);
            x(spannable, new m(rVar.c()), i10, i11);
        }
    }

    public static final void t(Spannable spannable, long j10, float f10, f3.e eVar, e3.h hVar) {
        float fH = h(j10, f10, eVar);
        if (Float.isNaN(fH)) {
            return;
        }
        x(spannable, new w2.h(fH, 0, (spannable.length() == 0 || p.O0(spannable) == '\n') ? spannable.length() + 1 : spannable.length(), e3.h.d.h(hVar.d()), e3.h.d.i(hVar.d()), hVar.b(), e3.h.c.f(hVar.c(), e3.h.c.f9602b.b())), 0, spannable.length());
    }

    public static final void u(Spannable spannable, long j10, float f10, f3.e eVar) {
        float fH = h(j10, f10, eVar);
        if (Float.isNaN(fH)) {
            return;
        }
        x(spannable, new w2.g(fH), 0, spannable.length());
    }

    public static final void v(Spannable spannable, i iVar, int i10, int i11) {
        Object localeSpan;
        if (iVar != null) {
            if (Build.VERSION.SDK_INT >= 24) {
                localeSpan = c.f7012a.a(iVar);
            } else {
                localeSpan = new LocaleSpan((iVar.isEmpty() ? a3.h.f21b.a() : iVar.j(0)).a());
            }
            x(spannable, localeSpan, i10, i11);
        }
    }

    private static final void w(Spannable spannable, t3 t3Var, int i10, int i11) {
        if (t3Var != null) {
            x(spannable, new l(p1.i(t3Var.c()), Float.intBitsToFloat((int) (t3Var.d() >> 32)), Float.intBitsToFloat((int) (t3Var.d() & 4294967295L)), g.b(t3Var.b())), i10, i11);
        }
    }

    public static final void x(Spannable spannable, Object obj, int i10, int i11) {
        spannable.setSpan(obj, i10, i11, 33);
    }

    private static final void y(Spannable spannable, i2 i2Var, int i10, int i11, f3.e eVar) {
        j(spannable, i2Var.e(), i10, i11);
        m(spannable, i2Var.g(), i10, i11);
        k(spannable, i2Var.f(), i2Var.c(), i10, i11);
        A(spannable, i2Var.s(), i10, i11);
        r(spannable, i2Var.k(), eVar, i10, i11);
        q(spannable, i2Var.j(), i10, i11);
        s(spannable, i2Var.u(), i10, i11);
        v(spannable, i2Var.p(), i10, i11);
        i(spannable, i2Var.d(), i10, i11);
        w(spannable, i2Var.r(), i10, i11);
        n(spannable, i2Var.h(), i10, i11);
    }

    public static final void z(Spannable spannable, __NativeAlias_x2_2a5bd0 x2Var, List list, f3.e eVar, r rVar) {
        MetricAffectingSpan metricAffectingSpanB;
        o(spannable, x2Var, list, rVar);
        int size = list.size();
        boolean z10 = false;
        for (int i10 = 0; i10 < size; i10++) {
            t2.e.d dVar = (t2.e.d) list.get(i10);
            if (dVar.g() instanceof i2) {
                int iH = dVar.h();
                int iF = dVar.f();
                if (iH >= 0 && iH < spannable.length() && iF > iH && iF <= spannable.length()) {
                    y(spannable, (i2) dVar.g(), iH, iF, eVar);
                    if (d((i2) dVar.g())) {
                        z10 = true;
                    }
                }
            }
        }
        if (z10) {
            int size2 = list.size();
            for (int i11 = 0; i11 < size2; i11++) {
                t2.e.d dVar2 = (t2.e.d) list.get(i11);
                t2.e.a aVar = (t2.e.a) dVar2.g();
                if (aVar instanceof i2) {
                    int iH2 = dVar2.h();
                    int iF2 = dVar2.f();
                    if (iH2 >= 0 && iH2 < spannable.length() && iF2 > iH2 && iF2 <= spannable.length() && (metricAffectingSpanB = b(((i2) aVar).o(), eVar)) != null) {
                        x(spannable, metricAffectingSpanB, iH2, iF2);
                    }
                }
            }
        }
    }
}
