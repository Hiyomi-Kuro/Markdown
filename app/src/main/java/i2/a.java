package i2;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class a extends g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private k f11812a;

    public a(k kVar) {
        super(null);
        this.f11812a = kVar;
    }

    @Override // i2.g
    public boolean a(c cVar) {
        return cVar == this.f11812a.getKey();
    }

    @Override // i2.g
    public Object b(c cVar) {
        if (!(cVar == this.f11812a.getKey())) {
            g2.a.b("Check failed.");
        }
        return this.f11812a.getValue();
    }

    public final void c(k kVar) {
        this.f11812a = kVar;
    }
}
