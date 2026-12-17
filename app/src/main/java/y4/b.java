package y4;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class b extends x0.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f23568e;

    public b(k kVar) {
        super(kVar);
        this.f23568e = kVar.f();
    }

    private final List q() {
        i iVar = (i) a();
        if (iVar instanceof k) {
            return ((k) iVar).e();
        }
        throw new IllegalStateException("Current node cannot accept children");
    }

    @Override // x0.e
    public void b(int i10, int i11) {
        o(q(), i10, i11);
    }

    @Override // x0.e
    public void h(int i10, int i11, int i12) {
        m(q(), i10, i11, i12);
    }

    @Override // x0.a
    protected void n() {
        Object objL = l();
        m9.t.c(objL, "null cannot be cast to non-null type androidx.glance.EmittableWithChildren");
        ((k) objL).e().clear();
    }


    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public void c(int i10, Object value) { c(i10, (i) value); }

    public void c(int i10, i iVar) {
    }


    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public void j(int i10, Object value) { j(i10, (i) value); }

    public void j(int i10, i iVar) {
        Object objA = a();
        m9.t.c(objA, "null cannot be cast to non-null type androidx.glance.EmittableWithChildren");
        k kVar = (k) objA;
        if (kVar.f() > 0) {
            if (iVar instanceof k) {
                k kVar2 = (k) iVar;
                kVar2.h(kVar2.g() ? this.f23568e : kVar.f() - 1);
            }
            q().add(i10, iVar);
            return;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Too many embedded views for the current surface. The maximum depth is: ");
        Object objL = l();
        m9.t.c(objL, "null cannot be cast to non-null type androidx.glance.EmittableWithChildren");
        sb2.append(((k) objL).f());
        throw new IllegalArgumentException(sb2.toString().toString());
    }
}
