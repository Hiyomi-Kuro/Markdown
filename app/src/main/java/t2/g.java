package t2;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final e f19181a = new e("", null, 2, null);

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a implements Comparator {
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return b9.a.d(Integer.valueOf(((e.d) obj).h()), Integer.valueOf(((e.d) obj2).h()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List e(List list, List list2) {
        if (list.isEmpty() && list2.isEmpty()) {
            return null;
        }
        if (list2.isEmpty()) {
            return list;
        }
        if (list.isEmpty()) {
            return list2;
        }
        ArrayList arrayList = new ArrayList(list.size() + list2.size());
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            arrayList.add((e.d) list.get(i10));
        }
        int size2 = list2.size();
        for (int i11 = 0; i11 < size2; i11++) {
            arrayList.add((e.d) list2.get(i11));
        }
        return arrayList;
    }

    public static final e f() {
        return f19181a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List g(List list, int i10, int i11) {
        if (!(i10 <= i11)) {
            __nativeprobe.T2ErrorBridge.illegalArgument("start (" + i10 + ") should be less than or equal to end (" + i11 + ')');
        }
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i12 = 0; i12 < size; i12++) {
            e.d dVar = (e.d) list.get(i12);
            if (j(i10, i11, dVar.h(), dVar.f())) {
                arrayList.add(new e.d(dVar.g(), Math.max(i10, dVar.h()) - i10, Math.min(i11, dVar.f()) - i10, dVar.i()));
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return arrayList;
    }

    private static final List h(e eVar, int i10, int i11, l9.l lVar) {
        List listB;
        if (i10 == i11 || (listB = eVar.b()) == null) {
            return null;
        }
        if (i10 != 0 || i11 < eVar.h().length()) {
            ArrayList arrayList = new ArrayList(listB.size());
            int size = listB.size();
            for (int i12 = 0; i12 < size; i12++) {
                e.d dVar = (e.d) listB.get(i12);
                if ((lVar != null ? ((Boolean) lVar.m(dVar.g())).booleanValue() : true) && j(i10, i11, dVar.h(), dVar.f())) {
                    arrayList.add(new e.d((e.a) dVar.g(), s9.g.l(dVar.h(), i10, i11) - i10, s9.g.l(dVar.f(), i10, i11) - i10, dVar.i()));
                }
            }
            return arrayList;
        }
        if (lVar == null) {
            return listB;
        }
        ArrayList arrayList2 = new ArrayList(listB.size());
        int size2 = listB.size();
        for (int i13 = 0; i13 < size2; i13++) {
            Object obj = listB.get(i13);
            if (((Boolean) lVar.m(((e.d) obj).g())).booleanValue()) {
                arrayList2.add(obj);
            }
        }
        return arrayList2;
    }

    static /* synthetic */ List i(e eVar, int i10, int i11, l9.l lVar, int i12, Object obj) {
        if ((i12 & 4) != 0) {
            lVar = null;
        }
        return h(eVar, i10, i11, lVar);
    }

    public static final boolean j(int i10, int i11, int i12, int i13) {
        return ((i10 < i13) & (i12 < i11)) | (((i10 == i11) | (i12 == i13)) & (i10 == i12));
    }

    public static final List k(e eVar, c0 c0Var) {
        List listL;
        List listE = eVar.e();
        if (listE == null || (listL = z8.u.C0(listE, new a())) == null) {
            listL = z8.u.l();
        }
        ArrayList arrayList = new ArrayList();
        z8.m mVar = new z8.m();
        int size = listL.size();
        int iF = 0;
        for (int i10 = 0; i10 < size; i10++) {
            e.d dVar = (e.d) listL.get(i10);
            e.d dVarE = e.d.e(dVar, c0Var.l((c0) dVar.g()), 0, 0, null, 14, null);
            while (iF < dVarE.h() && !mVar.isEmpty()) {
                e.d dVar2 = (e.d) mVar.last();
                if (dVarE.h() < dVar2.f()) {
                    arrayList.add(new e.d(dVar2.g(), iF, dVarE.h()));
                    iF = dVarE.h();
                } else {
                    arrayList.add(new e.d(dVar2.g(), iF, dVar2.f()));
                    iF = dVar2.f();
                    while (!mVar.isEmpty() && iF == ((e.d) mVar.last()).f()) {
                        mVar.removeLast();
                    }
                }
            }
            if (iF < dVarE.h()) {
                arrayList.add(new e.d(c0Var, iF, dVarE.h()));
                iF = dVarE.h();
            }
            e.d dVar3 = (e.d) mVar.t();
            if (dVar3 == null) {
                mVar.add(new e.d(dVarE.g(), dVarE.h(), dVarE.f()));
            } else if (dVar3.h() == dVarE.h() && dVar3.f() == dVarE.f()) {
                mVar.removeLast();
                mVar.add(new e.d(((c0) dVar3.g()).l((c0) dVarE.g()), dVarE.h(), dVarE.f()));
            } else if (dVar3.h() == dVar3.f()) {
                arrayList.add(new e.d(dVar3.g(), dVar3.h(), dVar3.f()));
                mVar.removeLast();
                mVar.add(new e.d(dVarE.g(), dVarE.h(), dVarE.f()));
            } else {
                if (dVar3.f() < dVarE.f()) {
                    throw new IllegalArgumentException();
                }
                mVar.add(new e.d(((c0) dVar3.g()).l((c0) dVarE.g()), dVarE.h(), dVarE.f()));
            }
        }
        while (iF <= eVar.h().length() && !mVar.isEmpty()) {
            e.d dVar4 = (e.d) mVar.last();
            arrayList.add(new e.d(dVar4.g(), iF, dVar4.f()));
            iF = dVar4.f();
            while (!mVar.isEmpty() && iF == ((e.d) mVar.last()).f()) {
                mVar.removeLast();
            }
        }
        if (iF < eVar.h().length()) {
            arrayList.add(new e.d(c0Var, iF, eVar.h().length()));
        }
        if (arrayList.isEmpty()) {
            arrayList.add(new e.d(c0Var, 0, 0));
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final e l(e eVar, int i10, int i11) {
        String strSubstring;
        if (i10 != i11) {
            strSubstring = eVar.h().substring(i10, i11);
            m9.t.d(strSubstring, "substring(...)");
        } else {
            strSubstring = "";
        }
        List listH = h(eVar, i10, i11, new l9.l() { // from class: t2.f
            @Override // l9.l
            public final Object m(Object obj) {
                return Boolean.valueOf(g.m((e.a) obj));
            }
        });
        if (listH == null) {
            listH = z8.u.l();
        }
        return new e(strSubstring, listH);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean m(e.a aVar) {
        return !(aVar instanceof c0);
    }
}
