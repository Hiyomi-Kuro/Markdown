package i0;

import android.app.PendingIntent;
import android.content.Context;
import android.os.Build;
import android.view.textclassifier.TextClassification;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class s0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final s0 f11787a = new s0();

    private s0() {
    }

    public final void a(Context context, TextClassification textClassification) {
        String text = textClassification.getText();
        b(PendingIntent.getActivity(context, text != null ? text.hashCode() : 0, textClassification.getIntent(), 201326592));
    }

    public final void b(PendingIntent pendingIntent) {
        if (Build.VERSION.SDK_INT >= 34) {
            p0.f11773a.a(pendingIntent);
        } else {
            try { pendingIntent.send(); } catch (PendingIntent.CanceledException failure) { throw y8.y.nativeRethrow(failure); }
        }
    }
}
