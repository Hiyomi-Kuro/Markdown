package x0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class x3 implements z4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final x3 f22969a = new x3();

    private x3() {
    }

    @Override // x0.z4
    public boolean a(Object obj, Object obj2) {
        return obj == obj2;
    }

    @Override // x0.z4
    public /* synthetic */ Object b(Object obj, Object obj2, Object obj3) {
        return y4.a(this, obj, obj2, obj3);
    }

    public String toString() {
        return "ReferentialEqualityPolicy";
    }
}
