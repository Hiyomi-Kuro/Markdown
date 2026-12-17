package j8;

import android.os.Bundle;
import android.os.Handler;
import android.os.ResultReceiver;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class g extends ResultReceiver {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    final /* synthetic */ o7.g f12899p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    g(h hVar, Handler handler, o7.g gVar) {
        super(handler);
        this.f12899p = gVar;
    }

    @Override // android.os.ResultReceiver
    public final void onReceiveResult(int i10, Bundle bundle) {
        this.f12899p.c(null);
    }
}
