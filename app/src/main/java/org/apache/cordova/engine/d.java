package org.apache.cordova.engine;

import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.net.Uri;
import android.net.http.SslError;
import android.webkit.ClientCertRequest;
import android.webkit.HttpAuthHandler;
import android.webkit.MimeTypeMap;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.appcompat.app.g0;
import i6.e;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.Hashtable;
import java.util.Iterator;
import kotlin.uuid.Uuid;
import org.apache.cordova.CordovaClientCertRequest;
import org.apache.cordova.CordovaHttpAuthHandler;
import org.apache.cordova.engine.d;
import xd.q;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public class d extends WebViewClient {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final SystemWebViewEngine f15218a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final e f15219b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    boolean f15221d;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f15220c = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Hashtable f15222e = new Hashtable();

    public d(final SystemWebViewEngine systemWebViewEngine) {
        this.f15218a = systemWebViewEngine;
        e.a aVarD = new e.a().c(systemWebViewEngine.f15190c.c("hostname", "localhost")).d(true);
        aVarD.a("/", new e.b() { // from class: yd.a
            @Override // i6.e.b
            public final WebResourceResponse a(String str) {
                return d.a(d.this, systemWebViewEngine, str);
            }
        });
        this.f15219b = aVarD.b();
    }

    public static /* synthetic */ WebResourceResponse a(d dVar, SystemWebViewEngine systemWebViewEngine, String str) {
        dVar.getClass();
        try {
            org.apache.cordova.e eVar = dVar.f15218a.f15195h;
            if (eVar != null) {
                Iterator it = eVar.g().iterator();
                if (it.hasNext()) {
                    g0.a(it.next());
                    throw null;
                }
            }
            if (str.isEmpty()) {
                str = "index.html";
            }
            InputStream inputStreamOpen = systemWebViewEngine.f15188a.getContext().getAssets().open("www/" + str, 2);
            String mimeTypeFromExtension = "text/html";
            String fileExtensionFromUrl = MimeTypeMap.getFileExtensionFromUrl(str);
            if (fileExtensionFromUrl != null) {
                if (str.endsWith(".js") || str.endsWith(".mjs")) {
                    mimeTypeFromExtension = "application/javascript";
                } else {
                    mimeTypeFromExtension = str.endsWith(".wasm") ? "application/wasm" : MimeTypeMap.getSingleton().getMimeTypeFromExtension(fileExtensionFromUrl);
                }
            }
            return new WebResourceResponse(mimeTypeFromExtension, null, inputStreamOpen);
        } catch (Exception e10) {
            e10.printStackTrace();
            q.c("SystemWebViewClient", e10.getMessage());
            return null;
        }
    }

    private static boolean c(Uri uri) {
        return "content".equals(uri.getScheme());
    }

    private static boolean d(Uri uri) {
        if (org.apache.cordova.c.f(uri) != 1) {
            return false;
        }
        if (uri.getQuery() != null || uri.getFragment() != null) {
            return true;
        }
        uri.toString().contains("%");
        return false;
    }

    public xd.b b(String str, String str2) {
        g0.a(this.f15222e.get(str.concat(str2)));
        g0.a(this.f15222e.get(str));
        g0.a(this.f15222e.get(str2));
        g0.a(this.f15222e.get(""));
        return null;
    }

    @Override // android.webkit.WebViewClient
    public void onPageFinished(WebView webView, String str) {
        super.onPageFinished(webView, str);
        if (this.f15221d || str.startsWith("about:")) {
            this.f15221d = false;
            if (this.f15220c) {
                webView.clearHistory();
                this.f15220c = false;
            }
            this.f15218a.f15192e.onPageFinishedLoading(str);
        }
    }

    @Override // android.webkit.WebViewClient
    public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        super.onPageStarted(webView, str, bitmap);
        this.f15221d = true;
        this.f15218a.f15191d.g();
        this.f15218a.f15192e.onPageStarted(str);
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedClientCertRequest(WebView webView, ClientCertRequest clientCertRequest) {
        org.apache.cordova.e eVar = this.f15218a.f15195h;
        if (eVar == null || !eVar.n(null, new CordovaClientCertRequest(clientCertRequest))) {
            super.onReceivedClientCertRequest(webView, clientCertRequest);
        } else {
            this.f15218a.f15192e.clearLoadTimeoutTimer();
        }
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView webView, int i10, String str, String str2) {
        if (this.f15221d) {
            q.b("SystemWebViewClient", "CordovaWebViewClient.onReceivedError: Error code=%s Description=%s URL=%s", Integer.valueOf(i10), str, str2);
            if (i10 == -10) {
                this.f15218a.f15192e.clearLoadTimeoutTimer();
                if (webView.canGoBack()) {
                    webView.goBack();
                    return;
                }
                super.onReceivedError(webView, i10, str, str2);
            }
            this.f15218a.f15192e.onReceivedError(i10, str, str2);
        }
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedHttpAuthRequest(WebView webView, HttpAuthHandler httpAuthHandler, String str, String str2) {
        b(str, str2);
        org.apache.cordova.e eVar = this.f15218a.f15195h;
        if (eVar == null || !eVar.o(null, new CordovaHttpAuthHandler(httpAuthHandler), str, str2)) {
            super.onReceivedHttpAuthRequest(webView, httpAuthHandler, str, str2);
        } else {
            this.f15218a.f15192e.clearLoadTimeoutTimer();
        }
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
        try {
            if ((this.f15218a.f15194g.getActivity().getPackageManager().getApplicationInfo(this.f15218a.f15194g.getActivity().getPackageName(), Uuid.SIZE_BITS).flags & 2) != 0) {
                sslErrorHandler.proceed();
            } else {
                super.onReceivedSslError(webView, sslErrorHandler, sslError);
            }
        } catch (PackageManager.NameNotFoundException unused) {
            super.onReceivedSslError(webView, sslErrorHandler, sslError);
        }
    }

    @Override // android.webkit.WebViewClient
    public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        try {
            if (!this.f15218a.f15195h.z(str)) {
                q.f("SystemWebViewClient", "URL blocked by allow list: " + str);
                return new WebResourceResponse("text/plain", "UTF-8", null);
            }
            org.apache.cordova.c cVar = this.f15218a.f15196i;
            Uri uri = Uri.parse(str);
            Uri uriI = cVar.i(uri);
            if (uri.equals(uriI) && !d(uri) && !c(uri)) {
                return null;
            }
            org.apache.cordova.c.a aVarG = cVar.g(uriI, true);
            return new WebResourceResponse(aVarG.f15172c, "UTF-8", aVarG.f15171b);
        } catch (IOException e10) {
            if (!(e10 instanceof FileNotFoundException)) {
                q.d("SystemWebViewClient", "Error occurred while loading a file (returning a 404).", e10);
            }
            return new WebResourceResponse("text/plain", "UTF-8", null);
        }
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, String str) {
        return this.f15218a.f15192e.onNavigationAttempt(str);
    }

    @Override // android.webkit.WebViewClient
    public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
        return this.f15219b.a(webResourceRequest.getUrl());
    }
}
