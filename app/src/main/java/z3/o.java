package z3;

import android.os.Build;
import android.os.Trace;
import android.util.Log;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static long f24295a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Method f24296b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static Method f24297c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static Method f24298d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static Method f24299e;

    static {
        if (Build.VERSION.SDK_INT < 29) {
            try {
                f24295a = Trace.class.getField("TRACE_TAG_APP").getLong(null);
                Class cls = Long.TYPE;
                f24296b = Trace.class.getMethod("isTagEnabled", cls);
                Class cls2 = Integer.TYPE;
                f24297c = Trace.class.getMethod("asyncTraceBegin", cls, String.class, cls2);
                f24298d = Trace.class.getMethod("asyncTraceEnd", cls, String.class, cls2);
                f24299e = Trace.class.getMethod("traceCounter", cls, String.class, cls2);
            } catch (Exception e10) {
                Log.i("TraceCompat", "Unable to initialize via reflection.", e10);
            }
        }
    }

    public static void a(String str) {
        Trace.beginSection(str);
    }

    public static void b() {
        Trace.endSection();
    }
}
