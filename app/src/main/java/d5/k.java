package d5;

import androidx.glance.appwidget.protobuf.v;
import java.io.InputStream;
import java.io.OutputStream;
import m9.t;
import p4.a0;
import y8.n0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class k implements a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final k f9278a = new k();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final e f9279b;

    static {
        e eVarW = e.W();
        t.d(eVarW, "getDefaultInstance()");
        f9279b = eVarW;
    }

    private k() {
    }

    @Override // p4.a0
    public Object b(InputStream inputStream, c9.e eVar) {
        try {
            e eVarZ = e.Z(inputStream);
            t.d(eVarZ, "parseFrom(input)");
            return eVarZ;
        } catch (v e10) {
            throw k.<RuntimeException>sneakyThrow(new p4.d("Cannot read proto.", e10));
        }
    }

    @Override // p4.a0
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public e a() {
        return f9279b;
    }

    public Object e(e eVar, OutputStream outputStream, c9.e eVar2) {
        eVar.i(outputStream);
        return n0.f23721a;
    }

    @Override
    public Object c(Object serializer, OutputStream outputStream, c9.e context) {
        return e((e) serializer, outputStream, context);
    }


    @SuppressWarnings("unchecked")
    private static <T extends Throwable> RuntimeException sneakyThrow(Throwable throwable) throws T {
        throw (T) throwable;
    }
}
