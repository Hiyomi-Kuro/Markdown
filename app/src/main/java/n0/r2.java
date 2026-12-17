package n0;

import android.R;
import android.os.Build;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Log;
import android.view.KeyEvent;
import android.view.inputmethod.CompletionInfo;
import android.view.inputmethod.CorrectionInfo;
import android.view.inputmethod.ExtractedText;
import android.view.inputmethod.ExtractedTextRequest;
import android.view.inputmethod.HandwritingGesture;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputContentInfo;
import android.view.inputmethod.PreviewableHandwritingGesture;
import androidx.compose.ui.platform.t4;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.function.IntConsumer;
import t2.v2;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class r2 implements InputConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a2 f14657a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f14658b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final d0.__NativeAlias_p1_98c4c2 f14659c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final p0.n2 f14660d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final t4 f14661e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f14662f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private y2.w0 f14663g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f14664h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f14665i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final List f14666j = new ArrayList();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f14667k = true;

    public r2(y2.w0 w0Var, a2 a2Var, boolean z10, d0.__NativeAlias_p1_98c4c2 p1Var, p0.n2 n2Var, t4 t4Var) {
        this.f14657a = a2Var;
        this.f14658b = z10;
        this.f14659c = p1Var;
        this.f14660d = n2Var;
        this.f14661e = t4Var;
        this.f14663g = w0Var;
    }

    private final void c(y2.i iVar) {
        d();
        try {
            this.f14666j.add(iVar);
        } finally {
            e();
        }
    }

    private final boolean d() {
        this.f14662f++;
        return true;
    }

    private final boolean e() {
        int i10 = this.f14662f - 1;
        this.f14662f = i10;
        if (i10 == 0 && !this.f14666j.isEmpty()) {
            this.f14657a.d(z8.u.L0(this.f14666j));
            this.f14666j.clear();
        }
        return this.f14662f > 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final y8.n0 f(r2 r2Var, y2.i iVar) {
        r2Var.c(iVar);
        return y8.n0.f23721a;
    }

    private final void g(int i10) {
        sendKeyEvent(new KeyEvent(0, i10));
        sendKeyEvent(new KeyEvent(1, i10));
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean beginBatchEdit() {
        boolean z10 = this.f14667k;
        return z10 ? d() : z10;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean clearMetaKeyStates(int i10) {
        boolean z10 = this.f14667k;
        if (z10) {
            return false;
        }
        return z10;
    }

    @Override // android.view.inputmethod.InputConnection
    public void closeConnection() {
        this.f14666j.clear();
        this.f14662f = 0;
        this.f14667k = false;
        this.f14657a.e(this);
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean commitCompletion(CompletionInfo completionInfo) {
        boolean z10 = this.f14667k;
        if (z10) {
            return false;
        }
        return z10;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean commitContent(InputContentInfo inputContentInfo, int i10, Bundle bundle) {
        boolean z10 = this.f14667k;
        if (z10) {
            return false;
        }
        return z10;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean commitCorrection(CorrectionInfo correctionInfo) {
        boolean z10 = this.f14667k;
        return z10 ? this.f14658b : z10;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean commitText(CharSequence charSequence, int i10) {
        boolean z10 = this.f14667k;
        if (z10) {
            c(new y2.a(String.valueOf(charSequence), i10));
        }
        return z10;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean deleteSurroundingText(int i10, int i11) {
        boolean z10 = this.f14667k;
        if (!z10) {
            return z10;
        }
        c(new y2.g(i10, i11));
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean deleteSurroundingTextInCodePoints(int i10, int i11) {
        boolean z10 = this.f14667k;
        if (!z10) {
            return z10;
        }
        c(new y2.h(i10, i11));
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean endBatchEdit() {
        return e();
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean finishComposingText() {
        boolean z10 = this.f14667k;
        if (!z10) {
            return z10;
        }
        c(new y2.o());
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public int getCursorCapsMode(int i10) {
        return TextUtils.getCapsMode(this.f14663g.l(), v2.l(this.f14663g.k()), i10);
    }

    @Override // android.view.inputmethod.InputConnection
    public ExtractedText getExtractedText(ExtractedTextRequest extractedTextRequest, int i10) {
        boolean z10 = (i10 & 1) != 0;
        this.f14665i = z10;
        if (z10) {
            this.f14664h = extractedTextRequest != null ? extractedTextRequest.token : 0;
        }
        return s2.b(this.f14663g);
    }

    @Override // android.view.inputmethod.InputConnection
    public Handler getHandler() {
        return null;
    }

    @Override // android.view.inputmethod.InputConnection
    public CharSequence getSelectedText(int i10) {
        if (v2.h(this.f14663g.k())) {
            return null;
        }
        return y2.x0.a(this.f14663g).toString();
    }

    @Override // android.view.inputmethod.InputConnection
    public CharSequence getTextAfterCursor(int i10, int i11) {
        return y2.x0.b(this.f14663g, i10).toString();
    }

    @Override // android.view.inputmethod.InputConnection
    public CharSequence getTextBeforeCursor(int i10, int i11) {
        return y2.x0.c(this.f14663g, i10).toString();
    }

    public final void h(y2.w0 w0Var) {
        this.f14663g = w0Var;
    }

    public final void i(y2.w0 w0Var, b2 b2Var) {
        if (this.f14667k) {
            h(w0Var);
            if (this.f14665i) {
                b2Var.c(this.f14664h, s2.b(w0Var));
            }
            v2 v2VarJ = w0Var.j();
            int iL = v2VarJ != null ? v2.l(v2VarJ.r()) : -1;
            v2 v2VarJ2 = w0Var.j();
            b2Var.d(v2.l(w0Var.k()), v2.k(w0Var.k()), iL, v2VarJ2 != null ? v2.k(v2VarJ2.r()) : -1);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // android.view.inputmethod.InputConnection
    public boolean performContextMenuAction(int i10) {
        boolean z10 = this.f14667k;
        if (z10) {
            z10 = false;
            switch (i10) {
                case R.id.selectAll:
                    c(new y2.t0(0, this.f14663g.l().length()));
                    break;
                case R.id.cut:
                    g(277);
                    break;
                case R.id.copy:
                    g(278);
                    break;
                case R.id.paste:
                    g(279);
                    break;
            }
        }
        return z10;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean performEditorAction(int i10) {
        int iA;
        boolean z10 = this.f14667k;
        if (!z10) {
            return z10;
        }
        if (i10 != 0) {
            switch (i10) {
                case 2:
                    iA = y2.s.f23512b.c();
                    break;
                case 3:
                    iA = y2.s.f23512b.g();
                    break;
                case 4:
                    iA = y2.s.f23512b.h();
                    break;
                case 5:
                    iA = y2.s.f23512b.d();
                    break;
                case 6:
                    iA = y2.s.f23512b.b();
                    break;
                case 7:
                    iA = y2.s.f23512b.f();
                    break;
                default:
                    Log.w("RecordingIC", "IME sends unsupported Editor Action: " + i10);
                    iA = y2.s.f23512b.a();
                    break;
            }
        } else {
            iA = y2.s.f23512b.a();
        }
        this.f14657a.c(iA);
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public void performHandwritingGesture(HandwritingGesture handwritingGesture, Executor executor, IntConsumer intConsumer) {
        if (Build.VERSION.SDK_INT >= 34) {
            f.f14599a.b(this.f14659c, this.f14660d, handwritingGesture, this.f14661e, executor, intConsumer, new l9.l() { // from class: n0.q2
                @Override // l9.l
                public final Object m(Object obj) {
                    return r2.f(r2.this, (y2.i) obj);
                }
            });
        }
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean performPrivateCommand(String str, Bundle bundle) {
        boolean z10 = this.f14667k;
        if (z10) {
            return true;
        }
        return z10;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean previewHandwritingGesture(PreviewableHandwritingGesture previewableHandwritingGesture, CancellationSignal cancellationSignal) {
        if (Build.VERSION.SDK_INT >= 34) {
            return f.f14599a.d(this.f14659c, this.f14660d, previewableHandwritingGesture, cancellationSignal);
        }
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean reportFullscreenMode(boolean z10) {
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean requestCursorUpdates(int i10) {
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14 = this.f14667k;
        if (!z14) {
            return z14;
        }
        boolean z15 = false;
        boolean z16 = (i10 & 1) != 0;
        boolean z17 = (i10 & 2) != 0;
        int i11 = Build.VERSION.SDK_INT;
        if (i11 >= 33) {
            boolean z18 = (i10 & 16) != 0;
            boolean z19 = (i10 & 8) != 0;
            boolean z20 = (i10 & 4) != 0;
            if (i11 >= 34 && (i10 & 32) != 0) {
                z15 = true;
            }
            if (z18 || z19 || z20 || z15) {
                z13 = z15;
                z12 = z20;
                z11 = z19;
                z10 = z18;
            } else if (i11 >= 34) {
                z10 = true;
                z11 = true;
                z12 = true;
                z13 = true;
            } else {
                z13 = z15;
                z10 = true;
                z11 = true;
                z12 = true;
            }
        } else {
            z10 = true;
            z11 = true;
            z12 = false;
            z13 = false;
        }
        this.f14657a.b(z16, z17, z10, z11, z12, z13);
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean sendKeyEvent(KeyEvent keyEvent) {
        boolean z10 = this.f14667k;
        if (!z10) {
            return z10;
        }
        this.f14657a.a(keyEvent);
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean setComposingRegion(int i10, int i11) {
        boolean z10 = this.f14667k;
        if (z10) {
            c(new y2.r0(i10, i11));
        }
        return z10;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean setComposingText(CharSequence charSequence, int i10) {
        boolean z10 = this.f14667k;
        if (z10) {
            c(new y2.s0(String.valueOf(charSequence), i10));
        }
        return z10;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean setSelection(int i10, int i11) {
        boolean z10 = this.f14667k;
        if (!z10) {
            return z10;
        }
        c(new y2.t0(i10, i11));
        return true;
    }
}
