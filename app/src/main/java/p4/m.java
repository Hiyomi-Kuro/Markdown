package p4;

import android.os.Build;
import java.io.File;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class m {
    public static final boolean a(File file, File file2) {
        m9.t.e(file, "<this>");
        m9.t.e(file2, "toFile");
        return Build.VERSION.SDK_INT >= 26 ? a.f15897a.a(file, file2) : file.renameTo(file2);
    }
}
