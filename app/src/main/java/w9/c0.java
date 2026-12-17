package w9;

import migration.probe.alias.__NativeAliasRootC;

import java.lang.reflect.Array;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class c0 implements t9.b, h3 {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final l3.a f22146p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final l3.a f22147q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final l3.a f22148r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final l3.a f22149s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final l3.a f22150t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final l3.a f22151u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final y8.o f22152v;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a implements Comparator {
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return b9.a.d(((t9.j) obj).getName(), ((t9.j) obj2).getName());
        }
    }

    public c0() {
        l3.a aVarC = l3.c(new q(this));
        m9.t.d(aVarC, "lazySoft(...)");
        this.f22146p = aVarC;
        l3.a aVarC2 = l3.c(new t(this));
        m9.t.d(aVarC2, "lazySoft(...)");
        this.f22147q = aVarC2;
        l3.a aVarC3 = l3.c(new u(this));
        m9.t.d(aVarC3, "lazySoft(...)");
        this.f22148r = aVarC3;
        l3.a aVarC4 = l3.c(new v(this));
        m9.t.d(aVarC4, "lazySoft(...)");
        this.f22149s = aVarC4;
        l3.a aVarC5 = l3.c(new w(this));
        m9.t.d(aVarC5, "lazySoft(...)");
        this.f22150t = aVarC5;
        l3.a aVarC6 = l3.c(new x(this));
        m9.t.d(aVarC6, "lazySoft(...)");
        this.f22151u = aVarC6;
        this.f22152v = y8.p.b(y8.s.PUBLICATION, new y(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final d3 A(c0 c0Var) {
        yb.r0 r0VarG = c0Var.b0().g();
        m9.t.b(r0VarG);
        return new d3(r0VarG, new s(c0Var));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Type B(c0 c0Var) {
        Type typeR = c0Var.R();
        return typeR == null ? c0Var.S().g() : typeR;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List C(c0 c0Var) {
        List<ca.l1> typeParameters = c0Var.b0().getTypeParameters();
        m9.t.d(typeParameters, "getTypeParameters(...)");
        ArrayList arrayList = new ArrayList(z8.u.w(typeParameters, 10));
        for (ca.l1 l1Var : typeParameters) {
            m9.t.b(l1Var);
            arrayList.add(new g3(c0Var, l1Var));
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0059  */
    private final List P(ca.b bVar) {
        y8.v vVarA;
        ca.b bVar2 = bVar;
        if (bVar2 instanceof wb.o0) {
            wb.o0 o0Var = (wb.o0) bVar2;
            vVarA = y8.c0.a(o0Var.c0(), o0Var.J().k0());
        } else if (bVar2 instanceof wb.n0) {
            wb.n0 n0Var = (wb.n0) bVar2;
            vVarA = y8.c0.a(n0Var.c0(), n0Var.J().u0());
        } else if (bVar2 instanceof ca.x0) {
            ca.y0 y0VarH0 = ((ca.x0) bVar2).H0();
            wb.n0 n0Var2 = y0VarH0 instanceof wb.n0 ? (wb.n0) y0VarH0 : null;
            if (n0Var2 != null) {
                vVarA = y8.c0.a(n0Var2.c0(), n0Var2.J().u0());
            } else {
                vVarA = null;
            }
        } else {
            vVarA = null;
        }
        if (vVarA == null) {
            return z8.u.l();
        }
        db.d dVar = (db.d) vVarA.a();
        List list = (List) vVarA.b();
        List listV0 = bVar2.v0();
        m9.t.d(listV0, "getContextReceiverParameters(...)");
        ArrayList arrayList = new ArrayList(z8.u.w(listV0, 10));
        int i10 = 0;
        for (Object obj : listV0) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                z8.u.v();
            }
            ca.b1 b1Var = (ca.b1) obj;
            da.h annotations = b1Var.getAnnotations();
            gb.f fVarJ = gb.f.j(dVar.getString(((bb.v) list.get(i10)).S()));
            m9.t.d(fVarJ, "guessByFirstCharacter(...)");
            yb.r0 type = b1Var.getType();
            m9.t.d(type, "getType(...)");
            ca.g1 g1VarN = b1Var.n();
            m9.t.d(g1VarN, "getSource(...)");
            arrayList.add(new fa.u0(bVar2, null, i10, annotations, fVarJ, type, false, false, false, null, g1VarN));
            bVar2 = bVar;
            i10 = i11;
        }
        return arrayList;
    }

    private final Object Q(t9.o oVar) {
        Class clsB = k9.a.b(v9.c.b(oVar));
        if (clsB.isArray()) {
            Object objNewInstance = Array.newInstance(clsB.getComponentType(), 0);
            m9.t.d(objNewInstance, "run(...)");
            return objNewInstance;
        }
        throw new i3("Cannot instantiate the default empty array of type " + clsB.getSimpleName() + ", because it is not an array type");
    }

    private final Type R() {
        Type[] lowerBounds;
        if (x()) {
            Object objO0 = z8.u.o0(S().a());
            ParameterizedType parameterizedType = objO0 instanceof ParameterizedType ? (ParameterizedType) objO0 : null;
            if (m9.t.a(parameterizedType != null ? parameterizedType.getRawType() : null, c9.e.class)) {
                Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
                m9.t.d(actualTypeArguments, "getActualTypeArguments(...)");
                Object objP0 = z8.n.p0(actualTypeArguments);
                WildcardType wildcardType = objP0 instanceof WildcardType ? (WildcardType) objP0 : null;
                if (wildcardType != null && (lowerBounds = wildcardType.getLowerBounds()) != null) {
                    return (Type) z8.n.Q(lowerBounds);
                }
            }
        }
        return null;
    }

    private final int W(t9.j jVar) {
        if (!((Boolean) this.f22152v.getValue()).booleanValue()) {
            throw new IllegalArgumentException("Check if parametersNeedMFVCFlattening is true before");
        }
        if (!y3.k(jVar.getType())) {
            return 1;
        }
        t9.o type = jVar.getType();
        m9.t.c(type, "null cannot be cast to non-null type kotlin.reflect.jvm.internal.KTypeImpl");
        List listN = x9.o.n(yb.e2.a(((d3) type).u()));
        m9.t.b(listN);
        return listN.size();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean a0(c0 c0Var) {
        List listA = c0Var.a();
        if (__NativeAliasRootC.a(listA) && listA.isEmpty()) {
            return false;
        }
        Iterator it = listA.iterator();
        while (it.hasNext()) {
            if (y3.k(((t9.j) it.next()).getType())) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object[] h(c0 c0Var) {
        int iW;
        List<t9.j> listA = c0Var.a();
        int size = listA.size() + (c0Var.x() ? 1 : 0);
        if (((Boolean) c0Var.f22152v.getValue()).booleanValue()) {
            iW = 0;
            for (t9.j jVar : listA) {
                iW += jVar.k() == t9.j.a.VALUE ? c0Var.W(jVar) : 0;
            }
        } else if (listA.isEmpty()) {
            iW = 0;
        } else {
            Iterator it = listA.iterator();
            iW = 0;
            while (it.hasNext()) {
                if (((t9.j) it.next()).k() == t9.j.a.VALUE && (iW = iW + 1) < 0) {
                    z8.u.u();
                }
            }
        }
        int i10 = (iW + 31) / 32;
        Object[] objArr = new Object[size + i10 + 1];
        for (t9.j jVar2 : listA) {
            if (jVar2.b() && !y3.l(jVar2.getType())) {
                objArr[jVar2.getIndex()] = y3.g(v9.d.f(jVar2.getType()));
            } else if (jVar2.a()) {
                objArr[jVar2.getIndex()] = c0Var.Q(jVar2.getType());
            }
        }
        for (int i11 = 0; i11 < i10; i11++) {
            objArr[size + i11] = 0;
        }
        return objArr;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List i(c0 c0Var) {
        return y3.e(c0Var.b0());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ArrayList n(c0 c0Var) {
        ca.b bVarB0 = c0Var.b0();
        ArrayList arrayList = new ArrayList();
        if (!c0Var.Z()) {
            arrayList.addAll(c0Var.X());
        }
        int size = bVarB0.l().size();
        for (int i10 = 0; i10 < size; i10++) {
            arrayList.add(new e2(c0Var, arrayList.size(), t9.j.a.VALUE, new r(bVarB0, i10)));
        }
        if (c0Var.Y() && (bVarB0 instanceof sa.a) && arrayList.size() > 1) {
            z8.u.A(arrayList, new a());
        }
        arrayList.trimToSize();
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ca.v0 o(ca.b bVar, int i10) {
        Object obj = bVar.l().get(i10);
        m9.t.d(obj, "get(...)");
        return (ca.v0) obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ArrayList p(c0 c0Var) {
        ArrayList arrayList = new ArrayList();
        ca.b1 b1VarI = y3.i(c0Var.b0());
        if (b1VarI != null) {
            arrayList.add(new e2(c0Var, arrayList.size(), t9.j.a.INSTANCE, new z(b1VarI)));
        }
        List listP = c0Var.P(c0Var.b0());
        int size = listP.size();
        for (int i10 = 0; i10 < size; i10++) {
            arrayList.add(new e2(c0Var, arrayList.size(), t9.j.a.CONTEXT, new a0(listP, i10)));
        }
        ca.b1 b1VarN0 = c0Var.b0().n0();
        if (b1VarN0 != null) {
            arrayList.add(new e2(c0Var, arrayList.size(), t9.j.a.EXTENSION_RECEIVER, new b0(b1VarN0)));
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ca.v0 r(ca.b1 b1Var) {
        return b1Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ca.v0 y(List list, int i10) {
        return (ca.v0) list.get(i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ca.v0 z(ca.b1 b1Var) {
        return b1Var;
    }

    public abstract x9.h S();

    public abstract g1 T();

    public abstract x9.h U();

    /* JADX INFO: renamed from: V */
    public abstract ca.b b0();

    public final List X() {
        Object objB = this.f22147q.b();
        m9.t.d(objB, "invoke(...)");
        return (List) objB;
    }

    protected final boolean Y() {
        return m9.t.a(getName(), "<init>") && T().e().isAnnotation();
    }

    public abstract boolean Z();

    @Override // t9.b
    public List a() {
        Object objB = this.f22148r.b();
        m9.t.d(objB, "invoke(...)");
        return (List) objB;
    }

    @Override // t9.b
    public Object c(Object... objArr) {
        m9.t.e(objArr, "args");
        try {
            return S().c(objArr);
        } catch (IllegalAccessException e10) {
            throw c0.<RuntimeException>sneakyThrow(new u9.a(e10));
        }
    }

    @Override // t9.b
    public t9.o g() {
        Object objB = this.f22149s.b();
        m9.t.d(objB, "invoke(...)");
        return (t9.o) objB;
    }


    @SuppressWarnings("unchecked")
    private static <T extends Throwable> RuntimeException sneakyThrow(Throwable throwable) throws T {
        throw (T) throwable;
    }
}
