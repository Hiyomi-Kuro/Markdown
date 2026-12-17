package e1;

import m9.k;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f9530a;

    public b(int i10) {
        this.f9530a = i10;
    }

    public final int a() {
        return this.f9530a;
    }

    public final void b(int i10) {
        this.f9530a += i10;
    }

    public final void c(int i10) {
        this.f9530a = i10;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b) && this.f9530a == ((b) obj).f9530a;
    }

    public int hashCode() {
        return this.f9530a;
    }

    public String toString() {
        return "DeltaCounter(count=" + this.f9530a + ')';
    }

    public /* synthetic */ b(int i10, int i11, k kVar) {
        this((i11 & 1) != 0 ? 0 : i10);
    }
}
