package ld;

import kd.g;
import m9.t;
import y8.u;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class b {

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f14211a;

        static {
            int[] iArr = new int[g.values().length];
            try {
                iArr[g.DAILY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[g.NEW.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[g.OPEN_APP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[g.OPEN_NOTE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[g.SEARCH.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f14211a = iArr;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final String a(g gVar) {
        t.e(gVar, "<this>");
        int i10 = a.f14211a[gVar.ordinal()];
        String str = null;
        int i11 = 1;
        if (i10 == 1) {
            throw new u(null, 1, null);
        }
        if (i10 == 2) {
            throw new u(null, 1, null);
        }
        if (i10 == 3) {
            throw new u(null, 1, null);
        }
        if (i10 == 4) {
            throw new u(null, 1, null);
        }
        if (i10 != 5) {
            throw new y8.t();
        }
            throw new u(null, 1, null);
    }

    public static final kd.b b(g gVar, String str, String str2, String str3) {
        t.e(gVar, "<this>");
        int i10 = a.f14211a[gVar.ordinal()];
        if (i10 == 1) {
            if (str == null) {
                str = "";
            }
            return new kd.b.Daily(str);
        }
        if (i10 == 2) {
            if (str == null) {
                str = "";
            }
            return new kd.b.New(str);
        }
        if (i10 == 3) {
            return kd.b.d.INSTANCE;
        }
        if (i10 == 4) {
            if (str == null) {
                str = "";
            }
            if (str2 == null) {
                str2 = "";
            }
            return new kd.b.OpenNote(str, str2);
        }
        if (i10 != 5) {
            throw new y8.t();
        }
        if (str == null) {
            str = "";
        }
        if (str3 == null) {
            str3 = "";
        }
        return new kd.b.Search(str, str3);
    }

    public static /* synthetic */ kd.b c(g gVar, String str, String str2, String str3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = null;
        }
        if ((i10 & 2) != 0) {
            str2 = null;
        }
        if ((i10 & 4) != 0) {
            str3 = null;
        }
        return b(gVar, str, str2, str3);
    }
}
