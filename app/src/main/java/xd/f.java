package xd;

import java.security.SecureRandom;
import kotlin.jvm.internal.IntCompanionObject;
import org.apache.cordova.NativeToJsMessageQueue;
import org.json.JSONArray;
import org.json.JSONException;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private org.apache.cordova.e f23275a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private NativeToJsMessageQueue f23276b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile int f23277c = -1;

    public f(org.apache.cordova.e eVar, NativeToJsMessageQueue nativeToJsMessageQueue) {
        this.f23275a = eVar;
        this.f23276b = nativeToJsMessageQueue;
    }

    private boolean h(String str, int i10) throws IllegalAccessException {
        if (this.f23276b.f()) {
            if (this.f23277c >= 0 && i10 == this.f23277c) {
                return true;
            }
            q.c("CordovaBridge", "Bridge access attempt with wrong secret token, possibly from malicious code. Disabling exec() bridge!");
            a();
            throw new IllegalAccessException();
        }
        if (i10 == -1) {
            q.a("CordovaBridge", str + " call made before bridge was enabled.");
            return false;
        }
        q.a("CordovaBridge", "Ignoring " + str + " from previous page load.");
        return false;
    }

    void a() {
        this.f23277c = -1;
    }

    int b() {
        this.f23277c = new SecureRandom().nextInt(IntCompanionObject.MAX_VALUE);
        return this.f23277c;
    }

    public String c(int i10, String str, String str2, String str3, String str4) throws IllegalAccessException {
        String strI;
        if (!h("exec()", i10)) {
            return null;
        }
        if (str4 == null) {
            return "@Null arguments.";
        }
        this.f23276b.m(true);
        try {
            org.apache.cordova.c.f15165f = Thread.currentThread();
            this.f23275a.d(str, str2, str3, str4);
            strI = this.f23276b.i(false);
        } catch (Throwable th) {
            th.printStackTrace();
            strI = "";
        } finally {
            this.f23276b.m(false);
        }
        return strI;
    }

    public String d(int i10, boolean z10) throws IllegalAccessException {
        if (h("retrieveJsMessages()", i10)) {
            return this.f23276b.i(z10);
        }
        return null;
    }

    public void e(int i10, int i11) throws IllegalAccessException {
        if (h("setNativeToJsBridgeMode()", i10)) {
            this.f23276b.l(i11);
        }
    }

    public String f(String str, String str2, String str3) {
        if (str3 == null || !str3.startsWith("gap:")) {
            if (str3 != null && str3.startsWith("gap_bridge_mode:")) {
                try {
                    e(Integer.parseInt(str3.substring(16)), Integer.parseInt(str2));
                } catch (IllegalAccessException e10) {
                    e10.printStackTrace();
                } catch (NumberFormatException e11) {
                    e11.printStackTrace();
                }
                return "";
            }
            if (str3 != null && str3.startsWith("gap_poll:")) {
                try {
                    String strD = d(Integer.parseInt(str3.substring(9)), "1".equals(str2));
                    return strD == null ? "" : strD;
                } catch (IllegalAccessException e12) {
                    e12.printStackTrace();
                    return "";
                }
            }
            if (str3 == null || !str3.startsWith("gap_init:")) {
                return null;
            }
            if (!this.f23275a.x(str)) {
                q.c("CordovaBridge", "gap_init called from restricted origin: " + str);
                return "";
            }
            this.f23276b.l(Integer.parseInt(str3.substring(9)));
            return "" + b();
        }
        try {
            JSONArray jSONArray = new JSONArray(str3.substring(4));
            String strC = c(jSONArray.getInt(0), jSONArray.getString(1), jSONArray.getString(2), jSONArray.getString(3), str2);
            return strC == null ? "" : strC;
        } catch (JSONException e13) {
            e13.printStackTrace();
            return "";
        } catch (IllegalAccessException e14) {
            e14.printStackTrace();
            return "";
        }
    }

    public void g() {
        this.f23276b.k();
        a();
    }
}
