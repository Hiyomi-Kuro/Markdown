package com.google.android.material.appbar;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
abstract class c extends CoordinatorLayout.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private d f7790a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f7791b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f7792c;

    public c() {
        this.f7791b = 0;
        this.f7792c = 0;
    }

    public int E() {
        d dVar = this.f7790a;
        if (dVar != null) {
            return dVar.b();
        }
        return 0;
    }

    protected void F(CoordinatorLayout coordinatorLayout, View view, int i10) {
        coordinatorLayout.I(view, i10);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.b
    public boolean l(CoordinatorLayout coordinatorLayout, View view, int i10) {
        F(coordinatorLayout, view, i10);
        if (this.f7790a == null) {
            this.f7790a = new d(view);
        }
        this.f7790a.c();
        this.f7790a.a();
        int i11 = this.f7791b;
        if (i11 != 0) {
            this.f7790a.e(i11);
            this.f7791b = 0;
        }
        int i12 = this.f7792c;
        if (i12 == 0) {
            return true;
        }
        this.f7790a.d(i12);
        this.f7792c = 0;
        return true;
    }

    public c(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f7791b = 0;
        this.f7792c = 0;
    }
}
