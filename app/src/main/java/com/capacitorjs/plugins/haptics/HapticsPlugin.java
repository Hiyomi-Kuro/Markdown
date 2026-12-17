package com.capacitorjs.plugins.haptics;

import com.getcapacitor.a1;
import com.getcapacitor.u0;
import com.getcapacitor.v0;
import d7.b;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
@b(name = "Haptics")
public class HapticsPlugin extends u0 {
    private a implementation;

    @a1
    public void impact(v0 v0Var) {
        this.implementation.b(a7.a.j(v0Var.n("style")));
        v0Var.w();
    }

    @Override // com.getcapacitor.u0
    public void load() {
        this.implementation = new a(getContext());
    }

    @a1
    public void notification(v0 v0Var) {
        this.implementation.b(a7.b.j(v0Var.n("type")));
        v0Var.w();
    }

    @a1
    public void selectionChanged(v0 v0Var) {
        this.implementation.c();
        v0Var.w();
    }

    @a1
    public void selectionEnd(v0 v0Var) {
        this.implementation.d();
        v0Var.w();
    }

    @a1
    public void selectionStart(v0 v0Var) {
        this.implementation.e();
        v0Var.w();
    }

    @a1
    public void vibrate(v0 v0Var) {
        this.implementation.f(v0Var.i("duration", 300).intValue());
        v0Var.w();
    }
}
