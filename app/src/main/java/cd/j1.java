package cd;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class j1 extends p {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ad.f f7302b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j1(yc.b bVar) {
        super(bVar, null);
        m9.t.e(bVar, "primitiveSerializer");
        this.f7302b = new i1(bVar.a());
    }

    @Override // cd.p, yc.b, yc.j, yc.a
    public final ad.f a() {
        return this.f7302b;
    }

    @Override // cd.p, yc.j
    public final void d(bd.j jVar, Object obj) {
        m9.t.e(jVar, "encoder");
        int iJ = j(obj);
        ad.f fVar = this.f7302b;
        bd.f fVarP = jVar.p(fVar, iJ);
        z(fVarP, obj, iJ);
        fVarP.a(fVar);
    }

    @Override // cd.a, yc.a
    public final Object e(bd.h hVar) {
        m9.t.e(hVar, "decoder");
        return k(hVar, null);
    }

    @Override // cd.a
    protected final Iterator i(Object obj) {
        throw new IllegalStateException("This method lead to boxing and must not be used, use writeContents instead");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // cd.a
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public final h1 f() {
        return (h1) p(w());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    protected final int u(h1 h1Var) {
        m9.t.e(h1Var, "<this>");
        return h1Var.d();
    }

    @Override
    public int g(Object value) {
        return u((h1) value);
    }


    /* JADX INFO: Access modifiers changed from: protected */
    protected final void v(h1 h1Var, int i10) {
        m9.t.e(h1Var, "<this>");
        h1Var.b(i10);
    }

    @Override
    public void h(Object value, int index) {
        v((h1) value, index);
    }


    @Override
    public void s(Object value, int index, Object element) {
        x((h1) value, index, element);
    }

    protected abstract Object w();

    /* JADX INFO: Access modifiers changed from: protected */
    protected final void x(h1 h1Var, int i10, Object obj) {
        m9.t.e(h1Var, "<this>");
        throw new IllegalStateException("This method lead to boxing and must not be used, use Builder.append instead");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    protected final Object y(h1 h1Var) {
        m9.t.e(h1Var, "<this>");
        return h1Var.a();
    }

    @Override
    public Object q(Object value) {
        return y((h1) value);
    }

    protected abstract void z(bd.f fVar, Object obj, int i10);
}
