package ma;

import java.util.ArrayList;
import java.util.List;
import kotlin.UInt;
import m9.t;
import y8.c0;
import y8.d0;
import y8.f0;
import y8.h0;
import y8.k0;
import y8.v;
import z8.p0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class f {

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f14461a;

        static {
            int[] iArr = new int[bb.b.C0104b.c.EnumC0107c.values().length];
            try {
                iArr[bb.b.C0104b.c.EnumC0107c.BYTE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[bb.b.C0104b.c.EnumC0107c.SHORT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[bb.b.C0104b.c.EnumC0107c.INT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[bb.b.C0104b.c.EnumC0107c.LONG.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[bb.b.C0104b.c.EnumC0107c.CHAR.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[bb.b.C0104b.c.EnumC0107c.FLOAT.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[bb.b.C0104b.c.EnumC0107c.DOUBLE.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[bb.b.C0104b.c.EnumC0107c.BOOLEAN.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[bb.b.C0104b.c.EnumC0107c.STRING.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[bb.b.C0104b.c.EnumC0107c.CLASS.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[bb.b.C0104b.c.EnumC0107c.ENUM.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[bb.b.C0104b.c.EnumC0107c.ANNOTATION.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[bb.b.C0104b.c.EnumC0107c.ARRAY.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            f14461a = iArr;
        }
    }

    public static final String a(db.d dVar, int i10) {
        t.e(dVar, "<this>");
        String strA = dVar.a(i10);
        if (!dVar.b(i10)) {
            return strA;
        }
        return '.' + strA;
    }

    public static final la.e b(bb.b bVar, db.d dVar) {
        t.e(bVar, "<this>");
        t.e(dVar, "strings");
        String strA = a(dVar, bVar.A());
        List<bb.b.C0104b> listY = bVar.y();
        t.d(listY, "getArgumentList(...)");
        ArrayList arrayList = new ArrayList();
        for (bb.b.C0104b c0104b : listY) {
            bb.b.C0104b.c cVarX = c0104b.x();
            t.d(cVarX, "getValue(...)");
            la.f fVarC = c(cVarX, dVar);
            v vVarA = fVarC != null ? c0.a(dVar.getString(c0104b.w()), fVarC) : null;
            if (vVarA != null) {
                arrayList.add(vVarA);
            }
        }
        return new la.e(strA, p0.r(arrayList));
    }

    public static final la.f c(bb.b.C0104b.c cVar, db.d dVar) {
        t.e(cVar, "<this>");
        t.e(dVar, "strings");
        if (db.b.S.d(cVar.O()).booleanValue()) {
            bb.b.C0104b.c.EnumC0107c enumC0107cS = cVar.S();
            int i10 = enumC0107cS != null ? a.f14461a[enumC0107cS.ordinal()] : -1;
            if (i10 == 1) {
                return new la.f.p(d0.f((byte) cVar.Q()), null);
            }
            if (i10 == 2) {
                return new la.f.s(k0.f((short) cVar.Q()), null);
            }
            if (i10 == 3) {
                return new la.f.q(f0.f((int) cVar.Q()), null);
            }
            if (i10 == 4) {
                return new la.f.r(h0.f(cVar.Q()), null);
            }
            throw new IllegalStateException(("Cannot read value of unsigned type: " + cVar.S()).toString());
        }
        bb.b.C0104b.c.EnumC0107c enumC0107cS2 = cVar.S();
        switch (enumC0107cS2 != null ? a.f14461a[enumC0107cS2.ordinal()] : -1) {
            case UInt.MAX_VALUE /* -1 */:
                return null;
            case 0:
            default:
                throw new y8.t();
            case 1:
                return new la.f.e((byte) cVar.Q());
            case 2:
                return new la.f.n((short) cVar.Q());
            case 3:
                return new la.f.j((int) cVar.Q());
            case 4:
                return new la.f.m(cVar.Q());
            case 5:
                return new la.f.C0261f((char) cVar.Q());
            case 6:
                return new la.f.i(cVar.P());
            case 7:
                return new la.f.g(cVar.M());
            case 8:
                return new la.f.d(cVar.Q() != 0);
            case d5.g.HASACTION_FIELD_NUMBER /* 9 */:
                return new la.f.o(dVar.getString(cVar.R()));
            case d5.g.HAS_IMAGE_DESCRIPTION_FIELD_NUMBER /* 10 */:
                String strA = a(dVar, cVar.K());
                return cVar.G() == 0 ? new la.f.k(strA) : new la.f.b(strA, cVar.G());
            case d5.g.HAS_IMAGE_COLOR_FILTER_FIELD_NUMBER /* 11 */:
                return new la.f.h(a(dVar, cVar.K()), dVar.getString(cVar.N()));
            case 12:
                bb.b bVarF = cVar.F();
                t.d(bVarF, "getAnnotation(...)");
                return new la.f.a(b(bVarF, dVar));
            case 13:
                List<bb.b.C0104b.c> listJ = cVar.J();
                t.d(listJ, "getArrayElementList(...)");
                ArrayList arrayList = new ArrayList();
                for (bb.b.C0104b.c cVar2 : listJ) {
                    t.b(cVar2);
                    la.f fVarC = c(cVar2, dVar);
                    if (fVarC != null) {
                        arrayList.add(fVarC);
                    }
                }
                return new la.f.c(arrayList);
        }
    }
}
