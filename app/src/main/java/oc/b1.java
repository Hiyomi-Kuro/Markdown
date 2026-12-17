package oc;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
final class b1 implements l1 {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final boolean f14946p;

    public b1(boolean z10) {
        this.f14946p = z10;
    }

    @Override // oc.l1
    public boolean b() {
        return this.f14946p;
    }

    @Override // oc.l1
    public c2 d() {
        return null;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Empty{");
        sb2.append(b() ? "Active" : "New");
        sb2.append('}');
        return sb2.toString();
    }
}
