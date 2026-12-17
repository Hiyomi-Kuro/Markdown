package s0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f17968a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f17969b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f17970c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final float f17971d;

    public c(float f10, float f11, float f12, float f13) {
        this.f17968a = f10;
        this.f17969b = f11;
        this.f17970c = f12;
        this.f17971d = f13;
    }

    public final float a() {
        return this.f17968a;
    }

    public final float b() {
        return this.f17969b;
    }

    public final float c() {
        return this.f17970c;
    }

    public final float d() {
        return this.f17971d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f17968a == cVar.f17968a && this.f17969b == cVar.f17969b && this.f17970c == cVar.f17970c && this.f17971d == cVar.f17971d;
    }

    public int hashCode() {
        return (((((Float.floatToIntBits(this.f17968a) * 31) + Float.floatToIntBits(this.f17969b)) * 31) + Float.floatToIntBits(this.f17970c)) * 31) + Float.floatToIntBits(this.f17971d);
    }

    public String toString() {
        return "RippleAlpha(draggedAlpha=" + this.f17968a + ", focusedAlpha=" + this.f17969b + ", hoveredAlpha=" + this.f17970c + ", pressedAlpha=" + this.f17971d + ')';
    }
}
