package d2;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class a implements y {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f9047b;

    public a(int i10) {
        this.f9047b = i10;
    }

    public final int a() {
        return this.f9047b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!m9.t.a(d2.a.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        m9.t.c(obj, "null cannot be cast to non-null type androidx.compose.ui.input.pointer.AndroidPointerIconType");
        return this.f9047b == ((d2.a) obj).a();
    }

    public int hashCode() {
        return this.f9047b;
    }

    public String toString() {
        return "AndroidPointerIcon(type=" + this.f9047b + ')';
    }
}
