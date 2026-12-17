package m9;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class v implements o, Serializable {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final int f14431p;

    public v(int i10) {
        this.f14431p = i10;
    }

    @Override // m9.o
    public int e() {
        return this.f14431p;
    }

    public String toString() {
        String strJ = p0.j(this);
        t.d(strJ, "renderLambdaToString(...)");
        return strJ;
    }
}
