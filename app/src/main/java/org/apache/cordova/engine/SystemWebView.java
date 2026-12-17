package org.apache.cordova.engine;

import android.content.Context;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import xd.h;
import xd.m;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public class SystemWebView extends WebView {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private d f15184p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    c f15185q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private SystemWebViewEngine f15186r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private h f15187s;

    public SystemWebView(Context context) {
        this(context, null);
    }

    void a(SystemWebViewEngine systemWebViewEngine, h hVar) {
        this.f15187s = hVar;
        this.f15186r = systemWebViewEngine;
        if (this.f15184p == null) {
            setWebViewClient(new d(systemWebViewEngine));
        }
        if (this.f15185q == null) {
            setWebChromeClient(new c(systemWebViewEngine));
        }
    }

    @Override // android.webkit.WebView, android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        Boolean boolOnDispatchKeyEvent = this.f15186r.f15192e.onDispatchKeyEvent(keyEvent);
        return boolOnDispatchKeyEvent != null ? boolOnDispatchKeyEvent.booleanValue() : super.dispatchKeyEvent(keyEvent);
    }

    public m getCordovaWebView() {
        SystemWebViewEngine systemWebViewEngine = this.f15186r;
        if (systemWebViewEngine != null) {
            return systemWebViewEngine.getCordovaWebView();
        }
        return null;
    }

    @Override // android.webkit.WebView
    public void setWebChromeClient(WebChromeClient webChromeClient) {
        this.f15185q = (c) webChromeClient;
        super.setWebChromeClient(webChromeClient);
    }

    @Override // android.webkit.WebView
    public void setWebViewClient(WebViewClient webViewClient) {
        this.f15184p = (d) webViewClient;
        super.setWebViewClient(webViewClient);
    }

    public SystemWebView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
