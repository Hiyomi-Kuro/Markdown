package org.apache.cordova;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.telephony.TelephonyManager;
import java.util.HashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import xd.q;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public class CoreAndroid extends org.apache.cordova.b {
    public static final String PLUGIN_NAME = "CoreAndroid";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private BroadcastReceiver f15124c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private org.apache.cordova.a f15125d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private f f15126e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private f f15127f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Object f15128g = new Object();

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            CoreAndroid.this.webView.getPluginManager().u("spinner", "stop");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            CoreAndroid.this.webView.clearCache();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            CoreAndroid.this.webView.clearHistory();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class d implements Runnable {
        d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            CoreAndroid.this.webView.backHistory();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class e extends BroadcastReceiver {
        e() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent != null && intent.getAction().equals("android.intent.action.PHONE_STATE") && intent.hasExtra("state")) {
                String stringExtra = intent.getStringExtra("state");
                if (stringExtra.equals(TelephonyManager.EXTRA_STATE_RINGING)) {
                    q.e("CordovaApp", "Telephone RINGING");
                    CoreAndroid.this.webView.getPluginManager().u("telephone", "ringing");
                } else if (stringExtra.equals(TelephonyManager.EXTRA_STATE_OFFHOOK)) {
                    q.e("CordovaApp", "Telephone OFFHOOK");
                    CoreAndroid.this.webView.getPluginManager().u("telephone", "offhook");
                } else if (stringExtra.equals(TelephonyManager.EXTRA_STATE_IDLE)) {
                    q.e("CordovaApp", "Telephone IDLE");
                    CoreAndroid.this.webView.getPluginManager().u("telephone", "idle");
                }
            }
        }
    }

    private void a() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.PHONE_STATE");
        this.f15124c = new e();
        this.webView.getContext().registerReceiver(this.f15124c, intentFilter);
    }

    private void b(String str) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("action", str);
        } catch (JSONException e10) {
            q.d("CordovaApp", "Failed to create event message", e10);
        }
        f fVar = new f(f.a.OK, jSONObject);
        if (this.f15125d != null) {
            c(fVar);
            return;
        }
        q.e("CordovaApp", "Request to send event before messageChannel initialised: " + str);
        if ("pause".equals(str)) {
            this.f15127f = fVar;
        } else if ("resume".equals(str)) {
            this.f15127f = null;
        }
    }

    private void c(f fVar) {
        fVar.h(true);
        org.apache.cordova.a aVar = this.f15125d;
        if (aVar != null) {
            aVar.sendPluginResult(fVar);
        }
    }

    public static Object getBuildConfigValue(Context context, String str) {
        try {
            return Class.forName(context.getClass().getPackage().getName() + ".BuildConfig").getField(str).get(null);
        } catch (ClassNotFoundException e10) {
            q.a("CordovaApp", "Unable to get the BuildConfig, is this built with ANT?");
            e10.printStackTrace();
            return null;
        } catch (IllegalAccessException e11) {
            q.a("CordovaApp", "Illegal Access Exception: Let's print a stack trace.");
            e11.printStackTrace();
            return null;
        } catch (NoSuchFieldException unused) {
            q.a("CordovaApp", str + " is not a valid field. Check your build.gradle");
            return null;
        } catch (NullPointerException e12) {
            q.a("CordovaApp", "Null Pointer Exception: Let's print a stack trace.");
            e12.printStackTrace();
            return null;
        }
    }

    public void backHistory() {
        this.cordova.getActivity().runOnUiThread(new d());
    }

    public void clearCache() {
        this.cordova.getActivity().runOnUiThread(new b());
    }

    public void clearHistory() {
        this.cordova.getActivity().runOnUiThread(new c());
    }

    @Override // org.apache.cordova.b
    public boolean execute(String str, JSONArray jSONArray, org.apache.cordova.a aVar) {
        f.a aVar2 = f.a.OK;
        try {
            if (str.equals("clearCache")) {
                clearCache();
            } else if (str.equals("show")) {
                this.cordova.getActivity().runOnUiThread(new a());
            } else if (str.equals("loadUrl")) {
                loadUrl(jSONArray.getString(0), jSONArray.optJSONObject(1));
            } else if (!str.equals("cancelLoadUrl")) {
                if (str.equals("clearHistory")) {
                    clearHistory();
                } else if (str.equals("backHistory")) {
                    backHistory();
                } else if (str.equals("overrideButton")) {
                    overrideButton(jSONArray.getString(0), jSONArray.getBoolean(1));
                } else if (str.equals("overrideBackbutton")) {
                    overrideBackbutton(jSONArray.getBoolean(0));
                } else if (str.equals("exitApp")) {
                    exitApp();
                } else if (str.equals("messageChannel")) {
                    synchronized (this.f15128g) {
                        try {
                            this.f15125d = aVar;
                            f fVar = this.f15127f;
                            if (fVar != null) {
                                c(fVar);
                                this.f15127f = null;
                            }
                            f fVar2 = this.f15126e;
                            if (fVar2 != null) {
                                c(fVar2);
                                this.f15126e = null;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    return true;
                }
            }
            aVar.sendPluginResult(new f(aVar2, ""));
            return true;
        } catch (JSONException unused) {
            aVar.sendPluginResult(new f(f.a.JSON_EXCEPTION));
            return false;
        }
    }

    public void exitApp() {
        this.webView.getPluginManager().u("exit", null);
    }

    public void fireJavascriptEvent(String str) {
        b(str);
    }

    public boolean isBackbuttonOverridden() {
        return this.webView.isButtonPlumbedToJs(4);
    }

    public void loadUrl(String str, JSONObject jSONObject) throws JSONException {
        boolean z10;
        boolean z11;
        q.a("App", "App.loadUrl(" + str + "," + jSONObject + ")");
        HashMap map = new HashMap();
        int i10 = 0;
        if (jSONObject != null) {
            JSONArray jSONArrayNames = jSONObject.names();
            int i11 = 0;
            z10 = false;
            z11 = false;
            while (i10 < jSONArrayNames.length()) {
                String string = jSONArrayNames.getString(i10);
                if (string.equals("wait")) {
                    i11 = jSONObject.getInt(string);
                } else if (string.equalsIgnoreCase("openexternal")) {
                    z10 = jSONObject.getBoolean(string);
                } else if (string.equalsIgnoreCase("clearhistory")) {
                    z11 = jSONObject.getBoolean(string);
                } else {
                    Object obj = jSONObject.get(string);
                    if (obj != null) {
                        if (obj.getClass().equals(String.class)) {
                            map.put(string, (String) obj);
                        } else if (obj.getClass().equals(Boolean.class)) {
                            map.put(string, (Boolean) obj);
                        } else if (obj.getClass().equals(Integer.class)) {
                            map.put(string, (Integer) obj);
                        }
                    }
                }
                i10++;
            }
            i10 = i11;
        } else {
            z10 = false;
            z11 = false;
        }
        if (i10 > 0) {
            try {
                synchronized (this) {
                    wait(i10);
                }
            } catch (InterruptedException e10) {
                e10.printStackTrace();
            }
        }
        this.webView.showWebPage(str, z10, z11, map);
    }

    @Override // org.apache.cordova.b
    public void onDestroy() {
        this.webView.getContext().unregisterReceiver(this.f15124c);
    }

    public void overrideBackbutton(boolean z10) {
        q.e("App", "WARNING: Back Button Default Behavior will be overridden.  The backbutton event will be fired!");
        this.webView.setButtonPlumbedToJs(4, z10);
    }

    public void overrideButton(String str, boolean z10) {
        q.e("App", "WARNING: Volume Button Default Behavior will be overridden.  The volume event will be fired!");
        if (str.equals("volumeup")) {
            this.webView.setButtonPlumbedToJs(24, z10);
        } else if (str.equals("volumedown")) {
            this.webView.setButtonPlumbedToJs(25, z10);
        } else if (str.equals("menubutton")) {
            this.webView.setButtonPlumbedToJs(82, z10);
        }
    }

    @Override // org.apache.cordova.b
    public void pluginInitialize() {
        a();
    }

    public void sendResumeEvent(f fVar) {
        synchronized (this.f15128g) {
            try {
                if (this.f15125d != null) {
                    c(fVar);
                } else {
                    this.f15126e = fVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
