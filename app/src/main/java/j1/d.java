package j1;

import c.j0;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class d {
    /* JADX WARN: Code duplicated, block: B:13:0x0034 A[PHI: r9
  0x0034: PHI (r9v1 java.lang.String) = (r9v0 java.lang.String), (r9v14 java.lang.String) binds: [B:5:0x0021, B:10:0x002d] A[DONT_GENERATE, DONT_INLINE]] */
    public static final void a(StringBuilder sb2, List list) {
        List listC = z8.u.c();
        List listN = z8.u.N(list);
        int size = listN.size();
        String str = null;
        String str2 = null;
        for (int i10 = 0; i10 < size; i10++) {
            c cVar = (c) listN.get(i10);
            w wVarD = cVar.d();
            String strA = wVarD.a();
            if (strA != null) {
                str = strA;
            } else {
                strA = wVarD.e() ? "<lambda>" : null;
                if (strA != null) {
                    str = strA;
                } else if (str == null) {
                    str = "<unknown function>";
                }
            }
            String strD = wVarD.d();
            if (strD != null) {
                str2 = strD;
            } else if (str2 == null) {
                str2 = "<unknown file>";
            }
            List listB = wVarD.b();
            String str3 = str + '(' + str2 + ':' + ((cVar.c() == null || cVar.c().intValue() >= listB.size()) ? "<unknown line>" : String.valueOf(((p) listB.get(cVar.c().intValue())).a())) + ')';
            m9.t.d(str3, "toString(...)");
            if (!wVarD.e()) {
            }
            if (!m9.t.a(wVarD.a(), "rememberCompositionContext") || !m9.t.a(wVarD.c(), "9igjgp")) {
                listC.add(str3);
            }
        }
        List listN2 = z8.u.N(z8.u.a(listC));
        int size2 = listN2.size();
        for (int i11 = 0; i11 < size2; i11++) {
            sb2.append("\tat " + ((String) listN2.get(i11)));
            m9.t.d(sb2, "append(...)");
            sb2.append('\n');
            m9.t.d(sb2, "append(...)");
        }
    }

    public static final Throwable b(Throwable th, l9.a aVar) {
        c(th, aVar);
        return th;
    }

    public static final boolean c(Throwable th, l9.a aVar) {
        Throwable mVar;
        List listB = y8.g.b(th);
        boolean z10 = false;
        if (!j0.a(listB) || !listB.isEmpty()) {
            Iterator it = listB.iterator();
            while (it.hasNext()) {
                if (((Throwable) it.next()) instanceof m) {
                    return false;
                }
            }
        }
        try {
            List list = (List) aVar.b();
            boolean zIsEmpty = list.isEmpty();
            z10 = !zIsEmpty;
            mVar = !zIsEmpty ? new m(list) : null;
        } catch (Throwable th2) {
            mVar = th2;
        }
        if (mVar != null) {
            y8.g.a(th, mVar);
        }
        return z10;
    }
}
