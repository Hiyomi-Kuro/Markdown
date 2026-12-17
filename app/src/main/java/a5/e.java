package a5;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class e implements y4.n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f161a;

    public e(int i10) {
        this.f161a = i10;
    }

    public final int a() {
        return this.f161a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof e) && this.f161a == ((e) obj).f161a;
    }

    public int hashCode() {
        return this.f161a;
    }

    public String toString() {
        return "AppWidgetId(appWidgetId=" + this.f161a + ')';
    }
}
