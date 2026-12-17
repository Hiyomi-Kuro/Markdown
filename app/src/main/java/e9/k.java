package e9;

import m9.o;
import m9.p0;
import m9.t;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class k extends j implements o {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final int f9701q;

    public k(int i10, c9.e eVar) {
        super(eVar);
        this.f9701q = i10;
    }

    @Override // m9.o
    public int e() {
        return this.f9701q;
    }

    @Override // e9.a
    public String toString() {
        if (x() != null) {
            return super.toString();
        }
        String strI = p0.i(this);
        t.d(strI, "renderLambdaToString(...)");
        return strI;
    }
}
