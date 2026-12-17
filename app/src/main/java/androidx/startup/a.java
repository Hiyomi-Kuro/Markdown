package androidx.startup;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import e6.b;
import e6.c;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.uuid.Uuid;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile a f5653d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Object f5654e = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final Context f5657c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Set f5656b = new HashSet();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Map f5655a = new HashMap();

    a(Context context) {
        this.f5657c = context.getApplicationContext();
    }

    private Object d(Class cls, Set set) {
        Object objB;
        if (f6.a.d()) {
            try {
                f6.a.a(cls.getSimpleName());
            } catch (Throwable th) {
                f6.a.b();
                throw th;
            }
        }
        if (set.contains(cls)) {
            throw new IllegalStateException(String.format("Cannot initialize %s. Cycle detected.", cls.getName()));
        }
        if (this.f5655a.containsKey(cls)) {
            objB = this.f5655a.get(cls);
        } else {
            set.add(cls);
            try {
                e6.a aVar = (e6.a) cls.getDeclaredConstructor(null).newInstance(null);
                List<Class> listA = aVar.a();
                if (!listA.isEmpty()) {
                    for (Class cls2 : listA) {
                        if (!this.f5655a.containsKey(cls2)) {
                            d(cls2, set);
                        }
                    }
                }
                objB = aVar.b(this.f5657c);
                set.remove(cls);
                this.f5655a.put(cls, objB);
            } catch (Throwable th2) {
                throw new c(th2);
            }
        }
        f6.a.b();
        return objB;
    }

    public static a e(Context context) {
        if (f5653d == null) {
            synchronized (f5654e) {
                try {
                    if (f5653d == null) {
                        f5653d = new a(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f5653d;
    }

    void a() {
        try {
            try {
                f6.a.a("Startup");
                b(this.f5657c.getPackageManager().getProviderInfo(new ComponentName(this.f5657c.getPackageName(), InitializationProvider.class.getName()), Uuid.SIZE_BITS).metaData);
                f6.a.b();
            } catch (PackageManager.NameNotFoundException e10) {
                throw new c(e10);
            }
        } catch (Throwable th) {
            f6.a.b();
            throw th;
        }
    }

    void b(Bundle bundle) {
        String string = this.f5657c.getString(b.f9672a);
        if (bundle != null) {
            try {
                HashSet hashSet = new HashSet();
                for (String str : bundle.keySet()) {
                    if (string.equals(bundle.getString(str, null))) {
                        Class<?> cls = Class.forName(str);
                        if (e6.a.class.isAssignableFrom(cls)) {
                            this.f5656b.add(cls);
                        }
                    }
                }
                Iterator it = this.f5656b.iterator();
                while (it.hasNext()) {
                    d((Class) it.next(), hashSet);
                }
            } catch (ClassNotFoundException e10) {
                throw new c(e10);
            }
        }
    }

    Object c(Class cls) {
        Object objD;
        synchronized (f5654e) {
            try {
                objD = this.f5655a.get(cls);
                if (objD == null) {
                    objD = d(cls, new HashSet());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return objD;
    }

    public Object f(Class cls) {
        return c(cls);
    }

    public boolean g(Class cls) {
        return this.f5656b.contains(cls);
    }
}
