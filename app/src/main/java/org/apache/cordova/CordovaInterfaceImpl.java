package org.apache.cordova;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.util.Pair;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.json.JSONException;
import org.json.JSONObject;
import xd.h;
import xd.q;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public class CordovaInterfaceImpl implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected androidx.appcompat.app.c f15082a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected ExecutorService f15083b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected e f15084c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected a f15085d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected xd.c f15086e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected b f15087f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected String f15088g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected int f15089h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected boolean f15090i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected Bundle f15091j;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f15092a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f15093b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Intent f15094c;

        public a(int i10, int i11, Intent intent) {
            this.f15092a = i10;
            this.f15093b = i11;
            this.f15094c = intent;
        }
    }

    public CordovaInterfaceImpl(androidx.appcompat.app.c cVar) {
        this(cVar, Executors.newCachedThreadPool());
    }

    @Override // xd.h
    public androidx.appcompat.app.c getActivity() {
        return this.f15082a;
    }

    public Context getContext() {
        return this.f15082a;
    }

    @Override // xd.h
    public ExecutorService getThreadPool() {
        return this.f15083b;
    }

    public boolean hasPermission(String str) {
        return Build.VERSION.SDK_INT < 23 || this.f15082a.checkSelfPermission(str) == 0;
    }

    public boolean onActivityResult(int i10, int i11, Intent intent) {
        b bVarF = this.f15087f;
        if (bVarF == null && this.f15088g != null) {
            this.f15085d = new a(i10, i11, intent);
            e eVar = this.f15084c;
            if (eVar != null && (bVarF = eVar.f(this.f15088g)) != null) {
                bVarF.onRestoreStateForActivityResult(this.f15091j.getBundle(bVarF.getServiceName()), new ResumeCallback(bVarF.getServiceName(), this.f15084c));
            }
        }
        this.f15087f = null;
        if (bVarF != null) {
            q.a("CordovaInterfaceImpl", "Sending activity result to plugin");
            this.f15088g = null;
            this.f15085d = null;
            bVarF.onActivityResult(i10, i11, intent);
            return true;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Got an activity result, but no plugin was registered to receive it");
        sb2.append(this.f15085d != null ? " yet!" : ".");
        q.f("CordovaInterfaceImpl", sb2.toString());
        return false;
    }

    public void onCordovaInit(e eVar) {
        CoreAndroid coreAndroid;
        this.f15084c = eVar;
        a aVar = this.f15085d;
        if (aVar != null) {
            onActivityResult(aVar.f15092a, this.f15085d.f15093b, this.f15085d.f15094c);
            return;
        }
        if (this.f15090i) {
            this.f15090i = false;
            if (eVar == null || (coreAndroid = (CoreAndroid) eVar.f(CoreAndroid.PLUGIN_NAME)) == null) {
                return;
            }
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("action", "resume");
            } catch (JSONException e10) {
                q.d("CordovaInterfaceImpl", "Failed to create event message", e10);
            }
            coreAndroid.sendResumeEvent(new f(f.a.OK, jSONObject));
        }
    }

    @Override // xd.h
    public Object onMessage(String str, Object obj) {
        if (!"exit".equals(str)) {
            return null;
        }
        this.f15082a.finish();
        return null;
    }

    public void onRequestPermissionResult(int i10, String[] strArr, int[] iArr) {
        Pair pairA = this.f15086e.a(i10);
        if (pairA != null) {
            ((b) pairA.first).onRequestPermissionResult(((Integer) pairA.second).intValue(), strArr, iArr);
        }
    }

    public void onSaveInstanceState(Bundle bundle) {
        b bVar = this.f15087f;
        if (bVar != null) {
            bundle.putString("callbackService", bVar.getServiceName());
        }
        e eVar = this.f15084c;
        if (eVar != null) {
            bundle.putBundle("plugin", eVar.r());
        }
    }

    public void requestPermission(b bVar, int i10, String str) {
        requestPermissions(bVar, i10, new String[]{str});
    }

    public void requestPermissions(b bVar, int i10, String[] strArr) {
        getActivity().requestPermissions(strArr, this.f15086e.b(bVar, i10));
    }

    public void restoreInstanceState(Bundle bundle) {
        this.f15088g = bundle.getString("callbackService");
        this.f15091j = bundle.getBundle("plugin");
        this.f15090i = true;
    }

    public void setActivityResultCallback(b bVar) {
        b bVar2 = this.f15087f;
        if (bVar2 != null) {
            bVar2.onActivityResult(this.f15089h, 0, null);
        }
        this.f15087f = bVar;
    }

    public void setActivityResultRequestCode(int i10) {
        this.f15089h = i10;
    }

    @Override // xd.h
    public void startActivityForResult(b bVar, Intent intent, int i10) {
        setActivityResultCallback(bVar);
        try {
            this.f15082a.startActivityForResult(intent, i10);
        } catch (RuntimeException e10) {
            this.f15087f = null;
            throw e10;
        }
    }

    public CordovaInterfaceImpl(androidx.appcompat.app.c cVar, ExecutorService executorService) {
        this.f15090i = false;
        this.f15082a = cVar;
        this.f15083b = executorService;
        this.f15086e = new xd.c();
    }
}
