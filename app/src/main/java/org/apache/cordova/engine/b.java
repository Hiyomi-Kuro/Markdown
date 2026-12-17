package org.apache.cordova.engine;

import android.webkit.JavascriptInterface;
import xd.f;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f f15204a;

    b(f fVar) {
        this.f15204a = fVar;
    }

    @JavascriptInterface
    public String exec(int i10, String str, String str2, String str3, String str4) throws IllegalAccessException {
        return this.f15204a.c(i10, str, str2, str3, str4);
    }

    @JavascriptInterface
    public String retrieveJsMessages(int i10, boolean z10) throws IllegalAccessException {
        return this.f15204a.d(i10, z10);
    }

    @JavascriptInterface
    public void setNativeToJsBridgeMode(int i10, int i11) throws IllegalAccessException {
        this.f15204a.e(i10, i11);
    }
}
