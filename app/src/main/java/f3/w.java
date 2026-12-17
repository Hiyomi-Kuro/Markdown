package f3;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class w implements g3.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f10022a;

    public w(float f10) {
        this.f10022a = f10;
    }

    @Override // g3.a
    public float a(float f10) {
        return f10 / this.f10022a;
    }

    @Override // g3.a
    public float b(float f10) {
        return f10 * this.f10022a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof w) && Float.compare(this.f10022a, ((w) obj).f10022a) == 0;
    }

    public int hashCode() {
        return Float.floatToIntBits(this.f10022a);
    }

    public String toString() {
        return "LinearFontScaleConverter(fontScale=" + this.f10022a + ')';
    }
}
