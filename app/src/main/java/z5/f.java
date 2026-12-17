package z5;

import android.os.Bundle;
import m9.t;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b6.b f24310a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private z5.b.C0416b f24311b;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public interface a {
        void a(i iVar);
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public interface b {
        Bundle a();
    }

    public f(b6.b bVar) {
        t.e(bVar, "impl");
        this.f24310a = bVar;
    }

    public final Bundle a(String str) {
        t.e(str, "key");
        return this.f24310a.c(str);
    }

    public final b b(String str) {
        t.e(str, "key");
        return this.f24310a.d(str);
    }

    public final void c(String str, b bVar) {
        t.e(str, "key");
        t.e(bVar, "provider");
        this.f24310a.j(str, bVar);
    }

    public final void d(Class cls) {
        t.e(cls, "clazz");
        if (!this.f24310a.e()) {
            throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
        }
        z5.b.C0416b c0416b = this.f24311b;
        if (c0416b == null) {
            c0416b = new z5.b.C0416b(this);
        }
        this.f24311b = c0416b;
        try {
            cls.getDeclaredConstructor(null);
            z5.b.C0416b c0416b2 = this.f24311b;
            if (c0416b2 != null) {
                String name = cls.getName();
                t.d(name, "getName(...)");
                c0416b2.b(name);
            }
        } catch (NoSuchMethodException e10) {
            throw new IllegalArgumentException("Class " + cls.getSimpleName() + " must have default constructor in order to be automatically recreated", e10);
        }
    }

    public final void e(String str) {
        t.e(str, "key");
        this.f24310a.k(str);
    }
}
