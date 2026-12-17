package a5;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class t extends y4.k {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f696d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private __NativeAlias_x0_0e8c43 f697e;

    public t() {
        super(0, false, 3, null);
        this.f696d = f3.l.f10001b.a();
        this.f697e = __NativeAlias_x0_0e8c43.b.f731a;
    }

    @Override // y4.i
    public y4.p a() {
        y4.p pVarA;
        y4.i iVar = (y4.i) z8.u.z0(e());
        return (iVar == null || (pVarA = iVar.a()) == null) ? h5.s.b(y4.p.f23596a) : pVarA;
    }

    @Override // y4.i
    public y4.i b() {
        t tVar = new t();
        tVar.f696d = this.f696d;
        tVar.f697e = this.f697e;
        List listE = tVar.e();
        List listE2 = e();
        ArrayList arrayList = new ArrayList(z8.u.w(listE2, 10));
        Iterator it = listE2.iterator();
        while (it.hasNext()) {
            arrayList.add(((y4.i) it.next()).b());
        }
        listE.addAll(arrayList);
        return tVar;
    }

    @Override // y4.i
    public void c(y4.p pVar) {
        throw new IllegalAccessError("You cannot set the modifier of an EmittableSizeBox");
    }

    public final long i() {
        return this.f696d;
    }

    public final __NativeAlias_x0_0e8c43 j() {
        return this.f697e;
    }

    public final void k(long j10) {
        this.f696d = j10;
    }

    public final void l(__NativeAlias_x0_0e8c43 x0Var) {
        this.f697e = x0Var;
    }

    public String toString() {
        return "EmittableSizeBox(size=" + ((Object) f3.l.j(this.f696d)) + ", sizeMode=" + this.f697e + ", children=[\n" + d() + "\n])";
    }
}
