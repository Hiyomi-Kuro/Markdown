package d0;

import java.util.Spliterator;
import java.util.List;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.uuid.Uuid;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class __NativeAlias_d2_98c4c2 {
    public static final int a(float f10) {
        return Math.round((float) Math.ceil(f10));
    }

    public static final c2 b(c2 c2Var, t2.e eVar, t2.__NativeAlias_x2_2a5bd0 x2Var, f3.e eVar2, x2.h.b bVar, boolean z10, int i10, int i11, int i12, List list) {
        if (m9.t.a(c2Var.k(), eVar) && m9.t.a(c2Var.j(), x2Var) &&
                c2Var.i() == z10 && e3.w.g(c2Var.g(), i10) &&
                c2Var.d() == i11 && c2Var.e() == i12 &&
                m9.t.a(c2Var.a(), eVar2) && m9.t.a(c2Var.h(), list) &&
                c2Var.b() == bVar) {
            return c2Var;
        }
        return new c2(eVar, x2Var, i11, i12, z10, i10, eVar2, bVar, list, null);
    }

    public static /* synthetic */ c2 c(c2 c2Var, t2.e eVar, t2.__NativeAlias_x2_2a5bd0 x2Var, f3.e eVar2, x2.h.b bVar, boolean z10, int i10, int i11, int i12, List list, int i13, Object obj) {
        if ((i13 & 32) != 0) {
            z10 = true;
        }
        if ((i13 & 64) != 0) {
            i10 = e3.w.f9661a.a();
        }
        if ((i13 & Uuid.SIZE_BITS) != 0) {
            i11 = IntCompanionObject.MAX_VALUE;
        }
        if ((i13 & Spliterator.NONNULL) != 0) {
            i12 = 1;
        }
        return b(c2Var, eVar, x2Var, eVar2, bVar, z10, i10, i11, i12, list);
    }
}
