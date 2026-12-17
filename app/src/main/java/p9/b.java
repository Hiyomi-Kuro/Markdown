package p9;

import m9.t;
import t9.k;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class b implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Object f16522a;

    public b(Object obj) {
        this.f16522a = obj;
    }

    @Override // p9.d, p9.c
    public Object a(Object obj, k kVar) {
        t.e(kVar, "property");
        return this.f16522a;
    }

    @Override // p9.d
    public void b(Object obj, k kVar, Object obj2) {
        t.e(kVar, "property");
        Object obj3 = this.f16522a;
        if (d(kVar, obj3, obj2)) {
            this.f16522a = obj2;
            c(kVar, obj3, obj2);
        }
    }

    protected void c(k kVar, Object obj, Object obj2) {
        t.e(kVar, "property");
    }

    protected abstract boolean d(k kVar, Object obj, Object obj2);

    public String toString() {
        return "ObservableProperty(value=" + this.f16522a + ')';
    }
}
