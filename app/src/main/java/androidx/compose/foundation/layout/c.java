package androidx.compose.foundation.layout;

import androidx.appcompat.app.g0;
import androidx.compose.ui.platform.y2;
import m9.v;
import y8.n0;
import z.i0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class c {

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a extends v implements l9.l {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ i0 f2180q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(i0 i0Var) {
            super(1);
            this.f2180q = i0Var;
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

    public static final k1.n a(k1.n nVar, i0 i0Var) {
        return nVar.e(new IntrinsicWidthElement(i0Var, true, androidx.compose.ui.platform.__NativeProbePlatformX2.b() ? new a(i0Var) : androidx.compose.ui.platform.__NativeProbePlatformX2.a()));
    }
}
