package b3;

import java.util.List;
import java.util.Locale;
import t2.f0;
import t2.h0;
import t2.__NativeAlias_x2_2a5bd0;
import t2.z;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class f {
    public static final z a(String str, __NativeAlias_x2_2a5bd0 x2Var, List list, List list2, f3.e eVar, x2.h.b bVar) {
        return new e(str, x2Var, list, list2, bVar, eVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean c(__NativeAlias_x2_2a5bd0 x2Var) {
        f0 f0VarA;
        h0 h0VarW = x2Var.w();
        t2.i iVarD = (h0VarW == null || (f0VarA = h0VarW.a()) == null) ? null : t2.i.d(f0VarA.b());
        return !(iVarD == null ? false : t2.i.g(iVarD.j(), t2.i.f19198b.c()));
    }

    public static final int d(int i10, a3.i iVar) {
        Locale localeA;
        e3.l.a aVar = e3.l.f9630b;
        if (e3.l.j(i10, aVar.b())) {
            return 2;
        }
        if (e3.l.j(i10, aVar.c())) {
            return 3;
        }
        if (e3.l.j(i10, aVar.d())) {
            return 0;
        }
        if (e3.l.j(i10, aVar.e())) {
            return 1;
        }
        if (!e3.l.j(i10, aVar.a()) && !e3.l.j(i10, aVar.f())) {
            throw new IllegalStateException("Invalid TextDirection.");
        }
        if (iVar == null || (localeA = iVar.j(0).a()) == null) {
            localeA = Locale.getDefault();
        }
        int iA = d4.p.a(localeA);
        return (iA == 0 || iA != 1) ? 2 : 3;
    }
}
