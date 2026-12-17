package com.getcapacitor;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class c1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final j0 f7594a;

    public c1() {
        this(new j0());
    }

    public j0 a() {
        j0 j0Var = new j0();
        j0Var.j("pluginId", this.f7594a.getString("pluginId"));
        j0Var.j("methodName", this.f7594a.getString("methodName"));
        j0Var.put("success", this.f7594a.b("success", Boolean.FALSE));
        j0Var.put("data", this.f7594a.c("data"));
        j0Var.put("error", this.f7594a.c("error"));
        return j0Var;
    }

    c1 b(String str, Object obj) {
        try {
            this.f7594a.put(str, obj);
            return this;
        } catch (Exception e10) {
            l0.d(l0.k("Plugin"), "", e10);
            return this;
        }
    }

    public c1 c(String str, c1 c1Var) {
        return b(str, c1Var.f7594a);
    }

    public c1 d(String str, Object obj) {
        return b(str, obj);
    }

    public c1 e(String str, boolean z10) {
        return b(str, Boolean.valueOf(z10));
    }

    public String toString() {
        return this.f7594a.toString();
    }

    public c1(j0 j0Var) {
        this.f7594a = j0Var;
    }
}
