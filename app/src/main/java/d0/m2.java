package d0;

import android.view.InputDevice;
import android.view.KeyEvent;
import androidx.compose.ui.platform.k4;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class m2 {

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class a implements l9.l {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ p1.h f8761p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ __NativeAlias_p1_98c4c2 f8762q;

        a(p1.h hVar, __NativeAlias_p1_98c4c2 p1Var) {
            this.f8761p = hVar;
            this.f8762q = p1Var;
        }

        public final Boolean a(KeyEvent keyEvent) {
            InputDevice device = keyEvent.getDevice();
            boolean zP = false;
            if (device != null && device.supportsSource(513) && !device.isVirtual() && b2.c.e(b2.d.b(keyEvent), b2.c.f6185a.a()) && keyEvent.getSource() != 257) {
                if (m2.c(keyEvent, 19)) {
                    zP = this.f8761p.p(androidx.compose.ui.focus.d.f2344b.h());
                } else if (m2.c(keyEvent, 20)) {
                    zP = this.f8761p.p(androidx.compose.ui.focus.d.f2344b.a());
                } else if (m2.c(keyEvent, 21)) {
                    zP = this.f8761p.p(androidx.compose.ui.focus.d.f2344b.d());
                } else if (m2.c(keyEvent, 22)) {
                    zP = this.f8761p.p(androidx.compose.ui.focus.d.f2344b.g());
                } else if (m2.c(keyEvent, 23)) {
                    k4 k4VarL = this.f8762q.l();
                    if (k4VarL != null) {
                        k4VarL.b();
                    }
                    zP = true;
                }
            }
            return Boolean.valueOf(zP);
        }

        @Override // l9.l
        public /* bridge */ /* synthetic */ Object m(Object obj) {
            return a(((b2.b) obj).f());
        }
    }

    public static final k1.n b(k1.n nVar, __NativeAlias_p1_98c4c2 p1Var, p1.h hVar) {
        return androidx.compose.ui.input.key.a.b(nVar, new a(hVar, p1Var));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean c(KeyEvent keyEvent, int i10) {
        return b2.f.b(b2.d.a(keyEvent)) == i10;
    }
}
