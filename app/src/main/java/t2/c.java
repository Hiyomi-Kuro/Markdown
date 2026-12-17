package t2;

import android.os.Build;
import android.text.Spannable;
import android.text.SpannableString;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class c {
    public static final CharSequence a(CharSequence charSequence) {
        return j(charSequence);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence j(CharSequence charSequence) {
        if (charSequence.length() == 0) {
            return charSequence;
        }
        Spannable spannableString = charSequence instanceof Spannable ? (Spannable) charSequence : null;
        if (spannableString == null) {
            spannableString = new SpannableString(charSequence);
        }
        if (!u2.v0.a(spannableString, migration.probe.alias.__NativeAliasT2RootW2.lastLineMarkerClass())) {
            c3.f.x(spannableString, migration.probe.alias.__NativeAliasT2RootW2.newLastLineMarker(), spannableString.length() - 1, spannableString.length() - 1);
        }
        return spannableString;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int k(u2.b2 b2Var, int i10) {
        int iM = b2Var.m();
        for (int i11 = 0; i11 < iM; i11++) {
            if (b2Var.l(i11) > i10) {
                return i11;
            }
        }
        return b2Var.m();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean l(__NativeAlias_x2_2a5bd0 x2Var, boolean z10) {
        if (z10 && !f3.x.e(x2Var.q(), f3.y.f(0)) && !f3.x.e(x2Var.q(), f3.x.f10023b.a())) {
            int iZ = x2Var.z();
            e3.j.a aVar = e3.j.f9616b;
            if (!e3.j.k(iZ, aVar.g()) && !e3.j.k(x2Var.z(), aVar.f()) && !e3.j.k(x2Var.z(), aVar.c())) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int m(int i10) {
        e3.j.a aVar = e3.j.f9616b;
        if (e3.j.k(i10, aVar.d())) {
            return 3;
        }
        if (e3.j.k(i10, aVar.e())) {
            return 4;
        }
        if (e3.j.k(i10, aVar.a())) {
            return 2;
        }
        return (!e3.j.k(i10, aVar.f()) && e3.j.k(i10, aVar.b())) ? 1 : 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int n(int i10) {
        e3.f.b.a aVar = e3.f.b.f9576a;
        if (e3.f.b.e(i10, aVar.c())) {
            return 0;
        }
        if (e3.f.b.e(i10, aVar.b())) {
            return 1;
        }
        return e3.f.b.e(i10, aVar.a()) ? 2 : 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int o(int i10) {
        e3.e.a aVar = e3.e.f9565b;
        if (e3.e.g(i10, aVar.a())) {
            return Build.VERSION.SDK_INT <= 32 ? 2 : 4;
        }
        e3.e.g(i10, aVar.b());
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int p(int i10) {
        e3.f.c.a aVar = e3.f.c.f9581a;
        if (e3.f.c.f(i10, aVar.a())) {
            return 0;
        }
        if (e3.f.c.f(i10, aVar.b())) {
            return 1;
        }
        if (e3.f.c.f(i10, aVar.c())) {
            return 2;
        }
        return e3.f.c.f(i10, aVar.d()) ? 3 : 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int q(int i10) {
        e3.f.d.a aVar = e3.f.d.f9587a;
        return (!e3.f.d.d(i10, aVar.a()) && e3.f.d.d(i10, aVar.b())) ? 1 : 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int r(int i10) {
        m2.a aVar = m2.f19236a;
        return (!m2.d(i10, aVar.a()) && m2.d(i10, aVar.b())) ? 1 : 0;
    }
}
