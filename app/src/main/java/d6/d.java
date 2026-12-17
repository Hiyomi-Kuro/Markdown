package d6;

import android.database.sqlite.SQLiteProgram;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
class d implements c6.d {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final SQLiteProgram f9299p;

    d(SQLiteProgram sQLiteProgram) {
        this.f9299p = sQLiteProgram;
    }

    @Override // c6.d
    public void B(int i10, byte[] bArr) {
        this.f9299p.bindBlob(i10, bArr);
    }

    @Override // c6.d
    public void H(int i10) {
        this.f9299p.bindNull(i10);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f9299p.close();
    }

    @Override // c6.d
    public void k(int i10, String str) {
        this.f9299p.bindString(i10, str);
    }

    @Override // c6.d
    public void o(int i10, double d10) {
        this.f9299p.bindDouble(i10, d10);
    }

    @Override // c6.d
    public void w(int i10, long j10) {
        this.f9299p.bindLong(i10, j10);
    }
}
