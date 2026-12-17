package com.getcapacitor.plugin;

import com.getcapacitor.h;
import com.getcapacitor.l0;
import java.net.CookieManager;
import java.net.CookiePolicy;
import java.net.CookieStore;
import java.net.HttpCookie;
import java.net.URI;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class a extends CookieManager {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final android.webkit.CookieManager f7702a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f7703b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f7704c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f7705d;

    public a(CookieStore cookieStore, CookiePolicy cookiePolicy, h hVar) {
        super(cookieStore, cookiePolicy);
        this.f7705d = "CapacitorCookies";
        this.f7702a = android.webkit.CookieManager.getInstance();
        this.f7703b = hVar.x();
        this.f7704c = hVar.H();
    }

    private String d(String str) throws Exception {
        String[] strArrSplit = str.toLowerCase(Locale.ROOT).split("domain=");
        return e(strArrSplit.length <= 1 ? null : strArrSplit[1].split(";")[0].trim());
    }

    public void a() {
        this.f7702a.flush();
    }

    public String b(String str) {
        try {
            String strE = e(str);
            l0.g("CapacitorCookies", "Getting cookies at: '" + strE + "'");
            return this.f7702a.getCookie(strE);
        } catch (Exception e10) {
            l0.d("CapacitorCookies", "Failed to get cookies at the given URL.", e10);
            return null;
        }
    }

    public HttpCookie[] c(String str) {
        try {
            ArrayList arrayList = new ArrayList();
            String strB = b(str);
            if (strB != null) {
                for (String str2 : strB.split(";")) {
                    HttpCookie httpCookie = HttpCookie.parse(str2).get(0);
                    httpCookie.setValue(httpCookie.getValue());
                    arrayList.add(httpCookie);
                }
            }
            return (HttpCookie[]) arrayList.toArray(new HttpCookie[arrayList.size()]);
        } catch (Exception unused) {
            return new HttpCookie[0];
        }
    }

    public String e(String str) throws Exception {
        if (str == null || str.isEmpty()) {
            str = this.f7704c;
        }
        try {
            new URI(str);
            return str;
        } catch (Exception unused) {
            String str2 = this.f7703b;
            try {
                new URI(str2);
                return str2;
            } catch (Exception e10) {
                l0.d("CapacitorCookies", "Failed to get sanitized URL.", e10);
                throw e10;
            }
        }
    }

    public void f() {
        this.f7702a.removeAllCookies(null);
        a();
    }

    public void g() {
        this.f7702a.removeSessionCookies(null);
    }

    @Override // java.net.CookieManager, java.net.CookieHandler
    public Map get(URI uri, Map map) {
        if (uri == null || map == null) {
            throw new IllegalArgumentException("Argument is null");
        }
        String string = uri.toString();
        HashMap map2 = new HashMap();
        String strB = b(string);
        if (strB != null) {
            map2.put("Cookie", Collections.singletonList(strB));
        }
        return map2;
    }

    @Override // java.net.CookieManager
    public CookieStore getCookieStore() {
        throw new UnsupportedOperationException();
    }

    public void h(String str, String str2) {
        try {
            String strE = e(str);
            l0.g("CapacitorCookies", "Setting cookie '" + str2 + "' at: '" + strE + "'");
            this.f7702a.setCookie(strE, str2);
            a();
        } catch (Exception e10) {
            l0.d("CapacitorCookies", "Failed to set cookie.", e10);
        }
    }

    public void i(String str, String str2, String str3, String str4, String str5) {
        h(str, str2 + "=" + str3 + "; expires=" + str4 + "; path=" + str5);
    }

    @Override // java.net.CookieManager, java.net.CookieHandler
    public void put(URI uri, Map map) {
        if (uri == null || map == null) {
            return;
        }
        for (String str : (java.util.Set<String>) map.keySet()) {
            if (str != null && (str.equalsIgnoreCase("Set-Cookie2") || str.equalsIgnoreCase("Set-Cookie"))) {
                List<String> list = (List) map.get(str);
                Objects.requireNonNull(list);
                for (String str2 : list) {
                    try {
                        h(uri.toString(), str2);
                        h(d(str2), str2);
                    } catch (Exception unused) {
                    }
                }
            }
        }
    }
}
