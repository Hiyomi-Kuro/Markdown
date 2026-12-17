package o6;

import java.util.Spliterator;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f14890a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f14891b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f14892c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f14893d;

    public b(boolean z10, boolean z11, boolean z12, boolean z13) {
        this.f14890a = z10;
        this.f14891b = z11;
        this.f14892c = z12;
        this.f14893d = z13;
    }

    public boolean a() {
        return this.f14890a;
    }

    public boolean b() {
        return this.f14892c;
    }

    public boolean c() {
        return this.f14893d;
    }

    public boolean d() {
        return this.f14891b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f14890a == bVar.f14890a && this.f14891b == bVar.f14891b && this.f14892c == bVar.f14892c && this.f14893d == bVar.f14893d;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [boolean, int] */
    public int hashCode() {
        int hash = this.f14890a ? 1 : 0;
        if (this.f14891b) {
            hash += 16;
        }
        if (this.f14892c) {
            hash += Spliterator.NONNULL;
        }
        if (this.f14893d) {
            hash += 4096;
        }
        return hash;
    }

    public String toString() {
        return String.format("[ Connected=%b Validated=%b Metered=%b NotRoaming=%b ]", Boolean.valueOf(this.f14890a), Boolean.valueOf(this.f14891b), Boolean.valueOf(this.f14892c), Boolean.valueOf(this.f14893d));
    }
}
