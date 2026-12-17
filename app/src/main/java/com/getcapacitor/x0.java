package com.getcapacitor;

import java.lang.reflect.Method;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class x0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final h f7736a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Class f7737b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map f7738c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f7739d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private q0 f7740e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private d7.b f7741f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private u0 f7742g;

    private x0(Class cls, h hVar) throws e0 {
        this.f7738c = new HashMap();
        this.f7736a = hVar;
        this.f7737b = cls;
        d7.b bVar = (d7.b) cls.getAnnotation(d7.b.class);
        if (bVar == null) {
            q0 q0Var = (q0) cls.getAnnotation(q0.class);
            if (q0Var == null) {
                throw new e0("No @CapacitorPlugin annotation found for plugin " + cls.getName());
            }
            if (q0Var.name().equals("")) {
                this.f7739d = cls.getSimpleName();
            } else {
                this.f7739d = q0Var.name();
            }
            this.f7740e = q0Var;
        } else {
            if (bVar.name().equals("")) {
                this.f7739d = cls.getSimpleName();
            } else {
                this.f7739d = bVar.name();
            }
            this.f7741f = bVar;
        }
        f(cls);
    }

    private void f(Class cls) {
        for (Method method : this.f7737b.getMethods()) {
            a1 a1Var = (a1) method.getAnnotation(a1.class);
            if (a1Var != null) {
                this.f7738c.put(method.getName(), new b1(method, a1Var));
            }
        }
    }

    public String a() {
        return this.f7739d;
    }

    public u0 b() {
        return this.f7742g;
    }

    public q0 c() {
        return this.f7740e;
    }

    public Collection d() {
        return this.f7738c.values();
    }

    public d7.b e() {
        return this.f7741f;
    }

    public void g(String str, v0 v0Var) throws f0, y0, IllegalAccessException, java.lang.reflect.InvocationTargetException {
        if (this.f7742g == null) {
            h();
        }
        b1 b1Var = (b1) this.f7738c.get(str);
        if (b1Var != null) {
            b1Var.a().invoke(this.f7742g, v0Var);
            return;
        }
        throw new f0("No method " + str + " found for plugin " + this.f7737b.getName());
    }

    public u0 h() throws y0 {
        u0 u0Var = this.f7742g;
        if (u0Var != null) {
            return u0Var;
        }
        try {
            u0 u0Var2 = (u0) this.f7737b.newInstance();
            this.f7742g = u0Var2;
            return i(u0Var2);
        } catch (IllegalAccessException | InstantiationException unused) {
            throw new y0("Unable to load plugin instance. Ensure plugin is publicly accessible");
        }
    }

    public u0 i(u0 u0Var) {
        this.f7742g = u0Var;
        u0Var.setPluginHandle(this);
        this.f7742g.setBridge(this.f7736a);
        this.f7742g.load();
        this.f7742g.initializeActivityLaunchers();
        return this.f7742g;
    }

    public x0(h hVar, Class cls) throws e0, y0 {
        this(cls, hVar);
        h();
    }

    public x0(h hVar, u0 u0Var) throws e0 {
        this(u0Var.getClass(), hVar);
        i(u0Var);
    }
}
