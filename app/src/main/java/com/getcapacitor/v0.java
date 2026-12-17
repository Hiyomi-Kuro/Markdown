package com.getcapacitor;

import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class v0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p0 f7726a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f7727b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f7728c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f7729d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final j0 f7730e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f7731f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f7732g = false;

    public v0(p0 p0Var, String str, String str2, String str3, j0 j0Var) {
        this.f7726a = p0Var;
        this.f7727b = str;
        this.f7728c = str2;
        this.f7729d = str3;
        this.f7730e = j0Var;
    }

    public void A(String str) {
        u(str, "UNIMPLEMENTED", null, null);
    }

    public void a(String str) {
        c1 c1Var = new c1();
        try {
            c1Var.d("message", str);
        } catch (Exception e10) {
            l0.d(l0.k("Plugin"), e10.toString(), null);
        }
        this.f7726a.i(this, null, c1Var);
    }

    public g0 b(String str) {
        return c(str, null);
    }

    public g0 c(String str, g0 g0Var) {
        Object objOpt = this.f7730e.opt(str);
        if (objOpt != null && (objOpt instanceof JSONArray)) {
            try {
                JSONArray jSONArray = (JSONArray) objOpt;
                ArrayList arrayList = new ArrayList();
                for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                    arrayList.add(jSONArray.get(i10));
                }
                return new g0(arrayList.toArray());
            } catch (JSONException unused) {
            }
        }
        return g0Var;
    }

    public Boolean d(String str) {
        return e(str, null);
    }

    public Boolean e(String str, Boolean bool) {
        Object objOpt = this.f7730e.opt(str);
        return (objOpt != null && (objOpt instanceof Boolean)) ? (Boolean) objOpt : bool;
    }

    public String f() {
        return this.f7728c;
    }

    public j0 g() {
        return this.f7730e;
    }

    public Integer h(String str) {
        return i(str, null);
    }

    public Integer i(String str, Integer num) {
        Object objOpt = this.f7730e.opt(str);
        return (objOpt != null && (objOpt instanceof Integer)) ? (Integer) objOpt : num;
    }

    public String j() {
        return this.f7729d;
    }

    public j0 k(String str) {
        return l(str, null);
    }

    public j0 l(String str, j0 j0Var) {
        Object objOpt = this.f7730e.opt(str);
        if (objOpt != null && (objOpt instanceof JSONObject)) {
            try {
                return j0.a((JSONObject) objOpt);
            } catch (JSONException unused) {
            }
        }
        return j0Var;
    }

    public String m() {
        return this.f7727b;
    }

    public String n(String str) {
        return o(str, null);
    }

    public String o(String str, String str2) {
        Object objOpt = this.f7730e.opt(str);
        return (objOpt != null && (objOpt instanceof String)) ? (String) objOpt : str2;
    }

    public boolean p() {
        return this.f7731f;
    }

    public void q(String str) {
        u(str, null, null, null);
    }

    public void r(String str, Exception exc) {
        u(str, null, exc, null);
    }

    public void s(String str, String str2) {
        u(str, str2, null, null);
    }

    public void t(String str, String str2, Exception exc) {
        u(str, str2, exc, null);
    }

    public void u(String str, String str2, Exception exc, j0 j0Var) {
        c1 c1Var = new c1();
        if (exc != null) {
            l0.d(l0.k("Plugin"), str, exc);
        }
        try {
            c1Var.d("message", str);
            c1Var.d("code", str2);
            if (j0Var != null) {
                c1Var.d("data", j0Var);
            }
        } catch (Exception e10) {
            l0.d(l0.k("Plugin"), e10.getMessage(), e10);
        }
        this.f7726a.i(this, null, c1Var);
    }

    public void v(h hVar) {
        this.f7731f = false;
        hVar.o0(this);
        this.f7732g = true;
    }

    public void w() {
        this.f7726a.i(this, null, null);
    }

    public void x(j0 j0Var) {
        this.f7726a.i(this, new c1(j0Var), null);
    }

    public void y(Boolean bool) {
        this.f7731f = bool.booleanValue();
    }

    public void z() {
        A("not implemented");
    }
}
