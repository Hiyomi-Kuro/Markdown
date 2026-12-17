package u4;

import android.text.Editable;
import androidx.emoji2.text.o;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class b extends Editable.Factory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Object f20255a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile Editable.Factory f20256b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static Class f20257c;

    private b() {
        try {
            f20257c = Class.forName("android.text.DynamicLayout$ChangeWatcher", false, b.class.getClassLoader());
        } catch (Throwable unused) {
        }
    }

    public static Editable.Factory getInstance() {
        if (f20256b == null) {
            synchronized (f20255a) {
                try {
                    if (f20256b == null) {
                        f20256b = new b();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f20256b;
    }

    @Override // android.text.Editable.Factory
    public Editable newEditable(CharSequence charSequence) {
        Class cls = f20257c;
        return cls != null ? o.c(cls, charSequence) : super.newEditable(charSequence);
    }
}
