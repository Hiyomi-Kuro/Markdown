package com.capacitorjs.plugins.statusbar;

import b7.a;
import com.getcapacitor.a1;
import com.getcapacitor.j0;
import com.getcapacitor.u0;
import com.getcapacitor.v0;
import d7.b;
import h7.g;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
@b(name = "StatusBar")
public class StatusBarPlugin extends u0 {
    private a implementation;

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$hide$2(v0 v0Var) {
        this.implementation.d();
        v0Var.w();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setBackgroundColor$1(String str, v0 v0Var) {
        try {
            this.implementation.e(g.a(str.toUpperCase(Locale.ROOT)));
            v0Var.w();
        } catch (IllegalArgumentException unused) {
            v0Var.q("Invalid color provided. Must be a hex string (ex: #ff0000");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setOverlaysWebView$4(Boolean bool, v0 v0Var) {
        this.implementation.f(bool);
        v0Var.w();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setStyle$0(String str, v0 v0Var) {
        this.implementation.g(str);
        v0Var.w();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$show$3(v0 v0Var) {
        this.implementation.h();
        v0Var.w();
    }

    @a1
    public void getInfo(v0 v0Var) {
        b7.b bVarA = this.implementation.a();
        j0 j0Var = new j0();
        j0Var.put("visible", bVarA.d());
        j0Var.j("style", bVarA.b());
        j0Var.j("color", bVarA.a());
        j0Var.put("overlays", bVarA.c());
        v0Var.x(j0Var);
    }

    @a1
    public void hide(final v0 v0Var) {
        getBridge().j(new Runnable() { // from class: b7.e
            @Override // java.lang.Runnable
            public final void run() {
                StatusBarPlugin.this.lambda$hide$2(v0Var);
            }
        });
    }

    @Override // com.getcapacitor.u0
    public void load() {
        this.implementation = new a(getActivity());
    }

    @a1
    public void setBackgroundColor(final v0 v0Var) {
        final String strN = v0Var.n("color");
        if (strN == null) {
            v0Var.q("Color must be provided");
        } else {
            getBridge().j(new Runnable() { // from class: b7.d
                @Override // java.lang.Runnable
                public final void run() {
                    StatusBarPlugin.this.lambda$setBackgroundColor$1(strN, v0Var);
                }
            });
        }
    }

    @a1
    public void setOverlaysWebView(final v0 v0Var) {
        final Boolean boolE = v0Var.e("overlay", Boolean.TRUE);
        getBridge().j(new Runnable() { // from class: b7.g
            @Override // java.lang.Runnable
            public final void run() {
                StatusBarPlugin.this.lambda$setOverlaysWebView$4(boolE, v0Var);
            }
        });
    }

    @a1
    public void setStyle(final v0 v0Var) {
        final String strN = v0Var.n("style");
        if (strN == null) {
            v0Var.q("Style must be provided");
        } else {
            getBridge().j(new Runnable() { // from class: b7.f
                @Override // java.lang.Runnable
                public final void run() {
                    StatusBarPlugin.this.lambda$setStyle$0(strN, v0Var);
                }
            });
        }
    }

    @a1
    public void show(final v0 v0Var) {
        getBridge().j(new Runnable() { // from class: b7.c
            @Override // java.lang.Runnable
            public final void run() {
                StatusBarPlugin.this.lambda$show$3(v0Var);
            }
        });
    }
}
