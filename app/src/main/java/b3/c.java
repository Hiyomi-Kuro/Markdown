package b3;

import android.text.Spannable;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import f3.x;
import java.util.List;
import kotlin.jvm.internal.IntCompanionObject;
import t2.f0;
import t2.h0;
import t2.__NativeAlias_x2_2a5bd0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final a f6189a = new a();

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a extends CharacterStyle {
        a() {
        }

        @Override // android.text.style.CharacterStyle
        public void updateDrawState(TextPaint textPaint) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v7, types: [androidx.emoji2.text.f] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v2, types: [int] */
    /* JADX WARN: Type inference failed for: r6v3 */
    public static final CharSequence a(String str, float f10, __NativeAlias_x2_2a5bd0 x2Var, List list, List list2, f3.e eVar, l9.r rVar, boolean z10) {
        String str2;
        CharSequence charSequenceU;
        float f11;
        f3.e eVar2;
        f0 f0VarA;
        if (z10 && androidx.emoji2.text.f.k()) {
            h0 h0VarW = x2Var.w();
            t2.i iVarD = (h0VarW == null || (f0VarA = h0VarW.a()) == null) ? null : t2.i.d(f0VarA.b());
            str2 = str;
            charSequenceU = androidx.emoji2.text.f.c().u(str2, 0, str.length(), IntCompanionObject.MAX_VALUE, iVarD == null ? 0 : (t2.i.g(iVarD.j(), t2.i.f19198b.a()) ? 1 : 0));
            m9.t.b(charSequenceU);
        } else {
            str2 = str;
            charSequenceU = str2;
        }
        if (list.isEmpty() && list2.isEmpty() && m9.t.a(x2Var.D(), e3.t.f9647c.a()) && x.f(x2Var.s()) == 0) {
            return charSequenceU;
        }
        Spannable spannableString = charSequenceU instanceof Spannable ? (Spannable) charSequenceU : new SpannableString(charSequenceU);
        if (m9.t.a(x2Var.A(), e3.k.f9625b.d())) {
            c3.f.x(spannableString, f6189a, 0, str2.length());
        }
        if (b(x2Var) && x2Var.t() == null) {
            c3.f.u(spannableString, x2Var.s(), f10, eVar);
            f11 = f10;
            eVar2 = eVar;
        } else {
            e3.h hVarT = x2Var.t();
            if (hVarT == null) {
                hVarT = e3.h.f9591d.a();
            }
            f11 = f10;
            eVar2 = eVar;
            c3.f.t(spannableString, x2Var.s(), f11, eVar2, hVarT);
        }
        c3.f.B(spannableString, x2Var.D(), f11, eVar2);
        c3.f.z(spannableString, x2Var, list, eVar2, rVar);
        c3.f.l(spannableString, list, f11, eVar2, x2Var.D());
        c3.d.b(spannableString, list2, eVar2);
        return spannableString;
    }

    public static final boolean b(__NativeAlias_x2_2a5bd0 x2Var) {
        f0 f0VarA;
        h0 h0VarW = x2Var.w();
        if (h0VarW == null || (f0VarA = h0VarW.a()) == null) {
            return false;
        }
        return f0VarA.c();
    }
}
