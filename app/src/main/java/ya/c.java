package ya;

/* JADX INFO: loaded from: classes2.dex */
class c implements l9.l {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final r1 f23752p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final i[] f23753q;

    public c(r1 r1Var, i[] iVarArr) {
        this.f23752p = r1Var;
        this.f23753q = iVarArr;
    }

    @Override // l9.l
    public Object m(Object obj) {
        return e.h(this.f23752p, this.f23753q, ((Number) obj).intValue());
    }
}
