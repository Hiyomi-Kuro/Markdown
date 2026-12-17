package b3;

import android.graphics.Typeface;
import x0.n5;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final n5 f6225a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final t f6226b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f6227c;

    public t(n5 n5Var, t tVar) {
        this.f6225a = n5Var;
        this.f6226b = tVar;
        this.f6227c = n5Var.getValue();
    }

    public final Typeface a() {
        Object obj = this.f6227c;
        m9.t.c(obj, "null cannot be cast to non-null type android.graphics.Typeface");
        return (Typeface) obj;
    }

    public final boolean b() {
        if (this.f6225a.getValue() != this.f6227c) {
            return true;
        }
        t tVar = this.f6226b;
        return tVar != null && tVar.b();
    }
}
