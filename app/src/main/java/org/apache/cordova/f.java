package org.apache.cordova;

import android.util.Base64;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public class f {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static String[] f15223g = {"No result", "OK", "Class not found", "Illegal access", "Instantiation error", "Malformed url", "IO error", "Invalid action", "JSON error", "Error"};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f15224a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f15225b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f15226c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f15227d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f15228e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private List f15229f;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public enum a {
        NO_RESULT,
        OK,
        CLASS_NOT_FOUND_EXCEPTION,
        ILLEGAL_ACCESS_EXCEPTION,
        INSTANTIATION_EXCEPTION,
        MALFORMED_URL_EXCEPTION,
        IO_EXCEPTION,
        INVALID_ACTION,
        JSON_EXCEPTION,
        ERROR
    }

    public f(a aVar) {
        this(aVar, f15223g[aVar.ordinal()]);
    }

    public boolean a() {
        return this.f15226c;
    }

    public String b() {
        if (this.f15228e == null) {
            this.f15228e = JSONObject.quote(this.f15227d);
        }
        return this.f15228e;
    }

    public int c() {
        return this.f15225b;
    }

    public f d(int i10) {
        return (f) this.f15229f.get(i10);
    }

    public int e() {
        return this.f15229f.size();
    }

    public int f() {
        return this.f15224a;
    }

    public String g() {
        return this.f15227d;
    }

    public void h(boolean z10) {
        this.f15226c = z10;
    }

    public f(a aVar, String str) {
        this.f15226c = false;
        this.f15224a = aVar.ordinal();
        this.f15225b = str == null ? 5 : 1;
        this.f15227d = str;
    }

    public f(a aVar, JSONArray jSONArray) {
        this.f15226c = false;
        this.f15224a = aVar.ordinal();
        this.f15225b = 2;
        this.f15228e = jSONArray.toString();
    }

    public f(a aVar, JSONObject jSONObject) {
        this.f15226c = false;
        this.f15224a = aVar.ordinal();
        this.f15225b = 2;
        this.f15228e = jSONObject.toString();
    }

    public f(a aVar, int i10) {
        this.f15226c = false;
        this.f15224a = aVar.ordinal();
        this.f15225b = 3;
        this.f15228e = "" + i10;
    }

    public f(a aVar, byte[] bArr) {
        this(aVar, bArr, false);
    }

    public f(a aVar, byte[] bArr, boolean z10) {
        this.f15226c = false;
        this.f15224a = aVar.ordinal();
        this.f15225b = z10 ? 7 : 6;
        this.f15228e = Base64.encodeToString(bArr, 2);
    }

    public f(a aVar, List list) {
        this.f15226c = false;
        this.f15224a = aVar.ordinal();
        this.f15225b = 8;
        this.f15229f = list;
    }
}
