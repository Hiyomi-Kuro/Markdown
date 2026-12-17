package p4;

import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import kotlin.jvm.internal.IntCompanionObject;
import y8.n0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class q extends n implements k0 {

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    final class a extends e9.d {

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        Object f16137s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        Object f16138t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        /* synthetic */ Object f16139u;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        int f16141w;

        a(c9.e eVar) {
            super(eVar);
        }

        @Override // e9.a
        public final Object z(Object obj) {
            this.f16139u = obj;
            this.f16141w |= IntCompanionObject.MIN_VALUE;
            return q.this.d(null, this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(File file, a0 a0Var) {
        super(file, a0Var);
        m9.t.e(file, "file");
        m9.t.e(a0Var, "serializer");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p4.k0
    public Object d(Object obj, c9.e eVar) {
        try {
        a aVar;
        Closeable closeable;
        FileOutputStream fileOutputStream;
        if (eVar instanceof a) {
            aVar = (a) eVar;
            int i10 = aVar.f16141w;
            if ((i10 & IntCompanionObject.MIN_VALUE) != 0) {
                aVar.f16141w = i10 - IntCompanionObject.MIN_VALUE;
            } else {
                aVar = new a(eVar);
            }
        } else {
            aVar = new a(eVar);
        }
        Object obj2 = aVar.f16139u;
        Object objF = d9.b.f();
        int i11 = aVar.f16141w;
        if (i11 == 0) {
            y8.y.b(obj2);
            f();
            FileOutputStream fileOutputStream2 = new FileOutputStream(g());
            try {
                a0 a0VarH = h();
                i0 i0Var = new i0(fileOutputStream2);
                aVar.f16137s = fileOutputStream2;
                aVar.f16138t = fileOutputStream2;
                aVar.f16141w = 1;
                if (a0VarH.c(obj, i0Var, aVar) == objF) {
                    return objF;
                }
                fileOutputStream = fileOutputStream2;
                closeable = fileOutputStream;
            } catch (Throwable th) {
                j9.b.a(fileOutputStream2, th);
                throw th;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fileOutputStream = (FileOutputStream) aVar.f16138t;
            closeable = (Closeable) aVar.f16137s;
            try {
                y8.y.b(obj2);
            } catch (Throwable failure) {
                j9.b.a(closeable, failure);
                throw failure;
            }
        }
        fileOutputStream.getFD().sync();
        n0 n0Var = n0.f23721a;
        j9.b.a(closeable, null);
        return n0.f23721a;

        } catch (Throwable failure) {
            throw y8.y.nativeRethrow(failure);
        }
    }
}
