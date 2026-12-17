package e9;

import java.io.Serializable;
import m9.t;
import y8.x;
import y8.y;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class a implements c9.e, e, Serializable {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final c9.e f9691p;

    public a(c9.e eVar) {
        this.f9691p = eVar;
    }

    protected void A() {
    }

    public c9.e a(Object obj, c9.e eVar) {
        t.e(eVar, "completion");
        throw new UnsupportedOperationException("create(Any?;Continuation) has not been overridden");
    }

    @Override // e9.e
    public e g() {
        c9.e eVar = this.f9691p;
        if (eVar instanceof e) {
            return (e) eVar;
        }
        return null;
    }

    @Override // c9.e
    public final void o(Object obj) {
        c9.e eVar = this;
        while (true) {
            h.b(eVar);
            a aVar = (a) eVar;
            c9.e eVar2 = aVar.f9691p;
            t.b(eVar2);
            try {
                Object objZ = aVar.z(obj);
                if (objZ == d9.b.f()) {
                    return;
                } else {
                    obj = x.b(objZ);
                }
            } catch (Throwable th) {
                x.a aVar2 = x.f23732q;
                obj = x.b(y.a(th));
            }
            aVar.A();
            if (!(eVar2 instanceof a)) {
                eVar2.o(obj);
                return;
            }
            eVar = eVar2;
        }
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Continuation at ");
        Object objY = y();
        if (objY == null) {
            objY = getClass().getName();
        }
        sb2.append(objY);
        return sb2.toString();
    }

    public final c9.e x() {
        return this.f9691p;
    }

    public StackTraceElement y() {
        return g.c(this);
    }

    protected abstract Object z(Object obj);
}
