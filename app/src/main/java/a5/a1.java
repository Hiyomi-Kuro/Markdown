package a5;

import android.os.Build;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class a1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a1 f100a = new a1();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final AtomicBoolean f101b = new AtomicBoolean(false);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f102c = 8;

    private a1() {
    }

    public final void a() {
        if (Build.VERSION.SDK_INT < 29 || !f101b.get()) {
            return;
        }
        b1.f138a.a("GlanceAppWidget::update", 0);
    }

    public final void b() {
        if (Build.VERSION.SDK_INT < 29 || !f101b.get()) {
            return;
        }
        b1.f138a.b("GlanceAppWidget::update", 0);
    }
}
