package androidx.appcompat.view;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.AssetManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.view.LayoutInflater;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class d extends ContextWrapper {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static Configuration f1273f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f1274a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Resources.Theme f1275b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private LayoutInflater f1276c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Configuration f1277d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Resources f1278e;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static class a {
        static Context a(d dVar, Configuration configuration) {
            return dVar.createConfigurationContext(configuration);
        }
    }

    public d(Context context, int i10) {
        super(context);
        this.f1274a = i10;
    }

    private Resources b() {
        if (this.f1278e == null) {
            Configuration configuration = this.f1277d;
            if (configuration == null || (Build.VERSION.SDK_INT >= 26 && e(configuration))) {
                this.f1278e = super.getResources();
            } else {
                this.f1278e = a.a(this, this.f1277d).getResources();
            }
        }
        return this.f1278e;
    }

    private void d() {
        boolean z10 = this.f1275b == null;
        if (z10) {
            this.f1275b = getResources().newTheme();
            Resources.Theme theme = getBaseContext().getTheme();
            if (theme != null) {
                this.f1275b.setTo(theme);
            }
        }
        f(this.f1275b, this.f1274a, z10);
    }

    private static boolean e(Configuration configuration) {
        if (configuration == null) {
            return true;
        }
        if (f1273f == null) {
            Configuration configuration2 = new Configuration();
            configuration2.fontScale = 0.0f;
            f1273f = configuration2;
        }
        return configuration.equals(f1273f);
    }

    public void a(Configuration configuration) {
        if (this.f1278e != null) {
            throw new IllegalStateException("getResources() or getAssets() has already been called");
        }
        if (this.f1277d != null) {
            throw new IllegalStateException("Override configuration has already been set");
        }
        this.f1277d = new Configuration(configuration);
    }

    @Override // android.content.ContextWrapper
    protected void attachBaseContext(Context context) {
        super.attachBaseContext(context);
    }

    public int c() {
        return this.f1274a;
    }

    protected void f(Resources.Theme theme, int i10, boolean z10) {
        theme.applyStyle(i10, true);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public AssetManager getAssets() {
        return getResources().getAssets();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        return b();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Object getSystemService(String str) {
        if (!"layout_inflater".equals(str)) {
            return getBaseContext().getSystemService(str);
        }
        if (this.f1276c == null) {
            this.f1276c = LayoutInflater.from(getBaseContext()).cloneInContext(this);
        }
        return this.f1276c;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources.Theme getTheme() {
        Resources.Theme theme = this.f1275b;
        if (theme != null) {
            return theme;
        }
        if (this.f1274a == 0) {
            this.f1274a = h.i.f11207d;
        }
        d();
        return this.f1275b;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public void setTheme(int i10) {
        if (this.f1274a != i10) {
            this.f1274a = i10;
            d();
        }
    }

    public d(Context context, Resources.Theme theme) {
        super(context);
        this.f1275b = theme;
    }
}
