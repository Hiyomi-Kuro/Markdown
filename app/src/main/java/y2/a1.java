package y2;

import android.graphics.Rect;
import android.view.Choreographer;
import android.view.KeyEvent;
import android.view.View;
import android.view.inputmethod.BaseInputConnection;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
import t2.s2;
import t2.v2;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class a1 implements p0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final View f23414a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final v f23415b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Executor f23416c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f23417d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private l9.l f23418e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private l9.l f23419f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private w0 f23420g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private t f23421h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private List f23422i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final y8.o f23423j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Rect f23424k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final y2.e f23425l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final z0.c f23426m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private Runnable f23427n;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private enum a {
        StartInput,
        StopInput,
        ShowKeyboard,
        HideKeyboard;


        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private static final /* synthetic */ f9.a f23433u = f9.b.a(a.values());
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f23434a;

        static {
            int[] iArr = new int[a.values().length];
            try {
                iArr[a.StartInput.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[a.StopInput.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[a.ShowKeyboard.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[a.HideKeyboard.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f23434a = iArr;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    final class c extends m9.v implements l9.a {
        c() {
            super(0);
        }

        @Override // l9.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final BaseInputConnection b() {
            return new BaseInputConnection(a1.this.q(), false);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public final class d implements u {
        d() {
        }

        @Override // y2.u
        public void a(KeyEvent keyEvent) {
            a1.this.p().sendKeyEvent(keyEvent);
        }

        @Override // y2.u
        public void b(boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15) {
            a1.this.f23425l.b(z10, z11, z12, z13, z14, z15);
        }

        @Override // y2.u
        public void c(int i10) {
            a1.this.f23419f.m(s.j(i10));
        }

        @Override // y2.u
        public void d(List list) {
            a1.this.f23418e.m(list);
        }

        @Override // y2.u
        public void e(q0 q0Var) {
            int size = a1.this.f23422i.size();
            for (int i10 = 0; i10 < size; i10++) {
                if (m9.t.a(((WeakReference) a1.this.f23422i.get(i10)).get(), q0Var)) {
                    a1.this.f23422i.remove(i10);
                    return;
                }
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class e extends m9.v implements l9.l {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final e f23437q = new e();

        e() {
            super(1);
        }

        public final void a(List list) {
        }

        @Override // l9.l
        public /* bridge */ /* synthetic */ Object m(Object obj) {
            a((List) obj);
            return y8.n0.f23721a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class f extends m9.v implements l9.l {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final f f23438q = new f();

        f() {
            super(1);
        }

        public final void a(int i10) {
        }

        @Override // l9.l
        public /* bridge */ /* synthetic */ Object m(Object obj) {
            a(((s) obj).p());
            return y8.n0.f23721a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class g extends m9.v implements l9.l {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final g f23439q = new g();

        g() {
            super(1);
        }

        public final void a(List list) {
        }

        @Override // l9.l
        public /* bridge */ /* synthetic */ Object m(Object obj) {
            a((List) obj);
            return y8.n0.f23721a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class h extends m9.v implements l9.l {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final h f23440q = new h();

        h() {
            super(1);
        }

        public final void a(int i10) {
        }

        @Override // l9.l
        public /* bridge */ /* synthetic */ Object m(Object obj) {
            a(((s) obj).p());
            return y8.n0.f23721a;
        }
    }

    public a1(View view, d2.i iVar, v vVar, Executor executor) {
        this.f23414a = view;
        this.f23415b = vVar;
        this.f23416c = executor;
        this.f23418e = e.f23437q;
        this.f23419f = f.f23438q;
        this.f23420g = new w0("", v2.f19282b.a(), (v2) null, 4, (m9.k) null);
        this.f23421h = t.f23525g.a();
        this.f23422i = new ArrayList();
        this.f23423j = y8.p.b(y8.s.NONE, new c());
        this.f23425l = new y2.e(iVar, vVar);
        this.f23426m = new z0.c(new a[16], 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final BaseInputConnection p() {
        return (BaseInputConnection) this.f23423j.getValue();
    }

    private final void s() {
        View viewFindFocus;
        if (!this.f23414a.isFocused() && (viewFindFocus = this.f23414a.getRootView().findFocus()) != null && viewFindFocus.onCheckIsTextEditor()) {
            this.f23426m.k();
            return;
        }
        m9.o0 o0Var = new m9.o0();
        m9.o0 o0Var2 = new m9.o0();
        z0.c cVar = this.f23426m;
        Object[] objArr = cVar.f24249p;
        int iN = cVar.n();
        for (int i10 = 0; i10 < iN; i10++) {
            t((a) objArr[i10], o0Var, o0Var2);
        }
        this.f23426m.k();
        if (m9.t.a(o0Var.f14422p, Boolean.TRUE)) {
            u();
        }
        Boolean bool = (Boolean) o0Var2.f14422p;
        if (bool != null) {
            x(bool.booleanValue());
        }
        if (m9.t.a(o0Var.f14422p, Boolean.FALSE)) {
            u();
        }
    }

    private static final void t(a aVar, m9.o0 o0Var, m9.o0 o0Var2) {
        int i10 = b.f23434a[aVar.ordinal()];
        if (i10 == 1) {
            Boolean bool = Boolean.TRUE;
            o0Var.f14422p = bool;
            o0Var2.f14422p = bool;
        } else if (i10 == 2) {
            Boolean bool2 = Boolean.FALSE;
            o0Var.f14422p = bool2;
            o0Var2.f14422p = bool2;
        } else {
            if (i10 != 3 && i10 != 4) {
                throw new y8.t();
            }
            if (m9.t.a(o0Var.f14422p, Boolean.FALSE)) {
                return;
            }
            o0Var2.f14422p = Boolean.valueOf(aVar == a.ShowKeyboard);
        }
    }

    private final void u() {
        this.f23415b.e();
    }

    private final void v(a aVar) {
        this.f23426m.b(aVar);
        if (this.f23427n == null) {
            Runnable runnable = new Runnable() { // from class: y2.z0
                @Override // java.lang.Runnable
                public final void run() {
                    a1.w(a1.this);
                }
            };
            this.f23416c.execute(runnable);
            this.f23427n = runnable;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void w(a1 a1Var) {
        a1Var.f23427n = null;
        a1Var.s();
    }

    private final void x(boolean z10) {
        if (z10) {
            this.f23415b.g();
        } else {
            this.f23415b.a();
        }
    }

    @Override // y2.p0
    public void a() {
        v(a.StartInput);
    }

    @Override // y2.p0
    public void b(q1.g gVar) {
        Rect rect;
        this.f23424k = new Rect(o9.a.b(gVar.h()), o9.a.b(gVar.k()), o9.a.b(gVar.i()), o9.a.b(gVar.e()));
        if (!this.f23422i.isEmpty() || (rect = this.f23424k) == null) {
            return;
        }
        this.f23414a.requestRectangleOnScreen(new Rect(rect));
    }

    @Override // y2.p0
    public void c() {
        v(a.ShowKeyboard);
    }

    @Override // y2.p0
    public void d() {
        this.f23417d = false;
        this.f23418e = g.f23439q;
        this.f23419f = h.f23440q;
        this.f23424k = null;
        v(a.StopInput);
    }

    @Override // y2.p0
    public void e(w0 w0Var, m0 m0Var, s2 s2Var, l9.l lVar, q1.g gVar, q1.g gVar2) {
        this.f23425l.d(w0Var, m0Var, s2Var, lVar, gVar, gVar2);
    }

    @Override // y2.p0
    public void f(w0 w0Var, t tVar, l9.l lVar, l9.l lVar2) {
        this.f23417d = true;
        this.f23420g = w0Var;
        this.f23421h = tVar;
        this.f23418e = lVar;
        this.f23419f = lVar2;
        v(a.StartInput);
    }

    @Override // y2.p0
    public void g() {
        v(a.HideKeyboard);
    }

    @Override // y2.p0
    public void h(w0 w0Var, w0 w0Var2) {
        boolean z10 = (v2.g(this.f23420g.k(), w0Var2.k()) && m9.t.a(this.f23420g.j(), w0Var2.j())) ? false : true;
        this.f23420g = w0Var2;
        int size = this.f23422i.size();
        for (int i10 = 0; i10 < size; i10++) {
            q0 q0Var = (q0) ((WeakReference) this.f23422i.get(i10)).get();
            if (q0Var != null) {
                q0Var.f(w0Var2);
            }
        }
        this.f23425l.a();
        if (m9.t.a(w0Var, w0Var2)) {
            if (z10) {
                v vVar = this.f23415b;
                int iL = v2.l(w0Var2.k());
                int iK = v2.k(w0Var2.k());
                v2 v2VarJ = this.f23420g.j();
                int iL2 = v2VarJ != null ? v2.l(v2VarJ.r()) : -1;
                v2 v2VarJ2 = this.f23420g.j();
                vVar.d(iL, iK, iL2, v2VarJ2 != null ? v2.k(v2VarJ2.r()) : -1);
                return;
            }
            return;
        }
        if (w0Var != null && (!m9.t.a(w0Var.l(), w0Var2.l()) || (v2.g(w0Var.k(), w0Var2.k()) && !m9.t.a(w0Var.j(), w0Var2.j())))) {
            u();
            return;
        }
        int size2 = this.f23422i.size();
        for (int i11 = 0; i11 < size2; i11++) {
            q0 q0Var2 = (q0) ((WeakReference) this.f23422i.get(i11)).get();
            if (q0Var2 != null) {
                q0Var2.g(this.f23420g, this.f23415b);
            }
        }
    }

    public final InputConnection o(EditorInfo editorInfo) {
        if (!this.f23417d) {
            return null;
        }
        d1.h(editorInfo, this.f23421h, this.f23420g);
        d1.i(editorInfo);
        q0 q0Var = new q0(this.f23420g, new d(), this.f23421h.b());
        this.f23422i.add(new WeakReference(q0Var));
        return q0Var;
    }

    public final View q() {
        return this.f23414a;
    }

    public final boolean r() {
        return this.f23417d;
    }

    public /* synthetic */ a1(View view, d2.i iVar, v vVar, Executor executor, int i10, m9.k kVar) {
        this(view, iVar, vVar, (i10 & 8) != 0 ? d1.d(Choreographer.getInstance()) : executor);
    }

    public a1(View view, d2.i iVar) {
        this(view, iVar, new w(view), null, 8, null);
    }
}
