package com.google.android.material.appbar;

import android.view.View;
import f4.u0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final View f7793a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f7794b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f7795c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f7796d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f7797e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f7798f = true;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f7799g = true;

    public d(View view) {
        this.f7793a = view;
    }

    void a() {
        View view = this.f7793a;
        u0.Z(view, this.f7796d - (view.getTop() - this.f7794b));
        View view2 = this.f7793a;
        u0.Y(view2, this.f7797e - (view2.getLeft() - this.f7795c));
    }

    public int b() {
        return this.f7796d;
    }

    void c() {
        this.f7794b = this.f7793a.getTop();
        this.f7795c = this.f7793a.getLeft();
    }

    public boolean d(int i10) {
        if (!this.f7799g || this.f7797e == i10) {
            return false;
        }
        this.f7797e = i10;
        a();
        return true;
    }

    public boolean e(int i10) {
        if (!this.f7798f || this.f7796d == i10) {
            return false;
        }
        this.f7796d = i10;
        a();
        return true;
    }
}
