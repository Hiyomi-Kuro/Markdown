package q2;

import l1.z0;
import m9.p0;
import t2.v2;
import y8.n0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final /* synthetic */ t9.k[] f16767a = {p0.e(new m9.a0(z.class, "stateDescription", "getStateDescription(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Ljava/lang/String;", 1)), p0.e(new m9.a0(z.class, "progressBarRangeInfo", "getProgressBarRangeInfo(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/semantics/ProgressBarRangeInfo;", 1)), p0.e(new m9.a0(z.class, "paneTitle", "getPaneTitle(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Ljava/lang/String;", 1)), p0.e(new m9.a0(z.class, "liveRegion", "getLiveRegion(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)I", 1)), p0.e(new m9.a0(z.class, "focused", "getFocused(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Z", 1)), p0.e(new m9.a0(z.class, "isContainer", "isContainer(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Z", 1)), p0.e(new m9.a0(z.class, "isTraversalGroup", "isTraversalGroup(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Z", 1)), p0.e(new m9.a0(z.class, "isSensitiveData", "isSensitiveData(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Z", 1)), p0.e(new m9.a0(z.class, "contentType", "getContentType(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/autofill/ContentType;", 1)), p0.e(new m9.a0(z.class, "contentDataType", "getContentDataType(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/autofill/ContentDataType;", 1)), p0.e(new m9.a0(z.class, "traversalIndex", "getTraversalIndex(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)F", 1)), p0.e(new m9.a0(z.class, "horizontalScrollAxisRange", "getHorizontalScrollAxisRange(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/semantics/ScrollAxisRange;", 1)), p0.e(new m9.a0(z.class, "verticalScrollAxisRange", "getVerticalScrollAxisRange(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/semantics/ScrollAxisRange;", 1)), p0.e(new m9.a0(z.class, "role", "getRole(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)I", 1)), p0.e(new m9.a0(z.class, "testTag", "getTestTag(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Ljava/lang/String;", 1)), p0.e(new m9.a0(z.class, "textSubstitution", "getTextSubstitution(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/text/AnnotatedString;", 1)), p0.e(new m9.a0(z.class, "isShowingTextSubstitution", "isShowingTextSubstitution(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Z", 1)), p0.e(new m9.a0(z.class, "inputText", "getInputText(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/text/AnnotatedString;", 1)), p0.e(new m9.a0(z.class, "editableText", "getEditableText(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/text/AnnotatedString;", 1)), p0.e(new m9.a0(z.class, "textSelectionRange", "getTextSelectionRange(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)J", 1)), p0.e(new m9.a0(z.class, "imeAction", "getImeAction(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)I", 1)), p0.e(new m9.a0(z.class, "selected", "getSelected(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Z", 1)), p0.e(new m9.a0(z.class, "collectionInfo", "getCollectionInfo(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/semantics/CollectionInfo;", 1)), p0.e(new m9.a0(z.class, "collectionItemInfo", "getCollectionItemInfo(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/semantics/CollectionItemInfo;", 1)), p0.e(new m9.a0(z.class, "toggleableState", "getToggleableState(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/state/ToggleableState;", 1)), p0.e(new m9.a0(z.class, "isEditable", "isEditable(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Z", 1)), p0.e(new m9.a0(z.class, "maxTextLength", "getMaxTextLength(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)I", 1)), p0.e(new m9.a0(z.class, "shape", "getShape(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/graphics/Shape;", 1)), p0.e(new m9.a0(z.class, "customActions", "getCustomActions(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Ljava/util/List;", 1))};

    static {
        w wVar = w.f16720a;
        wVar.F();
        wVar.A();
        wVar.y();
        wVar.w();
        wVar.i();
        wVar.p();
        wVar.u();
        wVar.s();
        wVar.e();
        wVar.c();
        wVar.L();
        wVar.l();
        wVar.M();
        wVar.B();
        wVar.G();
        wVar.J();
        wVar.t();
        wVar.n();
        wVar.g();
        wVar.I();
        wVar.m();
        wVar.D();
        wVar.a();
        wVar.b();
        wVar.K();
        wVar.q();
        wVar.x();
        wVar.E();
        j.f16671a.d();
    }

    public static final void A(b0 b0Var, String str, l9.p pVar) {
        b0Var.e(j.f16671a.u(), new a(str, pVar));
    }

    public static /* synthetic */ void B(b0 b0Var, String str, l9.p pVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = null;
        }
        A(b0Var, str, pVar);
    }

    public static final void C(b0 b0Var, l9.p pVar) {
        b0Var.e(j.f16671a.v(), pVar);
    }

    public static final void D(b0 b0Var, boolean z10) {
        w.f16720a.p().e(b0Var, f16767a[5], Boolean.valueOf(z10));
    }

    public static final void E(b0 b0Var, z0 z0Var) {
        w.f16720a.c().e(b0Var, f16767a[9], z0Var);
    }

    public static final void F(b0 b0Var, String str) {
        b0Var.e(w.f16720a.d(), z8.u.e(str));
    }

    public static final void G(b0 b0Var, boolean z10) {
        w.f16720a.q().e(b0Var, f16767a[25], Boolean.valueOf(z10));
    }

    public static final void H(b0 b0Var, t2.e eVar) {
        w.f16720a.g().e(b0Var, f16767a[18], eVar);
    }

    public static final void I(b0 b0Var, boolean z10) {
        w.f16720a.i().e(b0Var, f16767a[4], Boolean.valueOf(z10));
    }

    public static final void J(b0 b0Var, h hVar) {
        w.f16720a.l().e(b0Var, f16767a[11], hVar);
    }

    public static final void K(b0 b0Var, t2.e eVar) {
        w.f16720a.n().e(b0Var, f16767a[17], eVar);
    }

    public static final void L(b0 b0Var, e eVar) {
        w.f16720a.A().e(b0Var, f16767a[1], eVar);
    }

    public static final void M(b0 b0Var, int i10) {
        w.f16720a.B().e(b0Var, f16767a[13], f.j(i10));
    }

    public static final void N(b0 b0Var, String str, l9.q qVar) {
        b0Var.e(j.f16671a.x(), new a(str, qVar));
    }

    public static /* synthetic */ void O(b0 b0Var, String str, l9.q qVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = null;
        }
        N(b0Var, str, qVar);
    }

    public static final void P(b0 b0Var, boolean z10) {
        w.f16720a.t().e(b0Var, f16767a[16], Boolean.valueOf(z10));
    }

    public static final void Q(b0 b0Var, String str, l9.l lVar) {
        b0Var.e(j.f16671a.y(), new a(str, lVar));
    }

    public static final void R(b0 b0Var, t2.e eVar) {
        b0Var.e(w.f16720a.H(), z8.u.e(eVar));
    }

    public static /* synthetic */ void S(b0 b0Var, String str, l9.l lVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = null;
        }
        Q(b0Var, str, lVar);
    }

    public static final void T(b0 b0Var, long j10) {
        w.f16720a.I().e(b0Var, f16767a[19], v2.b(j10));
    }

    public static final void U(b0 b0Var, String str, l9.l lVar) {
        b0Var.e(j.f16671a.z(), new a(str, lVar));
    }

    public static final void V(b0 b0Var, t2.e eVar) {
        w.f16720a.J().e(b0Var, f16767a[15], eVar);
    }

    public static /* synthetic */ void W(b0 b0Var, String str, l9.l lVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = null;
        }
        U(b0Var, str, lVar);
    }

    public static final void X(b0 b0Var, boolean z10) {
        w.f16720a.u().e(b0Var, f16767a[6], Boolean.valueOf(z10));
    }

    public static final void Y(b0 b0Var, h hVar) {
        w.f16720a.M().e(b0Var, f16767a[12], hVar);
    }

    public static final void Z(b0 b0Var, String str, l9.l lVar) {
        b0Var.e(j.f16671a.A(), new a(str, lVar));
    }

    public static final void a(b0 b0Var, String str, l9.a aVar) {
        b0Var.e(j.f16671a.a(), new a(str, aVar));
    }

    public static /* synthetic */ void a0(b0 b0Var, String str, l9.l lVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = null;
        }
        Z(b0Var, str, lVar);
    }

    public static /* synthetic */ void b(b0 b0Var, String str, l9.a aVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = null;
        }
        a(b0Var, str, aVar);
    }

    public static final void c(b0 b0Var, String str, l9.a aVar) {
        b0Var.e(j.f16671a.c(), new a(str, aVar));
    }

    public static /* synthetic */ void d(b0 b0Var, String str, l9.a aVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = null;
        }
        c(b0Var, str, aVar);
    }

    public static final void e(b0 b0Var, String str, l9.a aVar) {
        b0Var.e(j.f16671a.e(), new a(str, aVar));
    }

    public static /* synthetic */ void f(b0 b0Var, String str, l9.a aVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = null;
        }
        e(b0Var, str, aVar);
    }

    public static final void g(b0 b0Var) {
        b0Var.e(w.f16720a.f(), n0.f23721a);
    }

    public static final void h(b0 b0Var, String str) {
        b0Var.e(w.f16720a.h(), str);
    }

    public static final void i(b0 b0Var, String str, l9.l lVar) {
        b0Var.e(j.f16671a.i(), new a(str, lVar));
    }

    public static /* synthetic */ void j(b0 b0Var, String str, l9.l lVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = null;
        }
        i(b0Var, str, lVar);
    }

    public static final void k(b0 b0Var, String str, l9.l lVar) {
        b0Var.e(j.f16671a.j(), new a(str, lVar));
    }

    public static /* synthetic */ void l(b0 b0Var, String str, l9.l lVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = null;
        }
        k(b0Var, str, lVar);
    }

    public static final void m(b0 b0Var, String str, l9.l lVar) {
        b0Var.e(j.f16671a.k(), new a(str, lVar));
    }

    public static /* synthetic */ void n(b0 b0Var, String str, l9.l lVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = null;
        }
        m(b0Var, str, lVar);
    }

    public static final void o(b0 b0Var, String str, l9.a aVar) {
        b0Var.e(j.f16671a.l(), new a(str, aVar));
    }

    public static /* synthetic */ void p(b0 b0Var, String str, l9.a aVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = null;
        }
        o(b0Var, str, aVar);
    }

    public static final void q(b0 b0Var, int i10, String str, l9.a aVar) {
        b0Var.e(w.f16720a.m(), y2.s.j(i10));
        b0Var.e(j.f16671a.m(), new a(str, aVar));
    }

    public static /* synthetic */ void r(b0 b0Var, int i10, String str, l9.a aVar, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            str = null;
        }
        q(b0Var, i10, str, aVar);
    }

    public static final void s(b0 b0Var, String str, l9.a aVar) {
        b0Var.e(j.f16671a.n(), new a(str, aVar));
    }

    public static /* synthetic */ void t(b0 b0Var, String str, l9.a aVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = null;
        }
        s(b0Var, str, aVar);
    }

    public static final void u(b0 b0Var) {
        b0Var.e(w.f16720a.z(), n0.f23721a);
    }

    public static final void v(b0 b0Var, String str, l9.a aVar) {
        b0Var.e(j.f16671a.s(), new a(str, aVar));
    }

    public static /* synthetic */ void w(b0 b0Var, String str, l9.a aVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = null;
        }
        v(b0Var, str, aVar);
    }

    public static final void x(b0 b0Var) {
        b0Var.e(w.f16720a.r(), n0.f23721a);
    }

    public static final void y(b0 b0Var, String str, l9.a aVar) {
        b0Var.e(j.f16671a.t(), new a(str, aVar));
    }

    public static /* synthetic */ void z(b0 b0Var, String str, l9.a aVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = null;
        }
        y(b0Var, str, aVar);
    }
}
