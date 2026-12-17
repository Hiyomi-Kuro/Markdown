package h5;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class i extends y4.k {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private y4.p f11601d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f11602e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f11603f;

    public i() {
        super(0, false, 3, null);
        this.f11601d = y4.p.f23596a;
        a.C0201a c0201a = a.f11544c;
        this.f11602e = c0201a.d();
        this.f11603f = c0201a.e();
    }

    @Override // y4.i
    public y4.p a() {
        return this.f11601d;
    }

    @Override // y4.i
    public y4.i b() {
        i iVar = new i();
        iVar.c(a());
        iVar.f11602e = this.f11602e;
        iVar.f11603f = this.f11603f;
        List listE = iVar.e();
        List listE2 = e();
        ArrayList arrayList = new ArrayList(z8.u.w(listE2, 10));
        Iterator it = listE2.iterator();
        while (it.hasNext()) {
            arrayList.add(((y4.i) it.next()).b());
        }
        listE.addAll(arrayList);
        return iVar;
    }

    @Override // y4.i
    public void c(y4.p pVar) {
        this.f11601d = pVar;
    }

    public final int i() {
        return this.f11602e;
    }

    public final int j() {
        return this.f11603f;
    }

    public final void k(int i10) {
        this.f11602e = i10;
    }

    public final void l(int i10) {
        this.f11603f = i10;
    }

    public String toString() {
        return "EmittableRow(modifier=" + a() + ", horizontalAlignment=" + ((Object) a.b.i(this.f11602e)) + ", verticalAlignment=" + ((Object) a.c.i(this.f11603f)) + ", children=[\n" + d() + "\n])";
    }
}
