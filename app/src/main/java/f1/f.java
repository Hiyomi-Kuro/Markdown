package f1;

import java.util.ArrayList;
import java.util.List;
import m9.v0;
import x0.g4;
import x0.i3;
import x0.l3;
import y8.n0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class f implements b {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final int f9944p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final boolean f9945q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private Object f9946r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private i3 f9947s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private List f9948t;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    /* synthetic */ class a extends m9.a implements l9.p {
        a(Object obj) {
            super(2, obj, f.class, "invoke", "invoke(Landroidx/compose/runtime/Composer;I)Ljava/lang/Object;", 8);
        }

        public final void a(x0.o oVar, int i10) {
            ((f) this.f14389p).n(oVar, i10);
        }

        @Override // l9.p
        public /* bridge */ /* synthetic */ Object u(Object obj, Object obj2) {
            a((x0.o) obj, ((Number) obj2).intValue());
            return n0.f23721a;
        }
    }

    public f(int i10, boolean z10, Object obj) {
        this.f9944p = i10;
        this.f9945q = z10;
        this.f9946r = obj;
    }

    public static /* synthetic */ n0 a(f fVar, Object obj, Object obj2, Object obj3, int i10, x0.o oVar, int i11) {
        return r(fVar, obj, obj2, obj3, i10, oVar, i11);
    }

    public static /* synthetic */ n0 c(f fVar, Object obj, Object obj2, int i10, x0.o oVar, int i11) {
        return p(fVar, obj, obj2, i10, oVar, i11);
    }

    public static /* synthetic */ n0 f(f fVar, Object obj, int i10, x0.o oVar, int i11) {
        return o(fVar, obj, i10, oVar, i11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n0 o(f fVar, Object obj, int i10, x0.o oVar, int i11) {
        fVar.i(obj, oVar, l3.a(i10) | 1);
        return n0.f23721a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n0 p(f fVar, Object obj, Object obj2, int i10, x0.o oVar, int i11) {
        fVar.h(obj, obj2, oVar, l3.a(i10) | 1);
        return n0.f23721a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n0 r(f fVar, Object obj, Object obj2, Object obj3, int i10, x0.o oVar, int i11) {
        fVar.g(obj, obj2, obj3, oVar, l3.a(i10) | 1);
        return n0.f23721a;
    }

    private final void x(x0.o oVar) {
        i3 i3VarB;
        if (!this.f9945q || (i3VarB = oVar.b()) == null) {
            return;
        }
        oVar.S(i3VarB);
        if (g.f(this.f9947s, i3VarB)) {
            this.f9947s = i3VarB;
            return;
        }
        List list = this.f9948t;
        if (list == null) {
            ArrayList arrayList = new ArrayList();
            this.f9948t = arrayList;
            arrayList.add(i3VarB);
            return;
        }
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (g.f((i3) list.get(i10), i3VarB)) {
                list.set(i10, i3VarB);
                return;
            }
        }
        list.add(i3VarB);
    }

    private final void y() {
        if (this.f9945q) {
            i3 i3Var = this.f9947s;
            if (i3Var != null) {
                i3Var.invalidate();
                this.f9947s = null;
            }
            List list = this.f9948t;
            if (list != null) {
                int size = list.size();
                for (int i10 = 0; i10 < size; i10++) {
                    ((i3) list.get(i10)).invalidate();
                }
                list.clear();
            }
        }
    }

    public Object g(final Object obj, final Object obj2, final Object obj3, x0.o oVar, final int i10) {
        x0.o oVarP = oVar.p(this.f9944p);
        x(oVarP);
        int iD = oVarP.U(this) ? g.d(3) : g.g(3);
        Object obj4 = this.f9946r;
        m9.t.c(obj4, "null cannot be cast to non-null type kotlin.Function5<@[ParameterName(name = \"p1\")] kotlin.Any?, @[ParameterName(name = \"p2\")] kotlin.Any?, @[ParameterName(name = \"p3\")] kotlin.Any?, @[ParameterName(name = \"c\")] androidx.compose.runtime.Composer, @[ParameterName(name = \"changed\")] kotlin.Int, kotlin.Any?>");
        Object objV = ((l9.s) v0.d(obj4, 5)).v(obj, obj2, obj3, oVarP, Integer.valueOf(iD | i10));
        g4 g4VarW = oVarP.w();
        if (g4VarW != null) {
            g4VarW.a(new __NativeAlias_d_r971(this, obj, obj2, obj3, i10));
        }
        return objV;
    }

    public Object h(final Object obj, final Object obj2, x0.o oVar, final int i10) {
        x0.o oVarP = oVar.p(this.f9944p);
        x(oVarP);
        int iD = oVarP.U(this) ? g.d(2) : g.g(2);
        Object obj3 = this.f9946r;
        m9.t.c(obj3, "null cannot be cast to non-null type kotlin.Function4<@[ParameterName(name = \"p1\")] kotlin.Any?, @[ParameterName(name = \"p2\")] kotlin.Any?, @[ParameterName(name = \"c\")] androidx.compose.runtime.Composer, @[ParameterName(name = \"changed\")] kotlin.Int, kotlin.Any?>");
        Object objQ = ((l9.r) v0.d(obj3, 4)).q(obj, obj2, oVarP, Integer.valueOf(iD | i10));
        g4 g4VarW = oVarP.w();
        if (g4VarW != null) {
            g4VarW.a(new __NativeAlias_e_r971(this, obj, obj2, i10));
        }
        return objQ;
    }

    public Object i(final Object obj, x0.o oVar, final int i10) {
        x0.o oVarP = oVar.p(this.f9944p);
        x(oVarP);
        int iD = oVarP.U(this) ? g.d(1) : g.g(1);
        Object obj2 = this.f9946r;
        m9.t.c(obj2, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = \"p1\")] kotlin.Any?, @[ParameterName(name = \"c\")] androidx.compose.runtime.Composer, @[ParameterName(name = \"changed\")] kotlin.Int, kotlin.Any?>");
        Object objL = ((l9.q) v0.d(obj2, 3)).l(obj, oVarP, Integer.valueOf(iD | i10));
        g4 g4VarW = oVarP.w();
        if (g4VarW != null) {
            g4VarW.a(new __NativeAlias_c_r971(this, obj, i10));
        }
        return objL;
    }

    @Override // l9.q
    public /* bridge */ /* synthetic */ Object l(Object obj, Object obj2, Object obj3) {
        return i(obj, (x0.o) obj2, ((Number) obj3).intValue());
    }

    public Object n(x0.o oVar, int i10) {
        x0.o oVarP = oVar.p(this.f9944p);
        x(oVarP);
        int iD = i10 | (oVarP.U(this) ? g.d(0) : g.g(0));
        Object obj = this.f9946r;
        m9.t.c(obj, "null cannot be cast to non-null type kotlin.Function2<@[ParameterName(name = \"c\")] androidx.compose.runtime.Composer, @[ParameterName(name = \"changed\")] kotlin.Int, kotlin.Any?>");
        Object objU = ((l9.p) v0.d(obj, 2)).u(oVarP, Integer.valueOf(iD));
        g4 g4VarW = oVarP.w();
        if (g4VarW != null) {
            g4VarW.a(new a(this));
        }
        return objU;
    }

    @Override // l9.r
    public /* bridge */ /* synthetic */ Object q(Object obj, Object obj2, Object obj3, Object obj4) {
        return h(obj, obj2, (x0.o) obj3, ((Number) obj4).intValue());
    }

    @Override // l9.p
    public /* bridge */ /* synthetic */ Object u(Object obj, Object obj2) {
        return n((x0.o) obj, ((Number) obj2).intValue());
    }

    @Override // l9.s
    public /* bridge */ /* synthetic */ Object v(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        return g(obj, obj2, obj3, (x0.o) obj4, ((Number) obj5).intValue());
    }

    public final void z(Object obj) {
        if (m9.t.a(this.f9946r, obj)) {
            return;
        }
        boolean z10 = this.f9946r == null;
        this.f9946r = obj;
        if (z10) {
            return;
        }
        y();
    }
}
