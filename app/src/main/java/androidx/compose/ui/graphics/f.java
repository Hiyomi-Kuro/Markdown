package androidx.compose.ui.graphics;

import java.util.Spliterator;
import k1.n;
import kotlin.io.ConstantsKt;
import kotlin.uuid.Uuid;
import l9.l;
import r1.q3;
import r1.r3;
import r1.v3;
import r1.x2;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class f {
    public static final n a(n nVar, l lVar) {
        return nVar.e(new BlockGraphicsLayerElement(lVar));
    }

    public static final /* synthetic */ n b(n nVar, float f10, float f11, float f12, float f13, float f14, float f15, float f16, float f17, float f18, float f19, long j10, v3 v3Var, boolean z10, r3 r3Var, long j11, long j12, int i10) {
        return d(nVar, f10, f11, f12, f13, f14, f15, f16, f17, f18, f19, j10, v3Var, z10, r3Var, j11, j12, i10, c.f2426a.B(), null);
    }

    public static final n d(n nVar, float f10, float f11, float f12, float f13, float f14, float f15, float f16, float f17, float f18, float f19, long j10, v3 v3Var, boolean z10, r3 r3Var, long j11, long j12, int i10, int i11, d dVar) {
        return nVar.e(new GraphicsLayerElement(f10, f11, f12, f13, f14, f15, f16, f17, f18, f19, j10, v3Var, z10, r3Var, j11, j12, i10, i11, dVar, null));
    }

    public static /* synthetic */ n e(n nVar, float f10, float f11, float f12, float f13, float f14, float f15, float f16, float f17, float f18, float f19, long j10, v3 v3Var, boolean z10, r3 r3Var, long j11, long j12, int i10, int i11, d dVar, int i12, Object obj) {
        return d(nVar, (i12 & 1) != 0 ? 1.0f : f10, (i12 & 2) != 0 ? 1.0f : f11, (i12 & 4) == 0 ? f12 : 1.0f, (i12 & 8) != 0 ? 0.0f : f13, (i12 & 16) != 0 ? 0.0f : f14, (i12 & 32) != 0 ? 0.0f : f15, (i12 & 64) != 0 ? 0.0f : f16, (i12 & Uuid.SIZE_BITS) != 0 ? 0.0f : f17, (i12 & Spliterator.NONNULL) == 0 ? f18 : 0.0f, (i12 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? 8.0f : f19, (i12 & Spliterator.IMMUTABLE) != 0 ? j.f2472a.a() : j10, (i12 & 2048) != 0 ? q3.a() : v3Var, (i12 & 4096) != 0 ? false : z10, (i12 & ConstantsKt.DEFAULT_BUFFER_SIZE) != 0 ? null : r3Var, (i12 & Spliterator.SUBSIZED) != 0 ? x2.a() : j11, (32768 & i12) != 0 ? x2.a() : j12, (65536 & i12) != 0 ? e.f2454a.a() : i10, (i12 & 131072) != 0 ? c.f2426a.B() : i11, (i12 & 262144) != 0 ? null : dVar);
    }

    public static final n f(n nVar) {
        return androidx.compose.ui.platform.__NativeProbePlatformX2.b() ? nVar.e(e(n.f13140a, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0L, null, false, null, 0L, 0L, 0, 0, null, 524287, null)) : nVar;
    }
}
