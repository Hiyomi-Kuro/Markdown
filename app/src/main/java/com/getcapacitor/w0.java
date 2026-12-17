package com.getcapacitor;

import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class w0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final JSONObject f7734a;

    w0(JSONObject jSONObject) {
        this.f7734a = jSONObject;
    }

    public boolean a(String str, boolean z10) {
        return h7.e.b(this.f7734a, str, z10);
    }

    public JSONObject b() {
        return this.f7734a;
    }

    public int c(String str, int i10) {
        return h7.e.e(this.f7734a, str, i10);
    }

    public String d(String str) {
        return e(str, null);
    }

    public String e(String str, String str2) {
        return h7.e.g(this.f7734a, str, str2);
    }
}
