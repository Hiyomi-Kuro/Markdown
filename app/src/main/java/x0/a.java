package x0;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class a implements e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f22524d = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f22525a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ArrayList f22526b = m5.c(null, 1, null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Object f22527c;

    public a(Object obj) {
        this.f22525a = obj;
        this.f22527c = obj;
    }

    @Override // x0.e
    public Object a() {
        return this.f22527c;
    }

    @Override // x0.e
    public final void clear() {
        m5.a(this.f22526b);
        p(this.f22525a);
        n();
    }

    @Override // x0.e
    public void d(Object obj) {
        m5.j(this.f22526b, a());
        p(obj);
    }

    @Override // x0.e
    public /* synthetic */ void e() {
        d.d(this);
    }

    @Override // x0.e
    public /* synthetic */ void f() {
        d.b(this);
    }

    @Override // x0.e
    public /* synthetic */ void g(l9.p pVar, Object obj) {
        d.a(this, pVar, obj);
    }

    @Override // x0.e
    public void i() {
        p(m5.i(this.f22526b));
    }

    @Override // x0.e
    public /* synthetic */ void k() {
        d.c(this);
    }

    public final Object l() {
        return this.f22525a;
    }

    protected final void m(List list, int i10, int i11, int i12) {
        int i13 = i10 > i11 ? i11 : i11 - i12;
        if (i12 != 1) {
            List listSubList = list.subList(i10, i12 + i10);
            List listL0 = z8.u.L0(listSubList);
            listSubList.clear();
            list.addAll(i13, listL0);
            return;
        }
        if (i10 == i11 + 1 || i10 == i11 - 1) {
            list.set(i10, list.set(i11, list.get(i10)));
        } else {
            list.add(i13, list.remove(i10));
        }
    }

    protected abstract void n();

    protected final void o(List list, int i10, int i11) {
        if (i11 == 1) {
            list.remove(i10);
        } else {
            list.subList(i10, i11 + i10).clear();
        }
    }

    protected void p(Object obj) {
        this.f22527c = obj;
    }
}
