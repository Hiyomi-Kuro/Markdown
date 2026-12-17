package q3;

import android.content.res.Configuration;
import m9.t;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f16812a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Configuration f16813b;

    public n(boolean z10) {
        this.f16812a = z10;
    }

    public final boolean a() {
        return this.f16812a;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public n(boolean z10, Configuration configuration) {
        this(z10);
        t.e(configuration, "newConfig");
        this.f16813b = configuration;
    }
}
