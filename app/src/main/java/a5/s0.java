package a5;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class s0 extends y4.k {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f694d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private y4.p f695e;

    public s0(int i10) {
        super(i10, false, 2, null);
        this.f694d = i10;
        this.f695e = y4.p.f23596a;
    }

    @Override // y4.i
    public y4.p a() {
        return this.f695e;
    }

    @Override // y4.i
    public y4.i b() {
        s0 s0Var = new s0(this.f694d);
        s0Var.c(a());
        List listE = s0Var.e();
        List listE2 = e();
        ArrayList arrayList = new ArrayList(z8.u.w(listE2, 10));
        Iterator it = listE2.iterator();
        while (it.hasNext()) {
            arrayList.add(((y4.i) it.next()).b());
        }
        listE.addAll(arrayList);
        return s0Var;
    }

    @Override // y4.i
    public void c(y4.p pVar) {
        this.f695e = pVar;
    }

    public String toString() {
        return "RemoteViewsRoot(modifier=" + a() + ", children=[\n" + d() + "\n])";
    }
}
