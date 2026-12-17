package com.getcapacitor;

import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class j extends androidx.appcompat.app.c {
    protected h S;
    protected c0 U;
    protected boolean T = true;
    protected int V = 0;
    protected List W = new ArrayList();
    protected final h.a X = new h.a(this);

    @Override // androidx.fragment.app.j, c.j, android.app.Activity
    protected void onActivityResult(int i10, int i11, Intent intent) {
        h hVar = this.S;
        if (hVar == null || hVar.X(i10, i11, intent)) {
            return;
        }
        super.onActivityResult(i10, i11, intent);
    }

    @Override // androidx.appcompat.app.c, c.j, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        h hVar = this.S;
        if (hVar == null) {
            return;
        }
        hVar.Y(configuration);
    }

    @Override // androidx.fragment.app.j, c.j, q3.g, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.X.e(bundle);
        getApplication().setTheme(c7.c.f7085a);
        setTheme(c7.c.f7085a);
        setContentView(c7.b.f7084a);
        try {
            this.X.b(new z0(getAssets()).a());
        } catch (y0 e10) {
            l0.e("Error loading plugins.", e10);
        }
        z0();
    }

    @Override // androidx.appcompat.app.c, androidx.fragment.app.j, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.S.Z();
        l0.a("App destroyed");
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.S.a0();
    }

    @Override // c.j, android.app.Activity
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        h hVar = this.S;
        if (hVar == null || intent == null) {
            return;
        }
        hVar.b0(intent);
    }

    @Override // androidx.fragment.app.j, android.app.Activity
    public void onPause() {
        super.onPause();
        this.S.c0();
        l0.a("App paused");
    }

    @Override // androidx.fragment.app.j, c.j, android.app.Activity, q3.b.e
    public void onRequestPermissionsResult(int i10, String[] strArr, int[] iArr) {
        h hVar = this.S;
        if (hVar == null || hVar.d0(i10, strArr, iArr)) {
            return;
        }
        super.onRequestPermissionsResult(i10, strArr, iArr);
    }

    @Override // android.app.Activity
    public void onRestart() {
        super.onRestart();
        this.S.e0();
        l0.a("App restarted");
    }

    @Override // androidx.fragment.app.j, android.app.Activity
    public void onResume() {
        super.onResume();
        this.S.n().b(true);
        this.S.f0();
        l0.a("App resumed");
    }

    @Override // c.j, q3.g, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        this.S.t0(bundle);
    }

    @Override // androidx.appcompat.app.c, androidx.fragment.app.j, android.app.Activity
    public void onStart() {
        super.onStart();
        this.V++;
        this.S.g0();
        l0.a("App started");
    }

    @Override // androidx.appcompat.app.c, androidx.fragment.app.j, android.app.Activity
    public void onStop() {
        super.onStop();
        int iMax = Math.max(0, this.V - 1);
        this.V = iMax;
        if (iMax == 0) {
            this.S.n().b(false);
        }
        this.S.h0();
        l0.a("App stopped");
    }

    protected void z0() {
        l0.a("Starting BridgeActivity");
        h hVarC = this.X.b(this.W).d(this.U).c();
        this.S = hVarC;
        this.T = hVarC.B0();
        onNewIntent(getIntent());
    }
}
