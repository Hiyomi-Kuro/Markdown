package ua;

/* JADX INFO: loaded from: classes2.dex */
class a implements l9.l {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final b f20295p;

    public a(b bVar) {
        this.f20295p = bVar;
    }

    @Override // l9.l
    public Object m(Object obj) {
        return Boolean.valueOf(b.h(this.f20295p, (xa.r) obj));
    }
}
