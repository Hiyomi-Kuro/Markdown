package x2;

import x0.n5;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class l implements h.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final y f23052a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a0 f23053b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final j0 f23054c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final o f23055d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final x f23056e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final l9.l f23057f;

    public l(y yVar, a0 a0Var, j0 j0Var, o oVar, x xVar) {
        this.f23052a = yVar;
        this.f23053b = a0Var;
        this.f23054c = j0Var;
        this.f23055d = oVar;
        this.f23056e = xVar;
        this.f23057f = new l9.l() { // from class: x2.j
            @Override // l9.l
            public final Object m(Object obj) {
                return l.d(l.this, (h0) obj);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object d(l lVar, h0 h0Var) {
        return lVar.e(h0.b(h0Var, null, null, 0, 0, null, 30, null)).getValue();
    }

    private final n5 e(final h0 h0Var) {
        return this.f23054c.b(h0Var, new l9.l() { // from class: x2.k
            @Override // l9.l
            public final Object m(Object obj) {
                return l.f(l.this, h0Var, (l9.l) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final k0 f(l lVar, h0 h0Var, l9.l lVar2) {
        k0 k0VarA = lVar.f23055d.a(h0Var, lVar.f23052a, lVar2, lVar.f23057f);
        if (k0VarA != null) {
            return k0VarA;
        }
        k0 k0VarA2 = lVar.f23056e.a(h0Var, lVar.f23052a, lVar2, lVar.f23057f);
        if (k0VarA2 != null) {
            return k0VarA2;
        }
        throw new IllegalStateException("Could not load font");
    }

    @Override // x2.h.b
    public n5 a(h hVar, s sVar, int i10, int i11) {
        return e(new h0(this.f23053b.c(hVar), this.f23053b.a(sVar), this.f23053b.b(i10), this.f23053b.d(i11), this.f23052a.a(), null));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ l(y yVar, a0 a0Var, j0 j0Var, o oVar, x xVar, int i10, m9.k kVar) {
        this(yVar, (i10 & 2) != 0 ? a0.f23023a.a() : a0Var, (i10 & 4) != 0 ? m.b() : j0Var, (i10 & 8) != 0 ? new o(m.a(), null, 2, null) : oVar, (i10 & 16) != 0 ? new x() : xVar);
    }
}
