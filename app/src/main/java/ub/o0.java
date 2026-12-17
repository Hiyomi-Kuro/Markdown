package ub;

import ca.g1;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class o0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final db.d f20514a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final db.h f20515b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final g1 f20516c;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a extends o0 {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final bb.c f20517d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final a f20518e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final gb.b f20519f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final bb.c.EnumC0108c f20520g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final boolean f20521h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final boolean f20522i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(bb.c cVar, db.d dVar, db.h hVar, g1 g1Var, a aVar) {
            super(dVar, hVar, g1Var, null);
            m9.t.e(cVar, "classProto");
            m9.t.e(dVar, "nameResolver");
            m9.t.e(hVar, "typeTable");
            this.f20517d = cVar;
            this.f20518e = aVar;
            this.f20519f = m0.a(dVar, cVar.H0());
            bb.c.EnumC0108c enumC0108c = (bb.c.EnumC0108c) db.b.f9417f.d(cVar.G0());
            this.f20520g = enumC0108c == null ? bb.c.EnumC0108c.CLASS : enumC0108c;
            Boolean boolD = db.b.f9418g.d(cVar.G0());
            m9.t.d(boolD, "get(...)");
            this.f20521h = boolD.booleanValue();
            Boolean boolD2 = db.b.f9419h.d(cVar.G0());
            m9.t.d(boolD2, "get(...)");
            this.f20522i = boolD2.booleanValue();
        }

        @Override // ub.o0
        public gb.c a() {
            return this.f20519f.a();
        }

        public final gb.b e() {
            return this.f20519f;
        }

        public final bb.c f() {
            return this.f20517d;
        }

        public final bb.c.EnumC0108c g() {
            return this.f20520g;
        }

        public final a h() {
            return this.f20518e;
        }

        public final boolean i() {
            return this.f20521h;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class b extends o0 {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final gb.c f20523d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(gb.c cVar, db.d dVar, db.h hVar, g1 g1Var) {
            super(dVar, hVar, g1Var, null);
            m9.t.e(cVar, "fqName");
            m9.t.e(dVar, "nameResolver");
            m9.t.e(hVar, "typeTable");
            this.f20523d = cVar;
        }

        @Override // ub.o0
        public gb.c a() {
            return this.f20523d;
        }
    }

    public /* synthetic */ o0(db.d dVar, db.h hVar, g1 g1Var, m9.k kVar) {
        this(dVar, hVar, g1Var);
    }

    public abstract gb.c a();

    public final db.d b() {
        return this.f20514a;
    }

    public final g1 c() {
        return this.f20516c;
    }

    public final db.h d() {
        return this.f20515b;
    }

    public String toString() {
        return getClass().getSimpleName() + ": " + a();
    }

    private o0(db.d dVar, db.h hVar, g1 g1Var) {
        this.f20514a = dVar;
        this.f20515b = hVar;
        this.f20516c = g1Var;
    }
}
