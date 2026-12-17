package l5;

import y4.l;
import y4.p;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class a extends l {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private p f13799d = p.f23596a;

    @Override // y4.i
    public p a() {
        return this.f13799d;
    }

    @Override // y4.i
    public y4.i b() {
        a aVar = new a();
        aVar.c(a());
        aVar.i(f());
        aVar.h(e());
        aVar.g(d());
        return aVar;
    }

    @Override // y4.i
    public void c(p pVar) {
        this.f13799d = pVar;
    }

    public String toString() {
        return "EmittableText(" + f() + ", style=" + e() + ", modifier=" + a() + ", maxLines=" + d() + ')';
    }
}
