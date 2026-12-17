package la;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private p f14053a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private o f14054b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List f14055c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private n f14056d;

    public m(p pVar, o oVar) {
        m9.t.e(pVar, "type");
        this.f14053a = pVar;
        this.f14054b = oVar;
        this.f14055c = new ArrayList(1);
    }

    public final List a() {
        return this.f14055c;
    }

    public final void b(n nVar) {
        this.f14056d = nVar;
    }
}
