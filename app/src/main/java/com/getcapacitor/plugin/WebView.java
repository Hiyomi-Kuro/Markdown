package com.getcapacitor.plugin;

import android.content.SharedPreferences;
import com.getcapacitor.a1;
import com.getcapacitor.j0;
import com.getcapacitor.u0;
import com.getcapacitor.v0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
@d7.b
public class WebView extends u0 {
    public static final String CAP_SERVER_PATH = "serverBasePath";
    public static final String WEBVIEW_PREFS_NAME = "CapWebViewSettings";

    @a1
    public void getServerBasePath(v0 v0Var) {
        String strG = this.bridge.G();
        j0 j0Var = new j0();
        j0Var.j("path", strG);
        v0Var.x(j0Var);
    }

    @a1
    public void persistServerBasePath(v0 v0Var) {
        String strG = this.bridge.G();
        SharedPreferences.Editor editorEdit = getContext().getSharedPreferences(WEBVIEW_PREFS_NAME, 0).edit();
        editorEdit.putString(CAP_SERVER_PATH, strG);
        editorEdit.apply();
        v0Var.w();
    }

    @a1
    public void setServerBasePath(v0 v0Var) {
        this.bridge.z0(v0Var.n("path"));
        v0Var.w();
    }
}
