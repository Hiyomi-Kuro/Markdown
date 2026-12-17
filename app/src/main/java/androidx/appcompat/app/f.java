package androidx.appcompat.app;

import android.app.Activity;
import android.app.Dialog;
import android.app.LocaleManager;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.LocaleList;
import android.util.Log;
import android.view.MenuInflater;
import android.view.View;
import android.view.ViewGroup;
import android.window.OnBackInvokedDispatcher;
import java.lang.ref.WeakReference;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class f {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    static a0.a f1133p = new a0.a(new a0.b());

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static int f1134q = -100;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static z3.g f1135r = null;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static z3.g f1136s = null;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static Boolean f1137t = null;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static boolean f1138u = false;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final p.b f1139v = new p.b();

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final Object f1140w = new Object();

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final Object f1141x = new Object();

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static class a {
        static LocaleList a(String str) {
            return LocaleList.forLanguageTags(str);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static class b {
        static LocaleList a(Object obj) {
            return ((LocaleManager) obj).getApplicationLocales();
        }

        static void b(Object obj, LocaleList localeList) {
            ((LocaleManager) obj).setApplicationLocales(localeList);
        }
    }

    f() {
    }

    static void D(f fVar) {
        synchronized (f1140w) {
            E(fVar);
        }
    }

    private static void E(f fVar) {
        synchronized (f1140w) {
            try {
                Iterator it = f1139v.iterator();
                while (it.hasNext()) {
                    f fVar2 = (f) ((WeakReference) it.next()).get();
                    if (fVar2 == fVar || fVar2 == null) {
                        it.remove();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    static void M(final Context context) {
        if (u(context)) {
            if (z3.a.c()) {
                if (f1138u) {
                    return;
                }
                f1133p.execute(new Runnable() { // from class: androidx.appcompat.app.e
                    @Override // java.lang.Runnable
                    public final void run() {
                        f.c(context);
                    }
                });
                return;
            }
            synchronized (f1141x) {
                try {
                    z3.g gVar = f1135r;
                    if (gVar == null) {
                        if (f1136s == null) {
                            f1136s = z3.g.c(a0.b(context));
                        }
                        if (f1136s.f()) {
                        } else {
                            f1135r = f1136s;
                        }
                    } else if (!gVar.equals(f1136s)) {
                        z3.g gVar2 = f1135r;
                        f1136s = gVar2;
                        a0.a(context, gVar2.h());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public static /* synthetic */ void c(Context context) {
        a0.c(context);
        f1138u = true;
    }

    static void d(f fVar) {
        synchronized (f1140w) {
            E(fVar);
            f1139v.add(new WeakReference(fVar));
        }
    }

    public static f h(Activity activity, d dVar) {
        return new g(activity, dVar);
    }

    public static f i(Dialog dialog, d dVar) {
        return new g(dialog, dVar);
    }

    public static z3.g k() {
        if (z3.a.c()) {
            Object objO = o();
            if (objO != null) {
                return z3.g.i(b.a(objO));
            }
        } else {
            z3.g gVar = f1135r;
            if (gVar != null) {
                return gVar;
            }
        }
        return z3.g.e();
    }

    public static int m() {
        return f1134q;
    }

    static Object o() {
        Context contextL;
        Iterator it = f1139v.iterator();
        while (it.hasNext()) {
            f fVar = (f) ((WeakReference) it.next()).get();
            if (fVar != null && (contextL = fVar.l()) != null) {
                return contextL.getSystemService("locale");
            }
        }
        return null;
    }

    static z3.g q() {
        return f1135r;
    }

    static boolean u(Context context) {
        if (f1137t == null) {
            try {
                Bundle bundle = y.a(context).metaData;
                if (bundle != null) {
                    f1137t = Boolean.valueOf(bundle.getBoolean("autoStoreLocales"));
                }
            } catch (PackageManager.NameNotFoundException unused) {
                Log.d("AppCompatDelegate", "Checking for metadata for AppLocalesMetadataHolderService : Service not found");
                f1137t = Boolean.FALSE;
            }
        }
        return f1137t.booleanValue();
    }

    public abstract void A(Bundle bundle);

    public abstract void B();

    public abstract void C();

    public abstract boolean F(int i10);

    public abstract void G(int i10);

    public abstract void H(View view);

    public abstract void I(View view, ViewGroup.LayoutParams layoutParams);

    public void J(OnBackInvokedDispatcher onBackInvokedDispatcher) {
    }

    public abstract void K(int i10);

    public abstract void L(CharSequence charSequence);

    public abstract void e(View view, ViewGroup.LayoutParams layoutParams);

    public void f(Context context) {
    }

    public Context g(Context context) {
        f(context);
        return context;
    }

    public abstract View j(int i10);

    public abstract Context l();

    public abstract int n();

    public abstract MenuInflater p();

    public abstract androidx.appcompat.app.a r();

    public abstract void s();

    public abstract void t();

    public abstract void v(Configuration configuration);

    public abstract void w(Bundle bundle);

    public abstract void x();

    public abstract void y(Bundle bundle);

    public abstract void z();
}
