package y;

import android.content.ClipData;
import androidx.compose.ui.platform.x1;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f23308a = new a();

    private a() {
    }

    public static final boolean a(x1 x1Var) {
        if (x1Var == null) {
            return false;
        }
        return x1Var.a().getDescription().hasMimeType("text/*");
    }

    public static final t2.e b(x1 x1Var) {
        CharSequence text;
        ClipData.Item itemAt = x1Var.a().getItemAt(0);
        if (itemAt == null || (text = itemAt.getText()) == null) {
            return null;
        }
        return b.a(text);
    }

    public static final x1 c(t2.e eVar) {
        if (eVar == null) {
            return null;
        }
        return new x1(ClipData.newPlainText("plain text", b.b(eVar)));
    }
}
