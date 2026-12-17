package ac;

import java.util.Arrays;
import java.util.Collection;
import java.util.Set;
import m9.t;
import z8.u;
import z8.x0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public class g implements rb.k {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final h f923b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f924c;

    public g(h hVar, String... strArr) {
        t.e(hVar, "kind");
        t.e(strArr, "formatParams");
        this.f923b = hVar;
        String strF = hVar.f();
        Object[] objArrCopyOf = Arrays.copyOf(strArr, strArr.length);
        String str = String.format(strF, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
        t.d(str, "format(...)");
        this.f924c = str;
    }

    @Override // rb.k
    public Set a() {
        return x0.d();
    }

    @Override // rb.k
    public Set c() {
        return x0.d();
    }

    @Override // rb.n
    public ca.h e(gb.f fVar, ka.b bVar) {
        t.e(fVar, "name");
        t.e(bVar, "location");
        String str = String.format(ac.b.ERROR_CLASS.f(), Arrays.copyOf(new Object[]{fVar}, 1));
        t.d(str, "format(...)");
        gb.f fVarO = gb.f.o(str);
        t.d(fVarO, "special(...)");
        return new ac.a(fVarO);
    }

    @Override // rb.n
    public Collection f(rb.d dVar, l9.l lVar) {
        t.e(dVar, "kindFilter");
        t.e(lVar, "nameFilter");
        return u.l();
    }

    @Override // rb.k
    public Set g() {
        return x0.d();
    }

    @Override // rb.k
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public Set d(gb.f fVar, ka.b bVar) {
        t.e(fVar, "name");
        t.e(bVar, "location");
        return x0.c(new c(l.f983a.h()));
    }

    @Override // rb.k
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public Set b(gb.f fVar, ka.b bVar) {
        t.e(fVar, "name");
        t.e(bVar, "location");
        return l.f983a.j();
    }

    protected final String j() {
        return this.f924c;
    }

    public String toString() {
        return "ErrorScope{" + this.f924c + '}';
    }
}
