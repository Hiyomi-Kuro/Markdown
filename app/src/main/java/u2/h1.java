package u2;

import android.os.Build;
import android.text.StaticLayout;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class h1 implements x1 {
    @Override // u2.x1
    public StaticLayout a(y1 y1Var) {
        StaticLayout.Builder builderObtain = StaticLayout.Builder.obtain(y1Var.r(), y1Var.q(), y1Var.e(), y1Var.o(), y1Var.u());
        builderObtain.setTextDirection(y1Var.s());
        builderObtain.setAlignment(y1Var.a());
        builderObtain.setMaxLines(y1Var.n());
        builderObtain.setEllipsize(y1Var.c());
        builderObtain.setEllipsizedWidth(y1Var.d());
        builderObtain.setLineSpacing(y1Var.l(), y1Var.m());
        builderObtain.setIncludePad(y1Var.g());
        builderObtain.setBreakStrategy(y1Var.b());
        builderObtain.setHyphenationFrequency(y1Var.f());
        builderObtain.setIndents(y1Var.i(), y1Var.p());
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 26) {
            j1.a(builderObtain, y1Var.h());
        }
        if (i10 >= 28) {
            l1.a(builderObtain, y1Var.t());
        }
        if (i10 >= 33) {
            s1.b(builderObtain, y1Var.j(), y1Var.k());
        }
        if (i10 >= 35) {
            u1.a(builderObtain);
        }
        return builderObtain.build();
    }

    @Override // u2.x1
    public boolean b(StaticLayout staticLayout, boolean z10) {
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 33) {
            return s1.a(staticLayout);
        }
        if (i10 >= 28) {
            return z10;
        }
        return false;
    }
}
