package j8;

import android.app.Activity;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import com.google.android.play.core.common.PlayCoreDialogWrapperActivity;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class h implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final m f12900a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Handler f12901b = new Handler(Looper.getMainLooper());

    h(m mVar) {
        this.f12900a = mVar;
    }

    @Override // j8.c
    public final o7.f a(Activity activity, b bVar) {
        if (bVar.b()) {
            return o7.i.b(null);
        }
        Intent intent = new Intent(activity, (Class<?>) PlayCoreDialogWrapperActivity.class);
        intent.putExtra("confirmation_intent", bVar.a());
        intent.putExtra("window_flags", activity.getWindow().getDecorView().getWindowSystemUiVisibility());
        o7.g gVar = new o7.g();
        intent.putExtra("result_receiver", new g(this, this.f12901b, gVar));
        activity.startActivity(intent);
        return gVar.a();
    }

    @Override // j8.c
    public final o7.f b() {
        return this.f12900a.a();
    }
}
