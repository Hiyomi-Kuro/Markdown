package ma;

import java.util.ArrayList;
import java.util.Iterator;
import la.f0;
import la.g0;
import la.h0;
import la.j;
import la.s;
import la.v;
import la.w;
import la.z;
import m9.a0;
import m9.t;
import t9.i;
import z8.u;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class c {
    public static final ma.a a(ma.d dVar) {
        t.e(dVar, "flag");
        return new ma.a(new a0(la.g.class, "flags", "getFlags$kotlin_metadata()I", 0) { // from class: ma.c.a
            @Override // m9.a0, t9.m
            public Object get(Object obj) {
                return Integer.valueOf(((la.g) obj).i());
            }

            @Override // m9.a0, t9.i
            public void t(Object obj, Object obj2) {
                ((la.g) obj).s(((Number) obj2).intValue());
            }
        }, dVar);
    }

    public static final ma.a b(ma.d dVar) {
        t.e(dVar, "flag");
        return new ma.a(new a0(la.j.class, "flags", "getFlags$kotlin_metadata()I", 0) { // from class: ma.c.b
            @Override // m9.a0, t9.m
            public Object get(Object obj) {
                return Integer.valueOf(((j) obj).c());
            }

            @Override // m9.a0, t9.i
            public void t(Object obj, Object obj2) {
                ((j) obj).f(((Number) obj2).intValue());
            }
        }, dVar);
    }

    public static final ma.a c(ma.d dVar) {
        t.e(dVar, "flag");
        return new ma.a(new a0(la.s.class, "flags", "getFlags$kotlin_metadata()I", 0) { // from class: ma.c.c
            @Override // m9.a0, t9.m
            public Object get(Object obj) {
                return Integer.valueOf(((s) obj).e());
            }

            @Override // m9.a0, t9.i
            public void t(Object obj, Object obj2) {
                ((s) obj).j(((Number) obj2).intValue());
            }
        }, dVar);
    }

    public static final ma.b d(i iVar) {
        t.e(iVar, "flags");
        db.b.d dVar = db.b.f9428q;
        t.d(dVar, "MEMBER_KIND");
        f9.a aVarF = f0.f();
        f9.a aVarF2 = f0.f();
        ArrayList arrayList = new ArrayList(u.w(aVarF2, 10));
        Iterator<f0> it = aVarF2.iterator();
        while (it.hasNext()) {
            arrayList.add(((f0) it.next()).g());
        }
        return new ma.b(iVar, dVar, aVarF, arrayList);
    }

    public static final ma.b e(i iVar) {
        t.e(iVar, "flags");
        db.b.d dVar = db.b.f9416e;
        t.d(dVar, "MODALITY");
        f9.a aVarF = g0.f();
        f9.a aVarF2 = g0.f();
        ArrayList arrayList = new ArrayList(u.w(aVarF2, 10));
        Iterator<g0> it = aVarF2.iterator();
        while (it.hasNext()) {
            arrayList.add(((g0) it.next()).g());
        }
        return new ma.b(iVar, dVar, aVarF, arrayList);
    }

    public static final ma.a f(ma.d dVar) {
        t.e(dVar, "flag");
        return new ma.a(new a0(la.u.class, "flags", "getFlags$kotlin_metadata()I", 0) { // from class: ma.c.d
            @Override // m9.a0, t9.m
            public Object get(Object obj) {
                return Integer.valueOf(((la.u) obj).b());
            }

            @Override // m9.a0, t9.i
            public void t(Object obj, Object obj2) {
                ((la.u) obj).c(((Number) obj2).intValue());
            }
        }, dVar);
    }

    public static final ma.a g(ma.d dVar) {
        t.e(dVar, "flag");
        return new ma.a(new a0(la.t.class, "flags", "getFlags$kotlin_metadata()I", 0) { // from class: ma.c.e
            @Override // m9.a0, t9.m
            public Object get(Object obj) {
                return Integer.valueOf(((la.t) obj).g());
            }

            @Override // m9.a0, t9.i
            public void t(Object obj, Object obj2) {
                ((la.t) obj).m(((Number) obj2).intValue());
            }
        }, dVar);
    }

    public static final ma.a h(ma.d dVar) {
        t.e(dVar, "flag");
        return new ma.a(new a0(la.w.class, "flags", "getFlags$kotlin_metadata()I", 0) { // from class: ma.c.f
            @Override // m9.a0, t9.m
            public Object get(Object obj) {
                return Integer.valueOf(((w) obj).b());
            }

            @Override // m9.a0, t9.i
            public void t(Object obj, Object obj2) {
                ((w) obj).f(((Number) obj2).intValue());
            }
        }, dVar);
    }

    public static final ma.a i(ma.d dVar) {
        t.e(dVar, "flag");
        return new ma.a(new a0(la.v.class, "flags", "getFlags$kotlin_metadata()I", 0) { // from class: ma.c.g
            @Override // m9.a0, t9.m
            public Object get(Object obj) {
                return Integer.valueOf(((v) obj).d());
            }

            @Override // m9.a0, t9.i
            public void t(Object obj, Object obj2) {
                ((v) obj).g(((Number) obj2).intValue());
            }
        }, dVar);
    }

    public static final ma.a j(ma.d dVar) {
        t.e(dVar, "flag");
        return new ma.a(new a0(la.z.class, "flags", "getFlags$kotlin_metadata()I", 0) { // from class: ma.c.h
            @Override // m9.a0, t9.m
            public Object get(Object obj) {
                return Integer.valueOf(((z) obj).b());
            }

            @Override // m9.a0, t9.i
            public void t(Object obj, Object obj2) {
                ((z) obj).d(((Number) obj2).intValue());
            }
        }, dVar);
    }

    public static final ma.b k(i iVar) {
        t.e(iVar, "flags");
        db.b.d dVar = db.b.f9415d;
        t.d(dVar, "VISIBILITY");
        f9.a aVarF = h0.f();
        f9.a aVarF2 = h0.f();
        ArrayList arrayList = new ArrayList(u.w(aVarF2, 10));
        Iterator<h0> it = aVarF2.iterator();
        while (it.hasNext()) {
            arrayList.add(((h0) it.next()).g());
        }
        return new ma.b(iVar, dVar, aVarF, arrayList);
    }
}
