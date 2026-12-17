package com.google.android.material.textfield;

import android.content.Context;
import android.text.Editable;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.widget.EditText;
import com.google.android.material.internal.CheckableImageButton;
import g4.k0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
abstract class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final TextInputLayout f8403a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final r f8404b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final Context f8405c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final CheckableImageButton f8406d;

    s(r rVar) {
        this.f8403a = rVar.f8385p;
        this.f8404b = rVar;
        this.f8405c = rVar.getContext();
        this.f8406d = rVar.r();
    }

    void a(Editable editable) {
    }

    void b(CharSequence charSequence, int i10, int i11, int i12) {
    }

    int c() {
        return 0;
    }

    int d() {
        return 0;
    }

    View.OnFocusChangeListener e() {
        return null;
    }

    View.OnClickListener f() {
        return null;
    }

    View.OnFocusChangeListener g() {
        return null;
    }

    g4.c.b h() {
        return null;
    }

    boolean i(int i10) {
        return true;
    }

    boolean j() {
        return false;
    }

    boolean k() {
        return false;
    }

    boolean l() {
        return false;
    }

    boolean m() {
        return false;
    }

    void n(EditText editText) {
    }

    void o(View view, k0 k0Var) {
    }

    void p(View view, AccessibilityEvent accessibilityEvent) {
    }

    void q(boolean z10) {
    }

    final void r() {
        this.f8404b.K(false);
    }

    void s() {
    }

    boolean t() {
        return false;
    }

    void u() {
    }
}
