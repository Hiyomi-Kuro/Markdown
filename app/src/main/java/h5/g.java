package h5;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class g extends y4.k {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private y4.p f11596d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private a f11597e;

    public g() {
        super(0, false, 3, null);
        this.f11596d = y4.p.f23596a;
        this.f11597e = a.f11544c.f();
    }

    @Override // y4.i
    public y4.p a() {
        return this.f11596d;
    }

    @Override // y4.i
    public y4.i b() {
        g gVar = new g();
        gVar.c(a());
        gVar.f11597e = this.f11597e;
        List listE = gVar.e();
        List listE2 = e();
        ArrayList arrayList = new ArrayList(z8.u.w(listE2, 10));
        Iterator it = listE2.iterator();
        while (it.hasNext()) {
            arrayList.add(((y4.i) it.next()).b());
        }
        listE.addAll(arrayList);
        return gVar;
    }

    @Override // y4.i
    public void c(y4.p pVar) {
        this.f11596d = pVar;
    }

    public final a i() {
        return this.f11597e;
    }

    public final void j(a aVar) {
        this.f11597e = aVar;
    }

    public String toString() {
        return "EmittableBox(modifier=" + a() + ", contentAlignment=" + this.f11597e + "children=[\n" + d() + "\n])";
    }
}
