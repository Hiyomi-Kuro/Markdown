package c3;

import android.graphics.Typeface;
import android.os.Build;
import b3.i;
import e3.v;
import f3.x;
import f3.z;
import kotlin.uuid.Uuid;
import l9.r;
import m9.t;
import q1.k;
import r1.o1;
import t2.i2;
import x2.q;
import x2.s;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class g {
    public static final i2 a(i iVar, i2 i2Var, r rVar, f3.e eVar, boolean z10) {
        long jG = x.g(i2Var.k());
        z.a aVar = z.f10027b;
        if (z.g(jG, aVar.b())) {
            iVar.setTextSize(eVar.o1(i2Var.k()));
        } else if (z.g(jG, aVar.a())) {
            iVar.setTextSize(iVar.getTextSize() * x.h(i2Var.k()));
        }
        if (d(i2Var)) {
            x2.h hVarI = i2Var.i();
            s sVarN = i2Var.n();
            if (sVarN == null) {
                sVarN = s.f23076q.c();
            }
            q qVarL = i2Var.l();
            q qVarC = q.c(qVarL != null ? qVarL.i() : q.f23066b.b());
            x2.r rVarM = i2Var.m();
            iVar.setTypeface((Typeface) rVar.q(hVarI, sVarN, qVarC, x2.r.e(rVarM != null ? rVarM.k() : x2.r.f23070b.a())));
        }
        if (i2Var.p() != null && !t.a(i2Var.p(), a3.i.f23r.a())) {
            if (Build.VERSION.SDK_INT >= 24) {
                c.f7012a.b(iVar, i2Var.p());
            } else {
                iVar.setTextLocale((i2Var.p().isEmpty() ? a3.h.f21b.a() : i2Var.p().j(0)).a());
            }
        }
        if (i2Var.j() != null && !t.a(i2Var.j(), "")) {
            iVar.setFontFeatureSettings(i2Var.j());
        }
        if (i2Var.u() != null && !t.a(i2Var.u(), e3.r.f9643c.a())) {
            iVar.setTextScaleX(iVar.getTextScaleX() * i2Var.u().b());
            iVar.setTextSkewX(iVar.getTextSkewX() + i2Var.u().c());
        }
        iVar.h(i2Var.g());
        iVar.f(i2Var.f(), k.f16627b.a(), i2Var.c());
        iVar.j(i2Var.r());
        iVar.k(i2Var.s());
        iVar.i(i2Var.h());
        if (z.g(x.g(i2Var.o()), aVar.b()) && x.h(i2Var.o()) != 0.0f) {
            float textSize = iVar.getTextSize() * iVar.getTextScaleX();
            float fO1 = eVar.o1(i2Var.o());
            if (textSize != 0.0f) {
                iVar.setLetterSpacing(fO1 / textSize);
            }
        } else if (z.g(x.g(i2Var.o()), aVar.a())) {
            iVar.setLetterSpacing(x.h(i2Var.o()));
        }
        return c(i2Var.o(), z10, i2Var.d(), i2Var.e());
    }

    public static final float b(float f10) {
        if (f10 == 0.0f) {
            return Float.MIN_VALUE;
        }
        return f10;
    }

    private static final i2 c(long j10, boolean z10, long j11, e3.a aVar) {
        long jE = j11;
        boolean z11 = false;
        boolean z12 = z10 && z.g(x.g(j10), z.f10027b.b()) && x.h(j10) != 0.0f;
        o1.a aVar2 = o1.f17182b;
        boolean z13 = (o1.m(jE, aVar2.e()) || o1.m(jE, aVar2.d())) ? false : true;
        if (aVar != null) {
            if (!e3.a.e(aVar.h(), e3.a.f9557b.a())) {
                z11 = true;
            }
        }
        if (!z12 && !z13 && !z11) {
            return null;
        }
        long jA = z12 ? j10 : x.f10023b.a();
        if (!z13) {
            jE = aVar2.e();
        }
        return new i2(0L, 0L, null, null, null, null, null, jA, z11 ? aVar : null, null, null, jE, null, null, null, null, 63103, null);
    }

    public static final boolean d(i2 i2Var) {
        return (i2Var.i() == null && i2Var.l() == null && i2Var.n() == null) ? false : true;
    }

    public static final void e(i iVar, v vVar) {
        if (vVar == null) {
            vVar = v.f9651c.a();
        }
        iVar.setFlags(vVar.c() ? iVar.getFlags() | Uuid.SIZE_BITS : iVar.getFlags() & (-129));
        int iB = vVar.b();
        v.b.a aVar = v.b.f9656b;
        if (v.b.g(iB, aVar.b())) {
            iVar.setFlags(iVar.getFlags() | 64);
            iVar.setHinting(0);
        } else if (v.b.g(iB, aVar.a())) {
            iVar.getFlags();
            iVar.setHinting(1);
        } else if (!v.b.g(iB, aVar.c())) {
            iVar.getFlags();
        } else {
            iVar.getFlags();
            iVar.setHinting(0);
        }
    }
}
