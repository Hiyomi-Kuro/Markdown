package r0;

import f3.i;
import java.util.Spliterator;
import kotlin.io.ConstantsKt;
import kotlin.uuid.Uuid;
import m9.t;
import r1.o1;
import r1.w3;
import r1.x3;
import r1.y3;
import w1.d;
import w1.f;
import w1.o;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static d f17123a;

    public static final d a(q0.a.C0310a c0310a) {
        d dVar = f17123a;
        if (dVar != null) {
            t.b(dVar);
            return dVar;
        }
        d.a aVar = new d.a("Filled.Close", i.m(24.0f), i.m(24.0f), 24.0f, 24.0f, 0L, 0, false, 96, null);
        int iA = o.a();
        w3 w3Var = new w3(o1.f17182b.a(), null);
        int iA2 = x3.f17229a.a();
        int iA3 = y3.f17237a.a();
        f fVar = new f();
        fVar.e(19.0f, 6.41f);
        fVar.c(17.59f, 5.0f);
        fVar.c(12.0f, 10.59f);
        fVar.c(6.41f, 5.0f);
        fVar.c(5.0f, 6.41f);
        fVar.c(10.59f, 12.0f);
        fVar.c(5.0f, 17.59f);
        fVar.c(6.41f, 19.0f);
        fVar.c(12.0f, 13.41f);
        fVar.c(17.59f, 19.0f);
        fVar.c(19.0f, 17.59f);
        fVar.c(13.41f, 12.0f);
        fVar.a();
        d dVarF = aVar.c(fVar.b(), (14336 & 2) != 0 ? o.a() : iA, (14336 & 4) != 0 ? "" : "", (14336 & 8) != 0 ? null : w3Var, (14336 & 16) != 0 ? 1.0f : 1.0f, (14336 & 32) == 0 ? null : null, (14336 & 64) != 0 ? 1.0f : 1.0f, (14336 & Uuid.SIZE_BITS) != 0 ? 0.0f : 1.0f, (14336 & Spliterator.NONNULL) != 0 ? o.b() : iA2, (14336 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? o.c() : iA3, (14336 & Spliterator.IMMUTABLE) != 0 ? 4.0f : 1.0f, (14336 & 2048) != 0 ? 0.0f : 0.0f, (14336 & 4096) == 0 ? 0.0f : 1.0f, (14336 & ConstantsKt.DEFAULT_BUFFER_SIZE) != 0 ? 0.0f : 0.0f).f();
        f17123a = dVarF;
        t.b(dVarF);
        return dVarF;
    }
}
