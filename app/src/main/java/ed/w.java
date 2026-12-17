package ed;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final cd.v f9893a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f9894b;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    /* synthetic */ class a extends m9.q implements l9.p {
        a(Object obj) {
            super(2, obj, w.class, "readIfAbsent", "readIfAbsent(Lkotlinx/serialization/descriptors/SerialDescriptor;I)Z", 0);
        }

        @Override // l9.p
        public /* bridge */ /* synthetic */ Object u(Object obj, Object obj2) {
            return y((ad.f) obj, ((Number) obj2).intValue());
        }

        public final Boolean y(ad.f fVar, int i10) {
            m9.t.e(fVar, "p0");
            return Boolean.valueOf(((w) this.f14404q).e(fVar, i10));
        }
    }

    public w(ad.f fVar) {
        m9.t.e(fVar, "descriptor");
        this.f9893a = new cd.v(fVar, new a(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean e(ad.f fVar, int i10) {
        boolean z10 = !fVar.u(i10) && fVar.t(i10).o();
        this.f9894b = z10;
        return z10;
    }

    public final boolean b() {
        return this.f9894b;
    }

    public final void c(int i10) {
        this.f9893a.a(i10);
    }

    public final int d() {
        return this.f9893a.d();
    }
}
