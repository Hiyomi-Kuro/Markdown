package y2;

import android.os.Handler;
import android.view.inputmethod.InputConnection;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
class f0 extends b0 {
    public f0(InputConnection inputConnection, l9.l lVar) {
        super(inputConnection, lVar);
    }

    @Override // y2.b0
    protected final void b(InputConnection inputConnection) {
        inputConnection.closeConnection();
    }

    @Override // y2.b0, android.view.inputmethod.InputConnection
    public final boolean deleteSurroundingTextInCodePoints(int i10, int i11) {
        InputConnection inputConnectionC = c();
        if (inputConnectionC != null) {
            return inputConnectionC.deleteSurroundingTextInCodePoints(i10, i11);
        }
        return false;
    }

    @Override // y2.b0, android.view.inputmethod.InputConnection
    public final Handler getHandler() {
        InputConnection inputConnectionC = c();
        if (inputConnectionC != null) {
            return inputConnectionC.getHandler();
        }
        return null;
    }
}
