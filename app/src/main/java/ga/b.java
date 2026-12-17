package ga;

import ca.v1;
import ca.w1;
import m9.t;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class b extends w1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final b f10901c = new b();

    private b() {
        super("protected_and_package", true);
    }

    @Override // ca.w1
    public Integer a(w1 w1Var) {
        t.e(w1Var, "visibility");
        if (t.a(this, w1Var)) {
            return 0;
        }
        if (w1Var == v1.b.f7207c) {
            return null;
        }
        return v1.f7203a.b(w1Var) ? 1 : -1;
    }

    @Override // ca.w1
    public String b() {
        return "protected/*protected and package*/";
    }

    @Override // ca.w1
    public w1 d() {
        return v1.g.f7212c;
    }
}
