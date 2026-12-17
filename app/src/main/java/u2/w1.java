package u2;

import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristic;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.Log;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class w1 implements x1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f20191a = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static boolean f20192b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static Constructor f20193c;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {
        public /* synthetic */ a(m9.k kVar) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Constructor b() {
            if (w1.f20192b) {
                return w1.f20193c;
            }
            w1.f20192b = true;
            try {
                Class cls = Integer.TYPE;
                Class cls2 = Float.TYPE;
                w1.f20193c = StaticLayout.class.getConstructor(CharSequence.class, cls, cls, TextPaint.class, cls, Layout.Alignment.class, TextDirectionHeuristic.class, cls2, cls2, Boolean.TYPE, TextUtils.TruncateAt.class, cls, cls);
            } catch (NoSuchMethodException unused) {
                w1.f20193c = null;
                Log.e("StaticLayoutFactory", "unable to collect necessary constructor.");
            }
            return w1.f20193c;
        }

        private a() {
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x00bc A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:18:0x00bd  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // u2.x1
    public StaticLayout a(y1 y1Var) {
        Constructor constructorB = f20191a.b();
        StaticLayout staticLayout = null;
        if (constructorB != null) {
            try {
                staticLayout = (StaticLayout) constructorB.newInstance(y1Var.r(), Integer.valueOf(y1Var.q()), Integer.valueOf(y1Var.e()), y1Var.o(), Integer.valueOf(y1Var.u()), y1Var.a(), y1Var.s(), Float.valueOf(y1Var.m()), Float.valueOf(y1Var.l()), Boolean.valueOf(y1Var.g()), y1Var.c(), Integer.valueOf(y1Var.d()), Integer.valueOf(y1Var.n()));
            } catch (IllegalAccessException unused) {
                f20193c = null;
                Log.e("StaticLayoutFactory", "unable to call constructor");
            } catch (InstantiationException unused2) {
                f20193c = null;
                Log.e("StaticLayoutFactory", "unable to call constructor");
            } catch (InvocationTargetException unused3) {
                f20193c = null;
                Log.e("StaticLayoutFactory", "unable to call constructor");
            }
        }
        if (staticLayout != null) {
            return staticLayout;
        }
        return new StaticLayout(y1Var.r(), y1Var.q(), y1Var.e(), y1Var.o(), y1Var.u(), y1Var.a(), y1Var.m(), y1Var.l(), y1Var.g(), y1Var.c(), y1Var.d());
    }

    @Override // u2.x1
    public boolean b(StaticLayout staticLayout, boolean z10) {
        return false;
    }
}
