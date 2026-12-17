package gb;

import lc.n;
import m9.t;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g f10929a = new g();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final n f10930b = new n("[^\\p{L}\\p{Digit}]");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f10931c = "$context_receiver";

    private g() {
    }

    public static final f a(int i10) {
        f fVarL = f.l(f10931c + '_' + i10);
        t.d(fVarL, "identifier(...)");
        return fVarL;
    }

    public static final String b(String str) {
        t.e(str, "name");
        return f10930b.e(str, "_");
    }
}
