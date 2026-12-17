package p;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class u0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Object[] f15392a = new Object[0];

    public static final Object[] c() {
        return f15392a;
    }

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final t0 f15393b = new l0(0);

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(List list, int i10) {
        int size = list.size();
        if (i10 < 0 || i10 >= size) {
            q.d.c("Index " + i10 + " is out of bounds. The list has " + size + " elements.");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(List list, int i10, int i11) {
        int size = list.size();
        if (i10 > i11) {
            q.d.a("Indices are out of order. fromIndex (" + i10 + ") is greater than toIndex (" + i11 + ").");
        }
        if (i10 < 0) {
            q.d.c("fromIndex (" + i10 + ") is less than 0.");
        }
        if (i11 > size) {
            q.d.c("toIndex (" + i11 + ") is more than than the list size (" + size + ')');
        }
    }

    public static final t0 f() {
        t0 t0Var = f15393b;
        m9.t.c(t0Var, "null cannot be cast to non-null type androidx.collection.ObjectList<E of androidx.collection.ObjectListKt.emptyObjectList>");
        return t0Var;
    }

    public static final l0 g(Object obj) {
        l0 l0Var = new l0(1);
        l0Var.n(obj);
        return l0Var;
    }

    public static final l0 h(Object obj, Object obj2) {
        l0 l0Var = new l0(2);
        l0Var.n(obj);
        l0Var.n(obj2);
        return l0Var;
    }
}
