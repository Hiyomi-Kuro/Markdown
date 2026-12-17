package a7;

import kotlin.KotlinVersion;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public enum a implements d {
    LIGHT("LIGHT", new long[]{0, 50}, new int[]{0, 110}, new long[]{0, 20}),
    MEDIUM("MEDIUM", new long[]{0, 43}, new int[]{0, 180}, new long[]{0, 43}),
    HEAVY("HEAVY", new long[]{0, 60}, new int[]{0, KotlinVersion.MAX_COMPONENT_VALUE}, new long[]{0, 61});


    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final String f775p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final long[] f776q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final int[] f777r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final long[] f778s;

    a(String str, long[] jArr, int[] iArr, long[] jArr2) {
        this.f775p = str;
        this.f776q = jArr;
        this.f777r = iArr;
        this.f778s = jArr2;
    }

    public static a j(String str) {
        for (a aVar : values()) {
            if (aVar.f775p.equals(str)) {
                return aVar;
            }
        }
        return HEAVY;
    }

    @Override // a7.d
    public long[] a() {
        return this.f776q;
    }

    @Override // a7.d
    public int[] f() {
        return this.f777r;
    }

    @Override // a7.d
    public long[] g() {
        return this.f778s;
    }
}
