package u2;

import android.text.StaticLayout;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class s1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final s1 f20184a = new s1();

    private s1() {
    }

    public static final boolean a(StaticLayout staticLayout) {
        return staticLayout.isFallbackLineSpacingEnabled();
    }

    public static final void b(StaticLayout.Builder builder, int i10, int i11) {
        builder.setLineBreakConfig(q1.a().setLineBreakStyle(i10).setLineBreakWordStyle(i11).build());
    }
}
