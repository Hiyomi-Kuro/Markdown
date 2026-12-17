package b3;

import android.graphics.Typeface;
import android.os.Build;
import android.text.SpannableString;
import android.text.style.ScaleXSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import java.util.List;
import t2.__NativeAlias_a3_2a5bd0;
import t2.i2;
import t2.z2;
import x2.w;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    private static final void a(SpannableString spannableString, i2 i2Var, int i10, int i11, f3.e eVar, x2.h.b bVar) {
        c3.f.m(spannableString, i2Var.g(), i10, i11);
        c3.f.r(spannableString, i2Var.k(), eVar, i10, i11);
        if (i2Var.n() != null || i2Var.l() != null) {
            x2.s sVarN = i2Var.n();
            if (sVarN == null) {
                sVarN = x2.s.f23076q.c();
            }
            x2.q qVarL = i2Var.l();
            spannableString.setSpan(new StyleSpan(x2.d.c(sVarN, qVarL != null ? qVarL.i() : x2.q.f23066b.b())), i10, i11, 33);
        }
        if (i2Var.i() != null) {
            if (i2Var.i() instanceof w) {
                spannableString.setSpan(new TypefaceSpan(((w) i2Var.i()).c()), i10, i11, 33);
            } else if (Build.VERSION.SDK_INT >= 28) {
                x2.h hVarI = i2Var.i();
                x2.r rVarM = i2Var.m();
                Object value = x2.i.a(bVar, hVarI, null, 0, rVarM != null ? rVarM.k() : x2.r.f23070b.a(), 6, null).getValue();
                m9.t.c(value, "null cannot be cast to non-null type android.graphics.Typeface");
                spannableString.setSpan(k.f6214a.a((Typeface) value), i10, i11, 33);
            }
        }
        if (i2Var.s() != null) {
            e3.k kVarS = i2Var.s();
            e3.k.a aVar = e3.k.f9625b;
            if (kVarS.d(aVar.d())) {
                spannableString.setSpan(new UnderlineSpan(), i10, i11, 33);
            }
            if (i2Var.s().d(aVar.b())) {
                spannableString.setSpan(new StrikethroughSpan(), i10, i11, 33);
            }
        }
        if (i2Var.u() != null) {
            spannableString.setSpan(new ScaleXSpan(i2Var.u().b()), i10, i11, 33);
        }
        c3.f.v(spannableString, i2Var.p(), i10, i11);
        c3.f.i(spannableString, i2Var.d(), i10, i11);
    }

    public static final SpannableString b(t2.e eVar, f3.e eVar2, x2.h.b bVar, u uVar) {
        SpannableString spannableString = new SpannableString(eVar.h());
        List listG = eVar.g();
        if (listG != null) {
            int size = listG.size();
            for (int i10 = 0; i10 < size; i10++) {
                t2.e.d dVar = (t2.e.d) listG.get(i10);
                i2 i2Var = (i2) dVar.a();
                a(spannableString, i2.b(i2Var, 0L, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, null, 65503, null), dVar.b(), dVar.c(), eVar2, bVar);
            }
        }
        List listI = eVar.i(0, eVar.length());
        int size2 = listI.size();
        for (int i11 = 0; i11 < size2; i11++) {
            t2.e.d dVar2 = (t2.e.d) listI.get(i11);
            z2 z2Var = (z2) dVar2.a();
            spannableString.setSpan(c3.h.a(z2Var), dVar2.b(), dVar2.c(), 33);
        }
        List listJ = eVar.j(0, eVar.length());
        int size3 = listJ.size();
        for (int i12 = 0; i12 < size3; i12++) {
            t2.e.d dVar3 = (t2.e.d) listJ.get(i12);
            __NativeAlias_a3_2a5bd0 a3Var = (__NativeAlias_a3_2a5bd0) dVar3.a();
            spannableString.setSpan(uVar.c(a3Var), dVar3.b(), dVar3.c(), 33);
        }
        List listD = eVar.d(0, eVar.length());
        int size4 = listD.size();
        for (int i13 = 0; i13 < size4; i13++) {
            t2.e.d dVar4 = (t2.e.d) listD.get(i13);
            if (dVar4.h() != dVar4.f()) {
                t2.j jVar = (t2.j) dVar4.g();
                if (jVar instanceof t2.j.b) {
                    ((t2.j.b) jVar).a();
                    spannableString.setSpan(uVar.b(c(dVar4)), dVar4.h(), dVar4.f(), 33);
                } else {
                    spannableString.setSpan(uVar.a(dVar4), dVar4.h(), dVar4.f(), 33);
                }
            }
        }
        return spannableString;
    }

    private static final t2.e.d c(t2.e.d dVar) {
        Object objG = dVar.g();
        m9.t.c(objG, "null cannot be cast to non-null type androidx.compose.ui.text.LinkAnnotation.Url");
        return new t2.e.d((t2.j.b) objG, dVar.h(), dVar.f());
    }
}
