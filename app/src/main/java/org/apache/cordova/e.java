package org.apache.cordova;

import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Debug;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.BiConsumer;
import org.json.JSONException;
import xd.h;
import xd.m;
import xd.n;
import xd.p;
import xd.q;
import xd.r;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public class e {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static String f15175f = "PluginManager";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static String f15176g = "https";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static String f15177h = "localhost";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final int f15178i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<String, b> f15179a = Collections.synchronizedMap(new LinkedHashMap<String, b>());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<String, r> f15180b = Collections.synchronizedMap(new LinkedHashMap<String, r>());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final h f15181c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final m f15182d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f15183e;

    static {
        f15178i = Debug.isDebuggerConnected() ? 60 : 16;
    }

    public e(m mVar, h hVar, Collection collection) {
        this.f15181c = hVar;
        this.f15182d = mVar;
        w(collection);
    }

    private void B() {
        synchronized (this.f15180b) {
            try {
                for (r rVar : this.f15180b.values()) {
                    if (rVar.f23305d) {
                        f(rVar.f23302a);
                    } else {
                        q.a(f15175f, "startupPlugins: put - " + rVar.f23302a);
                        this.f15179a.put(rVar.f23302a, null);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static /* synthetic */ void a(String str, Object obj, String str2, b bVar) {
        if (bVar != null) {
            bVar.onMessage(str, obj);
        }
    }

    private String e() {
        if (this.f15182d.getPreferences().a("AndroidInsecureFileModeEnabled", false)) {
            return "file://";
        }
        return this.f15182d.getPreferences().c("scheme", f15176g).toLowerCase() + "://" + this.f15182d.getPreferences().c("hostname", f15177h) + '/';
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0012  */
    private b i(String str) {
        try {
            Class<?> cls = str == null || str.isEmpty() ? null : Class.forName(str);
            if (b.class.isAssignableFrom(cls) && cls != null) {
                return (b) cls.newInstance();
            }
            return null;
        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("Error adding plugin " + str + ".");
            return null;
        }
    }

    public Boolean A(String str) {
        Boolean boolShouldOpenExternalUrl;
        synchronized (this.f15180b) {
            try {
                Iterator it = this.f15180b.values().iterator();
                while (it.hasNext()) {
                    b bVar = (b) this.f15179a.get(((r) it.next()).f23302a);
                    if (bVar != null && (boolShouldOpenExternalUrl = bVar.shouldOpenExternalUrl(str)) != null) {
                        return boolShouldOpenExternalUrl;
                    }
                }
                return Boolean.FALSE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void b(String str, String str2) {
        c(new r(str, str2, false));
    }

    public void c(r rVar) {
        this.f15180b.put(rVar.f23302a, rVar);
        b bVar = rVar.f23304c;
        if (bVar != null) {
            String str = rVar.f23302a;
            h hVar = this.f15181c;
            m mVar = this.f15182d;
            bVar.privateInitialize(str, hVar, mVar, mVar.getPreferences());
            q.a(f15175f, "addService: put - " + rVar.f23302a);
            this.f15179a.put(rVar.f23302a, rVar.f23304c);
        }
    }

    public void d(String str, String str2, String str3, String str4) {
        b bVarF = f(str);
        if (bVarF == null) {
            q.a(f15175f, "exec() call to unknown plugin: " + str);
            this.f15182d.sendPluginResult(new f(f.a.CLASS_NOT_FOUND_EXCEPTION), str3);
            return;
        }
        a aVar = new a(str3, this.f15182d);
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            boolean zExecute = bVarF.execute(str2, str4, aVar);
            long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
            if (jCurrentTimeMillis2 > f15178i) {
                q.f(f15175f, "THREAD WARNING: exec() call to " + str + "." + str2 + " blocked the main thread for " + jCurrentTimeMillis2 + "ms. Plugin should use CordovaInterface.getThreadPool().");
            }
            if (zExecute) {
                return;
            }
            aVar.sendPluginResult(new f(f.a.INVALID_ACTION));
        } catch (JSONException unused) {
            aVar.sendPluginResult(new f(f.a.JSON_EXCEPTION));
        } catch (Exception e10) {
            q.d(f15175f, "Uncaught exception from plugin", e10);
            aVar.error(e10.getMessage());
        }
    }

    public b f(String str) {
        b bVar = (b) this.f15179a.get(str);
        if (bVar != null) {
            return bVar;
        }
        r rVar = (r) this.f15180b.get(str);
        if (rVar == null) {
            return null;
        }
        b bVarI = rVar.f23304c;
        if (bVarI == null) {
            bVarI = i(rVar.f23303b);
        }
        h hVar = this.f15181c;
        m mVar = this.f15182d;
        bVarI.privateInitialize(str, hVar, mVar, mVar.getPreferences());
        q.a(f15175f, "getPlugin - put: " + str);
        this.f15179a.put(str, bVarI);
        return bVarI;
    }

    public ArrayList g() {
        ArrayList arrayList = new ArrayList();
        for (b bVar : this.f15179a.values()) {
            if (bVar != null) {
                bVar.getPathHandler();
            }
        }
        return arrayList;
    }

    public void h() {
        q.a(f15175f, "init()");
        this.f15183e = true;
        m(false);
        j();
        this.f15179a.clear();
        B();
    }

    public void j() {
        synchronized (this.f15179a) {
            try {
                for (b bVar : this.f15179a.values()) {
                    if (bVar != null) {
                        bVar.onDestroy();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void k(Intent intent) {
        synchronized (this.f15179a) {
            try {
                for (b bVar : this.f15179a.values()) {
                    if (bVar != null) {
                        bVar.onNewIntent(intent);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean l(String str) {
        synchronized (this.f15180b) {
            try {
                Iterator it = this.f15180b.values().iterator();
                while (it.hasNext()) {
                    b bVar = (b) this.f15179a.get(((r) it.next()).f23302a);
                    if (bVar != null && bVar.onOverrideUrlLoading(str)) {
                        return true;
                    }
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void m(boolean z10) {
        synchronized (this.f15179a) {
            try {
                for (b bVar : this.f15179a.values()) {
                    if (bVar != null) {
                        bVar.onPause(z10);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean n(m mVar, n nVar) {
        synchronized (this.f15179a) {
            try {
                for (b bVar : this.f15179a.values()) {
                    if (bVar != null && bVar.onReceivedClientCertRequest(this.f15182d, nVar)) {
                        return true;
                    }
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean o(m mVar, p pVar, String str, String str2) {
        synchronized (this.f15179a) {
            try {
                for (b bVar : this.f15179a.values()) {
                    if (bVar != null && bVar.onReceivedHttpAuthRequest(this.f15182d, pVar, str, str2)) {
                        return true;
                    }
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void p() {
        synchronized (this.f15179a) {
            try {
                for (b bVar : this.f15179a.values()) {
                    if (bVar != null) {
                        bVar.onReset();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void q(boolean z10) {
        synchronized (this.f15179a) {
            try {
                for (b bVar : this.f15179a.values()) {
                    if (bVar != null) {
                        bVar.onResume(z10);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public Bundle r() {
        Bundle bundleOnSaveInstanceState;
        Bundle bundle = new Bundle();
        synchronized (this.f15179a) {
            try {
                for (b bVar : this.f15179a.values()) {
                    if (bVar != null && (bundleOnSaveInstanceState = bVar.onSaveInstanceState()) != null) {
                        bundle.putBundle(bVar.getServiceName(), bundleOnSaveInstanceState);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return bundle;
    }

    public void s() {
        synchronized (this.f15179a) {
            try {
                for (b bVar : this.f15179a.values()) {
                    if (bVar != null) {
                        bVar.onStart();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void t() {
        synchronized (this.f15179a) {
            try {
                for (b bVar : this.f15179a.values()) {
                    if (bVar != null) {
                        bVar.onStop();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public Object u(final String str, final Object obj) {
        Object objOnMessage;
        q.a(f15175f, "postMessage: " + str);
        synchronized (this.f15179a) {
            try {
                if (Build.VERSION.SDK_INT >= 24) {
                    this.f15179a.forEach(new BiConsumer() { // from class: xd.t
                        @Override // java.util.function.BiConsumer
                        public final void accept(Object obj2, Object obj3) {
                            org.apache.cordova.e.a(str, obj, (String) obj2, (org.apache.cordova.b) obj3);
                        }
                    });
                } else {
                    for (b bVar : this.f15179a.values()) {
                        if (bVar != null && (objOnMessage = bVar.onMessage(str, obj)) != null) {
                            return objOnMessage;
                        }
                    }
                }
                return this.f15181c.onMessage(str, obj);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    Uri v(Uri uri) {
        Uri uriRemapUri;
        synchronized (this.f15179a) {
            try {
                for (b bVar : this.f15179a.values()) {
                    if (bVar != null && (uriRemapUri = bVar.remapUri(uri)) != null) {
                        return uriRemapUri;
                    }
                }
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void w(Collection collection) {
        if (this.f15183e) {
            m(false);
            j();
            this.f15179a.clear();
            this.f15180b.clear();
        }
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            c((r) it.next());
        }
        if (this.f15183e) {
            B();
        }
    }

    public boolean x(String str) {
        Boolean boolShouldAllowBridgeAccess;
        synchronized (this.f15180b) {
            try {
                Iterator it = this.f15180b.values().iterator();
                while (it.hasNext()) {
                    b bVar = (b) this.f15179a.get(((r) it.next()).f23302a);
                    if (bVar != null && (boolShouldAllowBridgeAccess = bVar.shouldAllowBridgeAccess(str)) != null) {
                        return boolShouldAllowBridgeAccess.booleanValue();
                    }
                }
                return str.startsWith(e());
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean y(String str) {
        Boolean boolShouldAllowNavigation;
        synchronized (this.f15180b) {
            try {
                Iterator it = this.f15180b.values().iterator();
                while (it.hasNext()) {
                    b bVar = (b) this.f15179a.get(((r) it.next()).f23302a);
                    if (bVar != null && (boolShouldAllowNavigation = bVar.shouldAllowNavigation(str)) != null) {
                        return boolShouldAllowNavigation.booleanValue();
                    }
                }
                return str.startsWith(e()) || str.startsWith("about:blank");
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean z(String str) {
        Boolean boolShouldAllowRequest;
        synchronized (this.f15180b) {
            try {
                Iterator it = this.f15180b.values().iterator();
                while (it.hasNext()) {
                    b bVar = (b) this.f15179a.get(((r) it.next()).f23302a);
                    if (bVar != null && (boolShouldAllowRequest = bVar.shouldAllowRequest(str)) != null) {
                        return boolShouldAllowRequest.booleanValue();
                    }
                }
                if (str.startsWith("blob:") || str.startsWith("data:") || str.startsWith("about:blank") || str.startsWith("https://ssl.gstatic.com/accessibility/javascript/android/")) {
                    return true;
                }
                if (str.startsWith("file://")) {
                    return !str.contains("/app_webview/");
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
