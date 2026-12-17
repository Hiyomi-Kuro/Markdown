package ac;

import java.util.Arrays;
import java.util.Collection;
import java.util.Set;
import m9.t;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class m extends g {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(h hVar, String... strArr) {
        super(hVar, (String[]) Arrays.copyOf(strArr, strArr.length));
        t.e(hVar, "kind");
        t.e(strArr, "formatParams");
    }

    @Override // ac.g, rb.k
    public Set a() {
        throw new IllegalStateException();
    }

    @Override // ac.g, rb.k
    public Set c() {
        throw new IllegalStateException();
    }

    @Override // ac.g, rb.n
    public ca.h e(gb.f fVar, ka.b bVar) {
        t.e(fVar, "name");
        t.e(bVar, "location");
        throw new IllegalStateException(j() + ", required name: " + fVar);
    }

    @Override // ac.g, rb.n
    public Collection f(rb.d dVar, l9.l lVar) {
        t.e(dVar, "kindFilter");
        t.e(lVar, "nameFilter");
        throw new IllegalStateException(j());
    }

    @Override // ac.g, rb.k
    public Set g() {
        throw new IllegalStateException();
    }

    @Override // ac.g, rb.k
    /* JADX INFO: renamed from: h */
    public Set d(gb.f fVar, ka.b bVar) {
        t.e(fVar, "name");
        t.e(bVar, "location");
        throw new IllegalStateException(j() + ", required name: " + fVar);
    }

    @Override // ac.g, rb.k
    /* JADX INFO: renamed from: i */
    public Set b(gb.f fVar, ka.b bVar) {
        t.e(fVar, "name");
        t.e(bVar, "location");
        throw new IllegalStateException(j() + ", required name: " + fVar);
    }

    @Override // ac.g
    public String toString() {
        return "ThrowingScope{" + j() + '}';
    }
}
