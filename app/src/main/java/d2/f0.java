package d2;

import android.view.MotionEvent;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f9086a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f9087b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private MotionEvent f9088c;

    public f0(long j10, List list, MotionEvent motionEvent) {
        this.f9086a = j10;
        this.f9087b = list;
        this.f9088c = motionEvent;
    }

    public final MotionEvent a() {
        return this.f9088c;
    }

    public final List b() {
        return this.f9087b;
    }

    public final void c(MotionEvent motionEvent) {
        this.f9088c = motionEvent;
    }
}
