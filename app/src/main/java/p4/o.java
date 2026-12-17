package p4;

import java.io.File;
import java.io.IOException;
import java.util.LinkedHashSet;
import java.util.Set;
import y8.n0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class o implements e0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final b f16110d = new b(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Set f16111e = new LinkedHashSet();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Object f16112f = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a0 f16113a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final l9.l f16114b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final l9.a f16115c;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a extends m9.v implements l9.l {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final a f16116q = new a();

        a() {
            super(1);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final t a(File file) {
            m9.t.e(file, "it");
            return v.a(file);
        }

        @Override // l9.l
        public /* bridge */ /* synthetic */ Object m(Object obj1) {
            return a((File) obj1);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class b {
        public /* synthetic */ b(m9.k kVar) {
            this();
        }

        public final Set a() {
            return o.f16111e;
        }

        public final Object b() {
            return o.f16112f;
        }

        private b() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class c extends m9.v implements l9.a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ File f16117q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(File file) {
            super(0);
            this.f16117q = file;
        }

        public final void a() {
            b bVar = o.f16110d;
            Object objB = bVar.b();
            File file = this.f16117q;
            synchronized (objB) {
                bVar.a().remove(file.getAbsolutePath());
                n0 n0Var = n0.f23721a;
            }
        }

        @Override // l9.a
        public /* bridge */ /* synthetic */ Object b() {
            a();
            return n0.f23721a;
        }
    }

    public o(a0 a0Var, l9.l lVar, l9.a aVar) {
        m9.t.e(a0Var, "serializer");
        m9.t.e(lVar, "coordinatorProducer");
        m9.t.e(aVar, "produceFile");
        this.f16113a = a0Var;
        this.f16114b = lVar;
        this.f16115c = aVar;
    }

    @Override // p4.e0
    public f0 a() {
        try {
        File canonicalFile = ((File) this.f16115c.b()).getCanonicalFile();
        synchronized (f16112f) {
            String absolutePath = canonicalFile.getAbsolutePath();
            Set set = f16111e;
            if (set.contains(absolutePath)) {
                throw new IllegalStateException(("There are multiple DataStores active for the same file: " + absolutePath + ". You should either maintain your DataStore as a singleton or confirm that there is no two DataStore's active on the same file (by confirming that the scope is cancelled).").toString());
            }
            m9.t.d(absolutePath, "path");
            set.add(absolutePath);
        }
        m9.t.d(canonicalFile, "file");
        return new p(canonicalFile, this.f16113a, (t) this.f16114b.m(canonicalFile), new c(canonicalFile));

        } catch (Throwable failure) {
            throw y8.y.nativeRethrow(failure);
        }
    }

    public /* synthetic */ o(a0 a0Var, l9.l lVar, l9.a aVar, int i10, m9.k kVar) {
        this(a0Var, (i10 & 2) != 0 ? a.f16116q : lVar, aVar);
    }
}
