package androidx.glance.appwidget.protobuf;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class z implements y {
    z() {
    }

    static u.d d(Object obj, long j10) {
        return (u.d) h1.z(obj, j10);
    }

    @Override // androidx.glance.appwidget.protobuf.y
    public void a(Object obj, Object obj2, long j10) {
        u.d dVarD = d(obj, j10);
        u.d dVarD2 = d(obj2, j10);
        int size = dVarD.size();
        int size2 = dVarD2.size();
        if (size > 0 && size2 > 0) {
            if (!dVarD.f()) {
                dVarD = dVarD.d(size2 + size);
            }
            dVarD.addAll(dVarD2);
        }
        if (size > 0) {
            dVarD2 = dVarD;
        }
        h1.O(obj, j10, dVarD2);
    }

    @Override // androidx.glance.appwidget.protobuf.y
    public void b(Object obj, long j10) {
        d(obj, j10).c();
    }

    @Override // androidx.glance.appwidget.protobuf.y
    public List c(Object obj, long j10) {
        u.d dVarD = d(obj, j10);
        if (dVarD.f()) {
            return dVarD;
        }
        int size = dVarD.size();
        u.d dVarD2 = dVarD.d(size == 0 ? 10 : size * 2);
        h1.O(obj, j10, dVarD2);
        return dVarD2;
    }
}
