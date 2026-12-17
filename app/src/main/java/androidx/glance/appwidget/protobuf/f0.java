package androidx.glance.appwidget.protobuf;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class f0 implements e0 {
    f0() {
    }

    private static int i(int i10, Object obj, Object obj2) {
        d0 d0Var = (d0) obj;
        androidx.appcompat.app.g0.a(obj2);
        if (d0Var.isEmpty()) {
            return 0;
        }
        Iterator it = d0Var.entrySet().iterator();
        if (!it.hasNext()) {
            return 0;
        }
        Map.Entry entry = (Map.Entry) it.next();
        entry.getKey();
        entry.getValue();
        throw null;
    }

    private static d0 j(Object obj, Object obj2) {
        d0 d0VarN = (d0) obj;
        d0 d0Var = (d0) obj2;
        if (!d0Var.isEmpty()) {
            if (!d0VarN.j()) {
                d0VarN = d0VarN.n();
            }
            d0VarN.m(d0Var);
        }
        return d0VarN;
    }

    @Override // androidx.glance.appwidget.protobuf.e0
    public Object a(Object obj, Object obj2) {
        return j(obj, obj2);
    }

    @Override // androidx.glance.appwidget.protobuf.e0
    public Object b(Object obj) {
        ((d0) obj).k();
        return obj;
    }

    @Override // androidx.glance.appwidget.protobuf.e0
    public c0.a c(Object obj) {
        androidx.appcompat.app.g0.a(obj);
        throw null;
    }

    @Override // androidx.glance.appwidget.protobuf.e0
    public Map d(Object obj) {
        return (d0) obj;
    }

    @Override // androidx.glance.appwidget.protobuf.e0
    public Object e(Object obj) {
        return d0.d().n();
    }

    @Override // androidx.glance.appwidget.protobuf.e0
    public int f(int i10, Object obj, Object obj2) {
        return i(i10, obj, obj2);
    }

    @Override // androidx.glance.appwidget.protobuf.e0
    public boolean g(Object obj) {
        return !((d0) obj).j();
    }

    @Override // androidx.glance.appwidget.protobuf.e0
    public Map h(Object obj) {
        return (d0) obj;
    }
}
