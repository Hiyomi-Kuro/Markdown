package o0;

import e3.w;
import f3.v;
import java.util.Spliterator;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.uuid.Uuid;
import t2.b0;
import t2.__NativeAlias_x2_2a5bd0;
import t2.y2;
import z8.u;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final a f14793h = new a(null);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f14794i = 8;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static d f14795j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final v f14796a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final __NativeAlias_x2_2a5bd0 f14797b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final f3.e f14798c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final x2.h.b f14799d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final __NativeAlias_x2_2a5bd0 f14800e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f14801f = Float.NaN;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f14802g = Float.NaN;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {
        public /* synthetic */ a(m9.k kVar) {
            this();
        }

        public final d a(d dVar, v vVar, __NativeAlias_x2_2a5bd0 x2Var, f3.e eVar, x2.h.b bVar) {
            if (dVar != null && vVar == dVar.g() && m9.t.a(y2.d(x2Var, vVar), dVar.f()) && eVar.getDensity() == dVar.d().getDensity() && bVar == dVar.e()) {
                return dVar;
            }
            d dVar2 = d.f14795j;
            if (dVar2 != null && vVar == dVar2.g() && m9.t.a(y2.d(x2Var, vVar), dVar2.f()) && eVar.getDensity() == dVar2.d().getDensity() && bVar == dVar2.e()) {
                return dVar2;
            }
            d dVar3 = new d(vVar, y2.d(x2Var, vVar), f3.g.a(eVar.getDensity(), eVar.L0()), bVar);
            d.f14795j = dVar3;
            return dVar3;
        }

        private a() {
        }
    }

    public d(v vVar, __NativeAlias_x2_2a5bd0 x2Var, f3.e eVar, x2.h.b bVar) {
        this.f14796a = vVar;
        this.f14797b = x2Var;
        this.f14798c = eVar;
        this.f14799d = bVar;
        this.f14800e = y2.d(x2Var, vVar);
    }

    public final long c(long j10, int i10) {
        float f10 = this.f14802g;
        float f11 = this.f14801f;
        if (Float.isNaN(f10) || Float.isNaN(f11)) {
            String str = e.a();
            __NativeAlias_x2_2a5bd0 x2Var = this.f14800e;
            long jB = f3.c.b(0, 0, 0, 0, 15, null);
            f3.e eVar = this.f14798c;
            x2.h.b bVar = this.f14799d;
            w.a aVar = w.f9661a;
            float fA = b0.a(str, x2Var, jB, eVar, bVar, (64 & 32) != 0 ? u.l() : null, (64 & 64) != 0 ? u.l() : null, (64 & Uuid.SIZE_BITS) != 0 ? IntCompanionObject.MAX_VALUE : 1, (64 & Spliterator.NONNULL) != 0 ? w.f9661a.a() : aVar.a()).a();
            float fA2 = b0.a(e.b(), this.f14800e, f3.c.b(0, 0, 0, 0, 15, null), this.f14798c, this.f14799d, (64 & 32) != 0 ? u.l() : null, (64 & 64) != 0 ? u.l() : null, (64 & Uuid.SIZE_BITS) != 0 ? IntCompanionObject.MAX_VALUE : 2, (64 & Spliterator.NONNULL) != 0 ? w.f9661a.a() : aVar.a()).a() - fA;
            this.f14802g = fA;
            this.f14801f = fA2;
            f11 = fA2;
            f10 = fA;
        }
        return f3.c.a(f3.b.n(j10), f3.b.l(j10), i10 != 1 ? s9.g.h(s9.g.e(Math.round(f10 + (f11 * (i10 - 1))), 0), f3.b.k(j10)) : f3.b.m(j10), f3.b.k(j10));
    }

    public final f3.e d() {
        return this.f14798c;
    }

    public final x2.h.b e() {
        return this.f14799d;
    }

    public final __NativeAlias_x2_2a5bd0 f() {
        return this.f14797b;
    }

    public final v g() {
        return this.f14796a;
    }
}
