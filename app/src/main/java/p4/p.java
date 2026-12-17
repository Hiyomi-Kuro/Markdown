package p4;

import java.io.File;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.IntCompanionObject;
import y8.n0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class p implements f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final File f16118a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a0 f16119b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final t f16120c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final l9.a f16121d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final AtomicBoolean f16122e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final xc.a f16123f;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class a extends e9.d {

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        Object f16124s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        Object f16125t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        boolean f16126u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        /* synthetic */ Object f16127v;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        int f16129x;

        final p w;

        a(p pVar, c9.e eVar) {
            super(eVar);
            this.w = pVar;
        }

        @Override // e9.a
        public final Object z(Object obj) {
            this.f16127v = obj;
            this.f16129x |= IntCompanionObject.MIN_VALUE;
            return this.w.a(null, this);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class b extends e9.d {

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        Object f16130s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        Object f16131t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        Object f16132u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        Object f16133v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        /* synthetic */ Object f16134w;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        int f16136y;

        final p x;

        b(p pVar, c9.e eVar) {
            super(eVar);
            this.x = pVar;
        }

        @Override // e9.a
        public final Object z(Object obj) {
            this.f16134w = obj;
            this.f16136y |= IntCompanionObject.MIN_VALUE;
            return this.x.e(null, this);
        }
    }

    public p(File file, a0 a0Var, t tVar, l9.a aVar) {
        m9.t.e(file, "file");
        m9.t.e(a0Var, "serializer");
        m9.t.e(tVar, "coordinator");
        m9.t.e(aVar, "onClose");
        this.f16118a = file;
        this.f16119b = a0Var;
        this.f16120c = tVar;
        this.f16121d = aVar;
        this.f16122e = new AtomicBoolean(false);
        this.f16123f = xc.c.b(false, 1, null);
    }

    private final void f() {
        if (this.f16122e.get()) {
            throw new IllegalStateException("StorageConnection has already been disposed.");
        }
    }

    private final void g(File file) throws IOException {
        File parentFile = file.getCanonicalFile().getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
            if (parentFile.isDirectory()) {
                return;
            }
            throw new IOException("Unable to create parent directories of " + file);
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0073 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:29:0x0075  */
    /* JADX WARN: Code duplicated, block: B:31:0x007b A[Catch: all -> 0x007c, TRY_ENTER, TRY_LEAVE, TryCatch #3 {all -> 0x007c, blocks: (B:31:0x007b, B:40:0x008c, B:39:0x0089, B:36:0x0084), top: B:52:0x0022, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:44:0x0094  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12, types: [p4.p] */
    /* JADX WARN: Type inference failed for: r0v14, types: [p4.p] */
    /* JADX WARN: Type inference failed for: r0v17 */
    /* JADX WARN: Type inference failed for: r0v18 */
    /* JADX WARN: Type inference failed for: r0v19 */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, p4.p$a] */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4, types: [p4.p] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r8v0, types: [l9.q] */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v14, types: [boolean] */
    /* JADX WARN: Type inference failed for: r8v15 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v9 */
    @Override // p4.f0
    public Object a(l9.q qVar, c9.e eVar) {
        try {
        a aVar;
        p owner = this;
        Throwable th;
        c cVar;
        boolean zB = false;
        boolean r10;
        p r11;
        if (eVar instanceof a) {
            a aVar2 = (a) eVar;
            int i10 = aVar2.f16129x;
            if ((i10 & IntCompanionObject.MIN_VALUE) != 0) {
                aVar2.f16129x = i10 - IntCompanionObject.MIN_VALUE;
                aVar = aVar2;
            } else {
                aVar = new a(this, eVar);
            }
        } else {
            aVar = new a(this, eVar);
        }
        Object obj = aVar.f16127v;
        Object objF = d9.b.f();
        int i11 = aVar.f16129x;
        try {
            if (i11 != 0) {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                zB = aVar.f16126u;
                cVar = (c) aVar.f16125t;
                owner = (p) aVar.f16124s;
                try {
                    y8.y.b(obj);
                    r11 = owner;
                    r10 = zB;
                    try {
                        cVar.close();
                        th = null;
                    } catch (Throwable th2) {
                        th = th2;
                    }
                    if (th == null) {
                        throw th;
                    }
                    if (r10) {
                        xc.a.C0396a.c(r11.f16123f, null, 1, null);
                    }
                    return obj;
                } catch (Throwable th3) {
                    th = th3;
                    try {
                        cVar.close();
                    } catch (Throwable th4) {
                        y8.g.a(th, th4);
                    }
                    throw th;
                }
            }
            y8.y.b(obj);
            f();
            zB = xc.a.C0396a.b(this.f16123f, null, 1, null);
            try {
                n nVar = new n(this.f16118a, this.f16119b);
                try {
                    Boolean boolA = e9.b.a(zB);
                    aVar.f16124s = this;
                    aVar.f16125t = nVar;
                    aVar.f16126u = zB;
                    aVar.f16129x = 1;
                    Object objL = qVar.l(nVar, boolA, aVar);
                    if (objL == objF) {
                        return objF;
                    }
                    obj = objL;
                    r10 = zB;
                    r11 = this;
                    cVar = nVar;
                    cVar.close();
                    th = null;
                    if (th == null) {
                        throw th;
                    }
                    if (r10) {
                        xc.a.C0396a.c(r11.f16123f, null, 1, null);
                    }
                    return obj;
                } catch (Throwable th5) {
                    th = th5;
                    cVar = nVar;
                    cVar.close();
                    throw th;
                }
            } catch (Throwable th6) {
                th = th6;
                owner = this;
                if (zB) {
                    xc.a.C0396a.c(owner.f16123f, null, 1, null);
                }
                throw th;
            }
        } catch (Throwable th7) {
            th = th7;
            if (zB) {
                xc.a.C0396a.c(owner.f16123f, null, 1, null);
            }
            throw th;
        }

        } catch (Throwable failure) {
            throw y8.y.nativeRethrow(failure);
        }
    }

    @Override // p4.f0
    public t b() {
        return this.f16120c;
    }

    @Override // p4.c
    public void close() {
        this.f16122e.set(true);
        this.f16121d.b();
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00bb A[Catch: all -> 0x00f0, IOException -> 0x00f2, TRY_ENTER, TryCatch #0 {all -> 0x00f0, blocks: (B:35:0x00bb, B:37:0x00c1, B:40:0x00ca, B:41:0x00ef, B:46:0x00f5, B:49:0x00fd, B:58:0x010c, B:60:0x0112, B:61:0x0115, B:56:0x010a, B:55:0x0107, B:24:0x007a, B:25:0x0096), top: B:64:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:49:0x00fd A[Catch: all -> 0x00f0, IOException -> 0x00f2, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x00f0, blocks: (B:35:0x00bb, B:37:0x00c1, B:40:0x00ca, B:41:0x00ef, B:46:0x00f5, B:49:0x00fd, B:58:0x010c, B:60:0x0112, B:61:0x0115, B:56:0x010a, B:55:0x0107, B:24:0x007a, B:25:0x0096), top: B:64:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [int, xc.a] */
    @Override // p4.f0
    public Object e(l9.p writer, c9.e continuation) {
        b state;
        if (continuation instanceof b && ((((b) continuation).f16136y & IntCompanionObject.MIN_VALUE) != 0)) {
            state = (b) continuation; state.f16136y &= ~IntCompanionObject.MIN_VALUE;
        } else state = new b(this, continuation);
        Object result = state.f16134w, suspended = d9.b.f();
        xc.a lock;
        File temporary;
        q output;
        int label = state.f16136y;
        if (label == 0) {
            y8.y.b(result);
            f();
            try { g(this.f16118a); } catch (Throwable failure) { throw y8.y.nativeRethrow(failure); }
            lock = this.f16123f;
            state.f16130s = this; state.f16131t = writer; state.f16132u = lock; state.f16136y = 1;
            if (lock.d(null, state) == suspended) return suspended;
            label = 1;
        } else if (label == 1) {
            lock = (xc.a) state.f16132u; writer = (l9.p) state.f16131t;
            y8.y.b(result);
        } else if (label == 2) {
            lock = (xc.a) state.f16131t; temporary = (File) state.f16132u; output = (q) state.f16133v;
            try { y8.y.b(result); }
            catch (Throwable failure) { throw closeAfterFailure(output, temporary, lock, failure); }
            return finishWrite(output, temporary, lock);
        } else throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        temporary = new File(this.f16118a.getAbsolutePath() + ".tmp");
        try { output = new q(temporary, this.f16119b); }
        catch (Throwable failure) {
            if (failure instanceof IOException && temporary.exists()) temporary.delete();
            lock.c(null); throw y8.y.nativeRethrow(failure);
        }
        state.f16130s = this; state.f16131t = lock; state.f16132u = temporary; state.f16133v = output; state.f16136y = 2;
        try { result = writer.u(output, state); }
        catch (Throwable failure) { throw closeAfterFailure(output, temporary, lock, failure); }
        if (result == suspended) return suspended;
        return finishWrite(output, temporary, lock);
    }

    private RuntimeException closeAfterFailure(q output, File temporary, xc.a lock, Throwable failure) {
        try { output.close(); } catch (Throwable closing) { y8.g.a(failure, closing); }
        if (failure instanceof IOException && temporary.exists()) temporary.delete();
        lock.c(null);
        return y8.y.nativeRethrow(failure);
    }

    private Object finishWrite(q output, File temporary, xc.a lock) {
        try {
            output.close();
            if (temporary.exists() && !m.a(temporary, this.f16118a))
                throw new IOException("Unable to rename " + temporary + " to " + this.f16118a + ". This likely means that there are multiple instances of DataStore for this file. Ensure that you are only creating a single instance of datastore for this file.");
            return n0.f23721a;
        } catch (Throwable failure) {
            if (failure instanceof IOException && temporary.exists()) temporary.delete();
            throw y8.y.nativeRethrow(failure);
        } finally { lock.c(null); }
    }

}
