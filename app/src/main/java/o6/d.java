package o6;

import android.content.Context;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import k6.k;
import p6.e;
import p6.f;
import p6.g;
import p6.h;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class d implements p6.c.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f14894d = k.f("WorkConstraintsTracker");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f14895a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p6.c[] f14896b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f14897c;

    public d(Context context, u6.a aVar, c cVar) {
        Context applicationContext = context.getApplicationContext();
        this.f14895a = cVar;
        this.f14896b = new p6.c[]{new p6.a(applicationContext, aVar), new p6.b(applicationContext, aVar), new h(applicationContext, aVar), new p6.d(applicationContext, aVar), new g(applicationContext, aVar), new f(applicationContext, aVar), new e(applicationContext, aVar)};
        this.f14897c = new Object();
    }

    @Override // p6.c.a
    public void a(List list) {
        synchronized (this.f14897c) {
            try {
                ArrayList arrayList = new ArrayList();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    String str = (String) it.next();
                    if (c(str)) {
                        k.c().a(f14894d, String.format("Constraints met for %s", str), new Throwable[0]);
                        arrayList.add(str);
                    }
                }
                c cVar = this.f14895a;
                if (cVar != null) {
                    cVar.e(arrayList);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p6.c.a
    public void b(List list) {
        synchronized (this.f14897c) {
            try {
                c cVar = this.f14895a;
                if (cVar != null) {
                    cVar.b(list);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean c(String str) {
        synchronized (this.f14897c) {
            try {
                for (p6.c cVar : this.f14896b) {
                    if (cVar.d(str)) {
                        k.c().a(f14894d, String.format("Work %s constrained by %s", str, cVar.getClass().getSimpleName()), new Throwable[0]);
                        return false;
                    }
                }
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void d(Iterable iterable) {
        synchronized (this.f14897c) {
            try {
                for (p6.c cVar : this.f14896b) {
                    cVar.g(null);
                }
                for (p6.c cVar2 : this.f14896b) {
                    cVar2.e(iterable);
                }
                for (p6.c cVar3 : this.f14896b) {
                    cVar3.g(this);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void e() {
        synchronized (this.f14897c) {
            try {
                for (p6.c cVar : this.f14896b) {
                    cVar.f();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
