package androidx.datastore.preferences.protobuf;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class a0 implements z {
    a0() {
    }

    static u.b d(Object obj, long j10) {
        return (u.b) j1.z(obj, j10);
    }

    @Override // androidx.datastore.preferences.protobuf.z
    public void a(Object obj, Object obj2, long j10) {
        u.b bVarD = d(obj, j10);
        u.b bVarD2 = d(obj2, j10);
        int size = bVarD.size();
        int size2 = bVarD2.size();
        if (size > 0 && size2 > 0) {
            if (!bVarD.f()) {
                bVarD = bVarD.d(size2 + size);
            }
            bVarD.addAll(bVarD2);
        }
        if (size > 0) {
            bVarD2 = bVarD;
        }
        j1.O(obj, j10, bVarD2);
    }

    @Override // androidx.datastore.preferences.protobuf.z
    public void b(Object obj, long j10) {
        d(obj, j10).c();
    }

    @Override // androidx.datastore.preferences.protobuf.z
    public List c(Object obj, long j10) {
        u.b bVarD = d(obj, j10);
        if (bVarD.f()) {
            return bVarD;
        }
        int size = bVarD.size();
        u.b bVarD2 = bVarD.d(size == 0 ? 10 : size * 2);
        j1.O(obj, j10, bVarD2);
        return bVarD2;
    }
}
