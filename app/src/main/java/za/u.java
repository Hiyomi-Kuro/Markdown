package za;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
final class u implements t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final u f24628a = new u();

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f24629a;

        static {
            int[] iArr = new int[z9.l.values().length];
            try {
                iArr[z9.l.BOOLEAN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[z9.l.CHAR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[z9.l.BYTE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[z9.l.SHORT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[z9.l.INT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[z9.l.FLOAT.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[z9.l.LONG.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[z9.l.DOUBLE.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            f24629a = iArr;
        }
    }

    private u() {
    }


    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public s e(s sVar) {
        m9.t.e(sVar, "possiblyPrimitiveType");
        if (!(sVar instanceof s.d)) {
            return sVar;
        }
        s.d dVar = (s.d) sVar;
        if (dVar.i() == null) {
            return sVar;
        }
        String strF = pb.d.c(dVar.i().m()).f();
        m9.t.d(strF, "getInternalName(...)");
        return c(strF);
    }

    @Override // za.t
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public s b(String str) {
        pb.e eVar;
        m9.t.e(str, "representation");
        str.length();
        char cCharAt = str.charAt(0);
        pb.e[] eVarArrValues = pb.e.values();
        int length = eVarArrValues.length;
        int i10 = 0;
        while (true) {
            if (i10 >= length) {
                eVar = null;
                break;
            }
            eVar = eVarArrValues[i10];
            if (eVar.i().charAt(0) == cCharAt) {
                break;
            }
            i10++;
        }
        if (eVar != null) {
            return new s.d(eVar);
        }
        if (cCharAt == 'V') {
            return new s.d(null);
        }
        if (cCharAt == '[') {
            String strSubstring = str.substring(1);
            m9.t.d(strSubstring, "substring(...)");
            return new s.a(b(strSubstring));
        }
        if (cCharAt == 'L') {
            lc.p.V(str, ';', false, 2, null);
        }
        String strSubstring2 = str.substring(1, str.length() - 1);
        m9.t.d(strSubstring2, "substring(...)");
        return new s.c(strSubstring2);
    }

    @Override // za.t
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public s.c c(String str) {
        m9.t.e(str, "internalName");
        return new s.c(str);
    }

    @Override // za.t
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public s d(z9.l lVar) {
        m9.t.e(lVar, "primitiveType");
        switch (a.f24629a[lVar.ordinal()]) {
            case 1:
                return s.f24616a.a();
            case 2:
                return s.f24616a.c();
            case 3:
                return s.f24616a.b();
            case 4:
                return s.f24616a.h();
            case 5:
                return s.f24616a.f();
            case 6:
                return s.f24616a.e();
            case 7:
                return s.f24616a.g();
            case 8:
                return s.f24616a.d();
            default:
                throw new y8.t();
        }
    }

    @Override // za.t
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public s f() {
        return c("java/lang/Class");
    }


    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public String a(s sVar) {
        String strI;
        m9.t.e(sVar, "type");
        if (sVar instanceof s.a) {
            return '[' + a(((s.a) sVar).i());
        }
        if (sVar instanceof s.d) {
            pb.e eVarI = ((s.d) sVar).i();
            return (eVarI == null || (strI = eVarI.i()) == null) ? "V" : strI;
        }
        if (!(sVar instanceof s.c)) {
            throw new y8.t();
        }
        return 'L' + ((s.c) sVar).i() + ';';
    }


    @Override
    public String a(Object value) {
        return a((s) value);
    }

    @Override
    public Object e(Object value) {
        return e((s) value);
    }
}
