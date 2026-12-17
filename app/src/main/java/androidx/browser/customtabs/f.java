package androidx.browser.customtabs;

import android.app.PendingIntent;
import android.content.ComponentName;
import android.os.IBinder;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f2046a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b.b f2047b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b.a f2048c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ComponentName f2049d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final PendingIntent f2050e;

    f(b.b bVar, b.a aVar, ComponentName componentName, PendingIntent pendingIntent) {
        this.f2047b = bVar;
        this.f2048c = aVar;
        this.f2049d = componentName;
        this.f2050e = pendingIntent;
    }

    IBinder a() {
        return this.f2048c.asBinder();
    }

    ComponentName b() {
        return this.f2049d;
    }

    PendingIntent c() {
        return this.f2050e;
    }
}
