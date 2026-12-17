package hd;

import c9.e;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import kd.g;
import lc.p;
import m9.k;
import m9.t;
import p4.a0;
import p4.d;
import y8.n0;
import yc.i;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class c implements a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f11673a;

    public c(g gVar) {
        t.e(gVar, "defaultQuickActionKind");
        this.f11673a = new b.Loaded(gVar.toString(), (String) null, (String) null, (String) null, 14, (k) null);
    }

    @Override // p4.a0
    public Object b(InputStream inputStream, e eVar) {
        try {
            return (b) dd.b.f9474d.a(b.INSTANCE.serializer(), p.x(j9.a.c(inputStream)));
        } catch (i e10) {
            throw c.<RuntimeException>sneakyThrow(new d("Failed to read widget state: " + e10.getMessage(), null, 2, null));
        }
    }

    @Override // p4.a0
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public b a() {
        return this.f11673a;
    }

    public Object e(b bVar, OutputStream outputStream, e eVar) throws IOException {
        try {
            outputStream.write(p.y(dd.b.f9474d.b(b.INSTANCE.serializer(), bVar)));
            n0 n0Var = n0.f23721a;
            j9.b.a(outputStream, null);
            return n0.f23721a;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                j9.b.a(outputStream, th);
                throw th2;
            }
        }
    }

    @Override
    public Object c(Object serializer, OutputStream outputStream, c9.e context) {
        try {
            return e((b) serializer, outputStream, context);
        } catch (IOException exception) {
            throw c.<RuntimeException>sneakyThrow(exception);
        }
    }


    @SuppressWarnings("unchecked")
    private static <T extends Throwable> RuntimeException sneakyThrow(Throwable throwable) throws T {
        throw (T) throwable;
    }
}
