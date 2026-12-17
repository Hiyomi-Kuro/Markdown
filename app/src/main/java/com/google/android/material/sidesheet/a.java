package com.google.android.material.sidesheet;

import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class a extends b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final SideSheetBehavior f8270a;

    a(SideSheetBehavior sideSheetBehavior) {
        this.f8270a = sideSheetBehavior;
    }

    private boolean j(View view) {
        return view.getLeft() > (e() - d()) / 2;
    }

    private boolean k(float f10, float f11) {
        return c.a(f10, f11) && f11 > ((float) this.f8270a.f0());
    }

    @Override // com.google.android.material.sidesheet.b
    int a(ViewGroup.MarginLayoutParams marginLayoutParams) {
        return marginLayoutParams.rightMargin;
    }

    @Override // com.google.android.material.sidesheet.b
    float b(int i10) {
        float fE = e();
        return (fE - i10) / (fE - d());
    }

    @Override // com.google.android.material.sidesheet.b
    int c(View view, float f10, float f11) {
        if (f10 < 0.0f) {
            return 3;
        }
        if (l(view, f10)) {
            return (k(f10, f11) || j(view)) ? 5 : 3;
        }
        if (f10 != 0.0f && c.a(f10, f11)) {
            return 5;
        }
        int left = view.getLeft();
        return Math.abs(left - d()) < Math.abs(left - e()) ? 3 : 5;
    }

    @Override // com.google.android.material.sidesheet.b
    int d() {
        return Math.max(0, (e() - this.f8270a.W()) - this.f8270a.c0());
    }

    @Override // com.google.android.material.sidesheet.b
    int e() {
        return this.f8270a.e0();
    }

    @Override // com.google.android.material.sidesheet.b
    int f(View view) {
        return view.getLeft() - this.f8270a.c0();
    }

    @Override // com.google.android.material.sidesheet.b
    int g() {
        return 0;
    }

    @Override // com.google.android.material.sidesheet.b
    boolean h(View view, int i10, boolean z10) {
        int iD0 = this.f8270a.d0(i10);
        n4.c cVarG0 = this.f8270a.g0();
        if (cVarG0 == null) {
            return false;
        }
        if (z10) {
            return cVarG0.F(iD0, view.getTop());
        }
        return cVarG0.H(view, iD0, view.getTop());
    }

    @Override // com.google.android.material.sidesheet.b
    void i(ViewGroup.MarginLayoutParams marginLayoutParams, int i10, int i11) {
        int iE0 = this.f8270a.e0();
        if (i10 <= iE0) {
            marginLayoutParams.rightMargin = iE0 - i10;
        }
    }

    boolean l(View view, float f10) {
        return Math.abs(((float) view.getRight()) + (f10 * this.f8270a.a0())) > this.f8270a.b0();
    }
}
