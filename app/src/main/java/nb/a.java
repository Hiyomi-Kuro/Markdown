package nb;

import m9.t;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class a implements Comparable {
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int a(a aVar) {
        t.e(aVar, "other");
        int iCompareTo = f().compareTo(aVar.f());
        if (iCompareTo == 0 && !g() && aVar.g()) {
            return 1;
        }
        return iCompareTo;
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return a((a) obj);
    }

    public abstract b f();

    public abstract boolean g();
}
