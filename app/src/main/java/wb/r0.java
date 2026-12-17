package wb;

import ca.g1;
import ca.j1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ub.x0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class r0 extends fa.b {
    private final bb.t A;
    private final a B;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final ub.p f22430z;

    private static xb.n validatedStorage(ub.p pVar, bb.t tVar) {
        m9.t.e(pVar, "c");
        m9.t.e(tVar, "proto");
        return pVar.h();
    }

    private static yb.m2 validatedVariance(ub.p0 factory, bb.t tVar) {
        bb.t.c variance = tVar.T();
        m9.t.d(variance, "getVariance(...)");
        return factory.d(variance);
    }

    public r0(ub.p pVar, bb.t tVar, int i10) {
        super(validatedStorage(pVar, tVar), pVar.e(), da.h.f9348e.b(), ub.m0.b(pVar.g(), tVar.N()), validatedVariance(ub.p0.f20533a, tVar), tVar.O(), i10, g1.f7161a, j1.a.f7166a);
        this.f22430z = pVar;
        this.A = tVar;
        this.B = new a(pVar.h(), new q0(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List T0(r0 r0Var) {
        return z8.u.J0(r0Var.f22430z.c().d().a(r0Var.A, r0Var.f22430z.g()));
    }

    @Override // fa.h
    protected List R0() {
        List listT = db.g.t(this.A, this.f22430z.j());
        if (listT.isEmpty()) {
            return z8.u.e(ob.e.m(this).z());
        }
        x0 x0VarI = this.f22430z.i();
        ArrayList arrayList = new ArrayList(z8.u.w(listT, 10));
        Iterator it = listT.iterator();
        while (it.hasNext()) {
            arrayList.add(x0VarI.u((bb.r) it.next()));
        }
        return arrayList;
    }

    @Override // da.b, da.a
    /* JADX INFO: renamed from: U0, reason: merged with bridge method [inline-methods] */
    public a getAnnotations() {
        return this.B;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX INFO: renamed from: V0, reason: merged with bridge method [inline-methods] */
    protected Void V0(yb.r0 r0Var) {
        m9.t.e(r0Var, "type");
        throw new IllegalStateException("There should be no cycles for deserialized type parameters, but found for: " + this);
    }

    @Override // fa.h
    public void Q0(yb.r0 r0Var) {
        V0(r0Var);
    }
}
