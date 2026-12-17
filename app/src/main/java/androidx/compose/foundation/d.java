package androidx.compose.foundation;

import android.view.KeyEvent;
import androidx.appcompat.app.g0;
import androidx.compose.ui.platform.y2;
import j2.__NativeAlias_n2_bf2635;
import j2.o2;
import k1.n;
import l9.q;
import m9.k0;
import m9.t;
import m9.v;
import u.c0;
import u.q0;
import u.t0;
import w.v0;
import x0.o;
import x0.y;
import y8.n0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class d {

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class a implements q {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ x.l f2095p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ boolean f2096q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ String f2097r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ q2.f f2098s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        final /* synthetic */ l9.a f2099t;

        a(x.l lVar, boolean z10, String str, q2.f fVar, l9.a aVar) {
            this.f2095p = lVar;
            this.f2096q = z10;
            this.f2097r = str;
            this.f2098s = fVar;
            this.f2099t = aVar;
        }

        public final n a(n nVar, o oVar, int i10) {
            oVar.V(-691633986);
            if (y.L()) {
                y.U(-691633986, i10, -1, "androidx.compose.foundation.clickable.<anonymous> (Clickable.kt:229)");
            }
            q0 q0Var = (q0) oVar.A(g.c());
            x.l lVar = this.f2095p;
            if (lVar == null) {
                if (q0Var instanceof t0) {
                    oVar.V(-1509763983);
                    oVar.K();
                    lVar = null;
                } else {
                    oVar.V(-1509607061);
                    Object objG = oVar.g();
                    if (objG == o.f22761a.a()) {
                        objG = x.k.a();
                        oVar.L(objG);
                    }
                    lVar = (x.l) objG;
                    oVar.K();
                }
            }
            n nVarE = d.e(n.f13140a, lVar, q0Var, this.f2096q, this.f2097r, this.f2098s, this.f2099t);
            if (y.L()) {
                y.T();
            }
            oVar.K();
            return nVarE;
        }

        @Override // l9.q
        public /* bridge */ /* synthetic */ Object l(Object obj, Object obj2, Object obj3) {
            return a((n) obj, (o) obj2, ((Number) obj3).intValue());
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class b implements q {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ q0 f2100p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ boolean f2101q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ String f2102r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ q2.f f2103s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        final /* synthetic */ l9.a f2104t;

        public b(q0 q0Var, boolean z10, String str, q2.f fVar, l9.a aVar) {
            this.f2100p = q0Var;
            this.f2101q = z10;
            this.f2102r = str;
            this.f2103s = fVar;
            this.f2104t = aVar;
        }

        public final n a(n nVar, o oVar, int i10) {
            oVar.V(-1525724089);
            if (y.L()) {
                y.U(-1525724089, i10, -1, "androidx.compose.foundation.clickableWithIndicationIfNeeded.<anonymous> (Clickable.kt:708)");
            }
            Object objG = oVar.g();
            if (objG == o.f22761a.a()) {
                objG = x.k.a();
                oVar.L(objG);
            }
            x.l lVar = (x.l) objG;
            n nVarE = g.d(n.f13140a, lVar, this.f2100p).e(new ClickableElement(lVar, null, false, this.f2101q, this.f2102r, this.f2103s, this.f2104t, null));
            if (y.L()) {
                y.T();
            }
            oVar.K();
            return nVarE;
        }

        @Override // l9.q
        public /* bridge */ /* synthetic */ Object l(Object obj, Object obj2, Object obj3) {
            return a((n) obj, (o) obj2, ((Number) obj3).intValue());
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class c extends v implements l9.l {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ boolean f2105q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ String f2106r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ q2.f f2107s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        final /* synthetic */ x.l f2108t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ l9.a f2109u;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(boolean z10, String str, q2.f fVar, x.l lVar, l9.a aVar) {
            super(1);
            this.f2105q = z10;
            this.f2106r = str;
            this.f2107s = fVar;
            this.f2108t = lVar;
            this.f2109u = aVar;
        }

        public final void a(y2 y2Var) {
            throw null;
        }

        @Override // l9.l
        public /* bridge */ /* synthetic */ Object m(Object obj) {
            g0.a(obj);
            a(null);
            return n0.f23721a;
        }
    }

    public static final n e(n nVar, x.l lVar, q0 q0Var, boolean z10, String str, q2.f fVar, l9.a aVar) {
        n nVarC;
        if (q0Var instanceof t0) {
            nVarC = new ClickableElement(lVar, (t0) q0Var, false, z10, str, fVar, aVar, null);
        } else if (q0Var == null) {
            nVarC = new ClickableElement(lVar, null, false, z10, str, fVar, aVar, null);
        } else if (lVar != null) {
            nVarC = g.d(n.f13140a, lVar, q0Var).e(new ClickableElement(lVar, null, false, z10, str, fVar, aVar, null));
        } else {
            nVarC = k1.k.c(n.f13140a, null, new b(q0Var, z10, str, fVar, aVar), 1, null);
        }
        return nVar.e(nVarC);
    }

    public static final n g(n nVar, boolean z10, String str, q2.f fVar, x.l lVar, l9.a aVar) {
        if (c0.f19721g) {
            return nVar.e(new ClickableElement(lVar, null, true, z10, str, fVar, aVar, null));
        }
        return k1.k.b(nVar, androidx.compose.ui.platform.__NativeProbePlatformX2.b() ? new c(z10, str, fVar, lVar, aVar) : androidx.compose.ui.platform.__NativeProbePlatformX2.a(), new a(lVar, z10, str, fVar, aVar));
    }

    public static /* synthetic */ n h(n nVar, boolean z10, String str, q2.f fVar, x.l lVar, l9.a aVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = true;
        }
        if ((i10 & 2) != 0) {
            str = null;
        }
        if ((i10 & 4) != 0) {
            fVar = null;
        }
        return g(nVar, z10, str, fVar, (i10 & 8) != 0 ? null : lVar, aVar);
    }

    public static final boolean i(__NativeAlias_n2_bf2635 n2Var) {
        final k0 k0Var = new k0();
        o2.c(n2Var, v0.F, new l9.l() { // from class: u.x
            @Override // l9.l
            public final Object m(Object obj) {
                return Boolean.valueOf(androidx.compose.foundation.d.j(k0Var, (__NativeAlias_n2_bf2635) obj));
            }
        });
        return k0Var.f14416p;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:8:0x0015  */
    public static final boolean j(k0 k0Var, __NativeAlias_n2_bf2635 n2Var) {
        boolean z10;
        if (k0Var.f14416p) {
            z10 = true;
        } else {
            t.c(n2Var, "null cannot be cast to non-null type androidx.compose.foundation.gestures.ScrollableContainerNode");
            if (((v0) n2Var).e2()) {
                z10 = true;
            } else {
                z10 = false;
            }
        }
        k0Var.f14416p = z10;
        return !z10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean k(KeyEvent keyEvent) {
        return b2.c.e(b2.d.b(keyEvent), b2.c.f6185a.b()) && l(keyEvent);
    }

    private static final boolean l(KeyEvent keyEvent) {
        long jA = b2.d.a(keyEvent);
        b2.a.C0101a c0101a = b2.a.f6028a;
        return b2.a.q(jA, c0101a.b()) || b2.a.q(jA, c0101a.g()) || b2.a.q(jA, c0101a.k()) || b2.a.q(jA, c0101a.n());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean m(KeyEvent keyEvent) {
        return b2.c.e(b2.d.b(keyEvent), b2.c.f6185a.a()) && l(keyEvent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String n(q0 q0Var) {
        return "clickable only supports IndicationNodeFactory instances provided to LocalIndication, but Indication was provided instead. Either migrate the Indication implementation to implement IndicationNodeFactory, or use the other clickable overload that takes an Indication parameter, and explicitly pass LocalIndication.current there. You can also use ComposeFoundationFlags.isNonComposedClickableEnabled to temporarily opt-out; note that this flag will be removed in a future release and is only intended to be a temporary migration aid. The Indication instance provided here was: " + q0Var;
    }
}
