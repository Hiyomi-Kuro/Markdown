package d2;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.SuspendPointerInputElement;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class q0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final r f9136a = new r(z8.u.l());

    public static final s0 a(PointerInputEventHandler pointerInputEventHandler) {
        return new t0(null, null, null, pointerInputEventHandler);
    }

    /** Synthetic accessor retained from q0.smali: ()Ld2/r;. */
    public static final r b() {
        return f9136a;
    }

    public static final k1.n c(k1.n nVar, Object obj, PointerInputEventHandler pointerInputEventHandler) {
        return nVar.e(new SuspendPointerInputElement(obj, null, null, pointerInputEventHandler, 6, null));
    }

    public static final k1.n d(k1.n nVar, Object obj, Object obj2, PointerInputEventHandler pointerInputEventHandler) {
        return nVar.e(new SuspendPointerInputElement(obj, obj2, null, pointerInputEventHandler, 4, null));
    }
}
