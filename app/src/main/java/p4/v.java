package p4;

import java.io.File;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class v {
    public static final t a(File file) {
        m9.t.e(file, "file");
        String absolutePath;
        try { absolutePath = file.getCanonicalFile().getAbsolutePath(); }
        catch (java.io.IOException failure) { throw y8.y.nativeRethrow(failure); }
        m9.t.d(absolutePath, "file.canonicalFile.absolutePath");
        return u.a(absolutePath);
    }
}
