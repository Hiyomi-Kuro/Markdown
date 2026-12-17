package kd;

import m9.k;
import m9.t;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public enum g {
    NEW,
    DAILY,
    OPEN_NOTE,
    OPEN_APP,
    SEARCH;


    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final /* synthetic */ f9.a f13525w = f9.b.a(a());

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final a f13518p = new a(null);

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        public final g a(String str) {
            t.e(str, "string");
            switch (str.hashCode()) {
                case -906336856:
                    if (str.equals("search")) {
                        return g.SEARCH;
                    }
                    break;
                case -504325460:
                    if (str.equals("open_app")) {
                        return g.OPEN_APP;
                    }
                    break;
                case 108960:
                    if (str.equals("new")) {
                        return g.NEW;
                    }
                    break;
                case 95346201:
                    if (str.equals("daily")) {
                        return g.DAILY;
                    }
                    break;
                case 1546166471:
                    if (str.equals("open_note")) {
                        return g.OPEN_NOTE;
                    }
                    break;
            }
            throw new IllegalArgumentException("Unknown quick action kind: " + str);
        }

        private a() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f13526a;

        static {
            int[] iArr = new int[g.values().length];
            try {
                iArr[g.NEW.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[g.DAILY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[g.OPEN_NOTE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[g.OPEN_APP.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[g.SEARCH.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f13526a = iArr;
        }
    }

    @Override // java.lang.Enum
    public String toString() {
        int i10 = b.f13526a[ordinal()];
        if (i10 == 1) {
            return "new";
        }
        if (i10 == 2) {
            return "daily";
        }
        if (i10 == 3) {
            return "open_note";
        }
        if (i10 == 4) {
            return "open_app";
        }
        if (i10 == 5) {
            return "search";
        }
        throw new y8.t();
    }

    private static final g[] a() {
        return values();
    }
}
