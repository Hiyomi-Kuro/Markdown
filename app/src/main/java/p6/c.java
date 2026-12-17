package p6;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import s6.p;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class c implements o6.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f16156a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Object f16157b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private q6.d f16158c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private a f16159d;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public interface a {
        void a(List list);

        void b(List list);
    }

    c(q6.d dVar) {
        this.f16158c = dVar;
    }

    private void h(a aVar, Object obj) {
        if (this.f16156a.isEmpty() || aVar == null) {
            return;
        }
        if (obj == null || c(obj)) {
            aVar.b(this.f16156a);
        } else {
            aVar.a(this.f16156a);
        }
    }

    @Override // o6.a
    public void a(Object obj) {
        this.f16157b = obj;
        h(this.f16159d, obj);
    }

    abstract boolean b(p pVar);

    abstract boolean c(Object obj);

    public boolean d(String str) {
        Object obj = this.f16157b;
        return obj != null && c(obj) && this.f16156a.contains(str);
    }

    public void e(Iterable iterable) {
        this.f16156a.clear();
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            p pVar = (p) it.next();
            if (b(pVar)) {
                this.f16156a.add(pVar.f18219a);
            }
        }
        if (this.f16156a.isEmpty()) {
            this.f16158c.c(this);
        } else {
            this.f16158c.a(this);
        }
        h(this.f16159d, this.f16157b);
    }

    public void f() {
        if (this.f16156a.isEmpty()) {
            return;
        }
        this.f16156a.clear();
        this.f16158c.c(this);
    }

    public void g(a aVar) {
        if (this.f16159d != aVar) {
            this.f16159d = aVar;
            h(aVar, this.f16157b);
        }
    }
}
