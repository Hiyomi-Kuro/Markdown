package t2;

import r1.t3;
import r1.u3;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class k2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final long f19223a = f3.y.f(14);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final long f19224b = f3.y.f(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final long f19225c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final long f19226d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final e3.q f19227e;

    static {
        r1.o1.a aVar = r1.o1.f17182b;
        f19225c = aVar.d();
        long jA = aVar.a();
        f19226d = jA;
        f19227e = e3.q.f9640a.b(jA);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0183  */
    /* JADX WARN: Code duplicated, block: B:102:0x0187  */
    /* JADX WARN: Code duplicated, block: B:105:0x0193  */
    /* JADX WARN: Code duplicated, block: B:106:0x0198  */
    /* JADX WARN: Code duplicated, block: B:108:0x019c  */
    /* JADX WARN: Code duplicated, block: B:110:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:112:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:113:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:117:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:119:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:11:0x003a A[PHI: r11
  0x003a: PHI (r11v7 long) = 
  (r11v1 long)
  (r11v1 long)
  (r11v1 long)
  (r11v1 long)
  (r11v1 long)
  (r11v1 long)
  (r11v1 long)
  (r11v1 long)
  (r11v1 long)
  (r11v1 long)
  (r11v1 long)
  (r11v8 long)
 binds: [B:41:0x00ab, B:53:0x00dd, B:50:0x00d1, B:47:0x00c5, B:44:0x00b9, B:39:0x009d, B:34:0x008e, B:28:0x0076, B:25:0x006e, B:22:0x0062, B:19:0x0056, B:9:0x0037] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:121:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:124:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:125:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:83:0x013e  */
    /* JADX WARN: Code duplicated, block: B:84:0x0147  */
    /* JADX WARN: Code duplicated, block: B:87:0x0157  */
    /* JADX WARN: Code duplicated, block: B:88:0x015c  */
    /* JADX WARN: Code duplicated, block: B:91:0x0166  */
    /* JADX WARN: Code duplicated, block: B:93:0x016c  */
    /* JADX WARN: Code duplicated, block: B:94:0x0171  */
    /* JADX WARN: Code duplicated, block: B:96:0x0175  */
    /* JADX WARN: Code duplicated, block: B:97:0x017a  */
    /* JADX WARN: Code duplicated, block: B:99:0x017e  */
    public static final i2 b(i2 i2Var, long j10, r1.d1 d1Var, float f10, long j11, x2.s sVar, x2.q qVar, x2.r rVar, x2.h hVar, String str, long j12, e3.a aVar, e3.r rVar2, a3.i iVar, long j13, e3.k kVar, t3 t3Var, g0 g0Var, t1.h hVar2) {
        long jK;
        e3.r rVarU = rVar2;
        long jD = j13;
        t1.h hVar3 = hVar2;
        e3.q qVarB;
        x2.h hVarI;
        x2.s sVarN;
        x2.q qVarL;
        x2.r rVarM;
        long jO;
        a3.i iVarP;
        t1.h hVarH;
        String strJ = str;
        e3.a aVarE = aVar;
        e3.k kVarS = kVar;
        t3 t3VarR = t3Var;
        if (!(f3.x.f(j11) == 0)) {
            jK = j11;
            if (!f3.x.e(jK, i2Var.k())) {
                rVarU = rVar2;
                jD = j13;
                hVar3 = hVar2;
            }
            if (d1Var != null) {
                qVarB = e3.q.f9640a.a(d1Var, f10);
            } else {
                qVarB = e3.q.f9640a.b(j10);
            }
            e3.q qVarC = i2Var.t().c(qVarB);
            if (hVar == null) {
                hVarI = i2Var.i();
            } else {
                hVarI = hVar;
            }
            if (f3.x.f(jK) == 0) {
                jK = i2Var.k();
            }
            if (sVar == null) {
                sVarN = i2Var.n();
            } else {
                sVarN = sVar;
            }
            if (qVar == null) {
                qVarL = i2Var.l();
            } else {
                qVarL = qVar;
            }
            if (rVar == null) {
                rVarM = i2Var.m();
            } else {
                rVarM = rVar;
            }
            if (strJ == null) {
                strJ = i2Var.j();
            }
            if (f3.x.f(j12) == 0) {
                jO = i2Var.o();
            } else {
                jO = j12;
            }
            if (aVarE == null) {
                aVarE = i2Var.e();
            }
            if (rVarU == null) {
                rVarU = i2Var.u();
            }
            if (iVar == null) {
                iVarP = i2Var.p();
            } else {
                iVarP = iVar;
            }
            if (jD == 16) {
                jD = i2Var.d();
            }
            if (kVarS == null) {
                kVarS = i2Var.s();
            }
            if (t3VarR == null) {
                t3VarR = i2Var.r();
            }
            t3 t3Var2 = t3VarR;
            g0 g0VarG = g(i2Var, g0Var);
            if (hVar3 == null) {
                hVarH = i2Var.h();
            } else {
                hVarH = hVar3;
            }
            return new i2(qVarC, jK, sVarN, qVarL, rVarM, hVarI, strJ, jO, aVarE, rVarU, iVarP, jD, kVarS, t3Var2, g0VarG, hVarH, (m9.k) null);
        }
        jK = j11;
        if ((d1Var != null || j10 == 16 || r1.o1.m(j10, i2Var.t().a())) && ((qVar == null || m9.t.a(qVar, i2Var.l())) && ((sVar == null || m9.t.a(sVar, i2Var.n())) && (hVar == null || hVar == i2Var.i())))) {
            if ((f3.x.f(j12) == 0) || f3.x.e(j12, i2Var.o())) {
                if ((kVarS == null || m9.t.a(kVarS, i2Var.s())) && m9.t.a(d1Var, i2Var.t().d()) && ((d1Var == null || f10 == i2Var.t().f()) && ((rVar == null || m9.t.a(rVar, i2Var.m())) && ((strJ == null || m9.t.a(strJ, i2Var.j())) && (aVarE == null || m9.t.a(aVarE, i2Var.e())))))) {
                    if (rVar2 != null) {
                        rVarU = rVar2;
                        if (m9.t.a(rVarU, i2Var.u())) {
                        }
                    } else {
                        rVarU = rVar2;
                    }
                    if (iVar == null || m9.t.a(iVar, i2Var.p())) {
                        if (j13 != 16) {
                            jD = j13;
                            if (r1.o1.m(jD, i2Var.d())) {
                            }
                        } else {
                            jD = j13;
                        }
                        if ((t3VarR == null || m9.t.a(t3VarR, i2Var.r())) && (g0Var == null || m9.t.a(g0Var, i2Var.q()))) {
                            hVar3 = hVar2;
                            if (hVar3 == null || m9.t.a(hVar3, i2Var.h())) {
                                return i2Var;
                            }
                        }
                    }
                    hVar3 = hVar2;
                } else {
                    rVarU = rVar2;
                }
                jD = j13;
                hVar3 = hVar2;
            } else {
                rVarU = rVar2;
                jD = j13;
                hVar3 = hVar2;
            }
        } else {
            rVarU = rVar2;
            jD = j13;
            hVar3 = hVar2;
        }
        if (d1Var != null) {
            qVarB = e3.q.f9640a.a(d1Var, f10);
        } else {
            qVarB = e3.q.f9640a.b(j10);
        }
        e3.q qVarC2 = i2Var.t().c(qVarB);
        if (hVar == null) {
            hVarI = i2Var.i();
        } else {
            hVarI = hVar;
        }
        if (f3.x.f(jK) == 0) {
            jK = i2Var.k();
        }
        if (sVar == null) {
            sVarN = i2Var.n();
        } else {
            sVarN = sVar;
        }
        if (qVar == null) {
            qVarL = i2Var.l();
        } else {
            qVarL = qVar;
        }
        if (rVar == null) {
            rVarM = i2Var.m();
        } else {
            rVarM = rVar;
        }
        if (strJ == null) {
            strJ = i2Var.j();
        }
        if (f3.x.f(j12) == 0) {
            jO = i2Var.o();
        } else {
            jO = j12;
        }
        if (aVarE == null) {
            aVarE = i2Var.e();
        }
        if (rVarU == null) {
            rVarU = i2Var.u();
        }
        if (iVar == null) {
            iVarP = i2Var.p();
        } else {
            iVarP = iVar;
        }
        if (jD == 16) {
            jD = i2Var.d();
        }
        if (kVarS == null) {
            kVarS = i2Var.s();
        }
        if (t3VarR == null) {
            t3VarR = i2Var.r();
        }
        t3 t3Var3 = t3VarR;
        g0 g0VarG2 = g(i2Var, g0Var);
        if (hVar3 == null) {
            hVarH = i2Var.h();
        } else {
            hVarH = hVar3;
        }
        return new i2(qVarC2, jK, sVarN, qVarL, rVarM, hVarI, strJ, jO, aVarE, rVarU, iVarP, jD, kVarS, t3Var3, g0VarG2, hVarH, (m9.k) null);
    }

    public static final i2 c(i2 i2Var, i2 i2Var2, float f10) {
        e3.q qVarB = e3.m.b(i2Var.t(), i2Var2.t(), f10);
        x2.h hVar = (x2.h) d(i2Var.i(), i2Var2.i(), f10);
        long jF = f(i2Var.k(), i2Var2.k(), f10);
        x2.s sVarN = i2Var.n();
        if (sVarN == null) {
            sVarN = x2.s.f23076q.c();
        }
        x2.s sVarN2 = i2Var2.n();
        if (sVarN2 == null) {
            sVarN2 = x2.s.f23076q.c();
        }
        x2.s sVarA = x2.v.a(sVarN, sVarN2, f10);
        x2.q qVar = (x2.q) d(i2Var.l(), i2Var2.l(), f10);
        x2.r rVar = (x2.r) d(i2Var.m(), i2Var2.m(), f10);
        String str = (String) d(i2Var.j(), i2Var2.j(), f10);
        long jF2 = f(i2Var.o(), i2Var2.o(), f10);
        e3.a aVarE = i2Var.e();
        float fH = aVarE != null ? aVarE.h() : e3.a.c(0.0f);
        e3.a aVarE2 = i2Var2.e();
        float fA = e3.b.a(fH, aVarE2 != null ? aVarE2.h() : e3.a.c(0.0f), f10);
        e3.r rVarU = i2Var.u();
        if (rVarU == null) {
            rVarU = e3.r.f9643c.a();
        }
        e3.r rVarU2 = i2Var2.u();
        if (rVarU2 == null) {
            rVarU2 = e3.r.f9643c.a();
        }
        e3.r rVarA = e3.s.a(rVarU, rVarU2, f10);
        a3.i iVar = (a3.i) d(i2Var.p(), i2Var2.p(), f10);
        long jH = r1.p1.h(i2Var.d(), i2Var2.d(), f10);
        e3.k kVar = (e3.k) d(i2Var.s(), i2Var2.s(), f10);
        t3 t3VarR = i2Var.r();
        if (t3VarR == null) {
            t3VarR = new t3(0L, 0L, 0.0f, 7, null);
        }
        t3 t3VarR2 = i2Var2.r();
        if (t3VarR2 == null) {
            t3VarR2 = new t3(0L, 0L, 0.0f, 7, null);
        }
        return new i2(qVarB, jF, sVarA, qVar, rVar, hVar, str, jF2, e3.a.b(fA), rVarA, iVar, jH, kVar, u3.a(t3VarR, t3VarR2, f10), e(i2Var.q(), i2Var2.q(), f10), (t1.h) d(i2Var.h(), i2Var2.h(), f10), (m9.k) null);
    }

    public static final Object d(Object obj, Object obj2, float f10) {
        return ((double) f10) < 0.5d ? obj : obj2;
    }

    private static final g0 e(g0 g0Var, g0 g0Var2, float f10) {
        if (g0Var == null && g0Var2 == null) {
            return null;
        }
        if (g0Var == null) {
            g0Var = g0.f19182a.a();
        }
        if (g0Var2 == null) {
            g0Var2 = g0.f19182a.a();
        }
        return d.c(g0Var, g0Var2, f10);
    }

    public static final long f(long j10, long j11, float f10) {
        return (f3.x.f(j10) == 0 || f3.x.f(j11) == 0) ? ((f3.x) d(f3.x.b(j10), f3.x.b(j11), f10)).l() : f3.y.g(j10, j11, f10);
    }

    private static final g0 g(i2 i2Var, g0 g0Var) {
        if (i2Var.q() == null) {
            return g0Var;
        }
        return g0Var == null ? i2Var.q() : i2Var.q().b(g0Var);
    }

    public static final i2 h(i2 i2Var) {
        e3.q qVarB = i2Var.t().b(new l9.a() { // from class: t2.j2
            @Override // l9.a
            public final Object b() {
                return k2.i();
            }
        });
        long jK = f3.x.f(i2Var.k()) == 0 ? f19223a : i2Var.k();
        x2.s sVarN = i2Var.n();
        if (sVarN == null) {
            sVarN = x2.s.f23076q.c();
        }
        x2.s sVar = sVarN;
        x2.q qVarL = i2Var.l();
        x2.q qVarC = x2.q.c(qVarL != null ? qVarL.i() : x2.q.f23066b.b());
        x2.r rVarM = i2Var.m();
        x2.r rVarE = x2.r.e(rVarM != null ? rVarM.k() : x2.r.f23070b.a());
        x2.h hVarI = i2Var.i();
        if (hVarI == null) {
            hVarI = x2.h.f23031b.a();
        }
        x2.h hVar = hVarI;
        String strJ = i2Var.j();
        if (strJ == null) {
            strJ = "";
        }
        String str = strJ;
        long jO = f3.x.f(i2Var.o()) == 0 ? f19224b : i2Var.o();
        e3.a aVarE = i2Var.e();
        e3.a aVarB = e3.a.b(aVarE != null ? aVarE.h() : e3.a.f9557b.a());
        e3.r rVarU = i2Var.u();
        if (rVarU == null) {
            rVarU = e3.r.f9643c.a();
        }
        e3.r rVar = rVarU;
        a3.i iVarP = i2Var.p();
        if (iVarP == null) {
            iVarP = a3.i.f23r.a();
        }
        a3.i iVar = iVarP;
        long jD = i2Var.d();
        if (jD == 16) {
            jD = f19225c;
        }
        long j10 = jD;
        e3.k kVarS = i2Var.s();
        if (kVarS == null) {
            kVarS = e3.k.f9625b.c();
        }
        e3.k kVar = kVarS;
        t3 t3VarR = i2Var.r();
        if (t3VarR == null) {
            t3VarR = t3.f17214d.a();
        }
        t3 t3Var = t3VarR;
        g0 g0VarQ = i2Var.q();
        t1.h hVarH = i2Var.h();
        if (hVarH == null) {
            hVarH = t1.l.f19099a;
        }
        return new i2(qVarB, jK, sVar, qVarC, rVarE, hVar, str, jO, aVarB, rVar, iVar, j10, kVar, t3Var, g0VarQ, hVarH, (m9.k) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final e3.q i() {
        return f19227e;
    }
}
