package com.google.android.material.internal;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.ColorDrawable;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewParent;
import android.view.inputmethod.InputMethodManager;
import f4.f0;
import f4.u0;
import f4.u1;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class m {

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static class a implements Runnable {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ View f8231p;

        a(View view) {
            this.f8231p = view;
        }

        @Override // java.lang.Runnable
        public void run() {
            ((InputMethodManager) this.f8231p.getContext().getSystemService("input_method")).showSoftInput(this.f8231p, 1);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static class b implements f0 {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ d f8232p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ e f8233q;

        b(d dVar, e eVar) {
            this.f8232p = dVar;
            this.f8233q = eVar;
        }

        @Override // f4.f0
        public u1 a(View view, u1 u1Var) {
            return this.f8232p.a(view, u1Var, new e(this.f8233q));
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static class c implements View.OnAttachStateChangeListener {
        c() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            view.removeOnAttachStateChangeListener(this);
            u0.l0(view);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public interface d {
        u1 a(View view, u1 u1Var, e eVar);
    }

    public static void a(View view, d dVar) {
        u0.C0(view, new b(dVar, new e(u0.I(view), view.getPaddingTop(), u0.H(view), view.getPaddingBottom())));
        g(view);
    }

    public static float b(Context context, int i10) {
        return TypedValue.applyDimension(1, i10, context.getResources().getDisplayMetrics());
    }

    public static Integer c(View view) {
        if (view.getBackground() instanceof ColorDrawable) {
            return Integer.valueOf(((ColorDrawable) view.getBackground()).getColor());
        }
        return null;
    }

    public static float d(View view) {
        float fX = 0.0f;
        for (ViewParent parent = view.getParent(); parent instanceof View; parent = parent.getParent()) {
            fX += u0.x((View) parent);
        }
        return fX;
    }

    public static boolean e(View view) {
        return u0.D(view) == 1;
    }

    public static PorterDuff.Mode f(int i10, PorterDuff.Mode mode) {
        if (i10 == 3) {
            return PorterDuff.Mode.SRC_OVER;
        }
        if (i10 == 5) {
            return PorterDuff.Mode.SRC_IN;
        }
        if (i10 == 9) {
            return PorterDuff.Mode.SRC_ATOP;
        }
        switch (i10) {
            case 14:
                return PorterDuff.Mode.MULTIPLY;
            case 15:
                return PorterDuff.Mode.SCREEN;
            case 16:
                return PorterDuff.Mode.ADD;
            default:
                return mode;
        }
    }

    public static void g(View view) {
        if (u0.S(view)) {
            u0.l0(view);
        } else {
            view.addOnAttachStateChangeListener(new c());
        }
    }

    public static void h(View view) {
        view.requestFocus();
        view.post(new a(view));
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f8234a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f8235b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f8236c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f8237d;

        public e(int i10, int i11, int i12, int i13) {
            this.f8234a = i10;
            this.f8235b = i11;
            this.f8236c = i12;
            this.f8237d = i13;
        }

        public e(e eVar) {
            this.f8234a = eVar.f8234a;
            this.f8235b = eVar.f8235b;
            this.f8236c = eVar.f8236c;
            this.f8237d = eVar.f8237d;
        }
    }
}
