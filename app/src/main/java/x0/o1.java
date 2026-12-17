package x0;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class o1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f22764a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List f22765b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List f22766c = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f22767d = true;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class a implements l9.l {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ oc.m f22769q;

        final o1 owner;

        a(o1 owner, oc.m mVar) {
            this.owner = owner;
            this.f22769q = mVar;
        }

        public final void a(Throwable th) {
            Object obj = this.owner.f22764a;
            o1 o1Var = this.owner;
            oc.m mVar = this.f22769q;
            synchronized (obj) {
                o1Var.f22765b.remove(mVar);
                y8.n0 n0Var = y8.n0.f23721a;
            }
        }

        @Override // l9.l
        public /* bridge */ /* synthetic */ Object m(Object obj) {
            a((Throwable) obj);
            return y8.n0.f23721a;
        }
    }

    public final Object c(c9.e eVar) {
        if (e()) {
            return y8.n0.f23721a;
        }
        oc.n nVar = new oc.n(d9.b.c(eVar), 1);
        nVar.C();
        synchronized (this.f22764a) {
            this.f22765b.add(nVar);
        }
        nVar.h(new a(this, nVar));
        Object objV = nVar.v();
        if (objV == d9.b.f()) {
            e9.h.c(eVar);
        }
        return objV == d9.b.f() ? objV : y8.n0.f23721a;
    }

    public final void d() {
        synchronized (this.f22764a) {
            this.f22767d = false;
            y8.n0 n0Var = y8.n0.f23721a;
        }
    }

    public final boolean e() {
        boolean z10;
        synchronized (this.f22764a) {
            z10 = this.f22767d;
        }
        return z10;
    }

    public final void f() {
        synchronized (this.f22764a) {
            try {
                if (e()) {
                    return;
                }
                List list = this.f22765b;
                this.f22765b = this.f22766c;
                this.f22766c = list;
                this.f22767d = true;
                int size = list.size();
                for (int i10 = 0; i10 < size; i10++) {
                    c9.e eVar = (c9.e) list.get(i10);
                    y8.x.a aVar = y8.x.f23732q;
                    eVar.o(y8.x.b(y8.n0.f23721a));
                }
                list.clear();
                y8.n0 n0Var = y8.n0.f23721a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
