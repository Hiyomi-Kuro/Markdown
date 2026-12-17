package ib;

import java.io.Serializable;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class i extends ib.a implements Serializable {

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static abstract /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[y.c.values().length];
            a = iArr;
            try {
                iArr[y.c.MESSAGE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[y.c.ENUM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static abstract class b extends ib.a.AbstractC0213a {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private ib.d p = ib.d.f12023p;

        protected b() {
        }

        public final ib.d j() {
            return this.p;
        }

        public abstract b k(i iVar);

        public final b l(ib.d dVar) {
            this.p = dVar;
            return this;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    // ABI lowering: restore ib/q on i$c after source compilation.
    public static abstract class c extends b {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private h q = h.g();

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private boolean r;

        protected c() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        private h n() {
            this.q.q();
            this.r = false;
            return this.q;
        }

        static h m(c value) { return value.n(); }

        private void o() {
            if (this.r) {
                return;
            }
            this.q = this.q.b();
            this.r = true;
        }

        protected final void p(d dVar) {
            o();
            this.q.r(dVar.q);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class e implements h.b {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final j.b p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final int q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final y.b r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final boolean s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        final boolean t;

        e(j.b bVar, int i10, y.b bVar2, boolean z10, boolean z11) {
            this.p = bVar;
            this.q = i10;
            this.r = bVar2;
            this.s = z10;
            this.t = z11;
        }

        public int a(e eVar) {
            return this.q - eVar.q;
        }

        @Override
        public int compareTo(Object value) {
            return a((e) value);
        }

        @Override // ib.h.b
        public int b() {
            return this.q;
        }

        @Override // ib.h.b
        public boolean c() {
            return this.s;
        }

        @Override // ib.h.b
        public y.b d() {
            return this.r;
        }

        @Override // ib.h.b
        public boolean e() {
            return this.t;
        }

        public j.b f() {
            return this.p;
        }

        @Override // ib.h.b
        public p.a h(p.a aVar, p pVar) {
            return ((b) aVar).k((i) pVar);
        }

        @Override // ib.h.b
        public y.c k() {
            return this.r.a();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final p f12072a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Object f12073b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final p f12074c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final e f12075d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final Class f12076e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final Method f12077f;

        f(p pVar, Object obj, p pVar2, e eVar, Class cls) {
            if (pVar == null) {
                throw new IllegalArgumentException("Null containingTypeDefaultInstance");
            }
            if (eVar.d() == y.b.B && pVar2 == null) {
                throw new IllegalArgumentException("Null messageDefaultInstance");
            }
            this.f12072a = pVar;
            this.f12073b = obj;
            this.f12074c = pVar2;
            this.f12075d = eVar;
            this.f12076e = cls;
            if (j.a.class.isAssignableFrom(cls)) {
                this.f12077f = i.k(cls, "valueOf", Integer.TYPE);
            } else {
                this.f12077f = null;
            }
        }

        Object a(Object obj) {
            if (!this.f12075d.c()) {
                return e(obj);
            }
            if (this.f12075d.k() != y.c.ENUM) {
                return obj;
            }
            ArrayList arrayList = new ArrayList();
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                arrayList.add(e(it.next()));
            }
            return arrayList;
        }

        public p b() {
            return this.f12072a;
        }

        public p c() {
            return this.f12074c;
        }

        public int d() {
            return this.f12075d.b();
        }

        Object e(Object obj) {
            return this.f12075d.k() == y.c.ENUM ? i.l(this.f12077f, null, (Integer) obj) : obj;
        }

        Object f(Object obj) {
            return this.f12075d.k() == y.c.ENUM ? Integer.valueOf(((j.a) obj).b()) : obj;
        }
    }

    protected i() {
    }

    static Method k(Class cls, String str, Class... clsArr) {
        try {
            return cls.getMethod(str, clsArr);
        } catch (NoSuchMethodException e10) {
            String name = cls.getName();
            String strValueOf = String.valueOf(str);
            StringBuilder sb2 = new StringBuilder(name.length() + 45 + strValueOf.length());
            sb2.append("Generated message class \"");
            sb2.append(name);
            sb2.append("\" missing method \"");
            sb2.append(strValueOf);
            sb2.append("\".");
            throw new RuntimeException(sb2.toString(), e10);
        }
    }

    static Object l(Method method, Object obj, Object... objArr) {
        try {
            return method.invoke(obj, objArr);
        } catch (IllegalAccessException e10) {
            throw new RuntimeException("Couldn't use Java reflection to implement protocol message reflection.", e10);
        } catch (InvocationTargetException e11) {
            Throwable cause = e11.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            throw new RuntimeException("Unexpected exception thrown by generated accessor method.", cause);
        }
    }

    public static f n(p pVar, p pVar2, j.b bVar, int i10, y.b bVar2, boolean z10, Class cls) {
        return new f(pVar, Collections.EMPTY_LIST, pVar2, new e(bVar, i10, bVar2, true, z10), cls);
    }

    public static f o(p pVar, Object obj, p pVar2, j.b bVar, int i10, y.b bVar2, Class cls) {
        return new f(pVar, obj, pVar2, new e(bVar, i10, bVar2, false, false), cls);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:4:0x0010  */
    static boolean j(h message, p extension, ib.e input, ib.f output, g registry, int tag) throws java.io.IOException {
        return q(message, extension, input, output, registry, tag);
    }

    public static boolean q(h hVar, p pVar, ib.e eVar, ib.f fVar, g gVar, int i10) throws java.io.IOException {
        boolean z10;
        boolean z11;
        Object objBuild;
        p pVar2;
        int iB = y.b(i10);
        f fVarB = gVar.b(pVar, y.a(i10));
        if (fVarB == null) {
            z10 = true;
            z11 = false;
        } else if (iB == h.l(fVarB.f12075d.d(), false)) {
            z10 = false;
            z11 = false;
        } else {
            e eVar2 = fVarB.f12075d;
            if (eVar2.s && eVar2.r.g() && iB == h.l(fVarB.f12075d.d(), true)) {
                z10 = false;
                z11 = true;
            } else {
                z10 = true;
                z11 = false;
            }
        }
        if (z10) {
            return eVar.O(i10, fVar);
        }
        if (z11) {
            int i11 = eVar.i(eVar.z());
            if (fVarB.f12075d.d() == y.b.E) {
                while (eVar.e() > 0) {
                    j.a aVarA = fVarB.f12075d.f().a(eVar.m());
                    if (aVarA == null) {
                        return true;
                    }
                    hVar.a(fVarB.f12075d, fVarB.f(aVarA));
                }
            } else {
                while (eVar.e() > 0) {
                    hVar.a(fVarB.f12075d, h.u(eVar, fVarB.f12075d.d(), false));
                }
            }
            eVar.h(i11);
        } else {
            int i12 = a.a[fVarB.f12075d.k().ordinal()];
            if (i12 == 1) {
                p.a aVarF = (fVarB.f12075d.c() || (pVar2 = (p) hVar.h(fVarB.f12075d)) == null) ? null : pVar2.f();
                if (aVarF == null) {
                    aVarF = fVarB.c().c();
                }
                if (fVarB.f12075d.d() == y.b.A) {
                    eVar.q(fVarB.d(), aVarF, gVar);
                } else {
                    eVar.u(aVarF, gVar);
                }
                objBuild = aVarF.build();
            } else if (i12 != 2) {
                objBuild = h.u(eVar, fVarB.f12075d.d(), false);
            } else {
                int iM = eVar.m();
                j.a aVarA2 = fVarB.f12075d.f().a(iM);
                if (aVarA2 == null) {
                    fVar.n0(i10);
                    fVar.x0(iM);
                    return true;
                }
                objBuild = aVarA2;
            }
            if (fVarB.f12075d.c()) {
                hVar.a(fVarB.f12075d, fVarB.f(objBuild));
            } else {
                hVar.v(fVarB.f12075d, fVarB.f(objBuild));
            }
        }
        return true;
    }

    protected void m() {
    }

    protected boolean p(ib.e eVar, ib.f fVar, g gVar, int i10) throws java.io.IOException {
        return eVar.O(i10, fVar);
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static abstract class d extends i implements q {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final h q;

        static h r(d value) { return value.q; }

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        protected class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final Iterator a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private Map.Entry b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private final boolean c;

            /* synthetic */ a(boolean z10, i.a aVar) {
                this(z10);
            }

            public void a(int i10, ib.f fVar) throws java.io.IOException {
                while (true) {
                    Map.Entry entry = this.b;
                    if (entry == null || ((e) entry.getKey()).b() >= i10) {
                        return;
                    }
                    e eVar = (e) this.b.getKey();
                    if (this.c && eVar.k() == y.c.MESSAGE && !eVar.c()) {
                        fVar.e0(eVar.b(), (p) this.b.getValue());
                    } else {
                        h.z(eVar, this.b.getValue(), fVar);
                    }
                    if (this.a.hasNext()) {
                        this.b = (Map.Entry) this.a.next();
                    } else {
                        this.b = null;
                    }
                }
            }

            private a(boolean z10) {
                Iterator itP = d.this.q.p();
                this.a = itP;
                if (itP.hasNext()) {
                    this.b = (Map.Entry) itP.next();
                }
                this.c = z10;
            }
        }

        protected d() {
            this.q = h.t();
        }

        private void z(f fVar) {
            if (fVar.b() != a()) {
                throw new IllegalArgumentException("This extension is for a different message type.  Please make sure that you are not suppressing any generics type warnings.");
            }
        }

        @Override // ib.i
        protected void m() {
            this.q.q();
        }

        @Override // ib.i
        protected boolean p(ib.e eVar, ib.f fVar, g gVar, int i10) throws java.io.IOException {
            return i.q(this.q, a(), eVar, fVar, gVar, i10);
        }

        protected boolean s() {
            return this.q.n();
        }

        protected int t() {
            return this.q.k();
        }

        public final Object u(f fVar) {
            z(fVar);
            Object objH = this.q.h(fVar.f12075d);
            return objH == null ? fVar.f12073b : fVar.a(objH);
        }

        public final Object v(f fVar, int i10) {
            z(fVar);
            return fVar.e(this.q.i(fVar.f12075d, i10));
        }

        public final int w(f fVar) {
            z(fVar);
            return this.q.j(fVar.f12075d);
        }

        public final boolean x(f fVar) {
            z(fVar);
            return this.q.m(fVar.f12075d);
        }

        protected a y() {
            return new a(false, null);
        }

        protected d(c cVar) {
            this.q = cVar.n();
        }
    }

    protected i(b bVar) {
    }
}
