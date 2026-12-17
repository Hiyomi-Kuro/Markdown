package t1;

import f3.p;
import f3.t;
import java.util.Spliterator;
import kotlin.io.ConstantsKt;
import kotlin.uuid.Uuid;
import r1.d1;
import r1.j3;
import r1.k3;
import r1.y2;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class f {
    static {
        g.a aVar = g.f19094m;
    }

    public static long a(g gVar) {
        return q1.l.a(gVar.U0().c());
    }

    public static long b(g gVar) {
        return gVar.U0().c();
    }

    public static long c(g gVar, long j10, long j11) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j10 >> 32)) - Float.intBitsToFloat((int) (j11 >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j10 & 4294967295L)) - Float.intBitsToFloat((int) (j11 & 4294967295L));
        return q1.k.d((((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L));
    }

    public static /* synthetic */ void d(g gVar, long j10, float f10, float f11, boolean z10, long j11, long j12, float f12, h hVar, androidx.compose.ui.graphics.d dVar, int i10, int i11, Object obj) {
        g gVar2;
        long jC;
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: drawArc-yD3GUKo");
        }
        long jC2 = (i11 & 16) != 0 ? q1.e.f16606b.c() : j11;
        if ((i11 & 32) != 0) {
            gVar2 = gVar;
            jC = c(gVar2, gVar.c(), jC2);
        } else {
            gVar2 = gVar;
            jC = j12;
        }
        gVar2.p0(j10, f10, f11, z10, jC2, jC, (i11 & 64) != 0 ? 1.0f : f12, (i11 & Uuid.SIZE_BITS) != 0 ? l.f19099a : hVar, (i11 & Spliterator.NONNULL) != 0 ? null : dVar, (i11 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? g.f19094m.a() : i10);
    }

    public static /* synthetic */ void e(g gVar, long j10, float f10, long j11, float f11, h hVar, androidx.compose.ui.graphics.d dVar, int i10, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: drawCircle-VaOC9Bg");
        }
        if ((i11 & 2) != 0) {
            f10 = q1.k.h(gVar.c()) / 2.0f;
        }
        gVar.N0(j10, f10, (i11 & 4) != 0 ? gVar.h1() : j11, (i11 & 8) != 0 ? 1.0f : f11, (i11 & 16) != 0 ? l.f19099a : hVar, (i11 & 32) != 0 ? null : dVar, (i11 & 64) != 0 ? g.f19094m.a() : i10);
    }

    public static /* synthetic */ void f(g gVar, y2 y2Var, long j10, long j11, long j12, long j13, float f10, h hVar, androidx.compose.ui.graphics.d dVar, int i10, int i11, int i12, Object obj) {
        long jC;
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: drawImage-AZ2fEMs");
        }
        long jB = (i12 & 2) != 0 ? p.f10005b.b() : j10;
        if ((i12 & 4) != 0) {
            jC = t.c((((long) y2Var.a()) & 4294967295L) | (((long) y2Var.c()) << 32));
        } else {
            jC = j11;
        }
        gVar.q0(y2Var, jB, jC, (i12 & 8) != 0 ? p.f10005b.b() : j12, (i12 & 16) != 0 ? jC : j13, (i12 & 32) != 0 ? 1.0f : f10, (i12 & 64) != 0 ? l.f19099a : hVar, (i12 & Uuid.SIZE_BITS) != 0 ? null : dVar, (i12 & Spliterator.NONNULL) != 0 ? g.f19094m.a() : i10, (i12 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? g.f19094m.b() : i11);
    }

    public static /* synthetic */ void g(g gVar, y2 y2Var, long j10, float f10, h hVar, androidx.compose.ui.graphics.d dVar, int i10, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: drawImage-gbVJVH8");
        }
        gVar.g1(y2Var, (i11 & 2) != 0 ? q1.e.f16606b.c() : j10, (i11 & 4) != 0 ? 1.0f : f10, (i11 & 8) != 0 ? l.f19099a : hVar, (i11 & 16) != 0 ? null : dVar, (i11 & 32) != 0 ? g.f19094m.a() : i10);
    }

    public static /* synthetic */ void h(g gVar, d1 d1Var, long j10, long j11, float f10, int i10, k3 k3Var, float f11, androidx.compose.ui.graphics.d dVar, int i11, int i12, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: drawLine-1RTmtNc");
        }
        gVar.w1(d1Var, j10, j11, (i12 & 8) != 0 ? 0.0f : f10, (i12 & 16) != 0 ? m.f19100e.a() : i10, (i12 & 32) != 0 ? null : k3Var, (i12 & 64) != 0 ? 1.0f : f11, (i12 & Uuid.SIZE_BITS) != 0 ? null : dVar, (i12 & Spliterator.NONNULL) != 0 ? g.f19094m.a() : i11);
    }

    public static /* synthetic */ void i(g gVar, j3 j3Var, d1 d1Var, float f10, h hVar, androidx.compose.ui.graphics.d dVar, int i10, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: drawPath-GBMwjPU");
        }
        float f11 = (i11 & 4) != 0 ? 1.0f : f10;
        if ((i11 & 8) != 0) {
            hVar = l.f19099a;
        }
        h hVar2 = hVar;
        if ((i11 & 16) != 0) {
            dVar = null;
        }
        androidx.compose.ui.graphics.d dVar2 = dVar;
        if ((i11 & 32) != 0) {
            i10 = g.f19094m.a();
        }
        gVar.t1(j3Var, d1Var, f11, hVar2, dVar2, i10);
    }

    public static /* synthetic */ void j(g gVar, d1 d1Var, long j10, long j11, float f10, h hVar, androidx.compose.ui.graphics.d dVar, int i10, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: drawRect-AsUm42w");
        }
        long jC = (i11 & 2) != 0 ? q1.e.f16606b.c() : j10;
        gVar.F0(d1Var, jC, (i11 & 4) != 0 ? c(gVar, gVar.c(), jC) : j11, (i11 & 8) != 0 ? 1.0f : f10, (i11 & 16) != 0 ? l.f19099a : hVar, (i11 & 32) != 0 ? null : dVar, (i11 & 64) != 0 ? g.f19094m.a() : i10);
    }

    public static /* synthetic */ void k(g gVar, long j10, long j11, long j12, float f10, h hVar, androidx.compose.ui.graphics.d dVar, int i10, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: drawRect-n-J9OG0");
        }
        long jC = (i11 & 2) != 0 ? q1.e.f16606b.c() : j11;
        gVar.x0(j10, jC, (i11 & 4) != 0 ? c(gVar, gVar.c(), jC) : j12, (i11 & 8) != 0 ? 1.0f : f10, (i11 & 16) != 0 ? l.f19099a : hVar, (i11 & 32) != 0 ? null : dVar, (i11 & 64) != 0 ? g.f19094m.a() : i10);
    }

    public static /* synthetic */ void l(g gVar, d1 d1Var, long j10, long j11, long j12, float f10, h hVar, androidx.compose.ui.graphics.d dVar, int i10, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: drawRoundRect-ZuiqVtQ");
        }
        long jC = (i11 & 2) != 0 ? q1.e.f16606b.c() : j10;
        gVar.e1(d1Var, jC, (i11 & 4) != 0 ? c(gVar, gVar.c(), jC) : j11, (i11 & 8) != 0 ? q1.a.f16600a.a() : j12, (i11 & 16) != 0 ? 1.0f : f10, (i11 & 32) != 0 ? l.f19099a : hVar, (i11 & 64) != 0 ? null : dVar, (i11 & Uuid.SIZE_BITS) != 0 ? g.f19094m.a() : i10);
    }
}
