package x2;

import android.graphics.Typeface;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b0 f23091a = f0.a();

    public k0 a(h0 h0Var, y yVar, l9.l lVar, l9.l lVar2) {
        Typeface typefaceB;
        h hVarC = h0Var.c();
        if (hVarC == null || (hVarC instanceof f)) {
            typefaceB = this.f23091a.b(h0Var.e(), h0Var.d());
        } else {
            if (!(hVarC instanceof w)) {
                return null;
            }
            typefaceB = this.f23091a.a((w) h0Var.c(), h0Var.e(), h0Var.d());
        }
        return new k0.a(typefaceB, false, 2, null);
    }
}
