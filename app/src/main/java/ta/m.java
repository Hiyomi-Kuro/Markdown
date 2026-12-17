package ta;

import ca.l1;
import java.util.Map;
import m9.t;
import ua.b1;
import xa.y;
import xa.z;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class m implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final k f19528a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ca.m f19529b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f19530c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map f19531d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final xb.h f19532e;

    public m(k kVar, ca.m mVar, z zVar, int i10) {
        t.e(kVar, "c");
        t.e(mVar, "containingDeclaration");
        t.e(zVar, "typeParameterOwner");
        this.f19528a = kVar;
        this.f19529b = mVar;
        this.f19530c = i10;
        this.f19531d = ic.a.d(zVar.getTypeParameters());
        this.f19532e = kVar.e().a(new l(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final b1 c(m mVar, y yVar) {
        t.e(yVar, "typeParameter");
        Integer num = (Integer) mVar.f19531d.get(yVar);
        if (num == null) {
            return null;
        }
        return new b1(c.k(c.d(mVar.f19528a, mVar), mVar.f19529b.getAnnotations()), yVar, mVar.f19530c + num.intValue(), mVar.f19529b);
    }

    @Override // ta.p
    public l1 a(y yVar) {
        t.e(yVar, "javaTypeParameter");
        b1 b1Var = (b1) this.f19532e.m(yVar);
        return b1Var != null ? b1Var : this.f19528a.f().a(yVar);
    }
}
