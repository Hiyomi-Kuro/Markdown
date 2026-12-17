package j1;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class x {
    private static final boolean a(v vVar) {
        return vVar.g() < vVar.f().length() - 1 && Character.isLetter(vVar.f().charAt(vVar.g())) && vVar.f().charAt(vVar.g() + 1) == '(';
    }

    private static final List b(v vVar) throws t {
        boolean z10;
        Integer numValueOf;
        ArrayList arrayList = new ArrayList();
        while (!vVar.c() && !vVar.h(':')) {
            if (vVar.h('*')) {
                v.b(vVar, 0, 1, null);
                z10 = true;
            } else {
                z10 = false;
            }
            Integer numValueOf2 = !vVar.h('@') ? Integer.valueOf(vVar.j("@") + 1) : null;
            v.b(vVar, 0, 1, null);
            int iJ = vVar.j("L,:");
            if (vVar.h('L')) {
                v.b(vVar, 0, 1, null);
                numValueOf = Integer.valueOf(vVar.j(",:"));
            } else {
                numValueOf = null;
            }
            arrayList.add(new p(numValueOf2 != null ? numValueOf2.intValue() : -1, iJ, numValueOf != null ? numValueOf.intValue() : -1, z10));
            if (vVar.h(',')) {
                v.b(vVar, 0, 1, null);
            }
        }
        v.b(vVar, 0, 1, null);
        return arrayList;
    }

    private static final List c(v vVar) throws t {
        String strG;
        vVar.a(2);
        ArrayList arrayList = new ArrayList();
        boolean z10 = false;
        while (!vVar.c() && !vVar.h(')')) {
            if (vVar.h('!')) {
                v.b(vVar, 0, 1, null);
                String strK = vVar.k("!,)");
                if (strK.length() != 0) {
                    int i10 = Integer.parseInt(strK);
                    int i11 = 0;
                    while (i10 > 0) {
                        int size = arrayList.size();
                        int i12 = 0;
                        while (true) {
                            if (i12 >= size) {
                                arrayList.add(new s(i11, null, null, 6, null));
                                i10--;
                                break;
                            }
                            if (((s) arrayList.get(i12)).a() == i11) {
                                i11++;
                                break;
                            }
                            i12++;
                        }
                    }
                } else {
                    z10 = true;
                }
            } else {
                int iJ = vVar.j("!:,)");
                if (vVar.h(':')) {
                    v.b(vVar, 0, 1, null);
                    strG = g(vVar.k("!,)"));
                } else {
                    strG = null;
                }
                if (z10) {
                    int i13 = 0;
                    while (i13 < iJ) {
                        int size2 = arrayList.size();
                        int i14 = 0;
                        while (true) {
                            if (i14 >= size2) {
                                arrayList.add(new s(i13, null, null, 6, null));
                                break;
                            }
                            if (((s) arrayList.get(i14)).a() == i13) {
                                i13++;
                                break;
                            }
                            i14++;
                        }
                    }
                    z10 = false;
                }
                arrayList.add(new s(iJ, null, strG, 2, null));
            }
            if (vVar.h(',')) {
                v.b(vVar, 0, 1, null);
            }
        }
        vVar.e(')');
        v.b(vVar, 0, 1, null);
        return arrayList;
    }

    private static final List d(v vVar) throws t {
        String strG;
        vVar.a(2);
        ArrayList arrayList = new ArrayList();
        while (!vVar.c() && !vVar.h(')')) {
            String strK = vVar.k(":,)");
            if (vVar.h(':')) {
                v.b(vVar, 0, 1, null);
                strG = g(vVar.k(",)"));
            } else {
                strG = null;
            }
            arrayList.add(new s(arrayList.size(), strK, strG));
            if (vVar.h(',')) {
                v.b(vVar, 0, 1, null);
            }
        }
        vVar.e(')');
        v.b(vVar, 0, 1, null);
        return arrayList;
    }

    public static final w e(String str) {
        if (str.length() == 0) {
            return null;
        }
        try {
            return f(str);
        } catch (t e10) {
            f1.x.a(e10.getMessage(), e10);
            return null;
        }
    }

    public static final w f(String str) throws t {
        String strK;
        boolean z10;
        boolean z11;
        v vVar = new v(str);
        String strL = null;
        if (vVar.h('C')) {
            v.b(vVar, 0, 1, null);
            if (vVar.h('C')) {
                v.b(vVar, 0, 1, null);
                z10 = true;
            } else {
                z10 = false;
            }
            if (vVar.h('(')) {
                v.b(vVar, 0, 1, null);
                strK = vVar.k(")");
                vVar.e(')');
                v.b(vVar, 0, 1, null);
            } else {
                strK = null;
            }
            z11 = true;
        } else {
            strK = null;
            z10 = false;
            z11 = false;
        }
        List listL = z8.u.l();
        while (a(vVar)) {
            char cD = vVar.d();
            if (cD == 'N') {
                listL = d(vVar);
            } else if (cD != 'P') {
                vVar.a(2);
                int i10 = 0;
                while (true) {
                    if (i10 <= 0 && vVar.h(')')) {
                        vVar.e(')');
                        v.b(vVar, 0, 1, null);
                        break;
                    }
                    if (vVar.c()) {
                        vVar.m("unexpected end");
                        throw new y8.k();
                    }
                    if (vVar.h('(')) {
                        i10++;
                    } else if (vVar.h(')')) {
                        i10--;
                    }
                    v.b(vVar, 0, 1, null);
                }
            } else {
                listL = c(vVar);
            }
        }
        List listL2 = z8.u.l();
        if (vVar.h(':')) {
            v.b(vVar, 0, 1, null);
        } else {
            listL2 = b(vVar);
        }
        String strK2 = vVar.k("#");
        if (strK2.length() <= 0) {
            strK2 = null;
        }
        if (vVar.h('#')) {
            v.b(vVar, 0, 1, null);
            strL = vVar.l();
        }
        String str2 = strK2;
        return new w(z11, z10, strK, str2, listL, strL, listL2, str);
    }

    private static final String g(String str) {
        return lc.p.K(str, "c#", "androidx.compose.", false, 4, null);
    }
}
