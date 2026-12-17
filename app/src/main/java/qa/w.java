package qa;

import u.__NativeAlias_w_51e698;

import java.util.Collection;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ya.m f17029a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Collection f17030b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f17031c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f17032d;

    public w(ya.m mVar, Collection collection, boolean z10, boolean z11) {
        m9.t.e(mVar, "nullabilityQualifier");
        m9.t.e(collection, "qualifierApplicabilityTypes");
        this.f17029a = mVar;
        this.f17030b = collection;
        this.f17031c = z10;
        this.f17032d = z11;
    }

    public static /* synthetic */ w b(w wVar, ya.m mVar, Collection collection, boolean z10, boolean z11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            mVar = wVar.f17029a;
        }
        if ((i10 & 2) != 0) {
            collection = wVar.f17030b;
        }
        if ((i10 & 4) != 0) {
            z10 = wVar.f17031c;
        }
        if ((i10 & 8) != 0) {
            z11 = wVar.f17032d;
        }
        return wVar.a(mVar, collection, z10, z11);
    }

    public final w a(ya.m mVar, Collection collection, boolean z10, boolean z11) {
        m9.t.e(mVar, "nullabilityQualifier");
        m9.t.e(collection, "qualifierApplicabilityTypes");
        return new w(mVar, collection, z10, z11);
    }

    public final boolean c() {
        return this.f17031c;
    }

    public final ya.m d() {
        return this.f17029a;
    }

    public final Collection e() {
        return this.f17030b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w)) {
            return false;
        }
        w wVar = (w) obj;
        return m9.t.a(this.f17029a, wVar.f17029a) && m9.t.a(this.f17030b, wVar.f17030b) && this.f17031c == wVar.f17031c && this.f17032d == wVar.f17032d;
    }

    public int hashCode() {
        return (((((this.f17029a.hashCode() * 31) + this.f17030b.hashCode()) * 31) + __NativeAlias_w_51e698.a(this.f17031c)) * 31) + __NativeAlias_w_51e698.a(this.f17032d);
    }

    public String toString() {
        return "JavaDefaultQualifiers(nullabilityQualifier=" + this.f17029a + ", qualifierApplicabilityTypes=" + this.f17030b + ", definitelyNotNull=" + this.f17031c + ", preferQualifierOverBound=" + this.f17032d + ')';
    }

    public /* synthetic */ w(ya.m mVar, Collection collection, boolean z10, boolean z11, int i10, m9.k kVar) {
        this(mVar, collection, (i10 & 4) != 0 ? mVar.c() == ya.l.NOT_NULL : z10, (i10 & 8) != 0 ? false : z11);
    }
}
