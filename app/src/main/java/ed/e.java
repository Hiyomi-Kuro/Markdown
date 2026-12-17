package ed;

import kotlin.uuid.Uuid;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class e extends f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final e f9818c = new e();

    private e() {
    }

    public final void c(char[] cArr) {
        m9.t.e(cArr, "array");
        a(cArr);
    }

    public final char[] d() {
        return super.b(Uuid.SIZE_BITS);
    }
}
