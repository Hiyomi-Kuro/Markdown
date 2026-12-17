package n0;

import android.os.CancellationSignal;
import android.view.inputmethod.HandwritingGesture;
import android.view.inputmethod.PreviewableHandwritingGesture;
import androidx.compose.ui.platform.t4;
import java.util.concurrent.Executor;
import java.util.function.IntConsumer;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f f14599a = new f();

    private f() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c(IntConsumer intConsumer, int i10) {
        intConsumer.accept(i10);
    }

    public final void b(d0.__NativeAlias_p1_98c4c2 p1Var, p0.n2 n2Var, HandwritingGesture handwritingGesture, t4 t4Var, Executor executor, final IntConsumer intConsumer, l9.l lVar) {
        final int iG = p1Var != null ? y1.f14676a.g(p1Var, handwritingGesture, n2Var, t4Var, lVar) : 3;
        if (intConsumer == null) {
            return;
        }
        if (executor != null) {
            executor.execute(new Runnable() { // from class: n0.e
                @Override // java.lang.Runnable
                public final void run() {
                    f.c(intConsumer, iG);
                }
            });
        } else {
            intConsumer.accept(iG);
        }
    }

    public final boolean d(d0.__NativeAlias_p1_98c4c2 p1Var, p0.n2 n2Var, PreviewableHandwritingGesture previewableHandwritingGesture, CancellationSignal cancellationSignal) {
        if (p1Var != null) {
            return y1.f14676a.r(p1Var, previewableHandwritingGesture, n2Var, cancellationSignal);
        }
        return false;
    }
}
