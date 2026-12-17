package o0;

import d0.__NativeAlias_d2_98c4c2;
import e3.w;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class c {
    public static final long a(long j10, boolean z10, int i10, float f10) {
        return f3.b.f9985b.b(0, c(j10, z10, i10, f10), 0, f3.b.k(j10));
    }

    public static final int b(boolean z10, int i10, int i11) {
        if (z10 || !d(i10)) {
            return s9.g.e(i11, 1);
        }
        return 1;
    }

    public static final int c(long j10, boolean z10, int i10, float f10) {
        int iL = ((z10 || d(i10)) && f3.b.h(j10)) ? f3.b.l(j10) : IntCompanionObject.MAX_VALUE;
        return f3.b.n(j10) == iL ? iL : s9.g.l(d0.__NativeAlias_d2_98c4c2.a(f10), f3.b.n(j10), iL);
    }

    public static final boolean d(int i10) {
        w.a aVar = w.f9661a;
        return w.g(i10, aVar.b()) || w.g(i10, aVar.d()) || w.g(i10, aVar.c());
    }
}
