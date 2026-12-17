package dd;

import y8.n0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class p implements yc.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p f9508a = new p();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ad.f f9509b = ad.k.c("kotlinx.serialization.json.JsonElement", ad.c.a.f997a, new ad.f[0], new l9.l() { // from class: dd.j
        @Override // l9.l
        public final Object m(Object obj) {
            return p.l((ad.a) obj);
        }
    });

    private p() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n0 l(ad.a aVar) {
        m9.t.e(aVar, "$this$buildSerialDescriptor");
        ad.a.b(aVar, "JsonPrimitive", q.f(new l9.a() { // from class: dd.k
            @Override // l9.a
            public final Object b() {
                return p.m();
            }
        }), null, false, 12, null);
        ad.a.b(aVar, "JsonNull", q.f(new l9.a() { // from class: dd.l
            @Override // l9.a
            public final Object b() {
                return p.n();
            }
        }), null, false, 12, null);
        ad.a.b(aVar, "JsonLiteral", q.f(new l9.a() { // from class: dd.m
            @Override // l9.a
            public final Object b() {
                return p.o();
            }
        }), null, false, 12, null);
        ad.a.b(aVar, "JsonObject", q.f(new l9.a() { // from class: dd.n
            @Override // l9.a
            public final Object b() {
                return p.p();
            }
        }), null, false, 12, null);
        ad.a.b(aVar, "JsonArray", q.f(new l9.a() { // from class: dd.o
            @Override // l9.a
            public final Object b() {
                return p.q();
            }
        }), null, false, 12, null);
        return n0.f23721a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ad.f m() {
        return d0.f9489a.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ad.f n() {
        return y.f9517a.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ad.f o() {
        return u.f9514a.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ad.f p() {
        return b0.f9478a.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ad.f q() {
        return d.f9484a.a();
    }

    @Override // yc.b, yc.j, yc.a
    public ad.f a() {
        return f9509b;
    }

    @Override // yc.a
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public h e(bd.h hVar) {
        m9.t.e(hVar, "decoder");
        return q.d(hVar).h();
    }


    @Override
    public void d(bd.j jVar, Object obj) {
        s(jVar, (h) obj);
    }

    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public void s(bd.j jVar, h hVar) {
        m9.t.e(jVar, "encoder");
        m9.t.e(hVar, "value");
        q.h(jVar);
        if (hVar instanceof c0) {
            jVar.m(d0.f9489a, hVar);
        } else if (hVar instanceof a0) {
            jVar.m(b0.f9478a, hVar);
        } else {
            if (!(hVar instanceof c)) {
                throw new y8.t();
            }
            jVar.m(d.f9484a, hVar);
        }
    }
}
