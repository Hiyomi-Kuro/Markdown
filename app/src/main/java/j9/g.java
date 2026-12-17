package j9;

import java.io.File;
import lc.p;
import m9.t;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class g extends f {
    public static String a(File file) {
        t.e(file, "<this>");
        String name = file.getName();
        t.d(name, "getName(...)");
        return p.C0(name, '.', "");
    }
}
