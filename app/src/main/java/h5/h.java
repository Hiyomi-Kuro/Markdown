package h5;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class h extends y4.k {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private y4.p f11598d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f11599e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f11600f;

    public h() {
        super(0, false, 3, null);
        this.f11598d = y4.p.f23596a;
        a.C0201a c0201a = a.f11544c;
        this.f11599e = c0201a.e();
        this.f11600f = c0201a.d();
    }

    @Override // y4.i
    public y4.p a() {
        return this.f11598d;
    }

    @Override // y4.i
    public y4.i b() {
        h hVar = new h();
        hVar.c(a());
        hVar.f11599e = this.f11599e;
        hVar.f11600f = this.f11600f;
        List listE = hVar.e();
        List listE2 = e();
        ArrayList arrayList = new ArrayList(z8.u.w(listE2, 10));
        Iterator it = listE2.iterator();
        while (it.hasNext()) {
            arrayList.add(((y4.i) it.next()).b());
        }
        listE.addAll(arrayList);
        return hVar;
    }

    @Override // y4.i
    public void c(y4.p pVar) {
        this.f11598d = pVar;
    }

    public final int i() {
        return this.f11600f;
    }

    public final int j() {
        return this.f11599e;
    }

    public final void k(int i10) {
        this.f11600f = i10;
    }

    public final void l(int i10) {
        this.f11599e = i10;
    }

    public String toString() {
        return "EmittableColumn(modifier=" + a() + ", verticalAlignment=" + ((Object) a.c.i(this.f11599e)) + ", horizontalAlignment=" + ((Object) a.b.i(this.f11600f)) + ", children=[\n" + d() + "\n])";
    }
}
