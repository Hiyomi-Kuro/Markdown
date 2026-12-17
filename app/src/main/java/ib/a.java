package ib;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class a implements p {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    protected int p = 0;

    v e() {
        return new v(this);
    }

    public void i(OutputStream outputStream) throws IOException {
        int iB = b();
        f fVarI = f.I(outputStream, f.t(f.u(iB) + iB));
        fVarI.n0(iB);
        g(fVarI);
        fVarI.H();
    }

    /* JADX INFO: renamed from: ib.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static abstract class AbstractC0213a implements p.a {
        @SuppressWarnings("unchecked")
        protected static <T extends Throwable> RuntimeException sneakyThrow(Throwable throwable) throws T {
            throw (T) throwable;
        }

        protected static v i(p pVar) {
            return new v(pVar);
        }

        /* JADX INFO: renamed from: ib.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        static final class C0214a extends FilterInputStream {

            /* JADX INFO: renamed from: p, reason: collision with root package name */
            private int f12016p;

            C0214a(InputStream inputStream, int i10) {
                super(inputStream);
                this.f12016p = i10;
            }

            @Override // java.io.FilterInputStream, java.io.InputStream
            public int available() throws IOException {
                return Math.min(super.available(), this.f12016p);
            }

            @Override // java.io.FilterInputStream, java.io.InputStream
            public int read() throws IOException {
                if (this.f12016p <= 0) {
                    return -1;
                }
                int i10 = super.read();
                if (i10 >= 0) {
                    this.f12016p--;
                }
                return i10;
            }

            @Override // java.io.FilterInputStream, java.io.InputStream
            public long skip(long j10) throws IOException {
                long jSkip = super.skip(Math.min(j10, this.f12016p));
                if (jSkip >= 0) {
                    this.f12016p = (int) (((long) this.f12016p) - jSkip);
                }
                return jSkip;
            }

            @Override // java.io.FilterInputStream, java.io.InputStream
            public int read(byte[] bArr, int i10, int i11) throws IOException {
                int i12 = this.f12016p;
                if (i12 <= 0) {
                    return -1;
                }
                int i13 = super.read(bArr, i10, Math.min(i11, i12));
                if (i13 >= 0) {
                    this.f12016p -= i13;
                }
                return i13;
            }
        }
    }
}
