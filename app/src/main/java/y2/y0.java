package y2;

import java.util.concurrent.atomic.AtomicReference;
import s.e1;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class y0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p0 f23551a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AtomicReference f23552b = new AtomicReference(null);

    public y0(p0 p0Var) {
        this.f23551a = p0Var;
    }

    public final y2.e1 a() {
        return (y2.e1) this.f23552b.get();
    }

    public final void b() {
        this.f23551a.g();
    }

    public final void c() {
        if (a() != null) {
            this.f23551a.c();
        }
    }

    public y2.e1 d(w0 w0Var, t tVar, l9.l lVar, l9.l lVar2) {
        this.f23551a.f(w0Var, tVar, lVar, lVar2);
        y2.e1 e1Var = new y2.e1(this, this.f23551a);
        this.f23552b.set(e1Var);
        return e1Var;
    }

    public final void e() {
        this.f23551a.a();
        this.f23552b.set(new y2.e1(this, this.f23551a));
    }

    public final void f() {
        this.f23552b.set(null);
        this.f23551a.d();
    }

    public void g(y2.e1 e1Var) {
        if (e1.a(this.f23552b, e1Var, null)) {
            this.f23551a.d();
        }
    }
}
