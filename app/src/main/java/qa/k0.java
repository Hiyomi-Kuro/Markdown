package qa;

import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import z8.x0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class k0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final gb.c f16942a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final gb.c f16943b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final gb.c f16944c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final gb.c f16945d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final gb.c f16946e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final gb.c f16947f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final gb.c f16948g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final gb.c f16949h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final gb.c f16950i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final gb.c f16951j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final gb.c f16952k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final gb.c f16953l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final gb.c f16954m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final gb.c f16955n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final gb.c f16956o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final gb.c f16957p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final Set f16958q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final Set f16959r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final Set f16960s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final Set f16961t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final Set f16962u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final Set f16963v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final Set f16964w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final Map f16965x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final gb.c f16966y;

    static {
        gb.c cVar = new gb.c("org.jspecify.nullness.Nullable");
        f16942a = cVar;
        gb.c cVar2 = new gb.c("org.jspecify.nullness.NullMarked");
        f16943b = cVar2;
        gb.c cVar3 = new gb.c("org.jspecify.nullness.NullnessUnspecified");
        f16944c = cVar3;
        gb.c cVar4 = new gb.c("org.jspecify.annotations.NonNull");
        f16945d = cVar4;
        gb.c cVar5 = new gb.c("org.jspecify.annotations.Nullable");
        f16946e = cVar5;
        gb.c cVar6 = new gb.c("org.jspecify.annotations.NullMarked");
        f16947f = cVar6;
        gb.c cVar7 = new gb.c("org.jspecify.annotations.NullnessUnspecified");
        f16948g = cVar7;
        gb.c cVar8 = new gb.c("org.jspecify.annotations.NullUnmarked");
        f16949h = cVar8;
        f16950i = new gb.c("javax.annotation.meta.TypeQualifier");
        f16951j = new gb.c("javax.annotation.meta.TypeQualifierNickname");
        f16952k = new gb.c("javax.annotation.meta.TypeQualifierDefault");
        gb.c cVar9 = new gb.c("javax.annotation.Nonnull");
        f16953l = cVar9;
        gb.c cVar10 = new gb.c("javax.annotation.Nullable");
        f16954m = cVar10;
        gb.c cVar11 = new gb.c("javax.annotation.CheckForNull");
        f16955n = cVar11;
        f16956o = new gb.c("javax.annotation.ParametersAreNonnullByDefault");
        f16957p = new gb.c("javax.annotation.ParametersAreNullableByDefault");
        f16958q = x0.g(cVar9, cVar11);
        gb.c cVar12 = j0.f16930l;
        m9.t.d(cVar12, "JETBRAINS_NOT_NULL_ANNOTATION");
        Set setG = x0.g(cVar12, cVar4, new gb.c("android.annotation.NonNull"), new gb.c("androidx.annotation.NonNull"), new gb.c("androidx.annotation.RecentlyNonNull"), new gb.c("androidx.annotation.NonNull"), new gb.c("com.android.annotations.NonNull"), new gb.c("org.checkerframework.checker.nullness.compatqual.NonNullDecl"), new gb.c("org.checkerframework.checker.nullness.qual.NonNull"), new gb.c("edu.umd.cs.findbugs.annotations.NonNull"), new gb.c("io.reactivex.annotations.NonNull"), new gb.c("io.reactivex.rxjava3.annotations.NonNull"), new gb.c("org.eclipse.jdt.annotation.NonNull"), new gb.c("lombok.NonNull"), new gb.c("jakarta.annotation.Nonnull"));
        f16959r = setG;
        gb.c cVar13 = j0.f16931m;
        m9.t.d(cVar13, "JETBRAINS_NULLABLE_ANNOTATION");
        Set setG2 = x0.g(cVar13, cVar, cVar5, cVar10, cVar11, new gb.c("android.annotation.Nullable"), new gb.c("androidx.annotation.Nullable"), new gb.c("androidx.annotation.RecentlyNullable"), new gb.c("androidx.annotation.Nullable"), new gb.c("com.android.annotations.Nullable"), new gb.c("org.checkerframework.checker.nullness.compatqual.NullableDecl"), new gb.c("org.checkerframework.checker.nullness.qual.Nullable"), new gb.c("edu.umd.cs.findbugs.annotations.Nullable"), new gb.c("edu.umd.cs.findbugs.annotations.PossiblyNull"), new gb.c("edu.umd.cs.findbugs.annotations.CheckForNull"), new gb.c("io.reactivex.annotations.Nullable"), new gb.c("io.reactivex.rxjava3.annotations.Nullable"), new gb.c("org.eclipse.jdt.annotation.Nullable"), new gb.c("jakarta.annotation.Nullable"));
        f16960s = setG2;
        f16961t = x0.g(cVar3, cVar7);
        f16962u = x0.k(x0.k(x0.k(x0.k(x0.j(x0.j(new LinkedHashSet(), setG), setG2), cVar9), cVar2), cVar6), cVar8);
        f16963v = x0.g(j0.f16933o, j0.f16934p);
        f16964w = x0.g(j0.f16932n, j0.f16935q);
        f16965x = z8.p0.l(y8.c0.a(j0.f16922d, z9.o.a.H), y8.c0.a(j0.f16924f, z9.o.a.L), y8.c0.a(j0.f16926h, z9.o.a.f24482y), y8.c0.a(j0.f16927i, z9.o.a.P));
        f16966y = new gb.c("kotlin.annotations.jvm.UnderMigration");
    }

    public static final Set a() {
        return f16958q;
    }

    public static final Set b() {
        return f16961t;
    }

    public static final gb.c c() {
        return f16953l;
    }

    public static final gb.c d() {
        return f16956o;
    }

    public static final gb.c e() {
        return f16957p;
    }

    public static final gb.c f() {
        return f16950i;
    }

    public static final gb.c g() {
        return f16952k;
    }

    public static final gb.c h() {
        return f16951j;
    }

    public static final gb.c i() {
        return f16947f;
    }

    public static final gb.c j() {
        return f16949h;
    }

    public static final gb.c k() {
        return f16943b;
    }

    public static final Set l() {
        return f16964w;
    }

    public static final Set m() {
        return f16959r;
    }

    public static final Set n() {
        return f16960s;
    }

    public static final Set o() {
        return f16963v;
    }

    public static final gb.c p() {
        return f16966y;
    }
}
