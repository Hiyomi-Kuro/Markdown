package androidx.appcompat.widget;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.AssetManager;
import android.content.res.Resources;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class b1 extends ContextWrapper {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Object f1707c = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static ArrayList f1708d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Resources f1709a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Resources.Theme f1710b;

    private b1(Context context) {
        super(context);
        if (!o1.c()) {
            this.f1709a = new d1(this, context.getResources());
            this.f1710b = null;
            return;
        }
        o1 o1Var = new o1(this, context.getResources());
        this.f1709a = o1Var;
        Resources.Theme themeNewTheme = o1Var.newTheme();
        this.f1710b = themeNewTheme;
        themeNewTheme.setTo(context.getTheme());
    }

    private static boolean a(Context context) {
        return ((context instanceof b1) || (context.getResources() instanceof d1) || (context.getResources() instanceof o1) || !o1.c()) ? false : true;
    }

    public static Context b(Context context) {
        if (!a(context)) {
            return context;
        }
        synchronized (f1707c) {
            try {
                ArrayList arrayList = f1708d;
                if (arrayList == null) {
                    f1708d = new ArrayList();
                } else {
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        WeakReference weakReference = (WeakReference) f1708d.get(size);
                        if (weakReference == null || weakReference.get() == null) {
                            f1708d.remove(size);
                        }
                    }
                    for (int size2 = f1708d.size() - 1; size2 >= 0; size2--) {
                        WeakReference weakReference2 = (WeakReference) f1708d.get(size2);
                        b1 b1Var = weakReference2 != null ? (b1) weakReference2.get() : null;
                        if (b1Var != null && b1Var.getBaseContext() == context) {
                            return b1Var;
                        }
                    }
                }
                b1 b1Var2 = new b1(context);
                f1708d.add(new WeakReference(b1Var2));
                return b1Var2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public AssetManager getAssets() {
        return this.f1709a.getAssets();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        return this.f1709a;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources.Theme getTheme() {
        Resources.Theme theme = this.f1710b;
        return theme == null ? super.getTheme() : theme;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public void setTheme(int i10) {
        Resources.Theme theme = this.f1710b;
        if (theme == null) {
            super.setTheme(i10);
        } else {
            theme.applyStyle(i10, true);
        }
    }
}
