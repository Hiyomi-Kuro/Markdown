package t8;

import android.app.Activity;
import android.app.Application;
import c.__NativeAlias_j_84a516;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class a implements v8.b {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private volatile Object f19437p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Object f19438q = new Object();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    protected final Activity f19439r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final v8.b f19440s;

    /* JADX INFO: renamed from: t8.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public interface InterfaceC0353a {
        r8.a b();
    }

    public a(Activity activity) {
        this.f19439r = activity;
        this.f19440s = new b((__NativeAlias_j_84a516) activity);
    }

    protected Object a() {
        String str;
        if (this.f19439r.getApplication() instanceof v8.b) {
            return ((InterfaceC0353a) n8.a.a(this.f19440s, InterfaceC0353a.class)).b().a(this.f19439r).build();
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Hilt Activity must be attached to an @HiltAndroidApp Application. ");
        if (Application.class.equals(this.f19439r.getApplication().getClass())) {
            str = "Did you forget to specify your Application's class name in your manifest's <application />'s android:name attribute?";
        } else {
            str = "Found: " + this.f19439r.getApplication().getClass();
        }
        sb2.append(str);
        throw new IllegalStateException(sb2.toString());
    }

    public final f b() {
        return ((b) this.f19440s).c();
    }

    @Override // v8.b
    public Object d() {
        if (this.f19437p == null) {
            synchronized (this.f19438q) {
                try {
                    if (this.f19437p == null) {
                        this.f19437p = a();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f19437p;
    }
}
