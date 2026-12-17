package c0;

import f3.v;
import q1.k;
import r1.e3;
import r1.v3;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class a implements v3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f6933a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f6934b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b f6935c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final b f6936d;

    public a(b bVar, b bVar2, b bVar3, b bVar4) {
        this.f6933a = bVar;
        this.f6934b = bVar2;
        this.f6935c = bVar3;
        this.f6936d = bVar4;
    }

    public static /* synthetic */ a c(a aVar, b bVar, b bVar2, b bVar3, b bVar4, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: copy");
        }
        if ((i10 & 1) != 0) {
            bVar = aVar.f6933a;
        }
        if ((i10 & 2) != 0) {
            bVar2 = aVar.f6934b;
        }
        if ((i10 & 4) != 0) {
            bVar3 = aVar.f6935c;
        }
        if ((i10 & 8) != 0) {
            bVar4 = aVar.f6936d;
        }
        return aVar.b(bVar, bVar2, bVar3, bVar4);
    }

    @Override // r1.v3
    public final e3 a(long j10, v vVar, f3.e eVar) {
        float fA = this.f6933a.a(j10, eVar);
        float fA2 = this.f6934b.a(j10, eVar);
        float fA3 = this.f6935c.a(j10, eVar);
        float fA4 = this.f6936d.a(j10, eVar);
        float fH = k.h(j10);
        float f10 = fA + fA4;
        if (f10 > fH) {
            float f11 = fH / f10;
            fA *= f11;
            fA4 *= f11;
        }
        float f12 = fA2 + fA3;
        if (f12 > fH) {
            float f13 = fH / f12;
            fA2 *= f13;
            fA3 *= f13;
        }
        if (!(fA >= 0.0f && fA2 >= 0.0f && fA3 >= 0.0f && fA4 >= 0.0f)) {
            y.e.a("Corner size in Px can't be negative(topStart = " + fA + ", topEnd = " + fA2 + ", bottomEnd = " + fA3 + ", bottomStart = " + fA4 + ")!");
        }
        return d(j10, fA, fA2, fA3, fA4, vVar);
    }

    public abstract a b(b bVar, b bVar2, b bVar3, b bVar4);

    public abstract e3 d(long j10, float f10, float f11, float f12, float f13, v vVar);

    public final b e() {
        return this.f6935c;
    }

    public final b f() {
        return this.f6936d;
    }

    public final b g() {
        return this.f6934b;
    }

    public final b h() {
        return this.f6933a;
    }
}
