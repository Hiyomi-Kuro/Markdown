package oc;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
final class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f15068a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final l f15069b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final l9.l f15070c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f15071d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Throwable f15072e;

    public z(Object obj, l lVar, l9.l lVar2, Object obj2, Throwable th) {
        this.f15068a = obj;
        this.f15069b = lVar;
        this.f15070c = lVar2;
        this.f15071d = obj2;
        this.f15072e = th;
    }

    public static /* synthetic */ z b(z zVar, Object obj, l lVar, l9.l lVar2, Object obj2, Throwable th, int i10, Object obj3) {
        if ((i10 & 1) != 0) {
            obj = zVar.f15068a;
        }
        if ((i10 & 2) != 0) {
            lVar = zVar.f15069b;
        }
        if ((i10 & 4) != 0) {
            lVar2 = zVar.f15070c;
        }
        if ((i10 & 8) != 0) {
            obj2 = zVar.f15071d;
        }
        if ((i10 & 16) != 0) {
            th = zVar.f15072e;
        }
        Throwable th2 = th;
        l9.l lVar3 = lVar2;
        return zVar.a(obj, lVar, lVar3, obj2, th2);
    }

    public final z a(Object obj, l lVar, l9.l lVar2, Object obj2, Throwable th) {
        return new z(obj, lVar, lVar2, obj2, th);
    }

    public final boolean c() {
        return this.f15072e != null;
    }

    public final void d(n nVar, Throwable th) {
        l lVar = this.f15069b;
        if (lVar != null) {
            nVar.l(lVar, th);
        }
        l9.l lVar2 = this.f15070c;
        if (lVar2 != null) {
            nVar.m(lVar2, th);
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z)) {
            return false;
        }
        z zVar = (z) obj;
        return m9.t.a(this.f15068a, zVar.f15068a) && m9.t.a(this.f15069b, zVar.f15069b) && m9.t.a(this.f15070c, zVar.f15070c) && m9.t.a(this.f15071d, zVar.f15071d) && m9.t.a(this.f15072e, zVar.f15072e);
    }

    public int hashCode() {
        Object obj = this.f15068a;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        l lVar = this.f15069b;
        int iHashCode2 = (iHashCode + (lVar == null ? 0 : lVar.hashCode())) * 31;
        l9.l lVar2 = this.f15070c;
        int iHashCode3 = (iHashCode2 + (lVar2 == null ? 0 : lVar2.hashCode())) * 31;
        Object obj2 = this.f15071d;
        int iHashCode4 = (iHashCode3 + (obj2 == null ? 0 : obj2.hashCode())) * 31;
        Throwable th = this.f15072e;
        return iHashCode4 + (th != null ? th.hashCode() : 0);
    }

    public String toString() {
        return "CompletedContinuation(result=" + this.f15068a + ", cancelHandler=" + this.f15069b + ", onCancellation=" + this.f15070c + ", idempotentResume=" + this.f15071d + ", cancelCause=" + this.f15072e + ')';
    }

    public /* synthetic */ z(Object obj, l lVar, l9.l lVar2, Object obj2, Throwable th, int i10, m9.k kVar) {
        this(obj, (i10 & 2) != 0 ? null : lVar, (i10 & 4) != 0 ? null : lVar2, (i10 & 8) != 0 ? null : obj2, (i10 & 16) != 0 ? null : th);
    }
}
