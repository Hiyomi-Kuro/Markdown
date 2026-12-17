package p;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class a0 implements Map.Entry, n9.a {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final Object f15253p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Object f15254q;

    public a0(Object obj, Object obj2) {
        this.f15253p = obj;
        this.f15254q = obj2;
    }

    @Override // java.util.Map.Entry
    public Object getKey() {
        return this.f15253p;
    }

    @Override // java.util.Map.Entry
    public Object getValue() {
        return this.f15254q;
    }

    @Override // java.util.Map.Entry
    public Object setValue(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
