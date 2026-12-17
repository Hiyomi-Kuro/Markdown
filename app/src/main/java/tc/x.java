package tc;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class x {

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class a extends m9.v implements l9.l {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ l9.l f19614q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ Object f19615r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ c9.i f19616s;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(l9.l lVar, Object obj, c9.i iVar) {
            super(1);
            this.f19614q = lVar;
            this.f19615r = obj;
            this.f19616s = iVar;
        }

        public final void a(Throwable th) {
            x.b(this.f19614q, this.f19615r, this.f19616s);
        }

        @Override // l9.l
        public /* bridge */ /* synthetic */ Object m(Object obj) {
            a((Throwable) obj);
            return y8.n0.f23721a;
        }
    }

    public static final l9.l a(l9.l lVar, Object obj, c9.i iVar) {
        return new a(lVar, obj, iVar);
    }

    public static final void b(l9.l lVar, Object obj, c9.i iVar) {
        o0 o0VarC = c(lVar, obj, null);
        if (o0VarC != null) {
            oc.h0.a(iVar, o0VarC);
        }
    }

    public static final o0 c(l9.l lVar, Object obj, o0 o0Var) {
        try {
            lVar.m(obj);
            return o0Var;
        } catch (Throwable th) {
            if (o0Var != null && o0Var.getCause() != th) {
                y8.g.a(o0Var, th);
                return o0Var;
            }
            return new o0("Exception in undelivered element handler for " + obj, th);
        }
    }

    public static /* synthetic */ o0 d(l9.l lVar, Object obj, o0 o0Var, int i10, Object obj2) {
        if ((i10 & 2) != 0) {
            o0Var = null;
        }
        return c(lVar, obj, o0Var);
    }
}
