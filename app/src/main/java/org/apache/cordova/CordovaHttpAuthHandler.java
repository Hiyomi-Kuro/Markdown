package org.apache.cordova;

import android.webkit.HttpAuthHandler;
import xd.p;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public class CordovaHttpAuthHandler implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final HttpAuthHandler f15081a;

    public CordovaHttpAuthHandler(HttpAuthHandler httpAuthHandler) {
        this.f15081a = httpAuthHandler;
    }

    public void cancel() {
        this.f15081a.cancel();
    }

    public void proceed(String str, String str2) {
        this.f15081a.proceed(str, str2);
    }
}
