package org.apache.cordova;

import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;
import xd.q;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public class ResumeCallback extends a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f15155e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f15156f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private e f15157g;

    public ResumeCallback(String str, e eVar) {
        super("resumecallback", null);
        this.f15155e = "CordovaResumeCallback";
        this.f15156f = str;
        this.f15157g = eVar;
    }

    @Override // org.apache.cordova.a
    public void sendPluginResult(f fVar) {
        synchronized (this) {
            try {
                if (this.f15160c) {
                    q.f("CordovaResumeCallback", this.f15156f + " attempted to send a second callback to ResumeCallback\nResult was: " + fVar.b());
                    return;
                }
                this.f15160c = true;
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject2.put("pluginServiceName", this.f15156f);
                    jSONObject2.put("pluginStatus", f.f15223g[fVar.f()]);
                    jSONObject.put("action", "resume");
                    jSONObject.put("pendingResult", jSONObject2);
                } catch (JSONException unused) {
                    q.c("CordovaResumeCallback", "Unable to create resume object for Activity Result");
                }
                f.a aVar = f.a.OK;
                f fVar2 = new f(aVar, jSONObject);
                ArrayList arrayList = new ArrayList();
                arrayList.add(fVar2);
                arrayList.add(fVar);
                ((CoreAndroid) this.f15157g.f(CoreAndroid.PLUGIN_NAME)).sendResumeEvent(new f(aVar, arrayList));
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
