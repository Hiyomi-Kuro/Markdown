package x2;

import android.graphics.Typeface;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class e0 implements b0 {
    private final Typeface c(String str, s sVar, int i10) {
        if (q.f(i10, q.f23066b.b()) && m9.t.a(sVar, s.f23076q.c()) && (str == null || str.length() == 0)) {
            return Typeface.DEFAULT;
        }
        int iC = d.c(sVar, i10);
        return (str == null || str.length() == 0) ? Typeface.defaultFromStyle(iC) : Typeface.create(str, iC);
    }

    private final Typeface d(String str, s sVar, int i10) {
        if (str.length() == 0) {
            return null;
        }
        Typeface typefaceC = c(str, sVar, i10);
        if (m9.t.a(typefaceC, Typeface.create(Typeface.DEFAULT, d.c(sVar, i10))) || m9.t.a(typefaceC, c(null, sVar, i10))) {
            return null;
        }
        return typefaceC;
    }

    @Override // x2.b0
    public Typeface a(w wVar, s sVar, int i10) {
        Typeface typefaceD = d(f0.b(wVar.c(), sVar), sVar, i10);
        return typefaceD == null ? c(wVar.c(), sVar, i10) : typefaceD;
    }

    @Override // x2.b0
    public Typeface b(s sVar, int i10) {
        return c(null, sVar, i10);
    }
}
