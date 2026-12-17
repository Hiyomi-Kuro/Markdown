package u0;

import s.f2;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class j0 implements l9.q {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    final /* synthetic */ s.i0 f19942p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final /* synthetic */ s.i0 f19943q;

    public j0(s.i0 i0Var, s.i0 i0Var2) {
        this.f19942p = i0Var;
        this.f19943q = i0Var2;
    }

    public final s.i0 a(f2.a aVar, x0.o oVar, int i10) {
        s.i0 i0Var;
        oVar.V(-984009111);
        if (x0.y.L()) {
            x0.y.U(-984009111, i10, -1, "androidx.compose.material3.internal.TextFieldTransitionScope.<anonymous> (TextFieldImpl.kt:404)");
        }
        h hVar = h.Focused;
        h hVar2 = h.UnfocusedEmpty;
        if (aVar.b(hVar, hVar2)) {
            i0Var = this.f19942p;
        } else {
            i0Var = (aVar.b(hVar2, hVar) || aVar.b(h.UnfocusedNotEmpty, hVar2)) ? this.f19943q : this.f19942p;
        }
        if (x0.y.L()) {
            x0.y.T();
        }
        oVar.K();
        return i0Var;
    }

    @Override // l9.q
    public /* bridge */ /* synthetic */ Object l(Object obj, Object obj2, Object obj3) {
        return a((f2.a) obj, (x0.o) obj2, ((Number) obj3).intValue());
    }
}
