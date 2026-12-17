package com.google.android.material.bottomsheet;

import android.view.View;
import f4.h1;
import f4.u1;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
class a extends h1.b {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final View f7892r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f7893s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f7894t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final int[] f7895u;

    public a(View view) {
        super(0);
        this.f7895u = new int[2];
        this.f7892r = view;
    }

    @Override // f4.h1.b
    public void c(h1 h1Var) {
        this.f7892r.setTranslationY(0.0f);
    }

    @Override // f4.h1.b
    public void d(h1 h1Var) {
        this.f7892r.getLocationOnScreen(this.f7895u);
        this.f7893s = this.f7895u[1];
    }

    @Override // f4.h1.b
    public u1 e(u1 u1Var, List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            h1 h1Var = (h1) it.next();
            if ((h1Var.d() & u1.m.c()) != 0) {
                this.f7892r.setTranslationY(q7.a.c(this.f7894t, 0, h1Var.c()));
                break;
            }
        }
        return u1Var;
    }

    @Override // f4.h1.b
    public h1.a f(h1 h1Var, h1.a aVar) {
        this.f7892r.getLocationOnScreen(this.f7895u);
        int i10 = this.f7893s - this.f7895u[1];
        this.f7894t = i10;
        this.f7892r.setTranslationY(i10);
        return aVar;
    }
}
