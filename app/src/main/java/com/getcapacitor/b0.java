package com.getcapacitor;

import android.graphics.Bitmap;
import android.net.Uri;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class b0 extends WebViewClient {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private h f7566a;

    public b0(h hVar) {
        this.f7566a = hVar;
    }

    @Override // android.webkit.WebViewClient
    public void onPageFinished(WebView webView, String str) {
        super.onPageFinished(webView, str);
        if (this.f7566a.J() == null || webView.getProgress() != 100) {
            return;
        }
        Iterator it = this.f7566a.J().iterator();
        while (it.hasNext()) {
            ((g1) it.next()).a(webView);
        }
    }

    @Override // android.webkit.WebViewClient
    public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        super.onPageStarted(webView, str, bitmap);
        this.f7566a.q0();
        if (this.f7566a.J() != null) {
            Iterator it = this.f7566a.J().iterator();
            while (it.hasNext()) {
                ((g1) it.next()).b(webView);
            }
        }
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        super.onReceivedError(webView, webResourceRequest, webResourceError);
        if (this.f7566a.J() != null) {
            Iterator it = this.f7566a.J().iterator();
            while (it.hasNext()) {
                ((g1) it.next()).c(webView);
            }
        }
        String strR = this.f7566a.r();
        if (strR == null || !webResourceRequest.isForMainFrame()) {
            return;
        }
        webView.loadUrl(strR);
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
        super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
        if (this.f7566a.J() != null) {
            Iterator it = this.f7566a.J().iterator();
            while (it.hasNext()) {
                ((g1) it.next()).d(webView);
            }
        }
        String strR = this.f7566a.r();
        if (strR == null || !webResourceRequest.isForMainFrame()) {
            return;
        }
        webView.loadUrl(strR);
    }

    @Override // android.webkit.WebViewClient
    public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        super.onRenderProcessGone(webView, renderProcessGoneDetail);
        if (this.f7566a.J() == null) {
            return false;
        }
        Iterator it = this.f7566a.J().iterator();
        while (true) {
            boolean z10 = false;
            while (it.hasNext()) {
                if (((g1) it.next()).e(webView, renderProcessGoneDetail) || z10) {
                    z10 = true;
                }
            }
            return z10;
        }
    }

    @Override // android.webkit.WebViewClient
    public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
        return this.f7566a.w().s(webResourceRequest);
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
        return this.f7566a.T(webResourceRequest.getUrl());
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, String str) {
        return this.f7566a.T(Uri.parse(str));
    }
}
