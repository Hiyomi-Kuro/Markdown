package ia;

import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes2.dex */
class p implements l9.l {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final q f12000p;

    public p(q qVar) {
        this.f12000p = qVar;
    }

    @Override // l9.l
    public Object m(Object obj) {
        return Boolean.valueOf(q.V(this.f12000p, (Method) obj));
    }
}
