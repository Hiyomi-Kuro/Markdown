package x4;

import m9.t;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class g extends RuntimeException {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final androidx.fragment.app.i f23112p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(androidx.fragment.app.i iVar, String str) {
        super(str);
        t.e(iVar, "fragment");
        this.f23112p = iVar;
    }

    public final androidx.fragment.app.i a() {
        return this.f23112p;
    }
}
