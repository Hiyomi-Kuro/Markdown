package com.getcapacitor;

import android.content.Context;
import android.net.Uri;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f7557a;

    public a(Context context) {
        this.f7557a = context;
    }

    public InputStream a(String str) throws java.io.IOException {
        return this.f7557a.getAssets().open(str, 2);
    }

    public InputStream b(Uri uri) throws java.io.FileNotFoundException {
        int port = uri.getPort();
        Integer numValueOf = Integer.valueOf(port);
        String str = uri.getScheme() + "://" + uri.getHost();
        if (port != -1) {
            str = str + ":" + numValueOf;
        }
        try {
            return this.f7557a.getContentResolver().openInputStream(Uri.parse(uri.toString().replace(str + "/_capacitor_content_", "content:/")));
        } catch (SecurityException e10) {
            l0.e("Unable to open content URL: " + uri, e10);
            return null;
        }
    }

    public InputStream c(String str) throws java.io.FileNotFoundException {
        return new FileInputStream(new File(str.replace("/_capacitor_file_", "")));
    }
}
