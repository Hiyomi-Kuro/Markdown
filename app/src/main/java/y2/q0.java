package y2;

import android.R;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Log;
import android.view.KeyEvent;
import android.view.inputmethod.CompletionInfo;
import android.view.inputmethod.CorrectionInfo;
import android.view.inputmethod.ExtractedText;
import android.view.inputmethod.ExtractedTextRequest;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputContentInfo;
import java.util.ArrayList;
import java.util.List;
import t2.v2;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class q0 implements InputConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final u f23502a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f23503b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f23504c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private w0 f23505d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f23506e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f23507f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final List f23508g = new ArrayList();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f23509h = true;

    public q0(w0 w0Var, u uVar, boolean z10) {
        this.f23502a = uVar;
        this.f23503b = z10;
        this.f23505d = w0Var;
    }

    private final void b(i iVar) {
        c();
        try {
            this.f23508g.add(iVar);
        } finally {
            d();
        }
    }

    private final boolean c() {
        this.f23504c++;
        return true;
    }

    private final boolean d() {
        int i10 = this.f23504c - 1;
        this.f23504c = i10;
        if (i10 == 0 && !this.f23508g.isEmpty()) {
            this.f23502a.d(z8.u.L0(this.f23508g));
            this.f23508g.clear();
        }
        return this.f23504c > 0;
    }

    private final void e(int i10) {
        sendKeyEvent(new KeyEvent(0, i10));
        sendKeyEvent(new KeyEvent(1, i10));
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean beginBatchEdit() {
        boolean z10 = this.f23509h;
        return z10 ? c() : z10;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean clearMetaKeyStates(int i10) {
        boolean z10 = this.f23509h;
        if (z10) {
            return false;
        }
        return z10;
    }

    @Override // android.view.inputmethod.InputConnection
    public void closeConnection() {
        this.f23508g.clear();
        this.f23504c = 0;
        this.f23509h = false;
        this.f23502a.e(this);
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean commitCompletion(CompletionInfo completionInfo) {
        boolean z10 = this.f23509h;
        if (z10) {
            return false;
        }
        return z10;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean commitContent(InputContentInfo inputContentInfo, int i10, Bundle bundle) {
        boolean z10 = this.f23509h;
        if (z10) {
            return false;
        }
        return z10;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean commitCorrection(CorrectionInfo correctionInfo) {
        boolean z10 = this.f23509h;
        return z10 ? this.f23503b : z10;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean commitText(CharSequence charSequence, int i10) {
        boolean z10 = this.f23509h;
        if (z10) {
            b(new a(String.valueOf(charSequence), i10));
        }
        return z10;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean deleteSurroundingText(int i10, int i11) {
        boolean z10 = this.f23509h;
        if (!z10) {
            return z10;
        }
        b(new g(i10, i11));
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean deleteSurroundingTextInCodePoints(int i10, int i11) {
        boolean z10 = this.f23509h;
        if (!z10) {
            return z10;
        }
        b(new h(i10, i11));
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean endBatchEdit() {
        return d();
    }

    public final void f(w0 w0Var) {
        this.f23505d = w0Var;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean finishComposingText() {
        boolean z10 = this.f23509h;
        if (!z10) {
            return z10;
        }
        b(new o());
        return true;
    }

    public final void g(w0 w0Var, v vVar) {
        if (this.f23509h) {
            f(w0Var);
            if (this.f23507f) {
                vVar.c(this.f23506e, x.a(w0Var));
            }
            v2 v2VarJ = w0Var.j();
            int iL = v2VarJ != null ? v2.l(v2VarJ.r()) : -1;
            v2 v2VarJ2 = w0Var.j();
            vVar.d(v2.l(w0Var.k()), v2.k(w0Var.k()), iL, v2VarJ2 != null ? v2.k(v2VarJ2.r()) : -1);
        }
    }

    @Override // android.view.inputmethod.InputConnection
    public int getCursorCapsMode(int i10) {
        return TextUtils.getCapsMode(this.f23505d.l(), v2.l(this.f23505d.k()), i10);
    }

    @Override // android.view.inputmethod.InputConnection
    public ExtractedText getExtractedText(ExtractedTextRequest extractedTextRequest, int i10) {
        boolean z10 = (i10 & 1) != 0;
        this.f23507f = z10;
        if (z10) {
            this.f23506e = extractedTextRequest != null ? extractedTextRequest.token : 0;
        }
        return x.a(this.f23505d);
    }

    @Override // android.view.inputmethod.InputConnection
    public Handler getHandler() {
        return null;
    }

    @Override // android.view.inputmethod.InputConnection
    public CharSequence getSelectedText(int i10) {
        if (v2.h(this.f23505d.k())) {
            return null;
        }
        return x0.a(this.f23505d).toString();
    }

    @Override // android.view.inputmethod.InputConnection
    public CharSequence getTextAfterCursor(int i10, int i11) {
        return x0.b(this.f23505d, i10).toString();
    }

    @Override // android.view.inputmethod.InputConnection
    public CharSequence getTextBeforeCursor(int i10, int i11) {
        return x0.c(this.f23505d, i10).toString();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // android.view.inputmethod.InputConnection
    public boolean performContextMenuAction(int i10) {
        boolean z10 = this.f23509h;
        if (z10) {
            z10 = false;
            switch (i10) {
                case R.id.selectAll:
                    b(new t0(0, this.f23505d.l().length()));
                    break;
                case R.id.cut:
                    e(277);
                    break;
                case R.id.copy:
                    e(278);
                    break;
                case R.id.paste:
                    e(279);
                    break;
            }
        }
        return z10;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean performEditorAction(int i10) {
        int iA;
        boolean z10 = this.f23509h;
        if (!z10) {
            return z10;
        }
        if (i10 != 0) {
            switch (i10) {
                case 2:
                    iA = s.f23512b.c();
                    break;
                case 3:
                    iA = s.f23512b.g();
                    break;
                case 4:
                    iA = s.f23512b.h();
                    break;
                case 5:
                    iA = s.f23512b.d();
                    break;
                case 6:
                    iA = s.f23512b.b();
                    break;
                case 7:
                    iA = s.f23512b.f();
                    break;
                default:
                    Log.w("RecordingIC", "IME sends unsupported Editor Action: " + i10);
                    iA = s.f23512b.a();
                    break;
            }
        } else {
            iA = s.f23512b.a();
        }
        this.f23502a.c(iA);
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean performPrivateCommand(String str, Bundle bundle) {
        boolean z10 = this.f23509h;
        if (z10) {
            return true;
        }
        return z10;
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
        boolean z14 = this.f23509h;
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
        this.f23502a.b(z16, z17, z10, z11, z12, z13);
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean sendKeyEvent(KeyEvent keyEvent) {
        boolean z10 = this.f23509h;
        if (!z10) {
            return z10;
        }
        this.f23502a.a(keyEvent);
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean setComposingRegion(int i10, int i11) {
        boolean z10 = this.f23509h;
        if (z10) {
            b(new r0(i10, i11));
        }
        return z10;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean setComposingText(CharSequence charSequence, int i10) {
        boolean z10 = this.f23509h;
        if (z10) {
            b(new s0(String.valueOf(charSequence), i10));
        }
        return z10;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean setSelection(int i10, int i11) {
        boolean z10 = this.f23509h;
        if (!z10) {
            return z10;
        }
        b(new t0(i10, i11));
        return true;
    }
}
