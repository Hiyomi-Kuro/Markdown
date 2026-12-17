package s0;

import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import java.lang.reflect.Method;
import r1.o1;
import r1.p1;
import y8.n0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class n extends RippleDrawable {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final a f18008t = new a(null);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static Method f18009u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static boolean f18010v;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final boolean f18011p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private o1 f18012q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private Integer f18013r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f18014s;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {
        public /* synthetic */ a(m9.k kVar) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f18015a = new b();

        private b() {
        }

        public final void a(RippleDrawable rippleDrawable, int i10) {
            rippleDrawable.setRadius(i10);
        }
    }

    public n(boolean z10) {
        super(ColorStateList.valueOf(-16777216), null, z10 ? new ColorDrawable(-1) : null);
        this.f18011p = z10;
    }

    private final long a(long j10, float f10) {
        if (Build.VERSION.SDK_INT < 28) {
            f10 *= 2;
        }
        return o1.k(j10, s9.g.g(f10, 1.0f), 0.0f, 0.0f, 0.0f, 14, null);
    }

    public final void b(long j10, float f10) {
        long jA = a(j10, f10);
        o1 o1Var = this.f18012q;
        if (o1Var == null ? false : o1.m(o1Var.u(), jA)) {
            return;
        }
        this.f18012q = o1.g(jA);
        setColor(ColorStateList.valueOf(p1.i(jA)));
    }

    public final void c(int i10) {
        Integer num = this.f18013r;
        if (num != null && num.intValue() == i10) {
            return;
        }
        this.f18013r = Integer.valueOf(i10);
        if (Build.VERSION.SDK_INT >= 23) {
            b.f18015a.a(this, i10);
            return;
        }
        try {
            if (!f18010v) {
                f18010v = true;
                f18009u = RippleDrawable.class.getDeclaredMethod("setMaxRadius", Integer.TYPE);
            }
            Method method = f18009u;
            if (method != null) {
                method.invoke(this, Integer.valueOf(i10));
            }
        } catch (Exception unused) {
            n0 n0Var = n0.f23721a;
        }
    }

    @Override // android.graphics.drawable.RippleDrawable, android.graphics.drawable.Drawable
    public Rect getDirtyBounds() {
        if (!this.f18011p) {
            this.f18014s = true;
        }
        Rect dirtyBounds = super.getDirtyBounds();
        this.f18014s = false;
        return dirtyBounds;
    }

    @Override // android.graphics.drawable.RippleDrawable, android.graphics.drawable.LayerDrawable, android.graphics.drawable.Drawable
    public boolean isProjected() {
        return this.f18014s;
    }
}
