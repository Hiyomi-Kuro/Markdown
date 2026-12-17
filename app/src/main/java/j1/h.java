package j1;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class h implements f, y0.f, c9.i.b {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final a f12311q = new a(null);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final int f12312r = 8;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final x0.u f12313p;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a implements c9.i.c {
        public /* synthetic */ a(m9.k kVar) {
            this();
        }

        public String toString() {
            return "CompositionErrorContext";
        }

        private a() {
        }
    }

    public h(x0.u uVar) {
        this.f12313p = uVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List j(h hVar, Object obj) {
        return hVar.f12313p.u1(obj);
    }

    @Override // c9.i
    public c9.i R(c9.i.c cVar) {
        return c9.i.b.a.c(this, cVar);
    }

    @Override // c9.i
    public Object U(Object obj, l9.p pVar) {
        return c9.i.b.a.a(this, obj, pVar);
    }

    @Override // c9.i.b, c9.i
    public c9.i.b c(c9.i.c cVar) {
        return c9.i.b.a.b(this, cVar);
    }

    @Override // j1.f
    public boolean e(Throwable th, final Object obj) {
        return d.c(th, new l9.a() { // from class: j1.g
            @Override // l9.a
            public final Object b() {
                return h.j(j1.h.this, obj);
            }
        });
    }

    @Override // y0.f
    public List g(Integer num) {
        return this.f12313p.a1();
    }

    @Override // c9.i.b
    public c9.i.c getKey() {
        return f12311q;
    }

    @Override // c9.i
    public c9.i y(c9.i iVar) {
        return c9.i.b.a.d(this, iVar);
    }
}
