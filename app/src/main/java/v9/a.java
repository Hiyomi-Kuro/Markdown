package v9;

import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import m9.t;
import t9.f;
import t9.g;
import t9.k;
import w9.c0;
import w9.y3;
import x9.h;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    public static final boolean a(t9.b bVar) {
        h hVarU;
        t.e(bVar, "<this>");
        if (bVar instanceof g) {
            k kVar = (k) bVar;
            Field fieldB = d.b(kVar);
            if (fieldB != null ? fieldB.isAccessible() : true) {
                Method methodC = d.c(kVar);
                if (methodC != null ? methodC.isAccessible() : true) {
                    Method methodE = d.e((g) bVar);
                    if (methodE != null ? methodE.isAccessible() : true) {
                        return true;
                    }
                }
            }
            return false;
        }
        if (bVar instanceof k) {
            k kVar2 = (k) bVar;
            Field fieldB2 = d.b(kVar2);
            if (fieldB2 != null ? fieldB2.isAccessible() : true) {
                Method methodC2 = d.c(kVar2);
                if (methodC2 != null ? methodC2.isAccessible() : true) {
                    return true;
                }
            }
            return false;
        }
        if (bVar instanceof k.b) {
            Field fieldB3 = d.b(((k.b) bVar).f());
            if (fieldB3 != null ? fieldB3.isAccessible() : true) {
                Method methodD = d.d((f) bVar);
                if (methodD != null ? methodD.isAccessible() : true) {
                    return true;
                }
            }
            return false;
        }
        if (bVar instanceof g.a) {
            Field fieldB4 = d.b(((g.a) bVar).f());
            if (fieldB4 != null ? fieldB4.isAccessible() : true) {
                Method methodD2 = d.d((f) bVar);
                if (methodD2 != null ? methodD2.isAccessible() : true) {
                    return true;
                }
            }
            return false;
        }
        if (!(bVar instanceof f)) {
            throw new UnsupportedOperationException("Unknown callable: " + bVar + " (" + bVar.getClass() + ')');
        }
        f fVar = (f) bVar;
        Method methodD3 = d.d(fVar);
        if (methodD3 != null ? methodD3.isAccessible() : true) {
            c0 c0VarB = y3.b(bVar);
            Member memberB = (c0VarB == null || (hVarU = c0VarB.U()) == null) ? null : hVarU.b();
            AccessibleObject accessibleObject = memberB instanceof AccessibleObject ? (AccessibleObject) memberB : null;
            if (accessibleObject != null ? accessibleObject.isAccessible() : true) {
                Constructor constructorA = d.a(fVar);
                if (constructorA != null ? constructorA.isAccessible() : true) {
                    return true;
                }
            }
        }
        return false;
    }
}
