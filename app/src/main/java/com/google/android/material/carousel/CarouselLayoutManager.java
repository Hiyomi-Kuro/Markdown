package com.google.android.material.carousel;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.Rect;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.g;
import e4.h;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class CarouselLayoutManager extends RecyclerView.o implements com.google.android.material.carousel.a {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f7946s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f7947t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f7948u;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private com.google.android.material.carousel.b f7951x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private com.google.android.material.carousel.d f7952y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private com.google.android.material.carousel.c f7953z;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f7949v = false;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final c f7950w = new c();
    private int A = 0;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class a extends g {
        a(Context context) {
            super(context);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.y
        public PointF a(int i10) {
            if (CarouselLayoutManager.this.f7952y == null) {
                return null;
            }
            CarouselLayoutManager carouselLayoutManager = CarouselLayoutManager.this;
            return new PointF(carouselLayoutManager.l2(carouselLayoutManager.f7952y.f(), i10) - CarouselLayoutManager.this.f7946s, 0.0f);
        }

        @Override // androidx.recyclerview.widget.g
        public int t(View view, int i10) {
            CarouselLayoutManager carouselLayoutManager = CarouselLayoutManager.this;
            return (int) (CarouselLayoutManager.this.f7946s - carouselLayoutManager.l2(carouselLayoutManager.f7952y.f(), CarouselLayoutManager.this.k0(view)));
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        View f7955a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        float f7956b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        d f7957c;

        b(View view, float f10, d dVar) {
            this.f7955a = view;
            this.f7956b = f10;
            this.f7957c = dVar;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static class c extends RecyclerView.n {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Paint f7958a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private List f7959b;

        c() {
            Paint paint = new Paint();
            this.f7958a = paint;
            this.f7959b = Collections.unmodifiableList(new ArrayList());
            paint.setStrokeWidth(5.0f);
            paint.setColor(-65281);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.n
        public void i(Canvas canvas, RecyclerView recyclerView, RecyclerView.z zVar) {
            super.i(canvas, recyclerView, zVar);
            this.f7958a.setStrokeWidth(recyclerView.getResources().getDimension(p7.c.f16199f));
            for (com.google.android.material.carousel.c.C0129c c0129c : (java.lang.Iterable<com.google.android.material.carousel.c.C0129c>) this.f7959b) {
                this.f7958a.setColor(u3.a.c(-65281, -16776961, c0129c.f7975c));
                canvas.drawLine(c0129c.f7974b, ((CarouselLayoutManager) recyclerView.getLayoutManager()).k2(), c0129c.f7974b, ((CarouselLayoutManager) recyclerView.getLayoutManager()).h2(), this.f7958a);
            }
        }

        void j(List list) {
            this.f7959b = Collections.unmodifiableList(list);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final com.google.android.material.carousel.c.C0129c f7960a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final com.google.android.material.carousel.c.C0129c f7961b;

        d(com.google.android.material.carousel.c.C0129c c0129c, com.google.android.material.carousel.c.C0129c c0129c2) {
            h.a(c0129c.f7973a <= c0129c2.f7973a);
            this.f7960a = c0129c;
            this.f7961b = c0129c2;
        }
    }

    public CarouselLayoutManager() {
        v2(new e());
    }

    private void U1(View view, int i10, float f10) {
        float fD = this.f7953z.d() / 2.0f;
        f(view, i10);
        C0(view, (int) (f10 - fD), k2(), (int) (f10 + fD), h2());
    }

    private int V1(int i10, int i11) {
        return n2() ? i10 - i11 : i10 + i11;
    }

    private int W1(int i10, int i11) {
        return n2() ? i10 + i11 : i10 - i11;
    }

    private void X1(RecyclerView.u uVar, RecyclerView.z zVar, int i10) {
        int iA2 = a2(i10);
        while (i10 < zVar.b()) {
            b bVarR2 = r2(uVar, iA2, i10);
            if (o2(bVarR2.f7956b, bVarR2.f7957c)) {
                return;
            }
            iA2 = V1(iA2, (int) this.f7953z.d());
            if (!p2(bVarR2.f7956b, bVarR2.f7957c)) {
                U1(bVarR2.f7955a, -1, bVarR2.f7956b);
            }
            i10++;
        }
    }

    private void Y1(RecyclerView.u uVar, int i10) {
        int iA2 = a2(i10);
        while (i10 >= 0) {
            b bVarR2 = r2(uVar, iA2, i10);
            if (p2(bVarR2.f7956b, bVarR2.f7957c)) {
                return;
            }
            iA2 = W1(iA2, (int) this.f7953z.d());
            if (!o2(bVarR2.f7956b, bVarR2.f7957c)) {
                U1(bVarR2.f7955a, 0, bVarR2.f7956b);
            }
            i10--;
        }
    }

    private float Z1(View view, float f10, d dVar) {
        com.google.android.material.carousel.c.C0129c c0129c = dVar.f7960a;
        float f11 = c0129c.f7974b;
        com.google.android.material.carousel.c.C0129c c0129c2 = dVar.f7961b;
        float fB = q7.a.b(f11, c0129c2.f7974b, c0129c.f7973a, c0129c2.f7973a, f10);
        if (dVar.f7961b != this.f7953z.c() && dVar.f7960a != this.f7953z.h()) {
            return fB;
        }
        RecyclerView.p pVar = (RecyclerView.p) view.getLayoutParams();
        float fD = (((ViewGroup.MarginLayoutParams) pVar).rightMargin + ((ViewGroup.MarginLayoutParams) pVar).leftMargin) / this.f7953z.d();
        com.google.android.material.carousel.c.C0129c c0129c3 = dVar.f7961b;
        return fB + ((f10 - c0129c3.f7973a) * ((1.0f - c0129c3.f7975c) + fD));
    }

    private int a2(int i10) {
        return V1(j2() - this.f7946s, (int) (this.f7953z.d() * i10));
    }

    private int b2(RecyclerView.z zVar, com.google.android.material.carousel.d dVar) {
        boolean zN2 = n2();
        com.google.android.material.carousel.c cVarG = zN2 ? dVar.g() : dVar.h();
        com.google.android.material.carousel.c.C0129c c0129cA = zN2 ? cVarG.a() : cVarG.f();
        float fB = (((zVar.b() - 1) * cVarG.d()) + f0()) * (zN2 ? -1.0f : 1.0f);
        float fJ2 = c0129cA.f7973a - j2();
        float fI2 = i2() - c0129cA.f7973a;
        if (Math.abs(fJ2) > Math.abs(fB)) {
            return 0;
        }
        return (int) ((fB - fJ2) + fI2);
    }

    private static int c2(int i10, int i11, int i12, int i13) {
        int i14 = i11 + i10;
        if (i14 < i12) {
            return i12 - i11;
        }
        return i14 > i13 ? i13 - i11 : i10;
    }

    private int d2(com.google.android.material.carousel.d dVar) {
        boolean zN2 = n2();
        com.google.android.material.carousel.c cVarH = zN2 ? dVar.h() : dVar.g();
        return (int) (((i0() * (zN2 ? 1 : -1)) + j2()) - W1((int) (zN2 ? cVarH.f() : cVarH.a()).f7973a, (int) (cVarH.d() / 2.0f)));
    }

    private void e2(RecyclerView.u uVar, RecyclerView.z zVar) {
        t2(uVar);
        if (K() == 0) {
            Y1(uVar, this.A - 1);
            X1(uVar, zVar, this.A);
        } else {
            int iK0 = k0(J(0));
            int iK1 = k0(J(K() - 1));
            Y1(uVar, iK0 - 1);
            X1(uVar, zVar, iK1 + 1);
        }
        y2();
    }

    private float f2(View view) {
        Rect rect = new Rect();
        super.Q(view, rect);
        return rect.centerX();
    }

    private float g2(float f10, d dVar) {
        com.google.android.material.carousel.c.C0129c c0129c = dVar.f7960a;
        float f11 = c0129c.f7976d;
        com.google.android.material.carousel.c.C0129c c0129c2 = dVar.f7961b;
        return q7.a.b(f11, c0129c2.f7976d, c0129c.f7974b, c0129c2.f7974b, f10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int h2() {
        return X() - e0();
    }

    private int i2() {
        if (n2()) {
            return 0;
        }
        return r0();
    }

    private int j2() {
        if (n2()) {
            return r0();
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int k2() {
        return j0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int l2(com.google.android.material.carousel.c cVar, int i10) {
        return n2() ? (int) (((a() - cVar.f().f7973a) - (i10 * cVar.d())) - (cVar.d() / 2.0f)) : (int) (((i10 * cVar.d()) - cVar.a().f7973a) + (cVar.d() / 2.0f));
    }

    private static d m2(List list, float f10, boolean z10) {
        float f11 = Float.MAX_VALUE;
        float f12 = Float.MAX_VALUE;
        float f13 = Float.MAX_VALUE;
        float f14 = -3.4028235E38f;
        int i10 = -1;
        int i11 = -1;
        int i12 = -1;
        int i13 = -1;
        for (int i14 = 0; i14 < list.size(); i14++) {
            com.google.android.material.carousel.c.C0129c c0129c = (com.google.android.material.carousel.c.C0129c) list.get(i14);
            float f15 = z10 ? c0129c.f7974b : c0129c.f7973a;
            float fAbs = Math.abs(f15 - f10);
            if (f15 <= f10 && fAbs <= f11) {
                i10 = i14;
                f11 = fAbs;
            }
            if (f15 > f10 && fAbs <= f12) {
                i12 = i14;
                f12 = fAbs;
            }
            if (f15 <= f13) {
                i11 = i14;
                f13 = f15;
            }
            if (f15 > f14) {
                i13 = i14;
                f14 = f15;
            }
        }
        if (i10 == -1) {
            i10 = i11;
        }
        if (i12 == -1) {
            i12 = i13;
        }
        return new d((com.google.android.material.carousel.c.C0129c) list.get(i10), (com.google.android.material.carousel.c.C0129c) list.get(i12));
    }

    private boolean n2() {
        return a0() == 1;
    }

    private boolean o2(float f10, d dVar) {
        int iW1 = W1((int) f10, (int) (g2(f10, dVar) / 2.0f));
        if (n2()) {
            return iW1 < 0;
        }
        return iW1 > a();
    }

    private boolean p2(float f10, d dVar) {
        int iV1 = V1((int) f10, (int) (g2(f10, dVar) / 2.0f));
        if (n2()) {
            return iV1 > a();
        }
        return iV1 < 0;
    }

    private void q2() {
        if (this.f7949v && Log.isLoggable("CarouselLayoutManager", 3)) {
            Log.d("CarouselLayoutManager", "internal representation of views on the screen");
            for (int i10 = 0; i10 < K(); i10++) {
                View viewJ = J(i10);
                Log.d("CarouselLayoutManager", "item position " + k0(viewJ) + ", center:" + f2(viewJ) + ", child index:" + i10);
            }
            Log.d("CarouselLayoutManager", "==============");
        }
    }

    private b r2(RecyclerView.u uVar, float f10, int i10) {
        float fD = this.f7953z.d() / 2.0f;
        View viewO = uVar.o(i10);
        D0(viewO, 0, 0);
        float fV1 = V1((int) f10, (int) fD);
        d dVarM2 = m2(this.f7953z.e(), fV1, false);
        float fZ1 = Z1(viewO, fV1, dVarM2);
        w2(viewO, fV1, dVarM2);
        return new b(viewO, fZ1, dVarM2);
    }

    private void s2(View view, float f10, float f11, Rect rect) {
        float fV1 = V1((int) f10, (int) f11);
        d dVarM2 = m2(this.f7953z.e(), fV1, false);
        float fZ1 = Z1(view, fV1, dVarM2);
        w2(view, fV1, dVarM2);
        super.Q(view, rect);
        view.offsetLeftAndRight((int) (fZ1 - (rect.left + f11)));
    }

    private void t2(RecyclerView.u uVar) {
        while (K() > 0) {
            View viewJ = J(0);
            float fF2 = f2(viewJ);
            if (!p2(fF2, m2(this.f7953z.e(), fF2, true))) {
                break;
            } else {
                p1(viewJ, uVar);
            }
        }
        while (K() - 1 >= 0) {
            View viewJ2 = J(K() - 1);
            float fF3 = f2(viewJ2);
            if (!o2(fF3, m2(this.f7953z.e(), fF3, true))) {
                return;
            } else {
                p1(viewJ2, uVar);
            }
        }
    }

    private int u2(int i10, RecyclerView.u uVar, RecyclerView.z zVar) {
        if (K() == 0 || i10 == 0) {
            return 0;
        }
        int iC2 = c2(i10, this.f7946s, this.f7947t, this.f7948u);
        this.f7946s += iC2;
        x2();
        float fD = this.f7953z.d() / 2.0f;
        int iA2 = a2(k0(J(0)));
        Rect rect = new Rect();
        for (int i11 = 0; i11 < K(); i11++) {
            s2(J(i11), iA2, fD, rect);
            iA2 = V1(iA2, (int) this.f7953z.d());
        }
        e2(uVar, zVar);
        return iC2;
    }

    private void w2(View view, float f10, d dVar) {
    }

    private void x2() {
        int i10 = this.f7948u;
        int i11 = this.f7947t;
        if (i10 <= i11) {
            this.f7953z = n2() ? this.f7952y.h() : this.f7952y.g();
        } else {
            this.f7953z = this.f7952y.i(this.f7946s, i11, i10);
        }
        this.f7950w.j(this.f7953z.e());
    }

    private void y2() {
        if (!this.f7949v || K() < 1) {
            return;
        }
        int i10 = 0;
        while (i10 < K() - 1) {
            int iK0 = k0(J(i10));
            int i11 = i10 + 1;
            int iK1 = k0(J(i11));
            if (iK0 > iK1) {
                q2();
                throw new IllegalStateException("Detected invalid child order. Child at index [" + i10 + "] had adapter position [" + iK0 + "] and child at index [" + i11 + "] had adapter position [" + iK1 + "].");
            }
            i10 = i11;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void A1(int i10) {
        com.google.android.material.carousel.d dVar = this.f7952y;
        if (dVar == null) {
            return;
        }
        this.f7946s = l2(dVar.f(), i10);
        this.A = x3.a.b(i10, 0, Math.max(0, Z() - 1));
        x2();
        w1();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void D0(View view, int i10, int i11) {
        throw new IllegalStateException("All children of a RecyclerView using CarouselLayoutManager must use MaskableFrameLayout as their root ViewGroup.");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public RecyclerView.p E() {
        return new RecyclerView.p(-2, -2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void L1(RecyclerView recyclerView, RecyclerView.z zVar, int i10) {
        a aVar = new a(recyclerView.getContext());
        aVar.p(i10);
        M1(aVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void N0(AccessibilityEvent accessibilityEvent) {
        super.N0(accessibilityEvent);
        if (K() > 0) {
            accessibilityEvent.setFromIndex(k0(J(0)));
            accessibilityEvent.setToIndex(k0(J(K() - 1)));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void Q(View view, Rect rect) {
        super.Q(view, rect);
        float fCenterX = rect.centerX();
        float fWidth = (rect.width() - g2(fCenterX, m2(this.f7953z.e(), fCenterX, true))) / 2.0f;
        rect.set((int) (rect.left + fWidth), rect.top, (int) (rect.right - fWidth), rect.bottom);
    }

    @Override // com.google.android.material.carousel.a
    public int a() {
        return r0();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void a1(RecyclerView.u uVar, RecyclerView.z zVar) {
        if (zVar.b() <= 0) {
            n1(uVar);
            this.A = 0;
            return;
        }
        boolean zN2 = n2();
        boolean z10 = this.f7952y == null;
        if (z10) {
            View viewO = uVar.o(0);
            D0(viewO, 0, 0);
            com.google.android.material.carousel.c cVarB = this.f7951x.b(this, viewO);
            if (zN2) {
                cVarB = com.google.android.material.carousel.c.j(cVarB);
            }
            this.f7952y = com.google.android.material.carousel.d.e(this, cVarB);
        }
        int iD2 = d2(this.f7952y);
        int iB2 = b2(zVar, this.f7952y);
        int i10 = zN2 ? iB2 : iD2;
        this.f7947t = i10;
        if (zN2) {
            iB2 = iD2;
        }
        this.f7948u = iB2;
        if (z10) {
            this.f7946s = iD2;
        } else {
            int i11 = this.f7946s;
            this.f7946s = i11 + c2(0, i11, i10, iB2);
        }
        this.A = x3.a.b(this.A, 0, zVar.b());
        x2();
        x(uVar);
        e2(uVar, zVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void b1(RecyclerView.z zVar) {
        super.b1(zVar);
        if (K() == 0) {
            this.A = 0;
        } else {
            this.A = k0(J(0));
        }
        y2();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public boolean l() {
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int r(RecyclerView.z zVar) {
        return (int) this.f7952y.f().d();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int s(RecyclerView.z zVar) {
        return this.f7946s;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int t(RecyclerView.z zVar) {
        return this.f7948u - this.f7947t;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public boolean v1(RecyclerView recyclerView, View view, Rect rect, boolean z10, boolean z11) {
        com.google.android.material.carousel.d dVar = this.f7952y;
        if (dVar == null) {
            return false;
        }
        int iL2 = l2(dVar.f(), k0(view)) - this.f7946s;
        if (z11 || iL2 == 0) {
            return false;
        }
        recyclerView.scrollBy(iL2, 0);
        return true;
    }

    public void v2(com.google.android.material.carousel.b bVar) {
        this.f7951x = bVar;
        this.f7952y = null;
        w1();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int z1(int i10, RecyclerView.u uVar, RecyclerView.z zVar) {
        if (l()) {
            return u2(i10, uVar, zVar);
        }
        return 0;
    }
}
