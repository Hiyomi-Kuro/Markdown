package com.getcapacitor;

public final class z implements com.getcapacitor.a0.b {
    public final a0 a;
    public final android.webkit.ValueCallback b;
    public final android.webkit.WebChromeClient.FileChooserParams c;
    public final boolean d;

    public z(a0 a, android.webkit.ValueCallback b, android.webkit.WebChromeClient.FileChooserParams c, boolean d) {
        this.a = a;
        this.b = b;
        this.c = c;
        this.d = d;
    }

    @Override
    public void a(Boolean value) {
        a0.i(a, b, c, d, value);
    }
}
