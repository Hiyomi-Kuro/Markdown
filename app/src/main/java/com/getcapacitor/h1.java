package com.getcapacitor;

import android.content.Context;
import android.net.Uri;
import android.util.Base64;
import android.webkit.CookieManager;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class h1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f7652a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final f1 f7653b = new f1(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.getcapacitor.a f7654c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ArrayList f7655d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f7656e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f7657f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final i0 f7658g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final h f7659h;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class a extends d {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ String f7660f;

        a(String str) {
            this.f7660f = str;
        }

        @Override // com.getcapacitor.h1.d
        public InputStream e(Uri uri) {
            String path = uri.getPath();
            h1.this.f7659h.D();
            try {
                if (path.startsWith("/_capacitor_content_")) {
                    return h1.this.f7654c.b(uri);
                }
                if (path.startsWith("/_capacitor_file_")) {
                    return h1.this.f7654c.c(path);
                }
                if (h1.this.f7656e) {
                    return h1.this.f7654c.a(this.f7660f + path);
                }
                return h1.this.f7654c.c(h1.this.f7652a + uri.getPath());
            } catch (IOException unused) {
                l0.c("Unable to open asset URL: " + uri);
                return null;
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static class c extends b {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private WebResourceRequest f7664r;

        public c(d dVar, WebResourceRequest webResourceRequest) {
            super(dVar);
            this.f7664r = webResourceRequest;
        }

        @Override // com.getcapacitor.h1.b
        protected InputStream b() {
            return this.f7662p.f(this.f7664r);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static abstract class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f7665a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f7666b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f7667c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f7668d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Map f7669e;

        public d() {
            this(null, null, 200, "OK", null);
        }

        public String a() {
            return this.f7665a;
        }

        public String b() {
            return this.f7668d;
        }

        public Map c() {
            return this.f7669e;
        }

        public int d() {
            return this.f7667c;
        }

        public abstract InputStream e(Uri uri);

        public InputStream f(WebResourceRequest webResourceRequest) {
            return e(webResourceRequest.getUrl());
        }

        public d(String str, String str2, int i10, String str3, Map map) {
            this.f7665a = str;
            this.f7666b = str2;
            this.f7667c = i10;
            this.f7668d = str3;
            map = map == null ? new HashMap() : map;
            map.put("Cache-Control", "no-cache");
            this.f7669e = map;
        }
    }

    h1(Context context, h hVar, i0 i0Var, ArrayList arrayList, boolean z10) {
        this.f7657f = z10;
        this.f7654c = new com.getcapacitor.a(context.getApplicationContext());
        this.f7655d = arrayList;
        this.f7659h = hVar;
        this.f7658g = i0Var;
    }

    private void e() {
        String str = this.f7652a;
        if (str.indexOf(42) != -1) {
            throw new IllegalArgumentException("assetPath cannot contain the '*' character.");
        }
        a aVar = new a(str);
        for (String str2 : (java.lang.Iterable<String>) this.f7655d) {
            r("http", aVar, str2);
            r("https", aVar, str2);
            String strF = this.f7659h.F();
            if (!strF.equals("http") && !strF.equals("https")) {
                r(strF, aVar, str2);
            }
        }
    }

    private String g(String str, InputStream inputStream) {
        String type;
        try {
            type = URLConnection.guessContentTypeFromName(str);
        } catch (Exception e) {
            l0.e("Unable to get mime type" + str, e);
            return null;
        }
        try {
            if (type != null && str.endsWith(".js") && type.equals("image/x-icon")) {
                l0.a("We shouldn't be here");
            }
            if (type != null) return type;
            if (str.endsWith(".js") || str.endsWith(".mjs")) return "application/javascript";
            if (str.endsWith(".wasm")) return "application/wasm";
            return URLConnection.guessContentTypeFromStream(inputStream);
        } catch (Exception e) {
            l0.e("Unable to get mime type" + str, e);
            return type;
        }
    }

    private int h(InputStream inputStream, int i10) {
        try {
            if (inputStream.available() == -1) {
                return 404;
            }
            return i10;
        } catch (IOException unused) {
            return 500;
        }
    }

    private WebResourceResponse i(WebResourceRequest webResourceRequest, d dVar) {
        int i10;
        String path = webResourceRequest.getUrl().getPath();
        if (webResourceRequest.getRequestHeaders().get("Range") != null) {
            c cVar = new c(dVar, webResourceRequest);
            String strG = g(path, cVar);
            Map mapC = dVar.c();
            try {
                int iAvailable = cVar.available();
                String[] strArrSplit = webResourceRequest.getRequestHeaders().get("Range").split("=")[1].split("-");
                String str = strArrSplit[0];
                int i11 = iAvailable - 1;
                if (strArrSplit.length > 1) {
                    i11 = Integer.parseInt(strArrSplit[1]);
                }
                mapC.put("Accept-Ranges", "bytes");
                mapC.put("Content-Range", "bytes " + str + "-" + i11 + "/" + iAvailable);
                i10 = 206;
            } catch (IOException unused) {
                i10 = 404;
            }
            return new WebResourceResponse(strG, dVar.a(), i10, dVar.b(), mapC, cVar);
        }
        if (o(webResourceRequest.getUrl()) || n(webResourceRequest.getUrl())) {
            c cVar2 = new c(dVar, webResourceRequest);
            return new WebResourceResponse(g(webResourceRequest.getUrl().getPath(), cVar2), dVar.a(), h(cVar2, dVar.d()), dVar.b(), dVar.c(), cVar2);
        }
        if (path.equals("/cordova.js")) {
            return new WebResourceResponse("application/javascript", dVar.a(), dVar.d(), dVar.b(), dVar.c(), null);
        }
        if (path.equals("/") || (!webResourceRequest.getUrl().getLastPathSegment().contains(".") && this.f7657f)) {
            try {
                String str2 = this.f7652a + "/index.html";
                this.f7659h.D();
                InputStream inputStreamA = this.f7658g.a(this.f7656e ? this.f7654c.a(str2) : this.f7654c.c(str2));
                return new WebResourceResponse("text/html", dVar.a(), h(inputStreamA, dVar.d()), dVar.b(), dVar.c(), inputStreamA);
            } catch (IOException e10) {
                l0.e("Unable to open index.html", e10);
                return null;
            }
        }
        if ("/favicon.ico".equalsIgnoreCase(path)) {
            try {
                return new WebResourceResponse("image/png", null, null);
            } catch (Exception e11) {
                l0.e("favicon handling failed", e11);
            }
        }
        if (path.lastIndexOf(".") < 0) {
            return null;
        }
        String strSubstring = path.substring(path.lastIndexOf("."));
        InputStream cVar3 = new c(dVar, webResourceRequest);
        if (strSubstring.equals(".html")) {
            cVar3 = this.f7658g.a(cVar3);
        }
        InputStream inputStream = cVar3;
        return new WebResourceResponse(g(path, inputStream), dVar.a(), h(inputStream, dVar.d()), dVar.b(), dVar.c(), inputStream);
    }

    private WebResourceResponse j(WebResourceRequest webResourceRequest, d dVar) {
        String method = webResourceRequest.getMethod();
        if (!method.equals("GET")) {
            return null;
        }
        try {
            String string = webResourceRequest.getUrl().toString();
            Map<String, String> requestHeaders = webResourceRequest.getRequestHeaders();
            for (Map.Entry<String, String> entry : requestHeaders.entrySet()) {
                if (entry.getKey().equalsIgnoreCase("Accept") && entry.getValue().toLowerCase().contains("text/html")) {
                    HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(string).openConnection();
                    for (Map.Entry<String, String> entry2 : requestHeaders.entrySet()) {
                        httpURLConnection.setRequestProperty(entry2.getKey(), entry2.getValue());
                    }
                    String cookie = CookieManager.getInstance().getCookie(string);
                    if (cookie != null) {
                        httpURLConnection.setRequestProperty("Cookie", cookie);
                    }
                    httpURLConnection.setRequestMethod(method);
                    httpURLConnection.setReadTimeout(30000);
                    httpURLConnection.setConnectTimeout(30000);
                    if (webResourceRequest.getUrl().getUserInfo() != null) {
                        httpURLConnection.setRequestProperty("Authorization", "Basic " + Base64.encodeToString(webResourceRequest.getUrl().getUserInfo().getBytes(StandardCharsets.UTF_8), 2));
                    }
                    List<String> list = httpURLConnection.getHeaderFields().get("Set-Cookie");
                    if (list != null) {
                        Iterator<String> it = list.iterator();
                        while (it.hasNext()) {
                            CookieManager.getInstance().setCookie(string, it.next());
                        }
                    }
                    return new WebResourceResponse("text/html", dVar.a(), dVar.d(), dVar.b(), dVar.c(), this.f7658g.a(httpURLConnection.getInputStream()));
                }
            }
            return null;
        } catch (Exception e10) {
            this.f7659h.K(e10);
            return null;
        }
    }

    private boolean m(Uri uri) {
        return this.f7659h.H() != null || this.f7659h.o().a(uri.getHost());
    }

    private boolean n(Uri uri) {
        return uri.toString().equals(this.f7659h.r());
    }

    private boolean o(Uri uri) {
        String path = uri.getPath();
        return path.startsWith("/_capacitor_content_") || path.startsWith("/_capacitor_file_");
    }

    private boolean p(Uri uri) {
        return this.f7659h.H() == null && uri.getHost().equalsIgnoreCase(this.f7659h.s());
    }

    private void r(String str, d dVar, String str2) {
        Uri.Builder builder = new Uri.Builder();
        builder.scheme(str);
        builder.authority(str2);
        builder.path("");
        Uri uriBuild = builder.build();
        q(Uri.withAppendedPath(uriBuild, "/"), dVar);
        q(Uri.withAppendedPath(uriBuild, "**"), dVar);
    }

    public String f() {
        return this.f7652a;
    }

    public void k(String str) {
        this.f7656e = true;
        this.f7652a = str;
        e();
    }

    public void l(String str) {
        this.f7656e = false;
        this.f7652a = str;
        e();
    }

    void q(Uri uri, d dVar) {
        synchronized (this.f7653b) {
            this.f7653b.a(uri.getScheme(), uri.getAuthority(), uri.getPath(), dVar);
        }
    }

    public WebResourceResponse s(WebResourceRequest webResourceRequest) {
        d dVar;
        Uri url = webResourceRequest.getUrl();
        synchronized (this.f7653b) {
            dVar = (d) this.f7653b.b(webResourceRequest.getUrl());
        }
        if (dVar == null) {
            return null;
        }
        if (!o(url) && !p(url) && m(url) && !n(url)) {
            return j(webResourceRequest, dVar);
        }
        l0.a("Handling local request: " + webResourceRequest.getUrl().toString());
        return i(webResourceRequest, dVar);
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static abstract class b extends InputStream {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        protected final d f7662p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private InputStream f7663q = null;

        public b(d dVar) {
            this.f7662p = dVar;
        }

        private InputStream a() {
            if (this.f7663q == null) {
                this.f7663q = b();
            }
            return this.f7663q;
        }

        @Override // java.io.InputStream
        public int available() throws IOException {
            InputStream inputStreamA = a();
            if (inputStreamA != null) {
                return inputStreamA.available();
            }
            return -1;
        }

        protected abstract InputStream b();

        @Override // java.io.InputStream
        public int read() throws IOException {
            InputStream inputStreamA = a();
            if (inputStreamA != null) {
                return inputStreamA.read();
            }
            return -1;
        }

        @Override // java.io.InputStream
        public long skip(long j10) throws IOException {
            InputStream inputStreamA = a();
            if (inputStreamA != null) {
                return inputStreamA.skip(j10);
            }
            return 0L;
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr) throws IOException {
            InputStream inputStreamA = a();
            if (inputStreamA != null) {
                return inputStreamA.read(bArr);
            }
            return -1;
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i10, int i11) throws IOException {
            InputStream inputStreamA = a();
            if (inputStreamA != null) {
                return inputStreamA.read(bArr, i10, i11);
            }
            return -1;
        }
    }
}
