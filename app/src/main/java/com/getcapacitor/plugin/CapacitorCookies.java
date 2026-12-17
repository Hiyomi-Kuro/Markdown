package com.getcapacitor.plugin;

import android.webkit.JavascriptInterface;
import android.webkit.ValueCallback;
import com.android.markdown.browser.BrowserActivity;
import com.getcapacitor.a1;
import com.getcapacitor.j0;
import com.getcapacitor.u0;
import com.getcapacitor.v0;
import java.io.UnsupportedEncodingException;
import java.net.CookieHandler;
import java.net.CookiePolicy;
import java.net.HttpCookie;
import java.net.URLDecoder;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
@d7.b
public class CapacitorCookies extends u0 {
    a cookieManager;

    private boolean isAllowingInsecureCookies() {
        return getBridge().p().l("CapacitorCookies").a("androidCustomSchemeAllowInsecureAccess", false);
    }

    public static /* synthetic */ void o(v0 v0Var, String str) {
        String[] strArrSplit = str.substring(1, str.length() - 1).split(";");
        j0 j0Var = new j0();
        for (String str2 : strArrSplit) {
            if (str2.length() > 0) {
                String[] strArrSplit2 = str2.split("=", 2);
                if (strArrSplit2.length == 2) {
                    String strTrim = strArrSplit2[0].trim();
                    String strTrim2 = strArrSplit2[1].trim();
                    try {
                        String strTrim3 = strArrSplit2[0].trim();
                        Charset charset = StandardCharsets.UTF_8;
                        strTrim = URLDecoder.decode(strTrim3, charset.name());
                        strTrim2 = URLDecoder.decode(strArrSplit2[1].trim(), charset.name());
                    } catch (UnsupportedEncodingException unused) {
                    }
                    j0Var.j(strTrim, strTrim2);
                }
            }
        }
        v0Var.x(j0Var);
    }

    @a1
    public void clearAllCookies(v0 v0Var) {
        this.cookieManager.f();
        v0Var.w();
    }

    @a1
    public void clearCookies(v0 v0Var) {
        String strN = v0Var.n(BrowserActivity.EXTRA_URL);
        for (HttpCookie httpCookie : this.cookieManager.c(strN)) {
            this.cookieManager.h(strN, httpCookie.getName() + "=; Expires=Wed, 31 Dec 2000 23:59:59 GMT");
        }
        v0Var.w();
    }

    @a1
    public void deleteCookie(v0 v0Var) {
        String strN = v0Var.n("key");
        if (strN == null) {
            v0Var.q("Must provide key");
        }
        String strN2 = v0Var.n(BrowserActivity.EXTRA_URL);
        this.cookieManager.h(strN2, strN + "=; Expires=Wed, 31 Dec 2000 23:59:59 GMT");
        v0Var.w();
    }

    @a1
    public void getCookies(final v0 v0Var) {
        if (!isAllowingInsecureCookies()) {
            this.bridge.h("document.cookie", new ValueCallback() { // from class: com.getcapacitor.plugin.b
                @Override // android.webkit.ValueCallback
                public final void onReceiveValue(Object obj) {
                    CapacitorCookies.o(v0Var, (String) obj);
                }
            });
            return;
        }
        String strN = v0Var.n(BrowserActivity.EXTRA_URL);
        j0 j0Var = new j0();
        for (HttpCookie httpCookie : this.cookieManager.c(strN)) {
            j0Var.j(httpCookie.getName(), httpCookie.getValue());
        }
        v0Var.x(j0Var);
    }

    @Override // com.getcapacitor.u0
    protected void handleOnDestroy() {
        super.handleOnDestroy();
        this.cookieManager.g();
    }

    @JavascriptInterface
    public boolean isEnabled() {
        return getBridge().p().l("CapacitorCookies").a("enabled", false);
    }

    @Override // com.getcapacitor.u0
    public void load() {
        this.bridge.I().addJavascriptInterface(this, "CapacitorCookiesAndroidInterface");
        a aVar = new a(null, CookiePolicy.ACCEPT_ALL, this.bridge);
        this.cookieManager = aVar;
        aVar.g();
        CookieHandler.setDefault(this.cookieManager);
        super.load();
    }

    @JavascriptInterface
    public void setCookie(String str, String str2) {
        this.cookieManager.h(str, str2);
    }

    @a1
    public void setCookie(v0 v0Var) {
        String strN = v0Var.n("key");
        if (strN == null) {
            v0Var.q("Must provide key");
        }
        String strN2 = v0Var.n("value");
        if (strN2 == null) {
            v0Var.q("Must provide value");
        }
        this.cookieManager.i(v0Var.n(BrowserActivity.EXTRA_URL), strN, strN2, v0Var.o("expires", ""), v0Var.o("path", "/"));
        v0Var.w();
    }
}
