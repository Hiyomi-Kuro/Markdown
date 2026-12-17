package com.getcapacitor;

import java.util.Spliterator;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
class i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f7670a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f7671b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f7672c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f7673d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f7674e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f7675f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f7676g;

    public i0(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        this.f7670a = str;
        this.f7671b = str2;
        this.f7672c = str3;
        this.f7673d = str4;
        this.f7674e = str5;
        this.f7675f = str6;
        this.f7676g = str7;
    }

    private String c(InputStream inputStream) {
        try {
            char[] cArr = new char[Spliterator.IMMUTABLE];
            StringBuilder sb2 = new StringBuilder();
            InputStreamReader inputStreamReader = new InputStreamReader(inputStream, StandardCharsets.UTF_8);
            while (true) {
                int i10 = inputStreamReader.read(cArr, 0, Spliterator.IMMUTABLE);
                if (i10 < 0) {
                    return sb2.toString();
                }
                sb2.append(cArr, 0, i10);
            }
        } catch (Exception e10) {
            l0.e("Unable to process HTML asset file. This is a fatal error", e10);
            return "";
        }
    }

    public InputStream a(InputStream inputStream) {
        String str = "<script type=\"text/javascript\">" + b() + "</script>";
        String strC = c(inputStream);
        if (strC.contains("<head>")) {
            strC = strC.replace("<head>", "<head>\n" + str + "\n");
        } else if (strC.contains("</head>")) {
            strC = strC.replace("</head>", str + "\n</head>");
        } else {
            l0.c("Unable to inject Capacitor, Plugins won't work");
        }
        return new ByteArrayInputStream(strC.getBytes(StandardCharsets.UTF_8));
    }

    public String b() {
        return this.f7670a + "\n\n" + this.f7676g + "\n\n" + this.f7671b + "\n\n" + this.f7672c + "\n\n" + this.f7673d + "\n\n" + this.f7675f + "\n\n" + this.f7674e;
    }
}
