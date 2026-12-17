package y2;

import android.view.Choreographer;
import android.view.inputmethod.EditorInfo;
import java.util.Spliterator;
import java.util.concurrent.Executor;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.IntCompanionObject;
import t2.v2;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class d1 {
    public static final Executor d(final Choreographer choreographer) {
        return new Executor() { // from class: y2.b1
            @Override // java.util.concurrent.Executor
            public final void execute(Runnable runnable) {
                d1.e(choreographer, runnable);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(Choreographer choreographer, final Runnable runnable) {
        choreographer.postFrameCallback(new Choreographer.FrameCallback() { // from class: y2.c1
            @Override // android.view.Choreographer.FrameCallback
            public final void doFrame(long j10) {
                d1.f(runnable, j10);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f(Runnable runnable, long j10) {
        runnable.run();
    }

    private static final boolean g(int i10, int i11) {
        return (i10 & i11) == i11;
    }

    public static final void h(EditorInfo editorInfo, t tVar, w0 w0Var) {
        int iE = tVar.e();
        s.a aVar = s.f23512b;
        int i10 = 6;
        if (s.m(iE, aVar.a())) {
            if (!tVar.h()) {
                i10 = 0;
            }
        } else if (s.m(iE, aVar.e())) {
            i10 = 1;
        } else if (s.m(iE, aVar.c())) {
            i10 = 2;
        } else if (s.m(iE, aVar.d())) {
            i10 = 5;
        } else if (s.m(iE, aVar.f())) {
            i10 = 7;
        } else if (s.m(iE, aVar.g())) {
            i10 = 3;
        } else if (s.m(iE, aVar.h())) {
            i10 = 4;
        } else if (!s.m(iE, aVar.b())) {
            throw new IllegalStateException("invalid ImeAction");
        }
        editorInfo.imeOptions = i10;
        tVar.g();
        int iF = tVar.f();
        z.a aVar2 = z.f23553b;
        if (z.n(iF, aVar2.h())) {
            editorInfo.inputType = 1;
        } else if (z.n(iF, aVar2.a())) {
            editorInfo.inputType = 1;
            editorInfo.imeOptions |= IntCompanionObject.MIN_VALUE;
        } else if (z.n(iF, aVar2.d())) {
            editorInfo.inputType = 2;
        } else if (z.n(iF, aVar2.g())) {
            editorInfo.inputType = 3;
        } else if (z.n(iF, aVar2.j())) {
            editorInfo.inputType = 17;
        } else if (z.n(iF, aVar2.c())) {
            editorInfo.inputType = 33;
        } else if (z.n(iF, aVar2.f())) {
            editorInfo.inputType = 129;
        } else if (z.n(iF, aVar2.e())) {
            editorInfo.inputType = 18;
        } else {
            if (!z.n(iF, aVar2.b())) {
                throw new IllegalStateException("Invalid Keyboard Type");
            }
            editorInfo.inputType = 8194;
        }
        if (!tVar.h() && g(editorInfo.inputType, 1)) {
            editorInfo.inputType |= 131072;
            if (s.m(tVar.e(), aVar.a())) {
                editorInfo.imeOptions |= 1073741824;
            }
        }
        if (g(editorInfo.inputType, 1)) {
            int iC = tVar.c();
            y.a aVar3 = y.f23544b;
            if (y.i(iC, aVar3.a())) {
                editorInfo.inputType |= 4096;
            } else if (y.i(iC, aVar3.e())) {
                editorInfo.inputType |= ConstantsKt.DEFAULT_BUFFER_SIZE;
            } else if (y.i(iC, aVar3.c())) {
                editorInfo.inputType |= Spliterator.SUBSIZED;
            }
            if (tVar.b()) {
                editorInfo.inputType |= 32768;
            }
        }
        editorInfo.initialSelStart = v2.n(w0Var.k());
        editorInfo.initialSelEnd = v2.i(w0Var.k());
        i4.c.f(editorInfo, w0Var.l());
        editorInfo.imeOptions |= 33554432;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void i(EditorInfo editorInfo) {
        if (androidx.emoji2.text.f.k()) {
            androidx.emoji2.text.f.c().x(editorInfo);
        }
    }
}
