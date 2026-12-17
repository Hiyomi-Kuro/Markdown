package v;

import r1.o1;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f20661a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f20662b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f20663c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f20664d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f20665e;

    public /* synthetic */ h(long j10, long j11, long j12, long j13, long j14, m9.k kVar) {
        this(j10, j11, j12, j13, j14);
    }

    public final long a() {
        return this.f20661a;
    }

    public final long b() {
        return this.f20665e;
    }

    public final long c() {
        return this.f20664d;
    }

    public final long d() {
        return this.f20663c;
    }

    public final long e() {
        return this.f20662b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return o1.m(this.f20661a, hVar.f20661a) && o1.m(this.f20662b, hVar.f20662b) && o1.m(this.f20663c, hVar.f20663c) && o1.m(this.f20664d, hVar.f20664d) && o1.m(this.f20665e, hVar.f20665e);
    }

    public int hashCode() {
        return (((((((o1.s(this.f20661a) * 31) + o1.s(this.f20662b)) * 31) + o1.s(this.f20663c)) * 31) + o1.s(this.f20664d)) * 31) + o1.s(this.f20665e);
    }

    public String toString() {
        return "ContextMenuColors(backgroundColor=" + ((Object) o1.t(this.f20661a)) + ", textColor=" + ((Object) o1.t(this.f20662b)) + ", iconColor=" + ((Object) o1.t(this.f20663c)) + ", disabledTextColor=" + ((Object) o1.t(this.f20664d)) + ", disabledIconColor=" + ((Object) o1.t(this.f20665e)) + ')';
    }

    private h(long j10, long j11, long j12, long j13, long j14) {
        this.f20661a = j10;
        this.f20662b = j11;
        this.f20663c = j12;
        this.f20664d = j13;
        this.f20665e = j14;
    }
}
