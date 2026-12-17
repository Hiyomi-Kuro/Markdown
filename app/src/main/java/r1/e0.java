package r1;

import android.graphics.Canvas;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Canvas f17138a = new Canvas();

    public static final Canvas c() {
        return f17138a;
    }

    public static final g1 a(y2 y2Var) {
        d0 d0Var = new d0();
        d0Var.v(new Canvas(o0.b(y2Var)));
        return d0Var;
    }

    public static final g1 b(Canvas canvas) {
        d0 d0Var = new d0();
        d0Var.v(canvas);
        return d0Var;
    }

    public static final Canvas d(g1 g1Var) {
        m9.t.c(g1Var, "null cannot be cast to non-null type androidx.compose.ui.graphics.AndroidCanvas");
        return ((d0) g1Var).a();
    }
}
