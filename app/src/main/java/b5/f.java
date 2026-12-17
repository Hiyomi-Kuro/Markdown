package b5;

import android.content.Intent;
import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class f implements z4.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Intent f6245a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final z4.d f6246b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Bundle f6247c;

    public f(Intent intent, z4.d dVar, Bundle bundle) {
        this.f6245a = intent;
        this.f6246b = dVar;
        this.f6247c = bundle;
    }

    @Override // z4.h
    public z4.d a() {
        return this.f6246b;
    }

    @Override // z4.h
    public Bundle b() {
        return this.f6247c;
    }

    public final Intent c() {
        return this.f6245a;
    }
}
