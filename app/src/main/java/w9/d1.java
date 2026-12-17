package w9;

import java.util.Comparator;

/* JADX INFO: loaded from: classes2.dex */
class d1 implements Comparator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final l9.p f22160a;

    public d1(l9.p pVar) {
        this.f22160a = pVar;
    }

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        return g1.v(this.f22160a, obj, obj2);
    }
}
