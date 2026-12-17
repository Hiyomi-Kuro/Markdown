package h7;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class e {
    public static String[] a(JSONObject jSONObject, String str, String[] strArr) {
        try {
            JSONArray jSONArray = d(jSONObject, str).getJSONArray(c(str));
            if (jSONArray != null) {
                int length = jSONArray.length();
                String[] strArr2 = new String[length];
                for (int i10 = 0; i10 < length; i10++) {
                    strArr2[i10] = (String) jSONArray.get(i10);
                }
                return strArr2;
            }
        } catch (JSONException unused) {
        }
        return strArr;
    }

    public static boolean b(JSONObject jSONObject, String str, boolean z10) {
        try {
            return d(jSONObject, str).getBoolean(c(str));
        } catch (JSONException unused) {
            return z10;
        }
    }

    private static String c(String str) {
        String[] strArrSplit = str.split("\\.");
        if (strArrSplit.length > 0) {
            return strArrSplit[strArrSplit.length - 1];
        }
        return null;
    }

    private static JSONObject d(JSONObject jSONObject, String str) throws JSONException {
        String[] strArrSplit = str.split("\\.");
        for (int i10 = 0; i10 < strArrSplit.length - 1; i10++) {
            jSONObject = jSONObject.getJSONObject(strArrSplit[i10]);
        }
        return jSONObject;
    }

    public static int e(JSONObject jSONObject, String str, int i10) {
        try {
            return d(jSONObject, str).getInt(c(str));
        } catch (JSONException unused) {
            return i10;
        }
    }

    public static JSONObject f(JSONObject jSONObject, String str) {
        try {
            return d(jSONObject, str).getJSONObject(c(str));
        } catch (JSONException unused) {
            return null;
        }
    }

    public static String g(JSONObject jSONObject, String str, String str2) {
        try {
            String string = d(jSONObject, str).getString(c(str));
            return string == null ? str2 : string;
        } catch (JSONException unused) {
            return str2;
        }
    }
}
