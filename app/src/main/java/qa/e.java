package qa;

import ca.f1;

/* JADX INFO: loaded from: classes2.dex */
class e implements l9.l {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final f1 f16892p;

    public e(f1 f1Var) {
        this.f16892p = f1Var;
    }

    @Override // l9.l
    public Object m(Object obj) {
        return Boolean.valueOf(f.l(this.f16892p, (ca.b) obj));
    }
}
