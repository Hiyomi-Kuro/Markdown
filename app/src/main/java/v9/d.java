package v9;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import m9.t;
import t9.f;
import t9.g;
import t9.k;
import t9.o;
import t9.u;
import w9.c0;
import w9.q2;
import w9.y3;
import x9.h;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class d {
    public static final Constructor a(f fVar) {
        h hVarS;
        t.e(fVar, "<this>");
        c0 c0VarB = y3.b(fVar);
        Member memberB = (c0VarB == null || (hVarS = c0VarB.S()) == null) ? null : hVarS.b();
        if (memberB instanceof Constructor) {
            return (Constructor) memberB;
        }
        return null;
    }

    public static final Field b(k kVar) {
        t.e(kVar, "<this>");
        q2 q2VarD = y3.d(kVar);
        if (q2VarD != null) {
            return q2VarD.k0();
        }
        return null;
    }

    public static final Method c(k kVar) {
        t.e(kVar, "<this>");
        return d(kVar.d());
    }

    public static final Method d(f fVar) {
        h hVarS;
        t.e(fVar, "<this>");
        c0 c0VarB = y3.b(fVar);
        Member memberB = (c0VarB == null || (hVarS = c0VarB.S()) == null) ? null : hVarS.b();
        if (memberB instanceof Method) {
            return (Method) memberB;
        }
        return null;
    }

    public static final Method e(g gVar) {
        t.e(gVar, "<this>");
        return d(gVar.j());
    }

    public static final Type f(o oVar) {
        t.e(oVar, "<this>");
        return u.f(oVar);
    }
}
