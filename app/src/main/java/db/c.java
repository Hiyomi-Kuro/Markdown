package db;

import java.util.Arrays;
import m9.t;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class c extends db.a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final a f9441h = new a(null);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final c f9442i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final c f9443j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final c f9444k;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f9445g;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {
        public /* synthetic */ a(m9.k kVar) {
            this();
        }

        private a() {
        }
    }

    static {
        c cVar = new c(2, 2, 0);
        f9442i = cVar;
        f9443j = cVar.m();
        f9444k = new c(new int[0]);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(int[] iArr, boolean z10) {
        super(Arrays.copyOf(iArr, iArr.length));
        t.e(iArr, "versionArray");
        this.f9445g = z10;
    }

    private final boolean i(c cVar) {
        if ((a() == 1 && b() == 0) || a() == 0) {
            return false;
        }
        return !l(cVar);
    }

    private final boolean l(c cVar) {
        if (a() > cVar.a()) {
            return true;
        }
        return a() >= cVar.a() && b() > cVar.b();
    }

    public final boolean h(c cVar) {
        t.e(cVar, "metadataVersionFromLanguageVersion");
        return i(cVar.k(this.f9445g));
    }

    public final boolean j() {
        return this.f9445g;
    }

    public final c k(boolean z10) {
        c cVar = z10 ? f9442i : f9443j;
        return cVar.l(this) ? cVar : this;
    }

    public final c m() {
        return (a() == 1 && b() == 9) ? new c(2, 0, 0) : new c(a(), b() + 1, 0);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public c(int... iArr) {
        this(iArr, false);
        t.e(iArr, "numbers");
    }
}
