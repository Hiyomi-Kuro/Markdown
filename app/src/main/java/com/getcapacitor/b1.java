package com.getcapacitor;

import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class b1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Method f7567a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f7568b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f7569c;

    public b1(Method method, a1 a1Var) {
        this.f7567a = method;
        this.f7568b = method.getName();
        this.f7569c = a1Var.returnType();
    }

    public Method a() {
        return this.f7567a;
    }

    public String b() {
        return this.f7568b;
    }

    public String c() {
        return this.f7569c;
    }
}
