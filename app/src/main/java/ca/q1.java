package ca;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class q1 {
    public /* synthetic */ q1(m9.k kVar) {
        this();
    }

    public abstract boolean a(gb.f fVar);

    public final q1 b(l9.l lVar) {
        m9.t.e(lVar, "transform");
        if (this instanceof a0) {
            a0 a0Var = (a0) this;
            return new a0(a0Var.c(), (cc.j) lVar.m(a0Var.d()));
        }
        if (!(this instanceof i0)) {
            throw new y8.t();
        }
        List<y8.v> listC = ((i0) this).c();
        ArrayList arrayList = new ArrayList(z8.u.w(listC, 10));
        for (y8.v vVar : listC) {
            arrayList.add(y8.c0.a((gb.f) vVar.a(), lVar.m((cc.j) vVar.b())));
        }
        return new i0(arrayList);
    }

    private q1() {
    }
}
