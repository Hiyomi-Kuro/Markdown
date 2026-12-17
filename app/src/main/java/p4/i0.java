package p4;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class i0 extends OutputStream {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final FileOutputStream f15947p;

    public i0(FileOutputStream fileOutputStream) {
        m9.t.e(fileOutputStream, "fileOutputStream");
        this.f15947p = fileOutputStream;
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() throws IOException {
        this.f15947p.flush();
    }

    @Override // java.io.OutputStream
    public void write(int i10) throws IOException {
        this.f15947p.write(i10);
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr) throws IOException {
        m9.t.e(bArr, "b");
        this.f15947p.write(bArr);
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i10, int i11) throws IOException {
        m9.t.e(bArr, "bytes");
        this.f15947p.write(bArr, i10, i11);
    }
}
