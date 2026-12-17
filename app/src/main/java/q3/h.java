package q3;

import android.content.res.Configuration;
import m9.t;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f16793a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Configuration f16794b;

    public h(boolean z10) {
        this.f16793a = z10;
    }

    public final boolean a() {
        return this.f16793a;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public h(boolean z10, Configuration configuration) {
        this(z10);
        t.e(configuration, "newConfig");
        this.f16794b = configuration;
    }
}
