package yb;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class k1 {

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a extends v1 {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ List f23935d;

        a(List list) {
            this.f23935d = list;
        }

        @Override // yb.v1
        public a2 k(u1 u1Var) {
            m9.t.e(u1Var, "key");
            if (!this.f23935d.contains(u1Var)) {
                return null;
            }
            ca.h hVarD = u1Var.d();
            m9.t.c(hVarD, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.TypeParameterDescriptor");
            return i2.s((ca.l1) hVarD);
        }
    }

    private static final r0 a(List list, List list2, z9.i iVar) {
        r0 r0VarQ = f2.h(new a(list)).q((r0) z8.u.b0(list2), m2.OUT_VARIANCE);
        if (r0VarQ != null) {
            return r0VarQ;
        }
        c1 c1VarZ = iVar.z();
        m9.t.d(c1VarZ, "getDefaultBound(...)");
        return c1VarZ;
    }

    public static final r0 b(ca.l1 l1Var) {
        m9.t.e(l1Var, "<this>");
        ca.m mVarB = l1Var.b();
        m9.t.d(mVarB, "getContainingDeclaration(...)");
        if (mVarB instanceof ca.i) {
            List listA = ((ca.i) mVarB).o().a();
            m9.t.d(listA, "getParameters(...)");
            ArrayList arrayList = new ArrayList(z8.u.w(listA, 10));
            Iterator it = listA.iterator();
            while (it.hasNext()) {
                u1 u1VarO = ((ca.l1) it.next()).o();
                m9.t.d(u1VarO, "getTypeConstructor(...)");
                arrayList.add(u1VarO);
            }
            List upperBounds = l1Var.getUpperBounds();
            m9.t.d(upperBounds, "getUpperBounds(...)");
            return a(arrayList, upperBounds, ob.e.m(l1Var));
        }
        if (!(mVarB instanceof ca.z)) {
            throw new IllegalArgumentException("Unsupported descriptor type to build star projection type based on type parameters of it");
        }
        List typeParameters = ((ca.z) mVarB).getTypeParameters();
        m9.t.d(typeParameters, "getTypeParameters(...)");
        ArrayList arrayList2 = new ArrayList(z8.u.w(typeParameters, 10));
        Iterator it2 = typeParameters.iterator();
        while (it2.hasNext()) {
            u1 u1VarO2 = ((ca.l1) it2.next()).o();
            m9.t.d(u1VarO2, "getTypeConstructor(...)");
            arrayList2.add(u1VarO2);
        }
        List upperBounds2 = l1Var.getUpperBounds();
        m9.t.d(upperBounds2, "getUpperBounds(...)");
        return a(arrayList2, upperBounds2, ob.e.m(l1Var));
    }
}
