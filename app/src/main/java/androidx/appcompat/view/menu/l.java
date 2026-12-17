package androidx.appcompat.view.menu;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.Display;
import android.view.View;
import android.view.WindowManager;
import android.widget.PopupWindow;
import f4.s;
import f4.u0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f1495a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final g f1496b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f1497c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f1498d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f1499e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private View f1500f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f1501g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f1502h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private m.a f1503i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private k f1504j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private PopupWindow.OnDismissListener f1505k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final PopupWindow.OnDismissListener f1506l;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class a implements PopupWindow.OnDismissListener {
        a() {
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            l.this.e();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static class b {
        static void a(Display display, Point point) {
            display.getRealSize(point);
        }
    }

    public l(Context context, g gVar, View view, boolean z10, int i10) {
        this(context, gVar, view, z10, i10, 0);
    }

    private k a() {
        Display defaultDisplay = ((WindowManager) this.f1495a.getSystemService("window")).getDefaultDisplay();
        Point point = new Point();
        b.a(defaultDisplay, point);
        k dVar = Math.min(point.x, point.y) >= this.f1495a.getResources().getDimensionPixelSize(h.d.f11107a) ? new d(this.f1495a, this.f1500f, this.f1498d, this.f1499e, this.f1497c) : new q(this.f1495a, this.f1496b, this.f1500f, this.f1498d, this.f1499e, this.f1497c);
        dVar.l(this.f1496b);
        dVar.u(this.f1506l);
        dVar.p(this.f1500f);
        dVar.h(this.f1503i);
        dVar.r(this.f1502h);
        dVar.s(this.f1501g);
        return dVar;
    }

    private void l(int i10, int i11, boolean z10, boolean z11) {
        k kVarC = c();
        kVarC.v(z11);
        if (z10) {
            if ((s.b(this.f1501g, u0.D(this.f1500f)) & 7) == 5) {
                i10 -= this.f1500f.getWidth();
            }
            kVarC.t(i10);
            kVarC.w(i11);
            int i12 = (int) ((this.f1495a.getResources().getDisplayMetrics().density * 48.0f) / 2.0f);
            kVarC.q(new Rect(i10 - i12, i11 - i12, i10 + i12, i11 + i12));
        }
        kVarC.b();
    }

    public void b() {
        if (d()) {
            this.f1504j.dismiss();
        }
    }

    public k c() {
        if (this.f1504j == null) {
            this.f1504j = a();
        }
        return this.f1504j;
    }

    public boolean d() {
        k kVar = this.f1504j;
        return kVar != null && kVar.a();
    }

    protected void e() {
        this.f1504j = null;
        PopupWindow.OnDismissListener onDismissListener = this.f1505k;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
    }

    public void f(View view) {
        this.f1500f = view;
    }

    public void g(boolean z10) {
        this.f1502h = z10;
        k kVar = this.f1504j;
        if (kVar != null) {
            kVar.r(z10);
        }
    }

    public void h(int i10) {
        this.f1501g = i10;
    }

    public void i(PopupWindow.OnDismissListener onDismissListener) {
        this.f1505k = onDismissListener;
    }

    public void j(m.a aVar) {
        this.f1503i = aVar;
        k kVar = this.f1504j;
        if (kVar != null) {
            kVar.h(aVar);
        }
    }

    public void k() {
        if (!m()) {
            throw new IllegalStateException("MenuPopupHelper cannot be used without an anchor");
        }
    }

    public boolean m() {
        if (d()) {
            return true;
        }
        if (this.f1500f == null) {
            return false;
        }
        l(0, 0, false, false);
        return true;
    }

    public boolean n(int i10, int i11) {
        if (d()) {
            return true;
        }
        if (this.f1500f == null) {
            return false;
        }
        l(i10, i11, true, true);
        return true;
    }

    public l(Context context, g gVar, View view, boolean z10, int i10, int i11) {
        this.f1501g = 8388611;
        this.f1506l = new a();
        this.f1495a = context;
        this.f1496b = gVar;
        this.f1500f = view;
        this.f1497c = z10;
        this.f1498d = i10;
        this.f1499e = i11;
    }
}
