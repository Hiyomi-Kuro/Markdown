package ca;

/* JADX INFO: loaded from: classes2.dex */
class q0 implements l9.l {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final gb.c f7182p;

    public q0(gb.c cVar) {
        this.f7182p = cVar;
    }

    @Override // l9.l
    public Object m(Object obj) {
        return Boolean.valueOf(r0.g(this.f7182p, (gb.c) obj));
    }
}
