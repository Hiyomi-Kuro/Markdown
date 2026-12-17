package cb;

import bb.n;
import ib.g;
import java.io.IOException;
import java.io.InputStream;
import m9.t;
import y8.c0;
import y8.v;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class c {
    public static final v a(InputStream inputStream) throws IOException {
        n nVarW;
        t.e(inputStream, "<this>");
        try {
            a aVarA = a.f7222g.a(inputStream);
            if (aVarA.h()) {
                g gVarD = g.d();
                b.a(gVarD);
                nVarW = n.W(inputStream, gVarD);
            } else {
                nVarW = null;
            }
            v vVarA = c0.a(nVarW, aVarA);
            j9.b.a(inputStream, null);
            return vVarA;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                j9.b.a(inputStream, th);
                throw th2;
            }
        }
    }
}
