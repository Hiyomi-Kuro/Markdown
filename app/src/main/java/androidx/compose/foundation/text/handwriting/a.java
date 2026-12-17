package androidx.compose.foundation.text.handwriting;

import d0.t3;
import d2.z;
import f3.i;
import j2.l2;
import j2.t;
import k1.n;
import l0.b;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final float f2244a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float f2245b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final t f2246c;

    static {
        float fM = i.m(40);
        f2244a = fM;
        float fM2 = i.m(10);
        f2245b = fM2;
        f2246c = l2.a(fM2, fM, fM2, fM);
    }

    public static final t a() {
        return f2246c;
    }

    public static final n b(n nVar, boolean z10, boolean z11, l9.a aVar) {
        if (!z10 || !b.a()) {
            return nVar;
        }
        if (z11) {
            nVar = z.c(nVar, t3.a(), false, f2246c);
        }
        return nVar.e(new StylusHandwritingElement(aVar));
    }
}
