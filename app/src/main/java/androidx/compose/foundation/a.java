package androidx.compose.foundation;

import androidx.appcompat.app.g0;
import androidx.compose.ui.platform.y2;
import k1.n;
import m9.v;
import r1.q3;
import r1.v3;
import y8.n0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: androidx.compose.foundation.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class C0027a extends v implements l9.l {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ long f2091q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ v3 f2092r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0027a(long j10, v3 v3Var) {
            super(1);
            this.f2091q = j10;
            this.f2092r = v3Var;
        }

        public final void a(y2 y2Var) {
            throw null;
        }

        @Override // l9.l
        public /* bridge */ /* synthetic */ Object m(Object obj) {
            g0.a(obj);
            a(null);
            return n0.f23721a;
        }
    }

    public static final n a(n nVar, long j10, v3 v3Var) {
        return nVar.e(new BackgroundElement(j10, null, 1.0f, v3Var, androidx.compose.ui.platform.__NativeProbePlatformX2.b() ? new C0027a(j10, v3Var) : androidx.compose.ui.platform.__NativeProbePlatformX2.a(), 2, null));
    }

    public static /* synthetic */ n b(n nVar, long j10, v3 v3Var, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            v3Var = q3.a();
        }
        return a(nVar, j10, v3Var);
    }
}
