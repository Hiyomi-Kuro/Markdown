package p4;

import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class n implements y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final File f16102a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a0 f16103b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final AtomicBoolean f16104c;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    final class a extends e9.d {

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        Object f16105s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        Object f16106t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        /* synthetic */ Object f16107u;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        int f16109w;

        a(c9.e eVar) {
            super(eVar);
        }

        @Override // e9.a
        public final Object z(Object obj) {
            this.f16107u = obj;
            this.f16109w |= IntCompanionObject.MIN_VALUE;
            return n.i(n.this, this);
        }
    }

    public n(File file, a0 a0Var) {
        m9.t.e(file, "file");
        m9.t.e(a0Var, "serializer");
        this.f16102a = file;
        this.f16103b = a0Var;
        this.f16104c = new AtomicBoolean(false);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v11, types: [p4.n] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v2, types: [p4.n] */
    /* JADX WARN: Type inference failed for: r7v21 */
    static /* synthetic */ Object i(n nVar, c9.e eVar) {
        try {
        a continuation;
        if (eVar instanceof a && ((((a) eVar).f16109w & IntCompanionObject.MIN_VALUE) != 0)) {
            continuation = (a) eVar;
            continuation.f16109w -= IntCompanionObject.MIN_VALUE;
        } else {
            continuation = nVar.new a(eVar);
        }
        Object value = continuation.f16107u;
        Object suspended = d9.b.f();
        int state = continuation.f16109w;
        if (state == 2) {
            Closeable stream = (Closeable) continuation.f16105s;
            try {
                y8.y.b(value);
            } catch (Throwable failure) {
                j9.b.a(stream, failure);
                throw y8.y.nativeRethrow(failure);
            }
            j9.b.a(stream, null);
            return value;
        }
        if (state == 1) {
            Closeable stream = (Closeable) continuation.f16106t;
            try {
                y8.y.b(value);
                j9.b.a(stream, null);
                return value;
            } catch (Throwable failure) {
                j9.b.a(stream, failure);
                if (!(failure instanceof FileNotFoundException)) throw y8.y.nativeRethrow(failure);
            }
        } else if (state == 0) {
            y8.y.b(value);
            nVar.f();
            try {
                FileInputStream stream = new FileInputStream(nVar.f16102a);
                Object result;
                try {
                    continuation.f16105s = nVar;
                    continuation.f16106t = stream;
                    continuation.f16109w = 1;
                    result = nVar.f16103b.b(stream, continuation);
                } catch (Throwable failure) {
                    j9.b.a(stream, failure);
                    throw y8.y.nativeRethrow(failure);
                }
                if (result == suspended) return suspended;
                j9.b.a(stream, null);
                return result;
            } catch (FileNotFoundException missing) {
                // The file may have appeared between the open and the existence check.
            }
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        if (!nVar.f16102a.exists()) return nVar.f16103b.a();
        FileInputStream stream = new FileInputStream(nVar.f16102a);
        Object result;
        try {
            continuation.f16105s = stream;
            continuation.f16106t = null;
            continuation.f16109w = 2;
            result = nVar.f16103b.b(stream, continuation);
        } catch (Throwable failure) {
            j9.b.a(stream, failure);
            throw y8.y.nativeRethrow(failure);
        }
        if (result == suspended) return suspended;
        j9.b.a(stream, null);
        return result;
        } catch (IOException failure) { throw y8.y.nativeRethrow(failure); }
    }

    @Override // p4.y
    public Object c(c9.e eVar) {
        return i(this, eVar);
    }

    @Override // p4.c
    public void close() {
        this.f16104c.set(true);
    }

    protected final void f() {
        if (this.f16104c.get()) {
            throw new IllegalStateException("This scope has already been closed.");
        }
    }

    protected final File g() {
        return this.f16102a;
    }

    protected final a0 h() {
        return this.f16103b;
    }
}
