package com.getcapacitor.cordova;

import android.webkit.CookieManager;
import android.webkit.WebView;
import xd.o;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
class a implements o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final WebView f7606a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final CookieManager f7607b;

    public a(WebView webView) {
        this.f7606a = webView;
        CookieManager cookieManager = CookieManager.getInstance();
        this.f7607b = cookieManager;
        cookieManager.setAcceptThirdPartyCookies(webView, true);
    }
}
