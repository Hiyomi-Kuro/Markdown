package x2;

import android.graphics.Typeface;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class d0 implements b0 {
    private final Typeface c(String str, s sVar, int i10) {
        q.a aVar = q.f23066b;
        if (q.f(i10, aVar.b()) && m9.t.a(sVar, s.f23076q.c()) && (str == null || str.length() == 0)) {
            return Typeface.DEFAULT;
        }
        return Typeface.create(str == null ? Typeface.DEFAULT : Typeface.create(str, 0), sVar.l(), q.f(i10, aVar.a()));
    }

    @Override // x2.b0
    public Typeface a(w wVar, s sVar, int i10) {
        return c(wVar.c(), sVar, i10);
    }

    @Override // x2.b0
    public Typeface b(s sVar, int i10) {
        return c(null, sVar, i10);
    }
}
