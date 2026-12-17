package ha;

import ia.b0;
import ia.q;
import java.util.Set;
import kotlin.text.Typography;
import lc.p;
import m9.t;
import qa.u;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class d implements u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ClassLoader f11650a;

    public d(ClassLoader classLoader) {
        t.e(classLoader, "classLoader");
        this.f11650a = classLoader;
    }

    @Override // qa.u
    public Set a(gb.c cVar) {
        t.e(cVar, "packageFqName");
        return null;
    }

    @Override // qa.u
    public xa.g b(u.a aVar) {
        t.e(aVar, "request");
        gb.b bVarA = aVar.a();
        gb.c cVarF = bVarA.f();
        String strH = p.H(bVarA.g().a(), '.', Typography.dollar, false, 4, null);
        if (!cVarF.c()) {
            strH = cVarF.a() + '.' + strH;
        }
        Class clsA = e.a(this.f11650a, strH);
        if (clsA != null) {
            return new q(clsA);
        }
        return null;
    }

    @Override // qa.u
    public xa.u c(gb.c cVar, boolean z10) {
        t.e(cVar, "fqName");
        return new b0(cVar);
    }
}
