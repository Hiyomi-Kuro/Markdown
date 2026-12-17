package xc;

import tc.f0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final f0 f23239a = new f0("NO_OWNER");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final f0 f23240b = new f0("ALREADY_LOCKED_BY_OWNER");

    public static f0 c() {
        return f23239a;
    }

    public static final a a(boolean z10) {
        return new b(z10);
    }

    public static /* synthetic */ a b(boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        return a(z10);
    }
}
