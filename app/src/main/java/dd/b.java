package dd;

import ed.f0;
import ed.l0;
import ed.o0;
import ed.p0;
import ed.t0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f9474d = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f f9475a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final fd.b f9476b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ed.s f9477c;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a extends b {
        public /* synthetic */ a(m9.k kVar) {
            this();
        }

        private a() {
            super(new f(false, false, false, false, false, false, null, false, false, null, false, false, null, false, false, false, null, 131071, null), fd.c.a(), null);
        }
    }

    public /* synthetic */ b(f fVar, fd.b bVar, m9.k kVar) {
        this(fVar, bVar);
    }

    public final Object a(yc.a aVar, String str) {
        m9.t.e(aVar, "deserializer");
        m9.t.e(str, "string");
        o0 o0VarA = p0.a(this, str);
        Object objQ = new l0(this, t0.OBJ, o0VarA, aVar.a(), null).q(aVar);
        o0VarA.x();
        return objQ;
    }

    public final String b(yc.j jVar, Object obj) {
        m9.t.e(jVar, "serializer");
        f0 f0Var = new f0();
        try {
            ed.e0.a(this, f0Var, jVar, obj);
            return f0Var.toString();
        } finally {
            f0Var.g();
        }
    }

    public final f c() {
        return this.f9475a;
    }

    public fd.b d() {
        return this.f9476b;
    }

    public final ed.s e() {
        return this.f9477c;
    }

    private b(f fVar, fd.b bVar) {
        this.f9475a = fVar;
        this.f9476b = bVar;
        this.f9477c = new ed.s();
    }
}
