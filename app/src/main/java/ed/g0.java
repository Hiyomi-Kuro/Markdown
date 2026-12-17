package ed;

import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import z8.x0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
class g0 extends c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final dd.a0 f9826h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final ad.f f9827i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f9828j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f9829k;

    public /* synthetic */ g0(dd.b bVar, dd.a0 a0Var, String str, ad.f fVar, int i10, m9.k kVar) {
        this(bVar, a0Var, (i10 & 4) != 0 ? null : str, (i10 & 8) != 0 ? null : fVar);
    }

    private final boolean B0(ad.f fVar, int i10) {
        boolean z10 = (d().c().j() || fVar.u(i10) || !fVar.t(i10).o()) ? false : true;
        this.f9829k = z10;
        return z10;
    }

    @Override // ed.c
    /* JADX INFO: renamed from: A0 */
    public dd.a0 w0() {
        return this.f9826h;
    }

    @Override // ed.c, bd.d
    public void a(ad.f fVar) {
        Set setJ;
        m9.t.e(fVar, "descriptor");
        if (b0.k(fVar, d()) || (fVar.k() instanceof ad.c)) {
            return;
        }
        b0.l(fVar, d());
        if (this.f9811g.o()) {
            Set setA = cd.g0.a(fVar);
            Map map = (Map) dd.e0.a(d()).a(fVar, b0.g());
            Set setKeySet = map != null ? map.keySet() : null;
            if (setKeySet == null) {
                setKeySet = x0.d();
            }
            setJ = x0.j(setA, setKeySet);
        } else {
            setJ = cd.g0.a(fVar);
        }
        for (String str : w0().keySet()) {
            if (!setJ.contains(str) && !m9.t.a(str, v0())) {
                throw z.d(-1, "Encountered an unknown key '" + str + "' at element: " + g0() + "\nUse 'ignoreUnknownKeys = true' in 'Json {}' builder or '@JsonIgnoreUnknownKeys' annotation to ignore unknown keys.\nJSON input: " + ((Object) z.i(w0().toString(), 0, 1, null)));
            }
        }
    }

    @Override // ed.c, bd.h
    public bd.d c(ad.f fVar) {
        m9.t.e(fVar, "descriptor");
        if (fVar != this.f9827i) {
            return super.c(fVar);
        }
        dd.b bVarD = d();
        dd.h hVarK0 = k0();
        String strN = this.f9827i.n();
        if (hVarK0 instanceof dd.a0) {
            return new g0(bVarD, (dd.a0) hVarK0, v0(), this.f9827i);
        }
        throw z.e(-1, "Expected " + m9.p0.b(dd.a0.class).c() + ", but had " + m9.p0.b(hVarK0.getClass()).c() + " as the serialized body of " + strN + " at element: " + g0(), hVarK0.toString());
    }

    @Override // cd.p0
    protected String d0(ad.f fVar, int i10) {
        Object next;
        m9.t.e(fVar, "descriptor");
        b0.l(fVar, d());
        String strR = fVar.r(i10);
        if (!this.f9811g.o() || w0().keySet().contains(strR)) {
            return strR;
        }
        Map mapE = b0.e(d(), fVar);
        Iterator<?> it = w0().keySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            Integer num = (Integer) mapE.get((String) next);
            if (num != null && num.intValue() == i10) {
                break;
            }
        }
        String str = (String) next;
        return str != null ? str : strR;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // ed.c
    public dd.h j0(String str) {
        m9.t.e(str, "tag");
        return (dd.h) z8.p0.j(w0(), str);
    }

    @Override // bd.d
    public int r(ad.f fVar) {
        m9.t.e(fVar, "descriptor");
        while (this.f9828j < fVar.q()) {
            int i10 = this.f9828j;
            this.f9828j = i10 + 1;
            String strX = X(fVar, i10);
            int i11 = this.f9828j - 1;
            this.f9829k = false;
            if (w0().containsKey(strX) || B0(fVar, i11)) {
                if (this.f9811g.g()) {
                    dd.b bVarD = d();
                    boolean zU = fVar.u(i11);
                    ad.f fVarT = fVar.t(i11);
                    if (!zU || fVarT.o() || !(z0(strX) instanceof dd.x)) {
                        if (m9.t.a(fVarT.k(), ad.l.b.f1024a)) {
                            if (fVarT.o() && (z0(strX) instanceof dd.x)) {
                                return i11;
                            }
                            dd.h hVarZ0 = z0(strX);
                            dd.c0 c0Var = hVarZ0 instanceof dd.c0 ? (dd.c0) hVarZ0 : null;
                            String strD = c0Var != null ? dd.i.d(c0Var) : null;
                            if (strD == null) {
                                return i11;
                            }
                            int i12 = b0.i(fVarT, bVarD, strD);
                            boolean z10 = !bVarD.c().j() && fVarT.o();
                            if (i12 != -3 || ((!zU && !z10) || B0(fVar, i11))) {
                            }
                        }
                    }
                }
                return i11;
            }
        }
        return -1;
    }

    @Override // ed.c, bd.h
    public boolean u() {
        return !this.f9829k && super.u();
    }

    public final dd.h z0(String str) {
        m9.t.e(str, "tag");
        return (dd.h) w0().get(str);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0(dd.b bVar, dd.a0 a0Var, String str, ad.f fVar) {
        super(bVar, a0Var, str, null);
        m9.t.e(bVar, "json");
        m9.t.e(a0Var, "value");
        this.f9826h = a0Var;
        this.f9827i = fVar;
    }
}
