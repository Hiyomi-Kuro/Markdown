package k2;

import androidx.appcompat.app.g0;
import g4.k0;
import java.util.ArrayList;
import java.util.List;
import m9.v;
import q1.e;
import q2.k;
import q2.l;
import q2.r;
import q2.w;
import z8.u;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: k2.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class C0243a extends v implements l9.a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final C0243a f13201q = new C0243a();

        C0243a() {
            super(0);
        }

        @Override // l9.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean b() {
            return Boolean.FALSE;
        }
    }

    private static final boolean a(List list) {
        List listL;
        long jT;
        if (list.size() < 2) {
            return true;
        }
        if (list.size() <= 1) {
            listL = u.l();
        } else {
            ArrayList arrayList = new ArrayList();
            Object obj = list.get(0);
            int iN = u.n(list);
            int i10 = 0;
            while (i10 < iN) {
                i10++;
                Object obj2 = list.get(i10);
                r rVar = (r) obj2;
                r rVar2 = (r) obj;
                arrayList.add(e.d(e.e((((long) Float.floatToRawIntBits(Math.abs(Float.intBitsToFloat((int) (rVar2.k().g() >> 32)) - Float.intBitsToFloat((int) (rVar.k().g() >> 32))))) << 32) | (((long) Float.floatToRawIntBits(Math.abs(Float.intBitsToFloat((int) (rVar2.k().g() & 4294967295L)) - Float.intBitsToFloat((int) (rVar.k().g() & 4294967295L))))) & 4294967295L))));
                obj = obj2;
            }
            listL = arrayList;
        }
        if (listL.size() == 1) {
            jT = ((e) u.b0(listL)).t();
        } else {
            if (listL.isEmpty()) {
                h3.a.f("Empty collection can't be reduced.");
            }
            Object objB0 = u.b0(listL);
            int iN2 = u.n(listL);
            if (1 <= iN2) {
                int i11 = 1;
                while (true) {
                    objB0 = e.d(e.q(((e) objB0).t(), ((e) listL.get(i11)).t()));
                    if (i11 == iN2) {
                        break;
                    }
                    i11++;
                }
            }
            jT = ((e) objB0).t();
        }
        return Float.intBitsToFloat((int) (4294967295L & jT)) < Float.intBitsToFloat((int) (jT >> 32));
    }

    public static final boolean b(r rVar) {
        k kVarP = rVar.p();
        w wVar = w.f16720a;
        return (l.a(kVarP, wVar.a()) == null && l.a(rVar.p(), wVar.C()) == null) ? false : true;
    }

    public static final void c(r rVar, k0 k0Var) {
        k kVarP = rVar.p();
        w wVar = w.f16720a;
        g0.a(l.a(kVarP, wVar.a()));
        ArrayList arrayList = new ArrayList();
        if (l.a(rVar.p(), wVar.C()) != null) {
            List listV = rVar.v();
            int size = listV.size();
            for (int i10 = 0; i10 < size; i10++) {
                r rVar2 = (r) listV.get(i10);
                if (rVar2.p().j(w.f16720a.D())) {
                    arrayList.add(rVar2);
                }
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        boolean zA = a(arrayList);
        k0Var.o0(k0.e.a(zA ? 1 : arrayList.size(), zA ? arrayList.size() : 1, false, 0));
    }

    public static final void d(r rVar, k0 k0Var) {
        k kVarP = rVar.p();
        w wVar = w.f16720a;
        g0.a(l.a(kVarP, wVar.b()));
        r rVarT = rVar.t();
        if (rVarT == null || l.a(rVarT.p(), wVar.C()) == null) {
            return;
        }
        g0.a(l.a(rVarT.p(), wVar.a()));
        if (rVar.p().j(wVar.D())) {
            ArrayList arrayList = new ArrayList();
            List listV = rVarT.v();
            int size = listV.size();
            int i10 = 0;
            for (int i11 = 0; i11 < size; i11++) {
                r rVar2 = (r) listV.get(i11);
                if (rVar2.p().j(w.f16720a.D())) {
                    arrayList.add(rVar2);
                    if (rVar2.s().A0() < rVar.s().A0()) {
                        i10++;
                    }
                }
            }
            if (arrayList.isEmpty()) {
                return;
            }
            boolean zA = a(arrayList);
            k0.f fVarA = k0.f.a(zA ? 0 : i10, 1, zA ? i10 : 0, 1, false, ((Boolean) rVar.p().t(w.f16720a.D(), C0243a.f13201q)).booleanValue());
            if (fVarA != null) {
                k0Var.p0(fVarA);
            }
        }
    }
}
