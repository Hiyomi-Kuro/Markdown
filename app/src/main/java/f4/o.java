package f4;

import android.content.Context;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f10108a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final __NativeAlias_p_adfec5 f10109b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b f10110c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final a f10111d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private VelocityTracker f10112e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f10113f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f10114g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f10115h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f10116i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final int[] f10117j;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    interface a {
        float a(VelocityTracker velocityTracker, MotionEvent motionEvent, int i10);
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    interface b {
        void a(Context context, int[] iArr, MotionEvent motionEvent, int i10);
    }

    public o(Context context, __NativeAlias_p_adfec5 pVar) {
        this(context, pVar, new b() { // from class: f4.m
            @Override // f4.o.b
            public final void a(Context context2, int[] iArr, MotionEvent motionEvent, int i10) {
                o.c(context2, iArr, motionEvent, i10);
            }
        }, new a() { // from class: f4.n
            @Override // f4.o.a
            public final float a(VelocityTracker velocityTracker, MotionEvent motionEvent, int i10) {
                return o.f(velocityTracker, motionEvent, i10);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void c(Context context, int[] iArr, MotionEvent motionEvent, int i10) {
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        iArr[0] = x0.i(context, viewConfiguration, motionEvent.getDeviceId(), i10, motionEvent.getSource());
        iArr[1] = x0.h(context, viewConfiguration, motionEvent.getDeviceId(), i10, motionEvent.getSource());
    }

    private boolean d(MotionEvent motionEvent, int i10) {
        int source = motionEvent.getSource();
        int deviceId = motionEvent.getDeviceId();
        if (this.f10115h == source && this.f10116i == deviceId && this.f10114g == i10) {
            return false;
        }
        this.f10110c.a(this.f10108a, this.f10117j, motionEvent, i10);
        this.f10115h = source;
        this.f10116i = deviceId;
        this.f10114g = i10;
        return true;
    }

    private float e(MotionEvent motionEvent, int i10) {
        if (this.f10112e == null) {
            this.f10112e = VelocityTracker.obtain();
        }
        return this.f10111d.a(this.f10112e, motionEvent, i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static float f(VelocityTracker velocityTracker, MotionEvent motionEvent, int i10) {
        r0.a(velocityTracker, motionEvent);
        r0.b(velocityTracker, 1000);
        return r0.d(velocityTracker, i10);
    }

    public void g(MotionEvent motionEvent, int i10) {
        boolean zD = d(motionEvent, i10);
        if (this.f10117j[0] == Integer.MAX_VALUE) {
            VelocityTracker velocityTracker = this.f10112e;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.f10112e = null;
                return;
            }
            return;
        }
        float fE = e(motionEvent, i10) * this.f10109b.b();
        float fSignum = Math.signum(fE);
        if (zD || (fSignum != Math.signum(this.f10113f) && fSignum != 0.0f)) {
            this.f10109b.c();
        }
        float fAbs = Math.abs(fE);
        int[] iArr = this.f10117j;
        if (fAbs < iArr[0]) {
            return;
        }
        int i11 = iArr[1];
        float fMax = Math.max(-i11, Math.min(fE, i11));
        this.f10113f = this.f10109b.a(fMax) ? fMax : 0.0f;
    }

    o(Context context, __NativeAlias_p_adfec5 pVar, b bVar, a aVar) {
        this.f10114g = -1;
        this.f10115h = -1;
        this.f10116i = -1;
        this.f10117j = new int[]{IntCompanionObject.MAX_VALUE, 0};
        this.f10108a = context;
        this.f10109b = pVar;
        this.f10110c = bVar;
        this.f10111d = aVar;
    }
}
