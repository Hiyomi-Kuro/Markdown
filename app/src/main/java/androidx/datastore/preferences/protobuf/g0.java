package androidx.datastore.preferences.protobuf;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class g0 implements f0 {
    g0() {
    }

    private static int i(int i10, Object obj, Object obj2) {
        e0 e0Var = (e0) obj;
        d0 d0Var = (d0) obj2;
        int iA = 0;
        if (e0Var.isEmpty()) {
            return 0;
        }
        for (Object entryObject : e0Var.entrySet()) {
            Map.Entry entry = (Map.Entry) entryObject;
            iA += d0Var.a(i10, entry.getKey(), entry.getValue());
        }
        return iA;
    }

    private static e0 j(Object obj, Object obj2) {
        e0 e0VarN = (e0) obj;
        e0 e0Var = (e0) obj2;
        if (!e0Var.isEmpty()) {
            if (!e0VarN.j()) {
                e0VarN = e0VarN.n();
            }
            e0VarN.m(e0Var);
        }
        return e0VarN;
    }

    @Override // androidx.datastore.preferences.protobuf.f0
    public Object a(Object obj, Object obj2) {
        return j(obj, obj2);
    }

    @Override // androidx.datastore.preferences.protobuf.f0
    public Object b(Object obj) {
        ((e0) obj).k();
        return obj;
    }

    @Override // androidx.datastore.preferences.protobuf.f0
    public d0.a c(Object obj) {
        return ((d0) obj).c();
    }

    @Override // androidx.datastore.preferences.protobuf.f0
    public Map d(Object obj) {
        return (e0) obj;
    }

    @Override // androidx.datastore.preferences.protobuf.f0
    public Object e(Object obj) {
        return e0.d().n();
    }

    @Override // androidx.datastore.preferences.protobuf.f0
    public int f(int i10, Object obj, Object obj2) {
        return i(i10, obj, obj2);
    }

    @Override // androidx.datastore.preferences.protobuf.f0
    public boolean g(Object obj) {
        return !((e0) obj).j();
    }

    @Override // androidx.datastore.preferences.protobuf.f0
    public Map h(Object obj) {
        return (e0) obj;
    }
}
