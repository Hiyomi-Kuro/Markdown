package androidx.fragment.app;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.view.LayoutInflater;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class n extends w4.k {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final Activity f4492p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Context f4493q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final Handler f4494r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final int f4495s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    final androidx.fragment.app.q f4496t;

    n(j jVar) {
        this(jVar, jVar, new Handler(), 0);
    }

    Activity i() {
        return this.f4492p;
    }

    Context j() {
        return this.f4493q;
    }

    public Handler m() {
        return this.f4494r;
    }

    public abstract void p(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr);

    public abstract Object r();

    public abstract LayoutInflater y();

    public abstract void z();

    n(Activity activity, Context context, Handler handler, int i10) {
        this.f4496t = new r();
        this.f4492p = activity;
        this.f4493q = (Context) e4.h.h(context, "context == null");
        this.f4494r = (Handler) e4.h.h(handler, "handler == null");
        this.f4495s = i10;
    }
}
