package n4;

import android.graphics.Rect;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import f4.u0;
import g4.k0;
import g4.l0;
import g4.m0;

import java.util.Spliterator;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.uuid.Uuid;
import p.f1;

import java.util.Spliterator;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.uuid.Uuid;
import p.f1;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class a extends f4.a {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final Rect f14692n = new Rect(IntCompanionObject.MAX_VALUE, IntCompanionObject.MAX_VALUE, IntCompanionObject.MIN_VALUE, IntCompanionObject.MIN_VALUE);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final n4.b.a f14693o = new C0281a();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final n4.b.InterfaceC0282b f14694p = new b();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final AccessibilityManager f14699h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final View f14700i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private c f14701j;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Rect f14695d = new Rect();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Rect f14696e = new Rect();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Rect f14697f = new Rect();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int[] f14698g = new int[2];

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    int f14702k = IntCompanionObject.MIN_VALUE;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    int f14703l = IntCompanionObject.MIN_VALUE;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f14704m = IntCompanionObject.MIN_VALUE;

    /* JADX INFO: renamed from: n4.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static class C0281a implements n4.b.a {
        C0281a() {
        }

        @Override // n4.b.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(Object obj, Rect rect) {
            b((k0) obj, rect);
        }

        public void b(k0 k0Var, Rect rect) {
            k0Var.l(rect);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static class b implements n4.b.InterfaceC0282b {
        b() {
        }

        @Override // n4.b.InterfaceC0282b
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public Object a(Object obj, int i10) {
            return c((f1) obj, i10);
        }

        public k0 c(f1 f1Var, int i10) {
            return (k0) f1Var.n(i10);
        }

        @Override // n4.b.InterfaceC0282b
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public int b(Object obj) {
            return d((f1) obj);
        }

        public int d(f1 f1Var) {
            return f1Var.m();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private class c extends l0 {
        c() {
        }

        @Override // g4.l0
        public k0 b(int i10) {
            return k0.a0(a.this.H(i10));
        }

        @Override // g4.l0
        public k0 d(int i10) {
            int i11 = i10 == 2 ? a.this.f14702k : a.this.f14703l;
            if (i11 == Integer.MIN_VALUE) {
                return null;
            }
            return b(i11);
        }

        @Override // g4.l0
        public boolean f(int i10, int i11, Bundle bundle) {
            return a.this.P(i10, i11, bundle);
        }
    }

    public a(View view) {
        if (view == null) {
            throw new IllegalArgumentException("View may not be null");
        }
        this.f14700i = view;
        this.f14699h = (AccessibilityManager) view.getContext().getSystemService("accessibility");
        view.setFocusable(true);
        if (u0.B(view) == 0) {
            u0.y0(view, 1);
        }
    }

    private static Rect D(View view, int i10, Rect rect) {
        int width = view.getWidth();
        int height = view.getHeight();
        if (i10 == 17) {
            rect.set(width, 0, width, height);
            return rect;
        }
        if (i10 == 33) {
            rect.set(0, height, width, height);
            return rect;
        }
        if (i10 == 66) {
            rect.set(-1, 0, -1, height);
            return rect;
        }
        if (i10 != 130) {
            throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
        }
        rect.set(0, -1, width, -1);
        return rect;
    }

    private boolean E(Rect rect) {
        if (rect == null || rect.isEmpty() || this.f14700i.getWindowVisibility() != 0) {
            return false;
        }
        Object parent = this.f14700i.getParent();
        while (parent instanceof View) {
            View view = (View) parent;
            if (view.getAlpha() <= 0.0f || view.getVisibility() != 0) {
                return false;
            }
            parent = view.getParent();
        }
        return parent != null;
    }

    private static int F(int i10) {
        if (i10 == 19) {
            return 33;
        }
        if (i10 != 21) {
            return i10 != 22 ? 130 : 66;
        }
        return 17;
    }

    private boolean G(int i10, Rect rect) {
        k0 k0Var;
        f1 f1VarY = y();
        int i11 = this.f14703l;
        int iK = IntCompanionObject.MIN_VALUE;
        k0 k0Var2 = i11 == Integer.MIN_VALUE ? null : (k0) f1VarY.f(i11);
        if (i10 == 1 || i10 == 2) {
            k0Var = (k0) n4.b.d(f1VarY, f14694p, f14693o, k0Var2, i10, u0.D(this.f14700i) == 1, false);
        } else {
            if (i10 != 17 && i10 != 33 && i10 != 66 && i10 != 130) {
                throw new IllegalArgumentException("direction must be one of {FOCUS_FORWARD, FOCUS_BACKWARD, FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
            }
            Rect rect2 = new Rect();
            int i12 = this.f14703l;
            if (i12 != Integer.MIN_VALUE) {
                z(i12, rect2);
            } else if (rect != null) {
                rect2.set(rect);
            } else {
                D(this.f14700i, i10, rect2);
            }
            k0Var = (k0) n4.b.c(f1VarY, f14694p, f14693o, k0Var2, rect2, i10);
        }
        if (k0Var != null) {
            iK = f1VarY.k(f1VarY.j(k0Var));
        }
        return T(iK);
    }

    private boolean Q(int i10, int i11, Bundle bundle) {
        if (i11 == 1) {
            return T(i10);
        }
        if (i11 == 2) {
            return o(i10);
        }
        if (i11 != 64) {
            return i11 != 128 ? J(i10, i11, bundle) : n(i10);
        }
        return S(i10);
    }

    private boolean R(int i10, Bundle bundle) {
        return u0.d0(this.f14700i, i10, bundle);
    }

    private boolean S(int i10) {
        int i11;
        if (!this.f14699h.isEnabled() || !this.f14699h.isTouchExplorationEnabled() || (i11 = this.f14702k) == i10) {
            return false;
        }
        if (i11 != Integer.MIN_VALUE) {
            n(i11);
        }
        this.f14702k = i10;
        this.f14700i.invalidate();
        U(i10, 32768);
        return true;
    }

    private void V(int i10) {
        int i11 = this.f14704m;
        if (i11 == i10) {
            return;
        }
        this.f14704m = i10;
        U(i10, Uuid.SIZE_BITS);
        U(i11, Spliterator.NONNULL);
    }

    private boolean n(int i10) {
        if (this.f14702k != i10) {
            return false;
        }
        this.f14702k = IntCompanionObject.MIN_VALUE;
        this.f14700i.invalidate();
        U(i10, Character.MIN_SUPPLEMENTARY_CODE_POINT);
        return true;
    }

    private boolean p() {
        int i10 = this.f14703l;
        return i10 != Integer.MIN_VALUE && J(i10, 16, null);
    }

    private AccessibilityEvent q(int i10, int i11) {
        return i10 != -1 ? r(i10, i11) : s(i11);
    }

    private AccessibilityEvent r(int i10, int i11) {
        AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain(i11);
        k0 k0VarH = H(i10);
        accessibilityEventObtain.getText().add(k0VarH.B());
        accessibilityEventObtain.setContentDescription(k0VarH.s());
        accessibilityEventObtain.setScrollable(k0VarH.T());
        accessibilityEventObtain.setPassword(k0VarH.S());
        accessibilityEventObtain.setEnabled(k0VarH.M());
        accessibilityEventObtain.setChecked(k0VarH.J());
        L(i10, accessibilityEventObtain);
        if (accessibilityEventObtain.getText().isEmpty() && accessibilityEventObtain.getContentDescription() == null) {
            throw new RuntimeException("Callbacks must add text or a content description in populateEventForVirtualViewId()");
        }
        accessibilityEventObtain.setClassName(k0VarH.p());
        m0.c(accessibilityEventObtain, this.f14700i, i10);
        accessibilityEventObtain.setPackageName(this.f14700i.getContext().getPackageName());
        return accessibilityEventObtain;
    }

    private AccessibilityEvent s(int i10) {
        AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain(i10);
        this.f14700i.onInitializeAccessibilityEvent(accessibilityEventObtain);
        return accessibilityEventObtain;
    }

    private k0 t(int i10) {
        k0 k0VarY = k0.Y();
        k0VarY.u0(true);
        k0VarY.w0(true);
        k0VarY.m0("android.view.View");
        Rect rect = f14692n;
        k0VarY.i0(rect);
        k0VarY.j0(rect);
        k0VarY.H0(this.f14700i);
        N(i10, k0VarY);
        if (k0VarY.B() == null && k0VarY.s() == null) {
            throw new RuntimeException("Callbacks must add text or a content description in populateNodeForVirtualViewId()");
        }
        k0VarY.l(this.f14696e);
        if (this.f14696e.equals(rect)) {
            throw new RuntimeException("Callbacks must set parent bounds in populateNodeForVirtualViewId()");
        }
        int iJ = k0VarY.j();
        if ((iJ & 64) != 0) {
            throw new RuntimeException("Callbacks must not add ACTION_ACCESSIBILITY_FOCUS in populateNodeForVirtualViewId()");
        }
        if ((iJ & Uuid.SIZE_BITS) != 0) {
            throw new RuntimeException("Callbacks must not add ACTION_CLEAR_ACCESSIBILITY_FOCUS in populateNodeForVirtualViewId()");
        }
        k0VarY.F0(this.f14700i.getContext().getPackageName());
        k0VarY.Q0(this.f14700i, i10);
        if (this.f14702k == i10) {
            k0VarY.f0(true);
            k0VarY.a(Uuid.SIZE_BITS);
        } else {
            k0VarY.f0(false);
            k0VarY.a(64);
        }
        boolean z10 = this.f14703l == i10;
        if (z10) {
            k0VarY.a(2);
        } else if (k0VarY.N()) {
            k0VarY.a(1);
        }
        k0VarY.x0(z10);
        this.f14700i.getLocationOnScreen(this.f14698g);
        k0VarY.m(this.f14695d);
        if (this.f14695d.equals(rect)) {
            k0VarY.l(this.f14695d);
            if (k0VarY.f10682b != -1) {
                k0 k0VarY2 = k0.Y();
                for (int i11 = k0VarY.f10682b; i11 != -1; i11 = k0VarY2.f10682b) {
                    k0VarY2.I0(this.f14700i, -1);
                    k0VarY2.i0(f14692n);
                    N(i11, k0VarY2);
                    k0VarY2.l(this.f14696e);
                    Rect rect2 = this.f14695d;
                    Rect rect3 = this.f14696e;
                    rect2.offset(rect3.left, rect3.top);
                }
                k0VarY2.c0();
            }
            this.f14695d.offset(this.f14698g[0] - this.f14700i.getScrollX(), this.f14698g[1] - this.f14700i.getScrollY());
        }
        if (this.f14700i.getLocalVisibleRect(this.f14697f)) {
            this.f14697f.offset(this.f14698g[0] - this.f14700i.getScrollX(), this.f14698g[1] - this.f14700i.getScrollY());
            if (this.f14695d.intersect(this.f14697f)) {
                k0VarY.j0(this.f14695d);
                if (E(this.f14695d)) {
                    k0VarY.Y0(true);
                }
            }
        }
        return k0VarY;
    }

    private k0 u() {
        k0 k0VarZ = k0.Z(this.f14700i);
        u0.b0(this.f14700i, k0VarZ);
        ArrayList arrayList = new ArrayList();
        C(arrayList);
        if (k0VarZ.o() > 0 && arrayList.size() > 0) {
            throw new RuntimeException("Views cannot have both real and virtual children");
        }
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            k0VarZ.c(this.f14700i, ((Integer) arrayList.get(i10)).intValue());
        }
        return k0VarZ;
    }

    private f1 y() {
        ArrayList arrayList = new ArrayList();
        C(arrayList);
        f1 f1Var = new f1();
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            f1Var.l(((Integer) arrayList.get(i10)).intValue(), t(((Integer) arrayList.get(i10)).intValue()));
        }
        return f1Var;
    }

    private void z(int i10, Rect rect) {
        H(i10).l(rect);
    }

    public final int A() {
        return this.f14703l;
    }

    protected abstract int B(float f10, float f11);

    protected abstract void C(List list);

    k0 H(int i10) {
        return i10 == -1 ? u() : t(i10);
    }

    public final void I(boolean z10, int i10, Rect rect) {
        int i11 = this.f14703l;
        if (i11 != Integer.MIN_VALUE) {
            o(i11);
        }
        if (z10) {
            G(i10, rect);
        }
    }

    protected abstract boolean J(int i10, int i11, Bundle bundle);

    protected void K(AccessibilityEvent accessibilityEvent) {
    }

    protected void L(int i10, AccessibilityEvent accessibilityEvent) {
    }

    protected abstract void M(k0 k0Var);

    protected abstract void N(int i10, k0 k0Var);

    protected abstract void O(int i10, boolean z10);

    boolean P(int i10, int i11, Bundle bundle) {
        return i10 != -1 ? Q(i10, i11, bundle) : R(i11, bundle);
    }

    public final boolean T(int i10) {
        int i11;
        if ((!this.f14700i.isFocused() && !this.f14700i.requestFocus()) || (i11 = this.f14703l) == i10) {
            return false;
        }
        if (i11 != Integer.MIN_VALUE) {
            o(i11);
        }
        if (i10 == Integer.MIN_VALUE) {
            return false;
        }
        this.f14703l = i10;
        O(i10, true);
        U(i10, 8);
        return true;
    }

    public final boolean U(int i10, int i11) {
        ViewParent parent;
        if (i10 == Integer.MIN_VALUE || !this.f14699h.isEnabled() || (parent = this.f14700i.getParent()) == null) {
            return false;
        }
        return parent.requestSendAccessibilityEvent(this.f14700i, q(i10, i11));
    }

    @Override // f4.a
    public l0 b(View view) {
        if (this.f14701j == null) {
            this.f14701j = new c();
        }
        return this.f14701j;
    }

    @Override // f4.a
    public void f(View view, AccessibilityEvent accessibilityEvent) {
        super.f(view, accessibilityEvent);
        K(accessibilityEvent);
    }

    @Override // f4.a
    public void g(View view, k0 k0Var) {
        super.g(view, k0Var);
        M(k0Var);
    }

    public final boolean o(int i10) {
        if (this.f14703l != i10) {
            return false;
        }
        this.f14703l = IntCompanionObject.MIN_VALUE;
        O(i10, false);
        U(i10, 8);
        return true;
    }

    public final boolean v(MotionEvent motionEvent) {
        if (this.f14699h.isEnabled() && this.f14699h.isTouchExplorationEnabled()) {
            int action = motionEvent.getAction();
            if (action != 7 && action != 9) {
                if (action != 10 || this.f14704m == Integer.MIN_VALUE) {
                    return false;
                }
                V(IntCompanionObject.MIN_VALUE);
                return true;
            }
            int iB = B(motionEvent.getX(), motionEvent.getY());
            V(iB);
            if (iB != Integer.MIN_VALUE) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:18:0x0036  */
    public final boolean w(KeyEvent keyEvent) {
        int i10 = 0;
        if (keyEvent.getAction() != 1) {
            int keyCode = keyEvent.getKeyCode();
            if (keyCode != 61) {
                if (keyCode != 66) {
                    switch (keyCode) {
                        case 19:
                        case 20:
                        case 21:
                        case 22:
                            if (keyEvent.hasNoModifiers()) {
                                int iF = F(keyCode);
                                int repeatCount = keyEvent.getRepeatCount() + 1;
                                boolean z10 = false;
                                while (i10 < repeatCount && G(iF, null)) {
                                    i10++;
                                    z10 = true;
                                }
                                return z10;
                            }
                            break;
                        case 23:
                            if (keyEvent.hasNoModifiers() && keyEvent.getRepeatCount() == 0) {
                                p();
                                return true;
                            }
                            break;
                    }
                } else if (keyEvent.hasNoModifiers()) {
                    p();
                    return true;
                }
            } else {
                if (keyEvent.hasNoModifiers()) {
                    return G(2, null);
                }
                if (keyEvent.hasModifiers(1)) {
                    return G(1, null);
                }
            }
        }
        return false;
    }

    public final int x() {
        return this.f14702k;
    }
}
