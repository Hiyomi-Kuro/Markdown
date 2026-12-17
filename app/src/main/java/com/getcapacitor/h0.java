package com.getcapacitor;

import android.content.Context;
import android.text.TextUtils;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static String f7650a = "_options";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static String f7651b = "_callback";

    private static JSONObject a(x0 x0Var) {
        JSONObject jSONObject = new JSONObject();
        Collection collectionD = x0Var.d();
        try {
            String strA = x0Var.a();
            JSONArray jSONArray = new JSONArray();
            jSONObject.put("name", strA);
            Iterator it = collectionD.iterator();
            while (it.hasNext()) {
                jSONArray.put(b((b1) it.next()));
            }
            jSONObject.put("methods", jSONArray);
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    private static JSONObject b(b1 b1Var) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("name", b1Var.b());
            if (!b1Var.c().equals("none")) {
                jSONObject.put("rtype", b1Var.c());
            }
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    private static String c(x0 x0Var, b1 b1Var) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(f7650a);
        String strC = b1Var.c();
        if (strC.equals("callback")) {
            arrayList2.add(f7651b);
        }
        arrayList.add("t['" + b1Var.b() + "'] = function(" + TextUtils.join(", ", arrayList2) + ") {");
        switch (strC) {
            case "promise":
                arrayList.add("return w.Capacitor.nativePromise('" + x0Var.a() + "', '" + b1Var.b() + "', " + f7650a + ")");
                break;
            case "callback":
                arrayList.add("return w.Capacitor.nativeCallback('" + x0Var.a() + "', '" + b1Var.b() + "', " + f7650a + ", " + f7651b + ")");
                break;
            case "none":
                arrayList.add("return w.Capacitor.nativeCallback('" + x0Var.a() + "', '" + b1Var.b() + "', " + f7650a + ")");
                break;
        }
        arrayList.add("}");
        return TextUtils.join("\n", arrayList);
    }

    public static String d(Context context) {
        return h(context, "native-bridge.js");
    }

    public static String e(Context context) {
        try {
            return d0.a(context.getAssets(), "public/cordova.js");
        } catch (IOException unused) {
            l0.c("Unable to read public/cordova.js file, Cordova plugins will not work");
            return "";
        }
    }

    public static String f(Context context) {
        return h(context, "public/plugins");
    }

    public static String g(Context context) {
        try {
            return d0.a(context.getAssets(), "public/cordova_plugins.js");
        } catch (IOException unused) {
            l0.c("Unable to read public/cordova_plugins.js file, Cordova plugins will not work");
            return "";
        }
    }

    public static String h(Context context, String str) {
        StringBuilder sb2 = new StringBuilder();
        try {
            String[] list = context.getAssets().list(str);
            if (list.length <= 0) {
                return d0.a(context.getAssets(), str);
            }
            for (String str2 : list) {
                if (!str2.endsWith(".map")) {
                    sb2.append(h(context, str + "/" + str2));
                }
            }
            return sb2.toString();
        } catch (IOException unused) {
            l0.n("Unable to read file at path " + str);
        }
        return sb2.toString();
    }

    public static String i(Context context, boolean z10, boolean z11) {
        return "window.Capacitor = { DEBUG: " + z11 + ", isLoggingEnabled: " + z10 + ", Plugins: {} };";
    }

    public static String j(Collection collection) {
        ArrayList arrayList = new ArrayList();
        JSONArray jSONArray = new JSONArray();
        arrayList.add("// Begin: Capacitor Plugin JS");
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            x0 x0Var = (x0) it.next();
            arrayList.add("(function(w) {\nvar a = (w.Capacitor = w.Capacitor || {});\nvar p = (a.Plugins = a.Plugins || {});\nvar t = (p['" + x0Var.a() + "'] = {});\nt.addListener = function(eventName, callback) {\n  return w.Capacitor.addListener('" + x0Var.a() + "', eventName, callback);\n}");
            for (b1 b1Var : (java.lang.Iterable<b1>) x0Var.d()) {
                if (!b1Var.b().equals("addListener") && !b1Var.b().equals("removeListener")) {
                    arrayList.add(c(x0Var, b1Var));
                }
            }
            arrayList.add("})(window);\n");
            jSONArray.put(a(x0Var));
        }
        return TextUtils.join("\n", arrayList) + "\nwindow.Capacitor.PluginHeaders = " + jSONArray.toString() + ";";
    }
}
