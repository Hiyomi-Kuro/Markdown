package vc;

import java.util.concurrent.TimeUnit;
import tc.g0;
import tc.i0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f20938a = g0.e("kotlinx.coroutines.scheduler.default.name", "DefaultDispatcher");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final long f20939b = i0.f("kotlinx.coroutines.scheduler.resolution.ns", 100000, 0, 0, 12, null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f20940c = i0.e("kotlinx.coroutines.scheduler.core.pool.size", s9.g.e(g0.a(), 2), 1, 0, 8, null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f20941d = i0.e("kotlinx.coroutines.scheduler.max.pool.size", 2097150, 0, 2097150, 4, null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final long f20942e = TimeUnit.SECONDS.toNanos(i0.f("kotlinx.coroutines.scheduler.keep.alive.sec", 60, 0, 0, 12, null));

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static g f20943f = e.f20928a;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final i f20944g = new j(0);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final i f20945h = new j(1);
}
