package tc;

import oc.n2;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class j0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f0 f19573a = new f0("NO_THREAD_ELEMENTS");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final l9.p f19574b = a.f19577q;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final l9.p f19575c = b.f19578q;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final l9.p f19576d = c.f19579q;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class a extends m9.v implements l9.p {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final a f19577q = new a();

        a() {
            super(2);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object a(Object obj, c9.i.b bVar) {
            if (!(bVar instanceof n2)) {
                return obj;
            }
            Integer num = obj instanceof Integer ? (Integer) obj : null;
            int iIntValue = num != null ? num.intValue() : 1;
            return iIntValue == 0 ? bVar : Integer.valueOf(iIntValue + 1);
        }

        @Override // l9.p
        public /* bridge */ /* synthetic */ Object u(Object obj, Object obj2) {
            return a(obj, (c9.i.b) obj2);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class b extends m9.v implements l9.p {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final b f19578q = new b();

        b() {
            super(2);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final n2 a(n2 n2Var, c9.i.b bVar) {
            if (n2Var != null) {
                return n2Var;
            }
            if (bVar instanceof n2) {
                return (n2) bVar;
            }
            return null;
        }

        @Override // l9.p
        public /* bridge */ /* synthetic */ Object u(Object obj, Object obj2) {
            return a((n2) obj, (c9.i.b) obj2);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class c extends m9.v implements l9.p {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final c f19579q = new c();

        c() {
            super(2);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final n0 a(n0 n0Var, c9.i.b bVar) {
            if (bVar instanceof n2) {
                n2 n2Var = (n2) bVar;
                n0Var.a(n2Var, n2Var.T(n0Var.f19592a));
            }
            return n0Var;
        }

        @Override // l9.p
        public /* bridge */ /* synthetic */ Object u(Object obj, Object obj2) {
            return a((n0) obj, (c9.i.b) obj2);
        }
    }

    public static final void a(c9.i iVar, Object obj) {
        if (obj == f19573a) {
            return;
        }
        if (obj instanceof n0) {
            ((n0) obj).b(iVar);
            return;
        }
        Object objU = iVar.U(null, f19575c);
        m9.t.c(objU, "null cannot be cast to non-null type kotlinx.coroutines.ThreadContextElement<kotlin.Any?>");
        ((n2) objU).L(iVar, obj);
    }

    public static final Object b(c9.i iVar) {
        Object objU = iVar.U(0, f19574b);
        m9.t.b(objU);
        return objU;
    }

    public static final Object c(c9.i iVar, Object obj) {
        if (obj == null) {
            obj = b(iVar);
        }
        if (obj == Integer.valueOf(0)) {
            return f19573a;
        }
        if (obj instanceof Integer) {
            return iVar.U(new n0(iVar, ((Number) obj).intValue()), f19576d);
        }
        m9.t.c(obj, "null cannot be cast to non-null type kotlinx.coroutines.ThreadContextElement<kotlin.Any?>");
        return ((n2) obj).T(iVar);
    }
}
