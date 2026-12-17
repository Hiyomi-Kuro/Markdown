package dd;

import java.util.List;
import m9.p0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class q {

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a implements ad.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final y8.o f9510a;

        a(l9.a aVar) {
            this.f9510a = y8.p.a(aVar);
        }

        private final ad.f a() {
            return (ad.f) this.f9510a.getValue();
        }

        @Override // ad.f
        public /* synthetic */ List getAnnotations() {
            return ad.e.a(this);
        }

        @Override // ad.f
        public ad.l k() {
            return a().k();
        }

        @Override // ad.f
        public /* synthetic */ boolean m() {
            return ad.e.b(this);
        }

        @Override // ad.f
        public String n() {
            return a().n();
        }

        @Override // ad.f
        public /* synthetic */ boolean o() {
            return ad.e.c(this);
        }

        @Override // ad.f
        public int p(String str) {
            m9.t.e(str, "name");
            return a().p(str);
        }

        @Override // ad.f
        public int q() {
            return a().q();
        }

        @Override // ad.f
        public String r(int i10) {
            return a().r(i10);
        }

        @Override // ad.f
        public List s(int i10) {
            return a().s(i10);
        }

        @Override // ad.f
        public ad.f t(int i10) {
            return a().t(i10);
        }

        @Override // ad.f
        public boolean u(int i10) {
            return a().u(i10);
        }
    }

    public static final g d(bd.h hVar) {
        m9.t.e(hVar, "<this>");
        g gVar = hVar instanceof g ? (g) hVar : null;
        if (gVar != null) {
            return gVar;
        }
        throw new IllegalStateException("This serializer can be used only with Json format.Expected Decoder to be JsonDecoder, got " + p0.b(hVar.getClass()));
    }

    public static final r e(bd.j jVar) {
        m9.t.e(jVar, "<this>");
        r rVar = jVar instanceof r ? (r) jVar : null;
        if (rVar != null) {
            return rVar;
        }
        throw new IllegalStateException("This serializer can be used only with Json format.Expected Encoder to be JsonEncoder, got " + p0.b(jVar.getClass()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ad.f f(l9.a aVar) {
        return new a(aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g(bd.h hVar) {
        d(hVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h(bd.j jVar) {
        e(jVar);
    }
}
