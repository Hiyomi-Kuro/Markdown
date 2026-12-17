package com.capacitorjs.plugins.keyboard;

import android.content.res.Configuration;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.webkit.WebView;
import com.getcapacitor.a1;
import com.getcapacitor.g1;
import com.getcapacitor.j0;
import com.getcapacitor.u0;
import com.getcapacitor.v0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
@d7.b(name = "Keyboard")
public class KeyboardPlugin extends u0 {
    static final String EVENT_MULTI_WINDOW_MODE_CHANGED = "multiWindowModeChanged";
    private b implementation;
    private boolean isMultiWindowMode = false;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class a extends g1 {
        a() {
        }

        @Override // com.getcapacitor.g1
        public void b(WebView webView) {
            KeyboardPlugin.this.getActivity().getWindow().getDecorView().requestApplyInsets();
        }
    }

    private boolean checkPhysicalKeyboard() {
        return getContext().getResources().getConfiguration().keyboard != 1;
    }

    private boolean getMultiWindowMode() {
        return Build.VERSION.SDK_INT >= 24 && getActivity().isInMultiWindowMode();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$hide$3(v0 v0Var) {
        if (this.implementation.i()) {
            v0Var.w();
        } else {
            v0Var.q("Can't close keyboard, not currently focused");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$load$0() {
        b bVar = new b(this, getConfig().a("resizeOnFullScreen", false));
        this.implementation = bVar;
        bVar.m(new b.InterfaceC0125b() { // from class: com.capacitorjs.plugins.keyboard.e
            @Override // com.capacitorjs.plugins.keyboard.b.InterfaceC0125b
            public final void a(String str, int i10, int i11) {
                KeyboardPlugin.this.onKeyboardEvent(str, i10, i11);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$show$1(v0 v0Var) {
        this.implementation.n();
        v0Var.w();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$show$2(final v0 v0Var) {
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.capacitorjs.plugins.keyboard.h
            @Override // java.lang.Runnable
            public final void run() {
                KeyboardPlugin.this.lambda$show$1(v0Var);
            }
        }, 350L);
    }

    @a1
    public void getResizeMode(v0 v0Var) {
        v0Var.z();
    }

    @Override // com.getcapacitor.u0
    protected void handleOnConfigurationChanged(Configuration configuration) {
        boolean multiWindowMode = getMultiWindowMode();
        if (multiWindowMode != this.isMultiWindowMode) {
            this.isMultiWindowMode = multiWindowMode;
            j0 j0Var = new j0();
            j0Var.put("isMultiWindowMode", multiWindowMode);
            this.bridge.F0(EVENT_MULTI_WINDOW_MODE_CHANGED, j0Var.toString());
            notifyListeners(EVENT_MULTI_WINDOW_MODE_CHANGED, j0Var);
        }
    }

    @Override // com.getcapacitor.u0
    protected void handleOnDestroy() {
        this.implementation.m(null);
    }

    @Override // com.getcapacitor.u0
    protected void handleOnStart() {
        getBridge().f(new a());
    }

    @a1
    public void hasPhysicalKeyboard(v0 v0Var) {
        j0 j0Var = new j0();
        j0Var.put("hasPhysicalKeyboard", checkPhysicalKeyboard());
        v0Var.x(j0Var);
    }

    @a1
    public void hide(final v0 v0Var) {
        execute(new Runnable() { // from class: com.capacitorjs.plugins.keyboard.g
            @Override // java.lang.Runnable
            public final void run() {
                KeyboardPlugin.this.lambda$hide$3(v0Var);
            }
        });
    }

    @a1
    public void isMultiWindowMode(v0 v0Var) {
        j0 j0Var = new j0();
        j0Var.put("isMultiWindowMode", getMultiWindowMode());
        v0Var.x(j0Var);
    }

    @Override // com.getcapacitor.u0
    public void load() {
        execute(new Runnable() { // from class: com.capacitorjs.plugins.keyboard.f
            @Override // java.lang.Runnable
            public final void run() {
                KeyboardPlugin.this.lambda$load$0();
            }
        });
    }

    void onKeyboardEvent(String str, int i10, int i11) {
        j0 j0Var = new j0();
        j0Var.put("hasPhysicalKeyboard", checkPhysicalKeyboard());
        j0Var.put("screenHeight", i10);
        j0Var.put("keyboardHeight", i11);
        this.bridge.F0(str, j0Var.toString());
        notifyListeners(str, j0Var);
    }

    @a1
    public void setAccessoryBarVisible(v0 v0Var) {
        v0Var.z();
    }

    @a1
    public void setResizeMode(v0 v0Var) {
        v0Var.z();
    }

    @a1
    public void setScroll(v0 v0Var) {
        v0Var.z();
    }

    @a1
    public void setStyle(v0 v0Var) {
        v0Var.z();
    }

    @a1
    public void show(final v0 v0Var) {
        execute(new Runnable() { // from class: com.capacitorjs.plugins.keyboard.d
            @Override // java.lang.Runnable
            public final void run() {
                KeyboardPlugin.this.lambda$show$2(v0Var);
            }
        });
    }
}
