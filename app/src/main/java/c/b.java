package c;

import android.window.BackEvent;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f6828e = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f6829a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f6830b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f6831c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f6832d;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {
        public /* synthetic */ a(m9.k kVar) {
            this();
        }

        private a() {
        }
    }

    public b(float f10, float f11, float f12, int i10) {
        this.f6829a = f10;
        this.f6830b = f11;
        this.f6831c = f12;
        this.f6832d = i10;
    }

    public String toString() {
        return "BackEventCompat{touchX=" + this.f6829a + ", touchY=" + this.f6830b + ", progress=" + this.f6831c + ", swipeEdge=" + this.f6832d + '}';
    }

    private static float checkedTouchX(BackEvent backEvent) {
        m9.t.e(backEvent, "backEvent");
        return c.a.f6827a.c(backEvent);
    }

    public b(BackEvent backEvent) {
        this(checkedTouchX(backEvent), c.a.f6827a.d(backEvent), c.a.f6827a.a(backEvent), c.a.f6827a.b(backEvent));
    }
}
