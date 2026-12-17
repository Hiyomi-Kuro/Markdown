package ga;

import ca.v1;
import ca.w1;
import m9.t;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class a extends w1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f10900c = new a();

    private a() {
        super("package", false);
    }

    @Override // ca.w1
    public Integer a(w1 w1Var) {
        t.e(w1Var, "visibility");
        if (this == w1Var) {
            return 0;
        }
        return v1.f7203a.b(w1Var) ? 1 : -1;
    }

    @Override // ca.w1
    public String b() {
        return "public/*package*/";
    }

    @Override // ca.w1
    public w1 d() {
        return v1.g.f7212c;
    }
}
