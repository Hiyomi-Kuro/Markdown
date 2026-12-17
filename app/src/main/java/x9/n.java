package x9;

import c.j0;
import ca.b1;
import ca.s1;
import ca.v0;
import ca.z;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import lc.p;
import m9.t;
import w9.g1;
import w9.y3;
import y8.v;
import yb.e2;
import yb.r0;
import z8.o0;
import z8.u;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class n implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f23175a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final h f23176b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Member f23177c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final a f23178d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final s9.f[] f23179e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f23180f;

    private static Object invokeUnchecked(Method method, Object receiver, Object... args) {
        try {
            return method.invoke(receiver, args);
        } catch (IllegalAccessException | InvocationTargetException exception) {
            throw throwUnchecked(exception);
        }
    }

    private static <T extends Throwable> RuntimeException throwUnchecked(Throwable failure) throws T {
        throw (T) failure;
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final s9.f f23181a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final List[] f23182b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Method f23183c;

        public a(s9.f fVar, List[] listArr, Method method) {
            t.e(fVar, "argumentRange");
            t.e(listArr, "unboxParameters");
            this.f23181a = fVar;
            this.f23182b = listArr;
            this.f23183c = method;
        }

        public final s9.f a() {
            return this.f23181a;
        }

        public final Method b() {
            return this.f23183c;
        }

        public final List[] c() {
            return this.f23182b;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class b implements h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Method f23184a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Method f23185b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final List f23186c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final List f23187d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final List f23188e;

        public b(z zVar, g1 g1Var, String str, List list) {
            Collection collectionE;
            t.e(zVar, "descriptor");
            t.e(g1Var, "container");
            t.e(str, "constructorDesc");
            t.e(list, "originalParameters");
            Method methodQ = g1Var.q("constructor-impl", str);
            t.b(methodQ);
            this.f23184a = methodQ;
            Method methodQ2 = g1Var.q("box-impl", p.s0(str, "V") + ia.f.f(g1Var.e()));
            t.b(methodQ2);
            this.f23185b = methodQ2;
            ArrayList arrayList = new ArrayList(z8.u.w(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                r0 type = ((v0) it.next()).getType();
                t.d(type, "getType(...)");
                arrayList.add(o.p(e2.a(type), zVar));
            }
            this.f23186c = arrayList;
            ArrayList arrayList2 = new ArrayList(z8.u.w(list, 10));
            int i10 = 0;
            for (Object obj : list) {
                int i11 = i10 + 1;
                if (i10 < 0) {
                    u.v();
                }
                ca.h hVarD = ((v0) obj).getType().T0().d();
                t.c(hVarD, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                ca.e eVar = (ca.e) hVarD;
                List list2 = (List) this.f23186c.get(i10);
                if (list2 != null) {
                    collectionE = new ArrayList(z8.u.w(list2, 10));
                    Iterator it2 = list2.iterator();
                    while (it2.hasNext()) {
                        collectionE.add(((Method) it2.next()).getReturnType());
                    }
                } else {
                    Class clsQ = y3.q(eVar);
                    t.b(clsQ);
                    collectionE = u.e(clsQ);
                }
                arrayList2.add(collectionE);
                i10 = i11;
            }
            this.f23187d = arrayList2;
            this.f23188e = u.y(arrayList2);
        }

        @Override // x9.h
        public List a() {
            return this.f23188e;
        }

        @Override // x9.h
        public /* bridge */ /* synthetic */ Member b() {
            return (Member) (Object) f();
        }

        @Override // x9.h
        public Object c(Object[] objArr) {
            Collection collectionE;
            t.e(objArr, "args");
            List<v> listQ0 = z8.n.Q0(objArr, this.f23186c);
            ArrayList arrayList = new ArrayList();
            for (v vVar : listQ0) {
                Object objA = vVar.a();
                List list = (List) vVar.b();
                if (list != null) {
                    collectionE = new ArrayList(z8.u.w(list, 10));
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        collectionE.add(invokeUnchecked((Method) it.next(), objA, null));
                    }
                } else {
                    collectionE = u.e(objA);
                }
                u.B(arrayList, collectionE);
            }
            Object[] array = arrayList.toArray(new Object[0]);
            invokeUnchecked(this.f23184a, null, Arrays.copyOf(array, array.length));
            return invokeUnchecked(this.f23185b, null, Arrays.copyOf(array, array.length));
        }

        @Override // x9.h
        public /* bridge */ boolean d() {
            return e();
        }

        public boolean e() {
            return false;
        }

        public Void f() {
            return null;
        }

        @Override // x9.h
        public Type g() {
            Class<?> returnType = this.f23185b.getReturnType();
            t.d(returnType, "getReturnType(...)");
            return returnType;
        }

        public final List h() {
            return this.f23187d;
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x007d A[LOOP:1: B:25:0x0077->B:27:0x007d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:57:0x010d  */
    public n(ca.b bVar, h hVar, boolean z10) {
        Class clsT;
        a aVar;
        r0 r0VarJ;
        ArrayList arrayList;
        Iterator it;
        t.e(bVar, "descriptor");
        t.e(hVar, "oldCaller");
        this.f23175a = z10;
        boolean z11 = false;
        if (hVar instanceof i.h.c) {
            b1 b1VarN0 = bVar.n0();
            b1VarN0 = b1VarN0 == null ? bVar.i0() : b1VarN0;
            r0 type = b1VarN0 != null ? b1VarN0.getType() : null;
            if (type != null && kb.k.i(type)) {
                if (z10) {
                    List listL = bVar.l();
                    t.d(listL, "getValueParameters(...)");
                    if (!j0.a(listL) || !listL.isEmpty()) {
                        Iterator it2 = listL.iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                if (((s1) it2.next()).y0()) {
                                    List listN = o.n(e2.a(type));
                                    t.b(listN);
                                    arrayList = new ArrayList(z8.u.w(listN, 10));
                                    it = listN.iterator();
                                    while (it.hasNext()) {
                                        arrayList.add(invokeUnchecked((Method) it.next(), ((i.h.c) hVar).l(), null));
                                    }
                                    hVar = new i.h.d((Method) ((i.h) hVar).b(), arrayList.toArray(new Object[0]));
                                }
                            }
                        }
                    }
                } else {
                    List listN2 = o.n(e2.a(type));
                    t.b(listN2);
                    arrayList = new ArrayList(z8.u.w(listN2, 10));
                    it = listN2.iterator();
                    while (it.hasNext()) {
                        arrayList.add(invokeUnchecked((Method) it.next(), ((i.h.c) hVar).l(), null));
                    }
                    hVar = new i.h.d((Method) ((i.h) hVar).b(), arrayList.toArray(new Object[0]));
                }
            }
        }
        this.f23176b = hVar;
        this.f23177c = hVar.b();
        r0 r0VarG = bVar.g();
        t.b(r0VarG);
        boolean z12 = bVar instanceof z;
        Method methodK = ((z12 && ((z) bVar).x() && (r0VarJ = kb.k.j(r0VarG)) != null && z9.i.t0(r0VarJ)) || (clsT = o.t(r0VarG)) == null) ? null : o.k(clsT, bVar);
        if (kb.k.a(bVar)) {
            aVar = new a(s9.f.f18303t.a(), new List[0], methodK);
        } else {
            int i10 = -1;
            if ((!(hVar instanceof i.h.c) || ((i.h.c) hVar).m()) && !(hVar instanceof i.h.d)) {
                if (bVar instanceof ca.l) {
                    if (!(hVar instanceof g)) {
                        i10 = 0;
                    }
                } else if (bVar.i0() == null || (hVar instanceof g)) {
                    i10 = 0;
                } else {
                    ca.m mVarB = bVar.b();
                    t.d(mVarB, "getContainingDeclaration(...)");
                    if (kb.k.g(mVarB)) {
                        i10 = 0;
                    } else {
                        i10 = 1;
                    }
                }
            }
            int i11 = hVar instanceof i.h.d ? -((i.h.d) hVar).m() : i10;
            List listR = o.r(bVar, hVar.b(), m.f23174p);
            Iterator it3 = listR.iterator();
            int size = 0;
            while (it3.hasNext()) {
                List listN3 = o.n(e2.a((r0) it3.next()));
                size += listN3 != null ? listN3.size() : 1;
            }
            int i12 = size + i11 + (this.f23175a ? ((size + 31) / 32) + 1 : 0) + ((z12 && ((z) bVar).x()) ? 1 : 0);
            o.g(this, i12, bVar, this.f23175a);
            s9.f fVarP = s9.g.p(Math.max(i10, 0), listR.size() + i10);
            List[] listArr = new List[i12];
            int i13 = 0;
            while (i13 < i12) {
                listArr[i13] = (i13 > fVarP.j() || fVarP.h() > i13) ? null : o.p(e2.a((r0) listR.get(i13 - i10)), bVar);
                i13++;
            }
            aVar = new a(fVarP, listArr, methodK);
        }
        this.f23178d = aVar;
        List listC = u.c();
        h hVar2 = this.f23176b;
        int length = hVar2 instanceof i.h.d ? ((i.h.d) hVar2).l().length : hVar2 instanceof i.h.c ? 1 : 0;
        if (length > 0) {
            listC.add(s9.g.p(0, length));
        }
        List[] listArrC = aVar.c();
        int length2 = listArrC.length;
        int i14 = 0;
        while (i14 < length2) {
            List list = listArrC[i14];
            int size2 = (list != null ? list.size() : 1) + length;
            listC.add(s9.g.p(length, size2));
            i14++;
            length = size2;
        }
        this.f23179e = (s9.f[]) u.a(listC).toArray(new s9.f[0]);
        Iterable iterableA = this.f23178d.a();
        if (!(iterableA instanceof Collection) || !((Collection) iterableA).isEmpty()) {
            Iterator it4 = iterableA.iterator();
            while (it4.hasNext()) {
                List list2 = this.f23178d.c()[((o0) it4).nextInt()];
                if (list2 != null && list2.size() > 1) {
                    z11 = true;
                    break;
                }
            }
        }
        this.f23180f = z11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean f(ca.e eVar) {
        t.e(eVar, "$this$makeKotlinParameterTypes");
        return kb.k.g(eVar);
    }

    @Override // x9.h
    public List a() {
        return this.f23176b.a();
    }

    @Override // x9.h
    public Member b() {
        return this.f23177c;
    }

    @Override // x9.h
    public Object c(Object[] objArr) throws IllegalAccessException {
        Object objInvoke;
        Object objG;
        Object objG2;
        t.e(objArr, "args");
        s9.f fVarA = this.f23178d.a();
        List[] listArrC = this.f23178d.c();
        Method methodB = this.f23178d.b();
        if (!fVarA.isEmpty()) {
            if (this.f23180f) {
                List listD = u.d(objArr.length);
                int iH = fVarA.h();
                for (int i10 = 0; i10 < iH; i10++) {
                    listD.add(objArr[i10]);
                }
                int iH2 = fVarA.h();
                int iJ = fVarA.j();
                if (iH2 <= iJ) {
                    while (true) {
                        List<Method> list = listArrC[iH2];
                        Object obj = objArr[iH2];
                        if (list != null) {
                            for (Method method : list) {
                                if (obj != null) {
                                    objG2 = invokeUnchecked(method, obj, null);
                                } else {
                                    Class<?> returnType = method.getReturnType();
                                    t.d(returnType, "getReturnType(...)");
                                    objG2 = y3.g(returnType);
                                }
                                listD.add(objG2);
                            }
                        } else {
                            listD.add(obj);
                        }
                        if (iH2 == iJ) {
                            break;
                        }
                        iH2++;
                    }
                }
                int iJ2 = fVarA.j() + 1;
                int iV = z8.n.V(objArr);
                if (iJ2 <= iV) {
                    while (true) {
                        listD.add(objArr[iJ2]);
                        if (iJ2 == iV) {
                            break;
                        }
                        iJ2++;
                    }
                }
                objArr = u.a(listD).toArray(new Object[0]);
            } else {
                int length = objArr.length;
                Object[] objArr2 = new Object[length];
                for (int i11 = 0; i11 < length; i11++) {
                    int iH3 = fVarA.h();
                    if (i11 > fVarA.j() || iH3 > i11) {
                        objG = objArr[i11];
                    } else {
                        List list2 = listArrC[i11];
                        Method method2 = list2 != null ? (Method) u.x0(list2) : null;
                        objG = objArr[i11];
                        if (method2 != null) {
                            if (objG != null) {
                                objG = invokeUnchecked(method2, objG, null);
                            } else {
                                Class<?> returnType2 = method2.getReturnType();
                                t.d(returnType2, "getReturnType(...)");
                                objG = y3.g(returnType2);
                            }
                        }
                    }
                    objArr2[i11] = objG;
                }
                objArr = objArr2;
            }
        }
        Object objC = this.f23176b.c(objArr);
        return (objC == d9.b.f() || methodB == null || (objInvoke = invokeUnchecked(methodB, null, objC)) == null) ? objC : objInvoke;
    }

    @Override // x9.h
    public boolean d() {
        return this.f23176b instanceof i.h.a;
    }

    @Override // x9.h
    public Type g() {
        return this.f23176b.g();
    }

    public final s9.f h(int i10) {
        if (i10 >= 0) {
            s9.f[] fVarArr = this.f23179e;
            if (i10 < fVarArr.length) {
                return fVarArr[i10];
            }
        }
        s9.f[] fVarArr2 = this.f23179e;
        if (fVarArr2.length == 0) {
            return new s9.f(i10, i10);
        }
        int length = (i10 - fVarArr2.length) + ((s9.f) z8.n.k0(fVarArr2)).j() + 1;
        return new s9.f(length, length);
    }
}
