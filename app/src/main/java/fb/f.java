package fb;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.text.Typography;
import lc.p;
import m9.k;
import m9.t;
import z8.l0;
import z8.p0;
import z8.u;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class f implements db.d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f10512d = new a(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f10513e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final List f10514f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Map f10515g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String[] f10516a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Set f10517b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List f10518c;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f10519a;

        static {
            int[] iArr = new int[eb.a.e.c.EnumC0167c.values().length];
            try {
                iArr[eb.a.e.c.EnumC0167c.NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[eb.a.e.c.EnumC0167c.INTERNAL_TO_CLASS_ID.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[eb.a.e.c.EnumC0167c.DESC_TO_CLASS_ID.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f10519a = iArr;
        }
    }

    static {
        String strK0 = u.k0(u.o('k', 'o', 't', 'l', 'i', 'n'), "", null, null, 0, null, null, 62, null);
        f10513e = strK0;
        List listO = u.o(strK0 + "/Any", strK0 + "/Nothing", strK0 + "/Unit", strK0 + "/Throwable", strK0 + "/Number", strK0 + "/Byte", strK0 + "/Double", strK0 + "/Float", strK0 + "/Int", strK0 + "/Long", strK0 + "/Short", strK0 + "/Boolean", strK0 + "/Char", strK0 + "/CharSequence", strK0 + "/String", strK0 + "/Comparable", strK0 + "/Enum", strK0 + "/Array", strK0 + "/ByteArray", strK0 + "/DoubleArray", strK0 + "/FloatArray", strK0 + "/IntArray", strK0 + "/LongArray", strK0 + "/ShortArray", strK0 + "/BooleanArray", strK0 + "/CharArray", strK0 + "/Cloneable", strK0 + "/Annotation", strK0 + "/collections/Iterable", strK0 + "/collections/MutableIterable", strK0 + "/collections/Collection", strK0 + "/collections/MutableCollection", strK0 + "/collections/List", strK0 + "/collections/MutableList", strK0 + "/collections/Set", strK0 + "/collections/MutableSet", strK0 + "/collections/Map", strK0 + "/collections/MutableMap", strK0 + "/collections/Map.Entry", strK0 + "/collections/MutableMap.MutableEntry", strK0 + "/collections/Iterator", strK0 + "/collections/MutableIterator", strK0 + "/collections/ListIterator", strK0 + "/collections/MutableListIterator");
        f10514f = listO;
        Iterable<l0> iterableP0 = u.P0(listO);
        LinkedHashMap linkedHashMap = new LinkedHashMap(s9.g.e(p0.e(u.w(iterableP0, 10)), 16));
        for (l0 l0Var : iterableP0) {
            linkedHashMap.put((String) l0Var.d(), Integer.valueOf(l0Var.c()));
        }
        f10515g = linkedHashMap;
    }

    public f(String[] strArr, Set set, List list) {
        t.e(strArr, "strings");
        t.e(set, "localNameIndices");
        t.e(list, "records");
        this.f10516a = strArr;
        this.f10517b = set;
        this.f10518c = list;
    }

    @Override // db.d
    public String a(int i10) {
        return getString(i10);
    }

    @Override // db.d
    public boolean b(int i10) {
        return this.f10517b.contains(Integer.valueOf(i10));
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0032  */
    @Override // db.d
    public String getString(int i10) {
        String strSubstring;
        eb.a.e.c cVar = (eb.a.e.c) this.f10518c.get(i10);
        if (cVar.P()) {
            strSubstring = cVar.I();
        } else if (cVar.N()) {
            List list = f10514f;
            int size = list.size();
            int iE = cVar.E();
            if (iE < 0 || iE >= size) {
                strSubstring = this.f10516a[i10];
            } else {
                strSubstring = (String) list.get(cVar.E());
            }
        } else {
            strSubstring = this.f10516a[i10];
        }
        if (cVar.K() >= 2) {
            List listL = cVar.L();
            t.b(listL);
            Integer num = (Integer) listL.get(0);
            Integer num2 = (Integer) listL.get(1);
            if (num.intValue() >= 0 && num.intValue() <= num2.intValue() && num2.intValue() <= strSubstring.length()) {
                t.b(strSubstring);
                t.b(num);
                int iIntValue = num.intValue();
                t.b(num2);
                strSubstring = strSubstring.substring(iIntValue, num2.intValue());
                t.d(strSubstring, "substring(...)");
            }
        }
        String strH = strSubstring;
        if (cVar.G() >= 2) {
            List listH = cVar.H();
            t.b(listH);
            Integer num3 = (Integer) listH.get(0);
            Integer num4 = (Integer) listH.get(1);
            t.b(strH);
            strH = p.H(strH, (char) num3.intValue(), (char) num4.intValue(), false, 4, null);
        }
        String strH2 = strH;
        eb.a.e.c.EnumC0167c enumC0167cD = cVar.D();
        if (enumC0167cD == null) {
            enumC0167cD = eb.a.e.c.EnumC0167c.NONE;
        }
        int i11 = b.f10519a[enumC0167cD.ordinal()];
        if (i11 != 1) {
            if (i11 == 2) {
                t.b(strH2);
                strH2 = p.H(strH2, Typography.dollar, '.', false, 4, null);
            } else {
                if (i11 != 3) {
                    throw new y8.t();
                }
                if (strH2.length() >= 2) {
                    t.b(strH2);
                    strH2 = strH2.substring(1, strH2.length() - 1);
                    t.d(strH2, "substring(...)");
                }
                String str = strH2;
                t.b(str);
                strH2 = p.H(str, Typography.dollar, '.', false, 4, null);
            }
        }
        t.b(strH2);
        return strH2;
    }
}
