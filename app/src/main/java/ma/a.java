package ma;

import m9.t;
import t9.i;
import t9.k;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final i f14435a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final d f14436b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f14437c;

    public a(i iVar, d dVar) {
        t.e(iVar, "flags");
        t.e(dVar, "flag");
        this.f14435a = iVar;
        this.f14436b = dVar;
        if (dVar.a() == 1 && dVar.c() == 1) {
            this.f14437c = 1 << dVar.b();
            return;
        }
        throw new IllegalArgumentException(("BooleanFlagDelegate can work only with boolean flags (bitWidth = 1 and value = 1), but " + dVar + " was passed").toString());
    }

    public final boolean a(Object obj, k kVar) {
        t.e(kVar, "property");
        return this.f14436b.d(((Number) this.f14435a.get(obj)).intValue());
    }

    public final void b(Object obj, k kVar, boolean z10) {
        t.e(kVar, "property");
        int iIntValue = ((Number) this.f14435a.get(obj)).intValue();
        this.f14435a.t(obj, Integer.valueOf(z10 ? iIntValue | this.f14437c : iIntValue & (~this.f14437c)));
    }
}
