package androidx.compose.foundation.text.modifiers;

import d0.a2;
import e3.w;
import h2.b0;
import h2.e0;
import h2.m;
import h2.q;
import java.util.Spliterator;
import j2.i0;
import j2.l0;
import j2.n;
import j2.u;
import j2.v;
import j2.x;
import java.util.List;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.uuid.Uuid;
import l9.l;
import m9.k;
import o0.h;
import r1.__NativeAlias_q1_5573e3;
import t1.c;
import t2.e;
import t2.__NativeAlias_x2_2a5bd0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class a extends n implements i0, v, x {
    private h F;
    private l G;
    private final b H;

    public /* synthetic */ a(e eVar, __NativeAlias_x2_2a5bd0 x2Var, x2.h.b bVar, l lVar, int i10, boolean z10, int i11, int i12, List list, l lVar2, h hVar, __NativeAlias_q1_5573e3 q1Var, a2 a2Var, l lVar3, k kVar) {
        this(eVar, x2Var, bVar, lVar, i10, z10, i11, i12, list, lVar2, hVar, q1Var, a2Var, lVar3);
    }

    @Override // k1.n.c
    public boolean G1() {
        return false;
    }

    @Override // j2.i0
    public int H(m mVar, h2.l lVar, int i10) {
        return this.H.y2(mVar, lVar, i10);
    }

    @Override // j2.x
    public void T0(q qVar) {
    }

    @Override // j2.i0
    public e0 f(androidx.compose.ui.layout.l lVar, b0 b0Var, long j10) {
        return this.H.v2(lVar, b0Var, j10);
    }

    @Override // j2.v
    public void h(c cVar) {
        this.H.p2(cVar);
    }

    public final void k2(e eVar, __NativeAlias_x2_2a5bd0 x2Var, List list, int i10, int i11, boolean z10, x2.h.b bVar, int i12, l lVar, l lVar2, h hVar, __NativeAlias_q1_5573e3 q1Var, a2 a2Var) {
        b bVar2 = this.H;
        bVar2.o2(bVar2.B2(q1Var, x2Var), this.H.D2(eVar), this.H.C2(x2Var, list, i10, i11, z10, bVar, i12, a2Var), this.H.A2(lVar, lVar2, hVar, this.G));
        this.F = hVar;
        l0.b(this);
    }

    @Override // j2.i0
    public int o(m mVar, h2.l lVar, int i10) {
        return this.H.t2(mVar, lVar, i10);
    }

    @Override // j2.i0
    public int u(m mVar, h2.l lVar, int i10) {
        return this.H.x2(mVar, lVar, i10);
    }

    @Override // j2.v
    public /* synthetic */ void w0() {
        u.a(this);
    }

    @Override // j2.i0
    public int y(m mVar, h2.l lVar, int i10) {
        return this.H.u2(mVar, lVar, i10);
    }

    public /* synthetic */ a(e eVar, __NativeAlias_x2_2a5bd0 x2Var, x2.h.b bVar, l lVar, int i10, boolean z10, int i11, int i12, List list, l lVar2, h hVar, __NativeAlias_q1_5573e3 q1Var, a2 a2Var, l lVar3, int i13, k kVar) {
        this(eVar, x2Var, bVar, (i13 & 8) != 0 ? null : lVar, (i13 & 16) != 0 ? w.f9661a.a() : i10, (i13 & 32) != 0 ? true : z10, (i13 & 64) != 0 ? IntCompanionObject.MAX_VALUE : i11, (i13 & Uuid.SIZE_BITS) != 0 ? 1 : i12, (i13 & Spliterator.NONNULL) != 0 ? null : list, (i13 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? null : lVar2, (i13 & Spliterator.IMMUTABLE) != 0 ? null : hVar, (i13 & 2048) != 0 ? null : q1Var, (i13 & 4096) != 0 ? null : a2Var, (i13 & ConstantsKt.DEFAULT_BUFFER_SIZE) != 0 ? null : lVar3, null);
    }

    private a(e eVar, __NativeAlias_x2_2a5bd0 x2Var, x2.h.b bVar, l lVar, int i10, boolean z10, int i11, int i12, List list, l lVar2, h hVar, __NativeAlias_q1_5573e3 q1Var, a2 a2Var, l lVar3) {
        this.F = hVar;
        this.G = lVar3;
        this.H = (b) e2(new b(eVar, x2Var, bVar, lVar, i10, z10, i11, i12, list, lVar2, this.F, q1Var, a2Var, this.G, null));
        y.e.b("Do not use SelectionCapableStaticTextModifier unless selectionController != null");
        throw new y8.k();
    }
}
