package org.apache.cordova;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.content.res.AssetManager;
import android.net.Uri;
import android.os.Looper;
import android.util.Base64;
import android.webkit.MimeTypeMap;
import java.io.ByteArrayInputStream;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Locale;
import java.util.zip.GZIPInputStream;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public class c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String[] f15164e = {"_data"};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static Thread f15165f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AssetManager f15166a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ContentResolver f15167b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final e f15168c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f15169d = true;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Uri f15170a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final InputStream f15171b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f15172c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final long f15173d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final AssetFileDescriptor f15174e;

        public a(Uri uri, InputStream inputStream, String str, long j10, AssetFileDescriptor assetFileDescriptor) {
            this.f15170a = uri;
            this.f15171b = inputStream;
            this.f15172c = str;
            this.f15173d = j10;
            this.f15174e = assetFileDescriptor;
        }
    }

    public c(Context context, e eVar) {
        this.f15167b = context.getContentResolver();
        this.f15166a = context.getAssets();
        this.f15168c = eVar;
    }

    private void a() {
        if (this.f15169d) {
            Thread threadCurrentThread = Thread.currentThread();
            if (threadCurrentThread == Looper.getMainLooper().getThread()) {
                throw new IllegalStateException("Do not perform IO operations on the UI thread. Use CordovaInterface.getThreadPool() instead.");
            }
            if (threadCurrentThread == f15165f) {
                throw new IllegalStateException("Tried to perform an IO operation on the WebCore thread. Use CordovaInterface.getThreadPool() instead.");
            }
        }
    }

    private static void b(Uri uri) {
        if (!uri.isAbsolute()) {
            throw new IllegalArgumentException("Relative URIs are not supported.");
        }
    }

    private String c(Uri uri) {
        String schemeSpecificPart = uri.getSchemeSpecificPart();
        int iIndexOf = schemeSpecificPart.indexOf(44);
        if (iIndexOf == -1) {
            return null;
        }
        String[] strArrSplit = schemeSpecificPart.substring(0, iIndexOf).split(";");
        if (strArrSplit.length > 0) {
            return strArrSplit[0];
        }
        return null;
    }

    private String e(String str) {
        int iLastIndexOf = str.lastIndexOf(46);
        if (iLastIndexOf != -1) {
            str = str.substring(iLastIndexOf + 1);
        }
        String lowerCase = str.toLowerCase(Locale.getDefault());
        if (lowerCase.equals("3ga")) {
            return "audio/3gpp";
        }
        return lowerCase.equals("js") ? "text/javascript" : MimeTypeMap.getSingleton().getMimeTypeFromExtension(lowerCase);
    }

    public static int f(Uri uri) {
        b(uri);
        String scheme = uri.getScheme();
        if ("content".equalsIgnoreCase(scheme)) {
            return 2;
        }
        if ("android.resource".equalsIgnoreCase(scheme)) {
            return 3;
        }
        if ("file".equalsIgnoreCase(scheme)) {
            return uri.getPath().startsWith("/android_asset/") ? 1 : 0;
        }
        if ("data".equalsIgnoreCase(scheme)) {
            return 4;
        }
        if ("http".equalsIgnoreCase(scheme)) {
            return 5;
        }
        if ("https".equalsIgnoreCase(scheme)) {
            return 6;
        }
        return "cdvplugin".equalsIgnoreCase(scheme) ? 7 : -1;
    }

    private a h(Uri uri) {
        byte[] bytes;
        String schemeSpecificPart = uri.getSchemeSpecificPart();
        int iIndexOf = schemeSpecificPart.indexOf(44);
        if (iIndexOf == -1) {
            return null;
        }
        String[] strArrSplit = schemeSpecificPart.substring(0, iIndexOf).split(";");
        String str = strArrSplit.length > 0 ? strArrSplit[0] : null;
        boolean z10 = false;
        for (int i10 = 1; i10 < strArrSplit.length; i10++) {
            if ("base64".equalsIgnoreCase(strArrSplit[i10])) {
                z10 = true;
            }
        }
        String strSubstring = schemeSpecificPart.substring(iIndexOf + 1);
        if (z10) {
            bytes = Base64.decode(strSubstring, 0);
        } else {
            try {
                bytes = strSubstring.getBytes("UTF-8");
            } catch (UnsupportedEncodingException unused) {
                bytes = strSubstring.getBytes();
            }
        }
        return new a(uri, new ByteArrayInputStream(bytes), str, bytes.length, null);
    }

    public String d(Uri uri) {
        switch (f(uri)) {
            case 0:
            case 1:
                return e(uri.getPath());
            case 2:
            case 3:
                return this.f15167b.getType(uri);
            case 4:
                return c(uri);
            case 5:
            case 6:
                try {
                    HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(uri.toString()).openConnection();
                    httpURLConnection.setDoInput(false);
                    httpURLConnection.setRequestMethod("HEAD");
                    String headerField = httpURLConnection.getHeaderField("Content-Type");
                    return headerField != null ? headerField.split(";")[0] : headerField;
                } catch (IOException unused) {
                    return null;
                }
            default:
                return null;
        }
    }

    public a g(Uri uri, boolean z10) throws IOException {
        InputStream inputStreamOpen;
        long jAvailable;
        Uri uri2;
        if (!z10) {
            a();
        }
        switch (f(uri)) {
            case 0:
                FileInputStream fileInputStream = new FileInputStream(uri.getPath());
                return new a(uri, fileInputStream, e(uri.getPath()), fileInputStream.getChannel().size(), null);
            case 1:
                String strSubstring = uri.getPath().substring(15);
                AssetFileDescriptor assetFileDescriptorOpenFd = null;
                try {
                    assetFileDescriptorOpenFd = this.f15166a.openFd(strSubstring);
                    inputStreamOpen = assetFileDescriptorOpenFd.createInputStream();
                    jAvailable = assetFileDescriptorOpenFd.getLength();
                } catch (FileNotFoundException unused) {
                    inputStreamOpen = this.f15166a.open(strSubstring);
                    jAvailable = inputStreamOpen.available();
                }
                return new a(uri, inputStreamOpen, e(strSubstring), jAvailable, assetFileDescriptorOpenFd);
            case 2:
            case 3:
                String type = this.f15167b.getType(uri);
                AssetFileDescriptor assetFileDescriptorOpenAssetFileDescriptor = this.f15167b.openAssetFileDescriptor(uri, "r");
                return new a(uri, assetFileDescriptorOpenAssetFileDescriptor.createInputStream(), type, assetFileDescriptorOpenAssetFileDescriptor.getLength(), assetFileDescriptorOpenAssetFileDescriptor);
            case 4:
                uri2 = uri;
                a aVarH = h(uri2);
                if (aVarH != null) {
                    return aVarH;
                }
                break;
            case 5:
            case 6:
                HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(uri.toString()).openConnection();
                httpURLConnection.setRequestProperty("Accept-Encoding", "gzip");
                httpURLConnection.setDoInput(true);
                String headerField = httpURLConnection.getHeaderField("Content-Type");
                if (headerField != null) {
                    headerField = headerField.split(";")[0];
                }
                return new a(uri, "gzip".equals(httpURLConnection.getContentEncoding()) ? new GZIPInputStream(httpURLConnection.getInputStream()) : httpURLConnection.getInputStream(), headerField, httpURLConnection.getContentLength(), null);
            case 7:
                b bVarF = this.f15168c.f(uri.getHost());
                if (bVarF != null) {
                    return bVarF.handleOpenForRead(uri);
                }
                throw new FileNotFoundException("Invalid plugin ID in URI: " + uri);
            default:
                uri2 = uri;
                break;
        }
        throw new FileNotFoundException("URI not supported by CordovaResourceApi: " + uri2);
    }

    public Uri i(Uri uri) {
        b(uri);
        Uri uriV = this.f15168c.v(uri);
        return uriV != null ? uriV : uri;
    }
}
