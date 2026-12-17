package org.apache.cordova;

import org.json.JSONArray;
import org.json.JSONObject;
import xd.m;
import xd.q;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f15158a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private m f15159b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected boolean f15160c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f15161d;

    public a(String str, m mVar) {
        this.f15158a = str;
        this.f15159b = mVar;
    }

    public void error(JSONObject jSONObject) {
        sendPluginResult(new f(f.a.ERROR, jSONObject));
    }

    public String getCallbackId() {
        return this.f15158a;
    }

    public boolean isChangingThreads() {
        return this.f15161d > 0;
    }

    public boolean isFinished() {
        return this.f15160c;
    }

    public void sendPluginResult(f fVar) {
        synchronized (this) {
            try {
                if (!this.f15160c) {
                    this.f15160c = !fVar.a();
                    this.f15159b.sendPluginResult(fVar, this.f15158a);
                    return;
                }
                q.f("CordovaPlugin", "Attempted to send a second callback for ID: " + this.f15158a + "\nResult was: " + fVar.b());
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void success(JSONObject jSONObject) {
        sendPluginResult(new f(f.a.OK, jSONObject));
    }

    public void error(String str) {
        sendPluginResult(new f(f.a.ERROR, str));
    }

    public void success(String str) {
        sendPluginResult(new f(f.a.OK, str));
    }

    public void error(int i10) {
        sendPluginResult(new f(f.a.ERROR, i10));
    }

    public void success(JSONArray jSONArray) {
        sendPluginResult(new f(f.a.OK, jSONArray));
    }

    public void success(byte[] bArr) {
        sendPluginResult(new f(f.a.OK, bArr));
    }

    public void success(int i10) {
        sendPluginResult(new f(f.a.OK, i10));
    }

    public void success() {
        sendPluginResult(new f(f.a.OK));
    }
}
