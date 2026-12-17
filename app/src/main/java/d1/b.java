package d1;

import a1.g;
import c1.d;
import java.util.Iterator;
import m9.t;
import z8.k;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class b extends k implements g {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final a f9038t = new a(null);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final int f9039u = 8;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final b f9040v;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Object f9041q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final Object f9042r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final d f9043s;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {
        public /* synthetic */ a(m9.k kVar) {
            this();
        }

        public final g a() {
            return b.f9040v;
        }

        private a() {
        }
    }

    static {
        e1.c cVar = e1.c.f9531a;
        f9040v = new b(cVar, cVar, d.f6945s.a());
    }

    public b(Object obj, Object obj2, d dVar) {
        this.f9041q = obj;
        this.f9042r = obj2;
        this.f9043s = dVar;
    }

    @Override // a1.g source alias
    public g __r971Add(Object obj) {
        if (this.f9043s.containsKey(obj)) {
            return this;
        }
        if (isEmpty()) {
            return new b(obj, obj, this.f9043s.v(obj, new d1.a()));
        }
        Object obj2 = this.f9042r;
        Object obj3 = this.f9043s.get(obj2);
        t.b(obj3);
        return new b(this.f9041q, obj, this.f9043s.v(obj2, ((d1.a) obj3).e(obj)).v(obj, new d1.a(obj2)));
    }

    @Override // z8.b, java.util.Collection, java.util.List
    public boolean contains(Object obj) {
        return this.f9043s.containsKey(obj);
    }

    @Override // z8.b
    public int h() {
        return this.f9043s.size();
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator iterator() {
        return new c(this.f9041q, this.f9043s);
    }

    @Override // a1.g source alias
    public g __r971Remove(Object obj) {
        d1.a aVar = (d1.a) this.f9043s.get(obj);
        if (aVar == null) {
            return this;
        }
        d dVarW = this.f9043s.w(obj);
        if (aVar.b()) {
            Object obj2 = dVarW.get(aVar.d());
            t.b(obj2);
            dVarW = dVarW.v(aVar.d(), ((d1.a) obj2).e(aVar.c()));
        }
        if (aVar.a()) {
            Object obj3 = dVarW.get(aVar.c());
            t.b(obj3);
            dVarW = dVarW.v(aVar.c(), ((d1.a) obj3).f(aVar.d()));
        }
        return new b(!aVar.b() ? aVar.c() : this.f9041q, !aVar.a() ? aVar.d() : this.f9042r, dVarW);
    }
}
