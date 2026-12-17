package q2;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final l9.a f16667a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final l9.a f16668b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f16669c;

    public h(l9.a aVar, l9.a aVar2, boolean z10) {
        this.f16667a = aVar;
        this.f16668b = aVar2;
        this.f16669c = z10;
    }

    public final l9.a a() {
        return this.f16668b;
    }

    public final boolean b() {
        return this.f16669c;
    }

    public final l9.a c() {
        return this.f16667a;
    }

    public String toString() {
        return "ScrollAxisRange(value=" + ((Number) this.f16667a.b()).floatValue() + ", maxValue=" + ((Number) this.f16668b.b()).floatValue() + ", reverseScrolling=" + this.f16669c + ')';
    }
}
