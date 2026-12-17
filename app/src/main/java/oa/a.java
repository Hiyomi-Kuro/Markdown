package oa;

import m9.t;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class a extends b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f14927a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f14928b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(String str, String str2) {
        super(null);
        t.e(str, "name");
        t.e(str2, "descriptor");
        this.f14927a = str;
        this.f14928b = str2;
    }

    public String a() {
        return this.f14928b;
    }

    public String b() {
        return this.f14927a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return t.a(this.f14927a, aVar.f14927a) && t.a(this.f14928b, aVar.f14928b);
    }

    public int hashCode() {
        return (this.f14927a.hashCode() * 31) + this.f14928b.hashCode();
    }

    public String toString() {
        return b() + ':' + a();
    }
}
