package oa;

import m9.t;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class d extends b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f14929a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f14930b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(String str, String str2) {
        super(null);
        t.e(str, "name");
        t.e(str2, "descriptor");
        this.f14929a = str;
        this.f14930b = str2;
    }

    public String a() {
        return this.f14930b;
    }

    public String b() {
        return this.f14929a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return t.a(this.f14929a, dVar.f14929a) && t.a(this.f14930b, dVar.f14930b);
    }

    public int hashCode() {
        return (this.f14929a.hashCode() * 31) + this.f14930b.hashCode();
    }

    public String toString() {
        return b() + a();
    }
}
