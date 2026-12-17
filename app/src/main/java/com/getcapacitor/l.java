package com.getcapacitor;

public final class l implements com.getcapacitor.a0.b {
    public final a0 a;
    public final android.webkit.GeolocationPermissions.Callback b;
    public final String c;

    public l(a0 a, android.webkit.GeolocationPermissions.Callback b, String c) {
        this.a = a;
        this.b = b;
        this.c = c;
    }

    @Override
    public void a(Boolean value) {
        a0.k(a, b, c, value);
    }
}
