package com.getcapacitor;

import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class j0 extends JSONObject {
    public j0() {
    }

    public static j0 a(JSONObject jSONObject) throws JSONException {
        Iterator<String> itKeys = jSONObject.keys();
        ArrayList arrayList = new ArrayList();
        while (itKeys.hasNext()) {
            arrayList.add(itKeys.next());
        }
        return new j0(jSONObject, (String[]) arrayList.toArray(new String[arrayList.size()]));
    }

    public Boolean b(String str, Boolean bool) {
        try {
            return Boolean.valueOf(super.getBoolean(str));
        } catch (JSONException unused) {
            return bool;
        }
    }

    public j0 c(String str) {
        return d(str, null);
    }

    public j0 d(String str, j0 j0Var) {
        try {
            Object obj = get(str);
            if (obj instanceof JSONObject) {
                Iterator<String> itKeys = ((JSONObject) obj).keys();
                ArrayList arrayList = new ArrayList();
                while (itKeys.hasNext()) {
                    arrayList.add(itKeys.next());
                }
                return new j0((JSONObject) obj, (String[]) arrayList.toArray(new String[arrayList.size()]));
            }
        } catch (JSONException unused) {
        }
        return j0Var;
    }

    public String e(String str, String str2) {
        try {
            String value = super.getString(str);
            return !super.isNull(str) ? value : str2;
        } catch (JSONException unused) {
            return str2;
        }
    }

    @Override // org.json.JSONObject
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public j0 put(String str, double d10) {
        try {
            super.put(str, d10);
        } catch (JSONException unused) {
        }
        return this;
    }

    @Override // org.json.JSONObject
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public j0 put(String str, int i10) {
        try {
            super.put(str, i10);
        } catch (JSONException unused) {
        }
        return this;
    }

    @Override // org.json.JSONObject
    public String getString(String str) {
        return e(str, null);
    }

    @Override // org.json.JSONObject
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public j0 put(String str, long j10) {
        try {
            super.put(str, j10);
        } catch (JSONException unused) {
        }
        return this;
    }

    @Override // org.json.JSONObject
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public j0 put(String str, Object obj) {
        try {
            super.put(str, obj);
        } catch (JSONException unused) {
        }
        return this;
    }

    public j0 j(String str, String str2) {
        try {
            super.put(str, str2);
        } catch (JSONException unused) {
        }
        return this;
    }

    @Override // org.json.JSONObject
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public j0 put(String str, boolean z10) {
        try {
            super.put(str, z10);
        } catch (JSONException unused) {
        }
        return this;
    }

    public j0(String str) throws JSONException {
        super(str);
    }

    public j0(JSONObject jSONObject, String[] strArr) throws JSONException {
        super(jSONObject, strArr);
    }
}
