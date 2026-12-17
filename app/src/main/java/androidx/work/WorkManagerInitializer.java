package androidx.work;

import android.content.Context;
import java.util.Collections;
import java.util.List;
import k6.k;
import k6.u;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class WorkManagerInitializer implements e6.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f5788a = k.f("WrkMgrInitializer");

    @Override // e6.a
    public List a() {
        return Collections.EMPTY_LIST;
    }

    @Override // e6.a
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public u b(Context context) {
        k.c().a(f5788a, "Initializing WorkManager with default configuration.", new Throwable[0]);
        u.g(context, new a.b().a());
        return u.e(context);
    }
}
