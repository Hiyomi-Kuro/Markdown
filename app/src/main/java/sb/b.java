package sb;

import m9.t;
import yb.r0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class b extends a implements f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ca.e f18314c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final gb.f f18315d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(ca.e eVar, r0 r0Var, gb.f fVar, g gVar) {
        super(r0Var, gVar);
        t.e(eVar, "classDescriptor");
        t.e(r0Var, "receiverType");
        this.f18314c = eVar;
        this.f18315d = fVar;
    }

    @Override // sb.f
    public gb.f a() {
        return this.f18315d;
    }

    public String toString() {
        return getType() + ": Ctx { " + this.f18314c + " }";
    }
}
