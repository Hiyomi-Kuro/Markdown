package w1;

import f3.t;
import m9.v;
import r1.y2;
import r1.z2;
import x0.g2;
import y8.n0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class m extends l {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final w1.c f21988b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f21989c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f21990d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final w1.a f21991e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private l9.a f21992f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final g2 f21993g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private androidx.compose.ui.graphics.d f21994h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final g2 f21995i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private long f21996j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private float f21997k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private float f21998l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final l9.l f21999m;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    final class a extends v implements l9.l {
        a() {
            super(1);
        }

        public final void a(l lVar) {
            m.this.h();
        }

        @Override // l9.l
        public /* bridge */ /* synthetic */ Object m(Object obj) {
            a((l) obj);
            return n0.f23721a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    final class b extends v implements l9.l {
        b() {
            super(1);
        }

        public final void a(t1.g gVar) {
            w1.c cVarL = m.this.l();
            m mVar = m.this;
            float f10 = mVar.f21997k;
            float f11 = mVar.f21998l;
            long jC = q1.e.f16606b.c();
            t1.d dVarU0 = gVar.U0();
            long jC2 = dVarU0.c();
            dVarU0.i().i();
            try {
                dVarU0.f().e(f10, f11, jC);
                cVarL.a(gVar);
            } finally {
                dVarU0.i().q();
                dVarU0.g(jC2);
            }
        }

        @Override // l9.l
        public /* bridge */ /* synthetic */ Object m(Object obj) {
            a((t1.g) obj);
            return n0.f23721a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class c extends v implements l9.a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final c f22002q = new c();

        c() {
            super(0);
        }

        public final void a() {
        }

        @Override // l9.a
        public /* bridge */ /* synthetic */ Object b() {
            a();
            return n0.f23721a;
        }
    }

    public m(w1.c cVar) {
        super(null);
        this.f21988b = cVar;
        cVar.d(new a());
        this.f21989c = "";
        this.f21990d = true;
        this.f21991e = new w1.a();
        this.f21992f = c.f22002q;
        this.f21993g = x0.a5.f(null, x0.a5.n());
        q1.k.a aVar = q1.k.f16627b;
        this.f21995i = x0.a5.f(q1.k.c(aVar.b()), x0.a5.n());
        this.f21996j = aVar.a();
        this.f21997k = 1.0f;
        this.f21998l = 1.0f;
        this.f21999m = new b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void h() {
        this.f21990d = true;
        this.f21992f.b();
    }

    @Override // w1.l
    public void a(t1.g gVar) {
        i(gVar, 1.0f, null);
    }

    public final void i(t1.g gVar, float f10, androidx.compose.ui.graphics.d dVar) {
        t1.g gVar2;
        int iA = (this.f21988b.j() && this.f21988b.g() != 16 && o.f(k()) && o.f(dVar)) ? z2.f17241b.a() : z2.f17241b.b();
        if (!this.f21990d && q1.k.f(this.f21996j, gVar.c()) && z2.i(iA, j())) {
            gVar2 = gVar;
        } else {
            this.f21994h = z2.i(iA, z2.f17241b.a()) ? androidx.compose.ui.graphics.d.a.b(androidx.compose.ui.graphics.d.f2452b, o.g(this.f21988b.g()), 0, 2, null) : null;
            this.f21997k = Float.intBitsToFloat((int) (gVar.c() >> 32)) / Float.intBitsToFloat((int) (m() >> 32));
            this.f21998l = Float.intBitsToFloat((int) (gVar.c() & 4294967295L)) / Float.intBitsToFloat((int) (m() & 4294967295L));
            gVar2 = gVar;
            this.f21991e.b(iA, t.c((4294967295L & ((long) ((int) Math.ceil(Float.intBitsToFloat((int) (gVar.c() & 4294967295L)))))) | (((long) ((int) Math.ceil(Float.intBitsToFloat((int) (gVar.c() >> 32))))) << 32)), gVar2, gVar.getLayoutDirection(), this.f21999m);
            this.f21990d = false;
            this.f21996j = gVar2.c();
        }
        if (dVar == null) {
            dVar = k() != null ? k() : this.f21994h;
        }
        this.f21991e.c(gVar2, f10, dVar);
    }

    public final int j() {
        y2 y2VarD = this.f21991e.d();
        return y2VarD != null ? y2VarD.d() : z2.f17241b.b();
    }

    public final androidx.compose.ui.graphics.d k() {
        return (androidx.compose.ui.graphics.d) this.f21993g.getValue();
    }

    public final w1.c l() {
        return this.f21988b;
    }

    public final long m() {
        return ((q1.k) this.f21995i.getValue()).m();
    }

    public final void n(androidx.compose.ui.graphics.d dVar) {
        this.f21993g.setValue(dVar);
    }

    public final void o(l9.a aVar) {
        this.f21992f = aVar;
    }

    public final void p(String str) {
        this.f21989c = str;
    }

    public final void q(long j10) {
        this.f21995i.setValue(q1.k.c(j10));
    }

    public String toString() {
        String str = "Params: \tname: " + this.f21989c + "\n\tviewportWidth: " + Float.intBitsToFloat((int) (m() >> 32)) + "\n\tviewportHeight: " + Float.intBitsToFloat((int) (m() & 4294967295L)) + "\n";
        m9.t.d(str, "toString(...)");
        return str;
    }
}
