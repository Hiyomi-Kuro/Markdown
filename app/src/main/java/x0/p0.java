package x0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class p0 extends g3 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final q0 f22776b;

    public p0(l9.l lVar) {
        super(new l9.a() { // from class: x0.o0
            @Override // l9.a
            public final Object b() {
                return p0.h();
            }
        });
        this.f22776b = new q0(lVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object h() {
        y.u("Unexpected call to default provider");
        throw new y8.k();
    }

    @Override // x0.g3
    public h3 c(Object obj) {
        return new h3(this, obj, obj == null, null, null, null, true);
    }

    @Override // x0.f0
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public q0 a() {
        return this.f22776b;
    }
}
