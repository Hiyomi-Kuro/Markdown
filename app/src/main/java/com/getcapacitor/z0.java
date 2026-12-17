package com.getcapacitor;

import android.content.res.AssetManager;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class z0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AssetManager f7748a;

    public z0(AssetManager assetManager) {
        this.f7748a = assetManager;
    }

    private JSONArray b() throws y0 {
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(this.f7748a.open("capacitor.plugins.json")));
            try {
                StringBuilder sb2 = new StringBuilder();
                while (true) {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        JSONArray jSONArray = new JSONArray(sb2.toString());
                        bufferedReader.close();
                        return jSONArray;
                    }
                    sb2.append(line);
                }
            } catch (Throwable th) {
                try {
                    bufferedReader.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (IOException unused) {
            throw new y0("Could not load capacitor.plugins.json");
        } catch (JSONException unused2) {
            throw new y0("Could not parse capacitor.plugins.json as JSON");
        }
    }

    public List a() throws y0 {
        JSONArray jSONArrayB = b();
        ArrayList arrayList = new ArrayList();
        try {
            int length = jSONArrayB.length();
            for (int i10 = 0; i10 < length; i10++) {
                arrayList.add(Class.forName(jSONArrayB.getJSONObject(i10).getString("classpath")).asSubclass(u0.class));
            }
            return arrayList;
        } catch (ClassNotFoundException e10) {
            throw new y0("Could not find class by class path: " + e10.getMessage());
        } catch (JSONException unused) {
            throw new y0("Could not parse capacitor.plugins.json as JSON");
        }
    }
}
