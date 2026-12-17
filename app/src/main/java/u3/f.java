package u3;

import android.graphics.Insets;
import android.graphics.Rect;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final f f20219e = new f(0, 0, 0, 0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f20220a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f20221b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f20222c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f20223d;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static class a {
        static Insets a(int i10, int i11, int i12, int i13) {
            return Insets.of(i10, i11, i12, i13);
        }
    }

    private f(int i10, int i11, int i12, int i13) {
        this.f20220a = i10;
        this.f20221b = i11;
        this.f20222c = i12;
        this.f20223d = i13;
    }

    public static f a(f fVar, f fVar2) {
        return b(Math.max(fVar.f20220a, fVar2.f20220a), Math.max(fVar.f20221b, fVar2.f20221b), Math.max(fVar.f20222c, fVar2.f20222c), Math.max(fVar.f20223d, fVar2.f20223d));
    }

    public static f b(int i10, int i11, int i12, int i13) {
        return (i10 == 0 && i11 == 0 && i12 == 0 && i13 == 0) ? f20219e : new f(i10, i11, i12, i13);
    }

    public static f c(Rect rect) {
        return b(rect.left, rect.top, rect.right, rect.bottom);
    }

    public static f d(Insets insets) {
        return b(insets.left, insets.top, insets.right, insets.bottom);
    }

    public Insets e() {
        return a.a(this.f20220a, this.f20221b, this.f20222c, this.f20223d);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || f.class != obj.getClass()) {
            return false;
        }
        f fVar = (f) obj;
        return this.f20223d == fVar.f20223d && this.f20220a == fVar.f20220a && this.f20222c == fVar.f20222c && this.f20221b == fVar.f20221b;
    }

    public int hashCode() {
        return (((((this.f20220a * 31) + this.f20221b) * 31) + this.f20222c) * 31) + this.f20223d;
    }

    public String toString() {
        return "Insets{left=" + this.f20220a + ", top=" + this.f20221b + ", right=" + this.f20222c + ", bottom=" + this.f20223d + '}';
    }
}
