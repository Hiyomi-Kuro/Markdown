package cd;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class b implements yc.b {
    /* JADX INFO: Access modifiers changed from: private */
    public final Object g(bd.d dVar) {
        return bd.c.c(dVar, a(), 1, yc.d.a(this, dVar, dVar.A(a(), 0)), null, 8, null);
    }

    @Override // yc.j
    public final void d(bd.j jVar, Object obj) {
        m9.t.e(jVar, "encoder");
        m9.t.e(obj, "value");
        yc.j jVarB = yc.d.b(this, jVar, obj);
        ad.f fVarA = a();
        bd.f fVarC = jVar.c(fVarA);
        fVarC.u(a(), 0, jVarB.a().n());
        ad.f fVarA2 = a();
        m9.t.c(jVarB, "null cannot be cast to non-null type kotlinx.serialization.SerializationStrategy<T of kotlinx.serialization.internal.Platform_commonKt.cast>");
        fVarC.D(fVarA2, 1, jVarB, obj);
        fVarC.a(fVarA);
    }

    @Override // yc.a
    public final Object e(bd.h hVar) {
        Object objG;
        m9.t.e(hVar, "decoder");
        ad.f fVarA = a();
        bd.d dVarC = hVar.c(fVarA);
        m9.o0 o0Var = new m9.o0();
        if (dVarC.w()) {
            objG = g(dVarC);
        } else {
            Object objC = null;
            while (true) {
                int iR = dVarC.r(a());
                if (iR == -1) {
                    if (objC != null) {
                        m9.t.c(objC, "null cannot be cast to non-null type T of kotlinx.serialization.internal.AbstractPolymorphicSerializer");
                        objG = objC;
                        break;
                    }
                    throw new IllegalArgumentException(("Polymorphic value has not been read for class " + ((String) o0Var.f14422p)).toString());
                }
                if (iR == 0) {
                    o0Var.f14422p = dVarC.A(a(), iR);
                } else {
                    if (iR != 1) {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append("Invalid index in polymorphic deserialization of ");
                        String str = (String) o0Var.f14422p;
                        if (str == null) {
                            str = "unknown class";
                        }
                        sb2.append(str);
                        sb2.append("\n Expected 0, 1 or DECODE_DONE(-1), but found ");
                        sb2.append(iR);
                        throw new yc.i(sb2.toString());
                    }
                    Object obj = o0Var.f14422p;
                    if (obj == null) {
                        throw new IllegalArgumentException("Cannot read polymorphic value before its type token");
                    }
                    o0Var.f14422p = obj;
                    objC = bd.c.c(dVarC, a(), iR, yc.d.a(this, dVarC, (String) obj), null, 8, null);
                }
            }
        }
        dVarC.a(fVarA);
        return objG;
    }

    public yc.a h(bd.d dVar, String str) {
        m9.t.e(dVar, "decoder");
        return dVar.b().c(j(), str);
    }

    public yc.j i(bd.j jVar, Object obj) {
        m9.t.e(jVar, "encoder");
        m9.t.e(obj, "value");
        return jVar.b().d(j(), obj);
    }

    public abstract t9.c j();
}
