package cd;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class r0 implements ad.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final r0 f7337a = new r0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ad.l f7338b = ad.m.d.f1028a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f7339c = "kotlin.Nothing";

    private r0() {
    }

    private final Void a() {
        throw new IllegalStateException("Descriptor for type `kotlin.Nothing` does not have elements");
    }

    public boolean equals(Object obj) {
        return this == obj;
    }

    @Override // ad.f
    public /* synthetic */ List getAnnotations() {
        return ad.e.a(this);
    }

    public int hashCode() {
        return n().hashCode() + (k().hashCode() * 31);
    }

    @Override // ad.f
    public ad.l k() {
        return f7338b;
    }

    @Override // ad.f
    public /* synthetic */ boolean m() {
        return ad.e.b(this);
    }

    @Override // ad.f
    public String n() {
        return f7339c;
    }

    @Override // ad.f
    public /* synthetic */ boolean o() {
        return ad.e.c(this);
    }

    @Override // ad.f
    public int p(String str) {
        m9.t.e(str, "name");
        a();
        throw new y8.k();
    }

    @Override // ad.f
    public int q() {
        return 0;
    }

    @Override // ad.f
    public String r(int i10) {
        a();
        throw new y8.k();
    }

    @Override // ad.f
    public List s(int i10) {
        a();
        throw new y8.k();
    }

    @Override // ad.f
    public ad.f t(int i10) {
        a();
        throw new y8.k();
    }

    public String toString() {
        return "NothingSerialDescriptor";
    }

    @Override // ad.f
    public boolean u(int i10) {
        a();
        throw new y8.k();
    }
}
