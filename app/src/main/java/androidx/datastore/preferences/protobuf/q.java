package androidx.datastore.preferences.protobuf;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class q {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final q f4109d = new q(true);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c1 f4110a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f4111b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f4112c;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f4113a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f4114b;

        static {
            int[] iArr = new int[l1.b.values().length];
            f4114b = iArr;
            try {
                iArr[l1.b.DOUBLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f4114b[l1.b.FLOAT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f4114b[l1.b.INT64.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f4114b[l1.b.UINT64.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f4114b[l1.b.INT32.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f4114b[l1.b.FIXED64.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f4114b[l1.b.FIXED32.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f4114b[l1.b.BOOL.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f4114b[l1.b.GROUP.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f4114b[l1.b.MESSAGE.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f4114b[l1.b.STRING.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f4114b[l1.b.BYTES.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f4114b[l1.b.UINT32.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f4114b[l1.b.SFIXED32.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f4114b[l1.b.SFIXED64.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f4114b[l1.b.SINT32.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f4114b[l1.b.SINT64.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f4114b[l1.b.ENUM.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            int[] iArr2 = new int[l1.c.values().length];
            f4113a = iArr2;
            try {
                iArr2[l1.c.INT.ordinal()] = 1;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                f4113a[l1.c.LONG.ordinal()] = 2;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                f4113a[l1.c.FLOAT.ordinal()] = 3;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                f4113a[l1.c.DOUBLE.ordinal()] = 4;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                f4113a[l1.c.BOOLEAN.ordinal()] = 5;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                f4113a[l1.c.STRING.ordinal()] = 6;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                f4113a[l1.c.BYTE_STRING.ordinal()] = 7;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                f4113a[l1.c.ENUM.ordinal()] = 8;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                f4113a[l1.c.MESSAGE.ordinal()] = 9;
            } catch (NoSuchFieldError unused27) {
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public interface b extends Comparable {
        int b();

        boolean c();

        l1.b d();

        boolean e();
    }

    private q() {
        this.f4110a = c1.r();
    }

    static int b(l1.b bVar, int i10, Object obj) {
        int iO = i.O(i10);
        if (bVar == l1.b.GROUP) {
            iO *= 2;
        }
        return iO + c(bVar, obj);
    }

    static int c(l1.b bVar, Object obj) {
        switch (a.f4114b[bVar.ordinal()]) {
            case 1:
                return i.i(((Double) obj).doubleValue());
            case 2:
                return i.q(((Float) obj).floatValue());
            case 3:
                return i.x(((Long) obj).longValue());
            case 4:
                return i.S(((Long) obj).longValue());
            case 5:
                return i.v(((Integer) obj).intValue());
            case 6:
                return i.o(((Long) obj).longValue());
            case 7:
                return i.m(((Integer) obj).intValue());
            case 8:
                return i.d(((Boolean) obj).booleanValue());
            case d5.g.HASACTION_FIELD_NUMBER /* 9 */:
                return i.s((k0) obj);
            case d5.g.HAS_IMAGE_DESCRIPTION_FIELD_NUMBER /* 10 */:
                return i.A((k0) obj);
            case d5.g.HAS_IMAGE_COLOR_FILTER_FIELD_NUMBER /* 11 */:
                return obj instanceof f ? i.g((f) obj) : i.N((String) obj);
            case 12:
                return obj instanceof f ? i.g((f) obj) : i.e((byte[]) obj);
            case 13:
                return i.Q(((Integer) obj).intValue());
            case 14:
                return i.F(((Integer) obj).intValue());
            case 15:
                return i.H(((Long) obj).longValue());
            case 16:
                return i.J(((Integer) obj).intValue());
            case 17:
                return i.L(((Long) obj).longValue());
            case 18:
                return i.k(((Integer) obj).intValue());
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
    }

    public static int d(b bVar, Object obj) {
        l1.b bVarD = bVar.d();
        int iB = bVar.b();
        if (!bVar.c()) {
            return b(bVarD, iB, obj);
        }
        List list = (List) obj;
        int size = list.size();
        int i10 = 0;
        if (!bVar.e()) {
            int iB2 = 0;
            while (i10 < size) {
                iB2 += b(bVarD, iB, list.get(i10));
                i10++;
            }
            return iB2;
        }
        if (list.isEmpty()) {
            return 0;
        }
        int iC = 0;
        while (i10 < size) {
            iC += c(bVarD, list.get(i10));
            i10++;
        }
        return i.O(iB) + iC + i.Q(iC);
    }

    private int g(Map.Entry entry) {
        androidx.appcompat.app.g0.a(entry.getKey());
        entry.getValue();
        throw null;
    }

    static int i(l1.b bVar, boolean z10) {
        if (z10) {
            return 2;
        }
        return bVar.f();
    }

    private static boolean l(Map.Entry entry) {
        androidx.appcompat.app.g0.a(entry.getKey());
        throw null;
    }

    private static boolean m(l1.b bVar, Object obj) {
        u.a(obj);
        switch (a.f4113a[bVar.a().ordinal()]) {
            case 1:
                return obj instanceof Integer;
            case 2:
                return obj instanceof Long;
            case 3:
                return obj instanceof Float;
            case 4:
                return obj instanceof Double;
            case 5:
                return obj instanceof Boolean;
            case 6:
                return obj instanceof String;
            case 7:
                return (obj instanceof f) || (obj instanceof byte[]);
            case 8:
                return obj instanceof Integer;
            case d5.g.HASACTION_FIELD_NUMBER /* 9 */:
                return obj instanceof k0;
            default:
                return false;
        }
    }

    private void q(Map.Entry entry) {
        androidx.appcompat.app.g0.a(entry.getKey());
        entry.getValue();
        throw null;
    }

    public static q r() {
        return new q();
    }

    private void t(b bVar, Object obj) {
        if (!m(bVar.d(), obj)) {
            throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(bVar.b()), bVar.d().a(), obj.getClass().getName()));
        }
    }

    static void u(i iVar, l1.b bVar, int i10, Object obj) throws java.io.IOException {
        if (bVar == l1.b.GROUP) {
            iVar.q0(i10, (k0) obj);
        } else {
            iVar.M0(i10, i(bVar, false));
            v(iVar, bVar, obj);
        }
    }

    static void v(i iVar, l1.b bVar, Object obj) throws java.io.IOException {
        switch (a.f4114b[bVar.ordinal()]) {
            case 1:
                iVar.h0(((Double) obj).doubleValue());
                break;
            case 2:
                iVar.p0(((Float) obj).floatValue());
                break;
            case 3:
                iVar.x0(((Long) obj).longValue());
                break;
            case 4:
                iVar.Q0(((Long) obj).longValue());
                break;
            case 5:
                iVar.v0(((Integer) obj).intValue());
                break;
            case 6:
                iVar.n0(((Long) obj).longValue());
                break;
            case 7:
                iVar.l0(((Integer) obj).intValue());
                break;
            case 8:
                iVar.b0(((Boolean) obj).booleanValue());
                break;
            case d5.g.HASACTION_FIELD_NUMBER /* 9 */:
                iVar.s0((k0) obj);
                break;
            case d5.g.HAS_IMAGE_DESCRIPTION_FIELD_NUMBER /* 10 */:
                iVar.z0((k0) obj);
                break;
            case d5.g.HAS_IMAGE_COLOR_FILTER_FIELD_NUMBER /* 11 */:
                if (!(obj instanceof f)) {
                    iVar.L0((String) obj);
                } else {
                    iVar.f0((f) obj);
                }
                break;
            case 12:
                if (!(obj instanceof f)) {
                    iVar.c0((byte[]) obj);
                } else {
                    iVar.f0((f) obj);
                }
                break;
            case 13:
                iVar.O0(((Integer) obj).intValue());
                break;
            case 14:
                iVar.D0(((Integer) obj).intValue());
                break;
            case 15:
                iVar.F0(((Long) obj).longValue());
                break;
            case 16:
                iVar.H0(((Integer) obj).intValue());
                break;
            case 17:
                iVar.J0(((Long) obj).longValue());
                break;
            case 18:
                iVar.j0(((Integer) obj).intValue());
                break;
        }
    }

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public q clone() {
        q qVarR = r();
        int iK = this.f4110a.k();
        for (int i10 = 0; i10 < iK; i10++) {
            Map.Entry entryJ = this.f4110a.j(i10);
            androidx.appcompat.app.g0.a(entryJ.getKey());
            qVarR.s(null, entryJ.getValue());
        }
        for (Object entryObject : this.f4110a.n()) {
            Map.Entry entry = (Map.Entry) entryObject;
            androidx.appcompat.app.g0.a(entry.getKey());
            qVarR.s(null, entry.getValue());
        }
        qVarR.f4112c = this.f4112c;
        return qVarR;
    }

    Iterator e() {
        if (j()) {
            return Collections.emptyIterator();
        }
        return this.f4112c ? new x(this.f4110a.h().iterator()) : this.f4110a.h().iterator();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof q) {
            return this.f4110a.equals(((q) obj).f4110a);
        }
        return false;
    }

    public int f() {
        int iK = this.f4110a.k();
        int iG = 0;
        for (int i10 = 0; i10 < iK; i10++) {
            iG += g(this.f4110a.j(i10));
        }
        Iterator it = this.f4110a.n().iterator();
        while (it.hasNext()) {
            iG += g((Map.Entry) it.next());
        }
        return iG;
    }

    public int h() {
        int iK = this.f4110a.k();
        int iD = 0;
        for (int i10 = 0; i10 < iK; i10++) {
            Map.Entry entryJ = this.f4110a.j(i10);
            androidx.appcompat.app.g0.a(entryJ.getKey());
            iD += d(null, entryJ.getValue());
        }
        for (Object entryObject : this.f4110a.n()) {
            Map.Entry entry = (Map.Entry) entryObject;
            androidx.appcompat.app.g0.a(entry.getKey());
            iD += d(null, entry.getValue());
        }
        return iD;
    }

    public int hashCode() {
        return this.f4110a.hashCode();
    }

    boolean j() {
        return this.f4110a.isEmpty();
    }

    public boolean k() {
        int iK = this.f4110a.k();
        for (int i10 = 0; i10 < iK; i10++) {
            if (!l(this.f4110a.j(i10))) {
                return false;
            }
        }
        Iterator it = this.f4110a.n().iterator();
        while (it.hasNext()) {
            if (!l((Map.Entry) it.next())) {
                return false;
            }
        }
        return true;
    }

    public Iterator n() {
        if (j()) {
            return Collections.emptyIterator();
        }
        return this.f4112c ? new x(this.f4110a.entrySet().iterator()) : this.f4110a.entrySet().iterator();
    }

    public void o() {
        if (this.f4111b) {
            return;
        }
        int iK = this.f4110a.k();
        for (int i10 = 0; i10 < iK; i10++) {
            Map.Entry entryJ = this.f4110a.j(i10);
            if (entryJ.getValue() instanceof t) {
                ((t) entryJ.getValue()).D();
            }
        }
        this.f4110a.q();
        this.f4111b = true;
    }

    public void p(q qVar) {
        int iK = qVar.f4110a.k();
        for (int i10 = 0; i10 < iK; i10++) {
            q(qVar.f4110a.j(i10));
        }
        Iterator it = qVar.f4110a.n().iterator();
        while (it.hasNext()) {
            q((Map.Entry) it.next());
        }
    }

    public void s(b bVar, Object obj) {
        if (!bVar.c()) {
            t(bVar, obj);
        } else {
            if (!(obj instanceof List)) {
                throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
            }
            ArrayList arrayList = new ArrayList();
            arrayList.addAll((List) obj);
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                t(bVar, it.next());
            }
            obj = arrayList;
        }
        this.f4110a.s(bVar, obj);
    }

    private q(boolean z10) {
        this(c1.r());
        o();
    }

    private q(c1 c1Var) {
        this.f4110a = c1Var;
        o();
    }
}
