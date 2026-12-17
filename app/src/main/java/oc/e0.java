package oc;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class e0 {

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class a extends m9.v implements l9.p {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final a f14969q = new a();

        a() {
            super(2);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final c9.i a(c9.i iVar, c9.i.b bVar) {
            return iVar.y(bVar);
        }

        @Override // l9.p
        public final Object u(Object obj, Object obj2) {
            return a((c9.i) obj, (c9.i.b) obj2);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class b extends m9.v implements l9.p {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ m9.o0 f14970q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ boolean f14971r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(m9.o0 o0Var, boolean z10) {
            super(2);
            this.f14970q = o0Var;
            this.f14971r = z10;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final c9.i a(c9.i iVar, c9.i.b bVar) {
            return iVar.y(bVar);
        }

        @Override // l9.p
        public final Object u(Object obj, Object obj2) {
            return a((c9.i) obj, (c9.i.b) obj2);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class c extends m9.v implements l9.p {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final c f14972q = new c();

        c() {
            super(2);
        }

        public final Boolean a(boolean z10, c9.i.b bVar) {
            return Boolean.valueOf(z10);
        }

        @Override // l9.p
        public /* bridge */ /* synthetic */ Object u(Object obj, Object obj2) {
            return a(((Boolean) obj).booleanValue(), (c9.i.b) obj2);
        }
    }

    private static final c9.i a(c9.i iVar, c9.i iVar2, boolean z10) {
        boolean zC = c(iVar);
        boolean zC2 = c(iVar2);
        if (!zC && !zC2) {
            return iVar.y(iVar2);
        }
        m9.o0 o0Var = new m9.o0();
        o0Var.f14422p = iVar2;
        c9.j jVar = c9.j.f7120p;
        c9.i iVar3 = (c9.i) iVar.U(jVar, new b(o0Var, z10));
        if (zC2) {
            o0Var.f14422p = ((c9.i) o0Var.f14422p).U(jVar, a.f14969q);
        }
        return iVar3.y((c9.i) o0Var.f14422p);
    }

    public static final String b(c9.i iVar) {
        return null;
    }

    private static final boolean c(c9.i iVar) {
        return ((Boolean) iVar.U(Boolean.FALSE, c.f14972q)).booleanValue();
    }

    public static final c9.i d(c9.i iVar, c9.i iVar2) {
        return !c(iVar2) ? iVar.y(iVar2) : a(iVar, iVar2, false);
    }

    public static final c9.i e(j0 j0Var, c9.i iVar) {
        c9.i iVarA = a(j0Var.getCoroutineContext(), iVar, true);
        return (iVarA == x0.a() || iVarA.c(c9.f.f7118d) != null) ? iVarA : iVarA.y(x0.a());
    }

    public static final t2 f(e9.e eVar) {
        while (!(eVar instanceof u0) && (eVar = eVar.g()) != null) {
            if (eVar instanceof t2) {
                return (t2) eVar;
            }
        }
        return null;
    }

    public static final t2 g(c9.e eVar, c9.i iVar, Object obj) {
        if (!(eVar instanceof e9.e) || iVar.c(u2.f15034p) == null) {
            return null;
        }
        t2 t2VarF = f((e9.e) eVar);
        if (t2VarF != null) {
            t2VarF.i1(iVar, obj);
        }
        return t2VarF;
    }
}
