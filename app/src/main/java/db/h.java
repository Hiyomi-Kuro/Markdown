package db;

import bb.r;
import bb.u;
import java.util.ArrayList;
import java.util.List;
import m9.t;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f9449a;

    public h(u uVar) {
        t.e(uVar, "typeTable");
        List listA = uVar.A();
        if (uVar.B()) {
            int iX = uVar.x();
            List listA2 = uVar.A();
            t.d(listA2, "getTypeList(...)");
            ArrayList arrayList = new ArrayList(z8.u.w(listA2, 10));
            int i10 = 0;
            for (Object obj : listA2) {
                int i11 = i10 + 1;
                if (i10 < 0) {
                    z8.u.v();
                }
                r rVarR = (r) obj;
                if (i10 >= iX) {
                    rVarR = rVarR.A0().H(true).r();
                }
                arrayList.add(rVarR);
                i10 = i11;
            }
            listA = arrayList;
        }
        t.d(listA, "run(...)");
        this.f9449a = listA;
    }

    public final r a(int i10) {
        return (r) this.f9449a.get(i10);
    }
}
