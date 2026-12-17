package x9;

import c.j0;
import ca.b1;
import ca.i0;
import ca.s1;
import ca.t1;
import ca.y0;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import m9.t;
import w9.i3;
import w9.y3;
import y8.v;
import yb.c1;
import yb.e2;
import yb.i2;
import yb.r0;
import z8.u;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class o {
    private static final boolean a(Member member) {
        Class<?> declaringClass = member.getDeclaringClass();
        if (declaringClass == null) {
            return false;
        }
        return !k9.a.e(declaringClass).s();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g(h hVar, int i10, ca.b bVar, boolean z10) {
        if (j.a(hVar) == i10) {
            return;
        }
        throw new i3("Inconsistent number of parameters in the descriptor and Java reflection object: " + j.a(hVar) + " != " + i10 + "\nCalling: " + bVar + "\nParameter types: " + hVar.a() + ")\nDefault: " + z10);
    }

    public static final <T extends Throwable> Object h(Object obj, ca.b bVar) throws T {
        r0 r0VarL;
        Class clsT;
        Method methodM;
        t.e(bVar, "descriptor");
        try {
            return (((bVar instanceof y0) && kb.k.e((t1) bVar)) || (r0VarL = l(bVar)) == null || (clsT = t(r0VarL)) == null || (methodM = m(clsT, bVar)) == null) ? obj : methodM.invoke(obj, null);
        } catch (ReflectiveOperationException failure) {
            throw (T) failure;
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x005c  */
    /* JADX WARN: Code duplicated, block: B:23:0x0066  */
    /* JADX WARN: Code duplicated, block: B:28:0x0080  */
    /* JADX WARN: Code duplicated, block: B:31:0x0088  */
    /* JADX WARN: Code duplicated, block: B:38:0x0090 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:39:? A[LOOP:0: B:21:0x0060->B:39:?, LOOP_END, SYNTHETIC] */
    public static final h i(h hVar, ca.b bVar, boolean z10) {
        List listL;
        Iterator it;
        r0 type;
        r0 r0VarG;
        t.e(hVar, "<this>");
        t.e(bVar, "descriptor");
        if (!kb.k.a(bVar)) {
            List listV0 = bVar.v0();
            t.d(listV0, "getContextReceiverParameters(...)");
            if (j0.a(listV0) && listV0.isEmpty()) {
                listL = bVar.l();
                t.d(listL, "getValueParameters(...)");
                if (!j0.a(listL)) {
                    it = listL.iterator();
                    while (it.hasNext()) {
                        type = ((s1) it.next()).getType();
                        t.d(type, "getType(...)");
                        if (kb.k.h(type)) {
                        }
                    }
                    r0VarG = bVar.g();
                    if (r0VarG != null) {
                    }
                }
                it = listL.iterator();
                while (it.hasNext()) {
                    type = ((s1) it.next()).getType();
                    t.d(type, "getType(...)");
                    if (kb.k.h(type)) {
                    }
                }
                r0VarG = bVar.g();
                if (r0VarG != null) {
                }
            }
            Iterator it2 = listV0.iterator();
            while (it2.hasNext()) {
                r0 type2 = ((b1) it2.next()).getType();
                t.d(type2, "getType(...)");
                if (kb.k.h(type2)) {
                }
            }
            listL = bVar.l();
            t.d(listL, "getValueParameters(...)");
            if (!j0.a(listL) && listL.isEmpty()) {
                r0VarG = bVar.g();
                return r0VarG != null ? hVar : hVar;
            }
            it = listL.iterator();
            while (it.hasNext()) {
                type = ((s1) it.next()).getType();
                t.d(type, "getType(...)");
                if (kb.k.h(type)) {
                }
            }
            r0VarG = bVar.g();
            if ((r0VarG != null || !kb.k.c(r0VarG)) && !q(bVar)) {
            }
        }
        return new n(bVar, hVar, z10);
    }

    public static /* synthetic */ h j(h hVar, ca.b bVar, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return i(hVar, bVar, z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Method k(Class cls, ca.b bVar) {
        try {
            Method declaredMethod = cls.getDeclaredMethod("box-impl", m(cls, bVar).getReturnType());
            t.b(declaredMethod);
            return declaredMethod;
        } catch (NoSuchMethodException unused) {
            throw new i3("No box method found in inline class: " + cls + " (calling " + bVar + ')');
        }
    }

    private static final r0 l(ca.b bVar) {
        b1 b1VarN0 = bVar.n0();
        b1 b1VarI0 = bVar.i0();
        if (b1VarN0 != null) {
            return b1VarN0.getType();
        }
        if (b1VarI0 == null) {
            return null;
        }
        if (bVar instanceof ca.l) {
            return b1VarI0.getType();
        }
        ca.m mVarB = bVar.b();
        ca.e eVar = mVarB instanceof ca.e ? (ca.e) mVarB : null;
        if (eVar != null) {
            return eVar.w();
        }
        return null;
    }

    public static final Method m(Class cls, ca.b bVar) {
        t.e(cls, "<this>");
        t.e(bVar, "descriptor");
        try {
            Method declaredMethod = cls.getDeclaredMethod("unbox-impl", null);
            t.b(declaredMethod);
            return declaredMethod;
        } catch (NoSuchMethodException unused) {
            throw new i3("No unbox method found in inline class: " + cls + " (calling " + bVar + ')');
        }
    }

    public static final <T extends Throwable> List n(c1 c1Var) throws T {
        t.e(c1Var, "type");
        List listO = o(e2.a(c1Var));
        if (listO == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(u.w(listO, 10));
        Iterator it = listO.iterator();
        while (it.hasNext()) {
            arrayList.add("unbox-impl-" + ((String) it.next()));
        }
        ca.h hVarD = c1Var.T0().d();
        t.c(hVarD, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
        Class clsQ = y3.q((ca.e) hVarD);
        t.b(clsQ);
        ArrayList arrayList2 = new ArrayList(u.w(arrayList, 10));
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            try {
                arrayList2.add(clsQ.getDeclaredMethod((String) it2.next(), null));
            } catch (NoSuchMethodException failure) {
                throw (T) failure;
            }
        }
        return arrayList2;
    }

    private static final List o(c1 c1Var) {
        Collection collectionE;
        if (!kb.k.i(c1Var)) {
            return null;
        }
        ca.h hVarD = c1Var.T0().d();
        t.c(hVarD, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
        i0 i0VarT = ob.e.t((ca.e) hVarD);
        t.b(i0VarT);
        List<v> listC = i0VarT.c();
        ArrayList arrayList = new ArrayList();
        for (v vVar : listC) {
            gb.f fVar = (gb.f) vVar.a();
            List listO = o((c1) vVar.b());
            if (listO != null) {
                collectionE = new ArrayList(u.w(listO, 10));
                Iterator it = listO.iterator();
                while (it.hasNext()) {
                    collectionE.add(fVar.i() + '-' + ((String) it.next()));
                }
            } else {
                collectionE = u.e(fVar.i());
            }
            u.B(arrayList, collectionE);
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List p(c1 c1Var, ca.b bVar) {
        Method methodM;
        List listN = n(c1Var);
        if (listN != null) {
            return listN;
        }
        Class clsT = t(c1Var);
        if (clsT == null || (methodM = m(clsT, bVar)) == null) {
            return null;
        }
        return u.e(methodM);
    }

    private static final boolean q(ca.b bVar) {
        r0 r0VarL = l(bVar);
        return r0VarL != null && kb.k.h(r0VarL);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List r(ca.b bVar, Member member, l9.l lVar) {
        ArrayList arrayList = new ArrayList();
        b1 b1VarN0 = bVar.n0();
        r0 type = b1VarN0 != null ? b1VarN0.getType() : null;
        if (type != null) {
            arrayList.add(type);
        } else if (bVar instanceof ca.l) {
            ca.e eVarH = ((ca.l) bVar).H();
            t.d(eVarH, "getConstructedClass(...)");
            if (eVarH.P()) {
                ca.m mVarB = eVarH.b();
                t.c(mVarB, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                arrayList.add(((ca.e) mVarB).w());
            }
        } else {
            ca.m mVarB2 = bVar.b();
            t.d(mVarB2, "getContainingDeclaration(...)");
            if ((mVarB2 instanceof ca.e) && ((Boolean) lVar.m(mVarB2)).booleanValue()) {
                if (member == null || !a(member)) {
                    arrayList.add(((ca.e) mVarB2).w());
                } else {
                    c1 c1VarW = ((ca.e) mVarB2).w();
                    t.d(c1VarW, "getDefaultType(...)");
                    arrayList.add(dc.d.B(c1VarW));
                }
            }
        }
        List listL = bVar.l();
        t.d(listL, "getValueParameters(...)");
        Iterator it = listL.iterator();
        while (it.hasNext()) {
            arrayList.add(((s1) it.next()).getType());
        }
        return arrayList;
    }

    public static final Class s(ca.m mVar) {
        if (!(mVar instanceof ca.e) || !kb.k.b(mVar)) {
            return null;
        }
        ca.e eVar = (ca.e) mVar;
        Class clsQ = y3.q(eVar);
        if (clsQ != null) {
            return clsQ;
        }
        throw new i3("Class object for the class " + eVar.getName() + " cannot be found (classId=" + ob.e.n((ca.h) mVar) + ')');
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Class t(r0 r0Var) {
        r0 r0VarJ;
        Class clsS = s(r0Var.T0().d());
        if (clsS == null) {
            return null;
        }
        if (i2.l(r0Var) && ((r0VarJ = kb.k.j(r0Var)) == null || i2.l(r0VarJ) || z9.i.t0(r0VarJ))) {
            return null;
        }
        return clsS;
    }

    public static final String u(ca.h hVar) {
        t.e(hVar, "<this>");
        gb.b bVarN = ob.e.n(hVar);
        t.b(bVarN);
        return fb.b.b(bVarN.b());
    }
}
