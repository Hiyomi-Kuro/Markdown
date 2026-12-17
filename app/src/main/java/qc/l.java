package qc;

import java.util.concurrent.CancellationException;
import oc.h1;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
abstract /* synthetic */ class l {
    public static final void a(s sVar, Throwable th) {
        CancellationException cancellationExceptionA = null;
        if (th != null) {
            cancellationExceptionA = th instanceof CancellationException ? (CancellationException) th : null;
            if (cancellationExceptionA == null) {
                cancellationExceptionA = h1.a("Channel was consumed, consumer had failed", th);
            }
        }
        sVar.d(cancellationExceptionA);
    }
}
