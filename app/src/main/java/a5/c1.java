package a5;

import u.__NativeAlias_w_51e698;

import android.content.ComponentName;
import android.content.Context;
import java.util.Spliterator;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.io.ConstantsKt;
import kotlin.uuid.Uuid;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class c1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f142a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f143b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f144c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final e0 f145d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f146e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f147f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final AtomicInteger f148g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final d0 f149h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final AtomicBoolean f150i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final long f151j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final int f152k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final int f153l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final boolean f154m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final Integer f155n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final ComponentName f156o;

    public /* synthetic */ c1(Context context, int i10, boolean z10, e0 e0Var, int i11, boolean z11, AtomicInteger atomicInteger, d0 d0Var, AtomicBoolean atomicBoolean, long j10, int i12, int i13, boolean z12, Integer num, ComponentName componentName, m9.k kVar) {
        this(context, i10, z10, e0Var, i11, z11, atomicInteger, d0Var, atomicBoolean, j10, i12, i13, z12, num, componentName);
    }

    public static /* synthetic */ c1 c(c1 c1Var, Context context, int i10, boolean z10, e0 e0Var, int i11, boolean z11, AtomicInteger atomicInteger, d0 d0Var, AtomicBoolean atomicBoolean, long j10, int i12, int i13, boolean z12, Integer num, ComponentName componentName, int i14, Object obj) {
        return c1Var.b((i14 & 1) != 0 ? c1Var.f142a : context, (i14 & 2) != 0 ? c1Var.f143b : i10, (i14 & 4) != 0 ? c1Var.f144c : z10, (i14 & 8) != 0 ? c1Var.f145d : e0Var, (i14 & 16) != 0 ? c1Var.f146e : i11, (i14 & 32) != 0 ? c1Var.f147f : z11, (i14 & 64) != 0 ? c1Var.f148g : atomicInteger, (i14 & Uuid.SIZE_BITS) != 0 ? c1Var.f149h : d0Var, (i14 & Spliterator.NONNULL) != 0 ? c1Var.f150i : atomicBoolean, (i14 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? c1Var.f151j : j10, (i14 & Spliterator.IMMUTABLE) != 0 ? c1Var.f152k : i12, (i14 & 2048) != 0 ? c1Var.f153l : i13, (i14 & 4096) != 0 ? c1Var.f154m : z12, (i14 & ConstantsKt.DEFAULT_BUFFER_SIZE) != 0 ? c1Var.f155n : num, (i14 & Spliterator.SUBSIZED) != 0 ? c1Var.f156o : componentName);
    }

    public final c1 a() {
        return c(this, null, 0, false, null, 0, false, null, null, null, 0L, 0, 0, true, null, null, 28671, null);
    }

    public final c1 b(Context context, int i10, boolean z10, e0 e0Var, int i11, boolean z11, AtomicInteger atomicInteger, d0 d0Var, AtomicBoolean atomicBoolean, long j10, int i12, int i13, boolean z12, Integer num, ComponentName componentName) {
        return new c1(context, i10, z10, e0Var, i11, z11, atomicInteger, d0Var, atomicBoolean, j10, i12, i13, z12, num, componentName, null);
    }

    public final c1 d(d0 d0Var, int i10) {
        return c(this, null, 0, false, null, i10, false, null, d0Var, null, 0L, 0, 0, false, null, null, 32623, null);
    }

    public final c1 e(r0 r0Var) {
        return c(d(r0Var.b(), 0), null, 0, false, null, 0, false, new AtomicInteger(1), null, new AtomicBoolean(false), 0L, 0, 0, false, null, null, 32447, null);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c1)) {
            return false;
        }
        c1 c1Var = (c1) obj;
        return m9.t.a(this.f142a, c1Var.f142a) && this.f143b == c1Var.f143b && this.f144c == c1Var.f144c && m9.t.a(this.f145d, c1Var.f145d) && this.f146e == c1Var.f146e && this.f147f == c1Var.f147f && m9.t.a(this.f148g, c1Var.f148g) && m9.t.a(this.f149h, c1Var.f149h) && m9.t.a(this.f150i, c1Var.f150i) && f3.l.f(this.f151j, c1Var.f151j) && this.f152k == c1Var.f152k && this.f153l == c1Var.f153l && this.f154m == c1Var.f154m && m9.t.a(this.f155n, c1Var.f155n) && m9.t.a(this.f156o, c1Var.f156o);
    }

    public final c1 f(r0 r0Var, long j10) {
        return c(d(r0Var.b(), 0), null, 0, false, null, 0, false, new AtomicInteger(1), null, new AtomicBoolean(false), j10, 0, 0, false, null, null, 31935, null);
    }

    public final ComponentName g() {
        return this.f156o;
    }

    public final Integer h() {
        return this.f155n;
    }

    public int hashCode() {
        int iHashCode = ((((this.f142a.hashCode() * 31) + this.f143b) * 31) + __NativeAlias_w_51e698.a(this.f144c)) * 31;
        e0 e0Var = this.f145d;
        int iHashCode2 = (((((((((((((((((((iHashCode + (e0Var == null ? 0 : e0Var.hashCode())) * 31) + this.f146e) * 31) + __NativeAlias_w_51e698.a(this.f147f)) * 31) + this.f148g.hashCode()) * 31) + this.f149h.hashCode()) * 31) + this.f150i.hashCode()) * 31) + f3.l.i(this.f151j)) * 31) + this.f152k) * 31) + this.f153l) * 31) + __NativeAlias_w_51e698.a(this.f154m)) * 31;
        Integer num = this.f155n;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        ComponentName componentName = this.f156o;
        return iHashCode3 + (componentName != null ? componentName.hashCode() : 0);
    }

    public final int i() {
        return this.f143b;
    }

    public final Context j() {
        return this.f142a;
    }

    public final int k() {
        return this.f146e;
    }

    public final int l() {
        return this.f153l;
    }

    public final int m() {
        return this.f152k;
    }

    public final long n() {
        return this.f151j;
    }

    public final d0 o() {
        return this.f149h;
    }

    public final AtomicBoolean p() {
        return this.f150i;
    }

    public final boolean q() {
        return this.f147f;
    }

    public final boolean r() {
        return this.f144c;
    }

    public final int s() {
        return this.f148g.incrementAndGet();
    }

    public String toString() {
        return "TranslationContext(context=" + this.f142a + ", appWidgetId=" + this.f143b + ", isRtl=" + this.f144c + ", layoutConfiguration=" + this.f145d + ", itemPosition=" + this.f146e + ", isLazyCollectionDescendant=" + this.f147f + ", lastViewId=" + this.f148g + ", parentContext=" + this.f149h + ", isBackgroundSpecified=" + this.f150i + ", layoutSize=" + ((Object) f3.l.j(this.f151j)) + ", layoutCollectionViewId=" + this.f152k + ", layoutCollectionItemId=" + this.f153l + ", canUseSelectableGroup=" + this.f154m + ", actionTargetId=" + this.f155n + ", actionBroadcastReceiver=" + this.f156o + ')';
    }

    private c1(Context context, int i10, boolean z10, e0 e0Var, int i11, boolean z11, AtomicInteger atomicInteger, d0 d0Var, AtomicBoolean atomicBoolean, long j10, int i12, int i13, boolean z12, Integer num, ComponentName componentName) {
        this.f142a = context;
        this.f143b = i10;
        this.f144c = z10;
        this.f145d = e0Var;
        this.f146e = i11;
        this.f147f = z11;
        this.f148g = atomicInteger;
        this.f149h = d0Var;
        this.f150i = atomicBoolean;
        this.f151j = j10;
        this.f152k = i12;
        this.f153l = i13;
        this.f154m = z12;
        this.f155n = num;
        this.f156o = componentName;
    }

    public /* synthetic */ c1(Context context, int i10, boolean z10, e0 e0Var, int i11, boolean z11, AtomicInteger atomicInteger, d0 d0Var, AtomicBoolean atomicBoolean, long j10, int i12, int i13, boolean z12, Integer num, ComponentName componentName, int i14, m9.k kVar) {
        this(context, i10, z10, e0Var, i11, (i14 & 32) != 0 ? false : z11, (i14 & 64) != 0 ? new AtomicInteger(1) : atomicInteger, (i14 & Uuid.SIZE_BITS) != 0 ? new d0(0, 0, null, 7, null) : d0Var, (i14 & Spliterator.NONNULL) != 0 ? new AtomicBoolean(false) : atomicBoolean, (i14 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? f3.l.f10001b.b() : j10, (i14 & Spliterator.IMMUTABLE) != 0 ? -1 : i12, (i14 & 2048) != 0 ? -1 : i13, (i14 & 4096) != 0 ? false : z12, (i14 & ConstantsKt.DEFAULT_BUFFER_SIZE) != 0 ? null : num, (i14 & Spliterator.SUBSIZED) != 0 ? null : componentName, null);
    }
}
