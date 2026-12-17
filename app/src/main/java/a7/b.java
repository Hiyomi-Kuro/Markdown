package a7;

import kotlin.KotlinVersion;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public enum b implements d {
    SUCCESS("SUCCESS", new long[]{0, 35, 65, 21}, new int[]{0, 250, 0, 180}, new long[]{0, 35, 65, 21}),
    WARNING("WARNING", new long[]{0, 30, 40, 30, 50, 60}, new int[]{KotlinVersion.MAX_COMPONENT_VALUE, KotlinVersion.MAX_COMPONENT_VALUE, KotlinVersion.MAX_COMPONENT_VALUE, KotlinVersion.MAX_COMPONENT_VALUE, KotlinVersion.MAX_COMPONENT_VALUE, KotlinVersion.MAX_COMPONENT_VALUE}, new long[]{0, 30, 40, 30, 50, 60}),
    ERROR("ERROR", new long[]{0, 27, 45, 50}, new int[]{0, 120, 0, 250}, new long[]{0, 27, 45, 50});


    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final String f783p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final long[] f784q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final int[] f785r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final long[] f786s;

    b(String str, long[] jArr, int[] iArr, long[] jArr2) {
        this.f783p = str;
        this.f784q = jArr;
        this.f785r = iArr;
        this.f786s = jArr2;
    }

    public static b j(String str) {
        for (b bVar : values()) {
            if (bVar.f783p.equals(str)) {
                return bVar;
            }
        }
        return SUCCESS;
    }

    @Override // a7.d
    public long[] a() {
        return this.f784q;
    }

    @Override // a7.d
    public int[] f() {
        return this.f785r;
    }

    @Override // a7.d
    public long[] g() {
        return this.f786s;
    }
}
