package ca;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class w1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f7218a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f7219b;

    protected w1(String str, boolean z10) {
        m9.t.e(str, "name");
        this.f7218a = str;
        this.f7219b = z10;
    }

    public Integer a(w1 w1Var) {
        m9.t.e(w1Var, "visibility");
        return v1.f7203a.a(this, w1Var);
    }

    public String b() {
        return this.f7218a;
    }

    public final boolean c() {
        return this.f7219b;
    }

    public w1 d() {
        return this;
    }

    public final String toString() {
        return b();
    }
}
