package com.getcapacitor;

import org.json.JSONException;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class k0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f7679a;

    public k0(v0 v0Var, String str) {
        this.f7679a = d(v0Var, str);
    }

    private Object d(v0 v0Var, String str) {
        g0 g0VarC = v0Var.c(str, null);
        if (g0VarC != null) {
            return g0VarC;
        }
        j0 j0VarL = v0Var.l(str, null);
        if (j0VarL != null) {
            return j0VarL;
        }
        String strO = v0Var.o(str, null);
        return strO != null ? strO : v0Var.g().opt(str);
    }

    public Object a() {
        return this.f7679a;
    }

    public g0 b() throws JSONException {
        Object obj = this.f7679a;
        if (obj instanceof g0) {
            return (g0) obj;
        }
        throw new JSONException("JSValue could not be coerced to JSArray.");
    }

    public j0 c() throws JSONException {
        Object obj = this.f7679a;
        if (obj instanceof j0) {
            return (j0) obj;
        }
        throw new JSONException("JSValue could not be coerced to JSObject.");
    }

    public String toString() {
        return a().toString();
    }
}
