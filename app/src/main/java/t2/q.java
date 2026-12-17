package t2;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class q implements z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e f19249a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f19250b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final y8.o f19251c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final y8.o f19252d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final List f19253e;

    public q(e eVar, __NativeAlias_x2_2a5bd0 x2Var, List list, f3.e eVar2, x2.h.b bVar) {
        this.f19249a = eVar;
        this.f19250b = list;
        y8.s sVar = y8.s.NONE;
        this.f19251c = y8.p.b(sVar, new l9.a() { // from class: t2.o
            @Override // l9.a
            public final Object b() {
                return Float.valueOf(q.k(q.this));
            }
        });
        this.f19252d = y8.p.b(sVar, new l9.a() { // from class: t2.p
            @Override // l9.a
            public final Object b() {
                return Float.valueOf(q.j(q.this));
            }
        });
        c0 c0VarL = x2Var.L();
        List listK = g.k(eVar, c0VarL);
        ArrayList arrayList = new ArrayList(listK.size());
        int size = listK.size();
        for (int i10 = 0; i10 < size; i10++) {
            e.d dVar = (e.d) listK.get(i10);
            e eVarL = g.l(eVar, dVar.h(), dVar.f());
            c0 c0VarL2 = l((c0) dVar.g(), c0VarL);
            String strH = eVarL.h();
            __NativeAlias_x2_2a5bd0 x2VarH = x2Var.H(c0VarL2);
            List listB = eVarL.b();
            if (listB == null) {
                listB = z8.u.l();
            }
            arrayList.add(new y(a0.a(strH, x2VarH, listB, eVar2, bVar, r.b(i(), dVar.h(), dVar.f())), dVar.h(), dVar.f()));
        }
        this.f19253e = arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float j(q qVar) {
        Object obj;
        z zVarB;
        List list = qVar.f19253e;
        if (list.isEmpty()) {
            obj = null;
        } else {
            Object obj2 = list.get(0);
            float fD = ((y) obj2).b().d();
            int iN = z8.u.n(list);
            int i10 = 1;
            if (1 <= iN) {
                while (true) {
                    Object obj3 = list.get(i10);
                    float fD2 = ((y) obj3).b().d();
                    if (Float.compare(fD, fD2) < 0) {
                        obj2 = obj3;
                        fD = fD2;
                    }
                    if (i10 == iN) {
                        break;
                    }
                    i10++;
                }
            }
            obj = obj2;
        }
        y yVar = (y) obj;
        if (yVar == null || (zVarB = yVar.b()) == null) {
            return 0.0f;
        }
        return zVarB.d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float k(q qVar) {
        Object obj;
        z zVarB;
        List list = qVar.f19253e;
        if (list.isEmpty()) {
            obj = null;
        } else {
            Object obj2 = list.get(0);
            float fB = ((y) obj2).b().b();
            int iN = z8.u.n(list);
            int i10 = 1;
            if (1 <= iN) {
                while (true) {
                    Object obj3 = list.get(i10);
                    float fB2 = ((y) obj3).b().b();
                    if (Float.compare(fB, fB2) < 0) {
                        obj2 = obj3;
                        fB = fB2;
                    }
                    if (i10 == iN) {
                        break;
                    }
                    i10++;
                }
            }
            obj = obj2;
        }
        y yVar = (y) obj;
        if (yVar == null || (zVarB = yVar.b()) == null) {
            return 0.0f;
        }
        return zVarB.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final c0 l(c0 c0Var, c0 c0Var2) {
        return !e3.l.j(c0Var.i(), e3.l.f9630b.f()) ? c0Var : c0.b(c0Var, 0, c0Var2.i(), 0L, null, null, null, 0, 0, null, 509, null);
    }

    @Override // t2.z
    public boolean a() {
        List list = this.f19253e;
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (((y) list.get(i10)).b().a()) {
                return true;
            }
        }
        return false;
    }

    @Override // t2.z
    public float b() {
        return ((Number) this.f19251c.getValue()).floatValue();
    }

    @Override // t2.z
    public float d() {
        return ((Number) this.f19252d.getValue()).floatValue();
    }

    public final e g() {
        return this.f19249a;
    }

    public final List h() {
        return this.f19253e;
    }

    public final List i() {
        return this.f19250b;
    }
}
