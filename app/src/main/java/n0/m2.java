package n0;

import android.graphics.Rect;
import android.view.KeyEvent;
import android.view.View;
import android.view.inputmethod.BaseInputConnection;
import android.view.inputmethod.EditorInfo;
import androidx.compose.ui.platform.j3;
import androidx.compose.ui.platform.t4;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import t2.v2;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class m2 implements j3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final View f14635a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b2 f14636b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private d0.__NativeAlias_p1_98c4c2 f14639e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private p0.n2 f14640f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private t4 f14641g;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private Rect f14646l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final g2 f14647m;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private l9.l f14637c = new l9.l() { // from class: n0.j2
        @Override // l9.l
        public final Object m(Object obj) {
            return m2.n((List) obj);
        }
    };

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private l9.l f14638d = new l9.l() { // from class: n0.k2
        @Override // l9.l
        public final Object m(Object obj) {
            return m2.o((y2.s) obj);
        }
    };

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private y2.w0 f14642h = new y2.w0("", v2.f19282b.a(), (v2) null, 4, (m9.k) null);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private y2.t f14643i = y2.t.f23525g.a();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private List f14644j = new ArrayList();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final y8.o f14645k = y8.p.b(y8.s.NONE, new l9.a() { // from class: n0.l2
        @Override // l9.a
        public final Object b() {
            return m2.j(m2.this);
        }
    });

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public final class a implements a2 {
        a() {
        }

        @Override // n0.a2
        public void a(KeyEvent keyEvent) {
            m2.this.l().sendKeyEvent(keyEvent);
        }

        @Override // n0.a2
        public void b(boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15) {
            m2.this.f14647m.b(z10, z11, z12, z13, z14, z15);
        }

        @Override // n0.a2
        public void c(int i10) {
            m2.this.f14638d.m(y2.s.j(i10));
        }

        @Override // n0.a2
        public void d(List list) {
            m2.this.f14637c.m(list);
        }

        @Override // n0.a2
        public void e(r2 r2Var) {
            int size = m2.this.f14644j.size();
            for (int i10 = 0; i10 < size; i10++) {
                if (m9.t.a(((WeakReference) m2.this.f14644j.get(i10)).get(), r2Var)) {
                    m2.this.f14644j.remove(i10);
                    return;
                }
            }
        }
    }

    public m2(View view, l9.l lVar, b2 b2Var) {
        this.f14635a = view;
        this.f14636b = b2Var;
        this.f14647m = new g2(lVar, b2Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final BaseInputConnection j(m2 m2Var) {
        return new BaseInputConnection(m2Var.f14635a, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final BaseInputConnection l() {
        return (BaseInputConnection) this.f14645k.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final y8.n0 n(List list) {
        return y8.n0.f23721a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final y8.n0 o(y2.s sVar) {
        return y8.n0.f23721a;
    }

    private final void p() {
        this.f14636b.e();
    }

    @Override // androidx.compose.ui.platform.j3
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public r2 a(EditorInfo editorInfo) {
        q0.c(editorInfo, this.f14642h.l(), this.f14642h.k(), this.f14643i, null, 8, null);
        i2.d(editorInfo);
        r2 r2Var = new r2(this.f14642h, new a(), this.f14643i.b(), this.f14639e, this.f14640f, this.f14641g);
        this.f14644j.add(new WeakReference(r2Var));
        return r2Var;
    }

    public final void m(q1.g gVar) {
        Rect rect;
        this.f14646l = new Rect(o9.a.b(gVar.h()), o9.a.b(gVar.k()), o9.a.b(gVar.i()), o9.a.b(gVar.e()));
        if (!this.f14644j.isEmpty() || (rect = this.f14646l) == null) {
            return;
        }
        this.f14635a.requestRectangleOnScreen(new Rect(rect));
    }

    public final void q(y2.w0 w0Var, __NativeAlias_h2_d8273e.a aVar, y2.t tVar, l9.l lVar, l9.l lVar2) {
        this.f14642h = w0Var;
        this.f14643i = tVar;
        this.f14637c = lVar;
        this.f14638d = lVar2;
        this.f14639e = aVar != null ? aVar.q1() : null;
        this.f14640f = aVar != null ? aVar.r0() : null;
        this.f14641g = aVar != null ? aVar.getViewConfiguration() : null;
    }

    public final void r(y2.w0 w0Var, y2.w0 w0Var2) {
        boolean z10 = (v2.g(this.f14642h.k(), w0Var2.k()) && m9.t.a(this.f14642h.j(), w0Var2.j())) ? false : true;
        this.f14642h = w0Var2;
        int size = this.f14644j.size();
        for (int i10 = 0; i10 < size; i10++) {
            r2 r2Var = (r2) ((WeakReference) this.f14644j.get(i10)).get();
            if (r2Var != null) {
                r2Var.h(w0Var2);
            }
        }
        this.f14647m.a();
        if (m9.t.a(w0Var, w0Var2)) {
            if (z10) {
                b2 b2Var = this.f14636b;
                int iL = v2.l(w0Var2.k());
                int iK = v2.k(w0Var2.k());
                v2 v2VarJ = this.f14642h.j();
                int iL2 = v2VarJ != null ? v2.l(v2VarJ.r()) : -1;
                v2 v2VarJ2 = this.f14642h.j();
                b2Var.d(iL, iK, iL2, v2VarJ2 != null ? v2.k(v2VarJ2.r()) : -1);
                return;
            }
            return;
        }
        if (w0Var != null && (!m9.t.a(w0Var.l(), w0Var2.l()) || (v2.g(w0Var.k(), w0Var2.k()) && !m9.t.a(w0Var.j(), w0Var2.j())))) {
            p();
            return;
        }
        int size2 = this.f14644j.size();
        for (int i11 = 0; i11 < size2; i11++) {
            r2 r2Var2 = (r2) ((WeakReference) this.f14644j.get(i11)).get();
            if (r2Var2 != null) {
                r2Var2.i(this.f14642h, this.f14636b);
            }
        }
    }

    public final void s(y2.w0 w0Var, y2.m0 m0Var, t2.s2 s2Var, q1.g gVar, q1.g gVar2) {
        this.f14647m.d(w0Var, m0Var, s2Var, gVar, gVar2);
    }
}
