package f4;

import android.content.Context;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f10036a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private a f10037b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private InterfaceC0172b f10038c;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public interface a {
    }

    /* JADX INFO: renamed from: f4.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public interface InterfaceC0172b {
        void onActionProviderVisibilityChanged(boolean z10);
    }

    public b(Context context) {
        this.f10036a = context;
    }

    public abstract boolean a();

    public abstract boolean b();

    public abstract View c(MenuItem menuItem);

    public abstract boolean d();

    public abstract void e(SubMenu subMenu);

    public abstract boolean f();

    public void g() {
        this.f10038c = null;
        this.f10037b = null;
    }

    public void h(a aVar) {
        this.f10037b = aVar;
    }

    public abstract void i(InterfaceC0172b interfaceC0172b);
}
