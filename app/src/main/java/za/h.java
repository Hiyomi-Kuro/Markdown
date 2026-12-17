package za;

import ca.g1;
import ca.m0;
import ca.s1;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import yb.r0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class h extends d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ca.h0 f24542d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final m0 f24543e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final ub.g f24544f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private db.c f24545g;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private abstract class a implements x.a {

        /* JADX INFO: renamed from: za.h$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        public static final class C0420a implements x.a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final /* synthetic */ x.a f24547a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ x.a f24548b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ a f24549c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ gb.f f24550d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ ArrayList f24551e;

            C0420a(x.a aVar, a aVar2, gb.f fVar, ArrayList arrayList) {
                this.f24548b = aVar;
                this.f24549c = aVar2;
                this.f24550d = fVar;
                this.f24551e = arrayList;
                this.f24547a = aVar;
            }

            @Override // za.x.a
            public void a() {
                this.f24548b.a();
                this.f24549c.h(this.f24550d, new mb.a((da.c) z8.u.x0(this.f24551e)));
            }

            @Override // za.x.a
            public x.a b(gb.f fVar, gb.b bVar) {
                m9.t.e(bVar, "classId");
                return this.f24547a.b(fVar, bVar);
            }

            @Override // za.x.a
            public void c(gb.f fVar, gb.b bVar, gb.f fVar2) {
                m9.t.e(bVar, "enumClassId");
                m9.t.e(fVar2, "enumEntryName");
                this.f24547a.c(fVar, bVar, fVar2);
            }

            @Override // za.x.a
            public void d(gb.f fVar, mb.f fVar2) {
                m9.t.e(fVar2, "value");
                this.f24547a.d(fVar, fVar2);
            }

            @Override // za.x.a
            public x.b e(gb.f fVar) {
                return this.f24547a.e(fVar);
            }

            @Override // za.x.a
            public void f(gb.f fVar, Object obj) {
                this.f24547a.f(fVar, obj);
            }
        }

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        public static final class b implements x.b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final ArrayList f24552a = new ArrayList();

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ h f24553b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ gb.f f24554c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ a f24555d;

            /* JADX INFO: renamed from: za.h$a$b$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
            public static final class C0421a implements x.a {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                private final /* synthetic */ x.a f24556a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ x.a f24557b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                final /* synthetic */ b f24558c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                final /* synthetic */ ArrayList f24559d;

                C0421a(x.a aVar, b bVar, ArrayList arrayList) {
                    this.f24557b = aVar;
                    this.f24558c = bVar;
                    this.f24559d = arrayList;
                    this.f24556a = aVar;
                }

                @Override // za.x.a
                public void a() {
                    this.f24557b.a();
                    this.f24558c.f24552a.add(new mb.a((da.c) z8.u.x0(this.f24559d)));
                }

                @Override // za.x.a
                public x.a b(gb.f fVar, gb.b bVar) {
                    m9.t.e(bVar, "classId");
                    return this.f24556a.b(fVar, bVar);
                }

                @Override // za.x.a
                public void c(gb.f fVar, gb.b bVar, gb.f fVar2) {
                    m9.t.e(bVar, "enumClassId");
                    m9.t.e(fVar2, "enumEntryName");
                    this.f24556a.c(fVar, bVar, fVar2);
                }

                @Override // za.x.a
                public void d(gb.f fVar, mb.f fVar2) {
                    m9.t.e(fVar2, "value");
                    this.f24556a.d(fVar, fVar2);
                }

                @Override // za.x.a
                public x.b e(gb.f fVar) {
                    return this.f24556a.e(fVar);
                }

                @Override // za.x.a
                public void f(gb.f fVar, Object obj) {
                    this.f24556a.f(fVar, obj);
                }
            }

            b(h hVar, gb.f fVar, a aVar) {
                this.f24553b = hVar;
                this.f24554c = fVar;
                this.f24555d = aVar;
            }

            @Override // za.x.b
            public void a() {
                this.f24555d.g(this.f24554c, this.f24552a);
            }

            @Override // za.x.b
            public void b(mb.f fVar) {
                m9.t.e(fVar, "value");
                this.f24552a.add(new mb.s(fVar));
            }

            @Override // za.x.b
            public void c(Object obj) {
                this.f24552a.add(this.f24553b.R(this.f24554c, obj));
            }

            @Override // za.x.b
            public void d(gb.b bVar, gb.f fVar) {
                m9.t.e(bVar, "enumClassId");
                m9.t.e(fVar, "enumEntryName");
                this.f24552a.add(new mb.k(bVar, fVar));
            }

            @Override // za.x.b
            public x.a e(gb.b bVar) {
                m9.t.e(bVar, "classId");
                ArrayList arrayList = new ArrayList();
                h hVar = this.f24553b;
                g1 g1Var = g1.f7161a;
                m9.t.d(g1Var, "NO_SOURCE");
                x.a aVarZ = hVar.z(bVar, g1Var, arrayList);
                m9.t.b(aVarZ);
                return new C0421a(aVarZ, this, arrayList);
            }
        }

        public a() {
        }

        @Override // za.x.a
        public x.a b(gb.f fVar, gb.b bVar) {
            m9.t.e(bVar, "classId");
            ArrayList arrayList = new ArrayList();
            h hVar = h.this;
            g1 g1Var = g1.f7161a;
            m9.t.d(g1Var, "NO_SOURCE");
            x.a aVarZ = hVar.z(bVar, g1Var, arrayList);
            m9.t.b(aVarZ);
            return new C0420a(aVarZ, this, fVar, arrayList);
        }

        @Override // za.x.a
        public void c(gb.f fVar, gb.b bVar, gb.f fVar2) {
            m9.t.e(bVar, "enumClassId");
            m9.t.e(fVar2, "enumEntryName");
            h(fVar, new mb.k(bVar, fVar2));
        }

        @Override // za.x.a
        public void d(gb.f fVar, mb.f fVar2) {
            m9.t.e(fVar2, "value");
            h(fVar, new mb.s(fVar2));
        }

        @Override // za.x.a
        public x.b e(gb.f fVar) {
            return new b(h.this, fVar, this);
        }

        @Override // za.x.a
        public void f(gb.f fVar, Object obj) {
            h(fVar, h.this.R(fVar, obj));
        }

        public abstract void g(gb.f fVar, ArrayList arrayList);

        public abstract void h(gb.f fVar, mb.g gVar);
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class b extends a {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ h f24561c;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final HashMap f24560b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ ca.e f24562d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ gb.b f24563e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ List f24564f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ g1 f24565g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(h hVar, ca.e eVar, gb.b bVar, List list, g1 g1Var) {
            hVar.super();
            this.f24561c = hVar;
            this.f24562d = eVar;
            this.f24563e = bVar;
            this.f24564f = list;
            this.f24565g = g1Var;
            this.f24560b = new HashMap();
        }

        @Override // za.x.a
        public void a() {
            if (this.f24561c.I(this.f24563e, this.f24560b) || this.f24561c.y(this.f24563e)) {
                return;
            }
            this.f24564f.add(new da.d(this.f24562d.w(), this.f24560b, this.f24565g));
        }

        @Override // za.h.a
        public void g(gb.f fVar, ArrayList arrayList) {
            m9.t.e(arrayList, "elements");
            if (fVar == null) {
                return;
            }
            s1 s1VarB = ra.a.b(fVar, this.f24562d);
            if (s1VarB != null) {
                HashMap map = this.f24560b;
                mb.i iVar = mb.i.f14474a;
                List listC = ic.a.c(arrayList);
                r0 type = s1VarB.getType();
                m9.t.d(type, "getType(...)");
                map.put(fVar, iVar.c(listC, type));
                return;
            }
            if (this.f24561c.y(this.f24563e) && m9.t.a(fVar.f(), "value")) {
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : arrayList) {
                    if (obj instanceof mb.a) {
                        arrayList2.add(obj);
                    }
                }
                List list = this.f24564f;
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    list.add((da.c) ((mb.a) it.next()).b());
                }
            }
        }

        @Override // za.h.a
        public void h(gb.f fVar, mb.g gVar) {
            m9.t.e(gVar, "value");
            if (fVar != null) {
                this.f24560b.put(fVar, gVar);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(ca.h0 h0Var, m0 m0Var, xb.n nVar, v vVar) {
        super(nVar, vVar);
        m9.t.e(h0Var, "module");
        m9.t.e(m0Var, "notFoundClasses");
        m9.t.e(nVar, "storageManager");
        m9.t.e(vVar, "kotlinClassFinder");
        this.f24542d = h0Var;
        this.f24543e = m0Var;
        this.f24544f = new ub.g(h0Var, m0Var);
        this.f24545g = db.c.f9442i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final mb.g R(gb.f fVar, Object obj) {
        mb.g gVarE = mb.i.f14474a.e(obj, this.f24542d);
        if (gVarE != null) {
            return gVarE;
        }
        return mb.l.f14477b.a("Unsupported annotation argument: " + fVar);
    }

    private final ca.e U(gb.b bVar) {
        return ca.y.d(this.f24542d, bVar, this.f24543e);
    }

    @Override // za.e, ub.h
    /* JADX INFO: renamed from: S, reason: merged with bridge method [inline-methods] */
    public da.c l(bb.b bVar, db.d dVar) {
        m9.t.e(bVar, "proto");
        m9.t.e(dVar, "nameResolver");
        return this.f24544f.a(bVar, dVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // za.d
    /* JADX INFO: renamed from: T, reason: merged with bridge method [inline-methods] */
    public mb.g L(String str, Object obj) {
        m9.t.e(str, "desc");
        m9.t.e(obj, "initializer");
        if (lc.p.S("ZBCS", str, false, 2, null)) {
            int iIntValue = ((Integer) obj).intValue();
            int iHashCode = str.hashCode();
            if (iHashCode == 66) {
                if (str.equals("B")) {
                    obj = Byte.valueOf((byte) iIntValue);
                }
                throw new AssertionError(str);
            }
            if (iHashCode == 67) {
                if (str.equals("C")) {
                    obj = Character.valueOf((char) iIntValue);
                }
                throw new AssertionError(str);
            }
            if (iHashCode == 83) {
                if (str.equals("S")) {
                    obj = Short.valueOf((short) iIntValue);
                }
                throw new AssertionError(str);
            }
            if (iHashCode == 90 && str.equals("Z")) {
                obj = Boolean.valueOf(iIntValue != 0);
            }
            throw new AssertionError(str);
        }
        return mb.i.f14474a.e(obj, this.f24542d);
    }

    public void V(db.c cVar) {
        m9.t.e(cVar, "<set-?>");
        this.f24545g = cVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */

    /* JADX INFO: renamed from: W, reason: merged with bridge method [inline-methods] */
    public mb.g P(mb.g gVar) {
        m9.t.e(gVar, "constant");
        if (gVar instanceof mb.d) {
            return new mb.a0(((Number) ((mb.d) gVar).b()).byteValue());
        }
        if (gVar instanceof mb.w) {
            return new mb.d0(((Number) ((mb.w) gVar).b()).shortValue());
        }
        if (gVar instanceof mb.n) {
            return new mb.b0(((Number) ((mb.n) gVar).b()).intValue());
        }
        return gVar instanceof mb.t ? new mb.c0(((Number) ((mb.t) gVar).b()).longValue()) : gVar;
    }

    @Override // za.e
    public db.c x() {
        return this.f24545g;
    }

    @Override // za.e
    protected x.a z(gb.b bVar, g1 g1Var, List list) {
        m9.t.e(bVar, "annotationClassId");
        m9.t.e(g1Var, "source");
        m9.t.e(list, "result");
        return new b(this, U(bVar), bVar, list, g1Var);
    }


    @Override
    public Object P(Object value) {
        return P((mb.g) value);
    }
}
