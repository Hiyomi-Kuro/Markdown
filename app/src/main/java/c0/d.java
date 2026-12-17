package c0;

import f3.i;
import m9.k;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class d implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f6938a;

    public /* synthetic */ d(float f10, k kVar) {
        this(f10);
    }

    @Override // c0.b
    public float a(long j10, f3.e eVar) {
        return eVar.R0(this.f6938a);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof d) && i.o(this.f6938a, ((d) obj).f6938a);
    }

    public int hashCode() {
        return i.p(this.f6938a);
    }

    public String toString() {
        return "CornerSize(size = " + this.f6938a + ".dp)";
    }

    private d(float f10) {
        this.f6938a = f10;
    }
}
