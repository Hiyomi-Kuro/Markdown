package d6;

import android.database.Cursor;
import android.database.sqlite.SQLiteCursor;
import android.database.sqlite.SQLiteCursorDriver;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteQuery;
import android.os.CancellationSignal;
import c6.f;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
class a implements c6.b {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final String[] f9280q = {"", " OR ROLLBACK ", " OR ABORT ", " OR FAIL ", " OR IGNORE ", " OR REPLACE "};

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final String[] f9281r = new String[0];

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final SQLiteDatabase f9282p;

    /* JADX INFO: renamed from: d6.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class C0149a implements SQLiteDatabase.CursorFactory {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ c6.e f9283a;

        C0149a(c6.e eVar) {
            this.f9283a = eVar;
        }

        @Override // android.database.sqlite.SQLiteDatabase.CursorFactory
        public Cursor newCursor(SQLiteDatabase sQLiteDatabase, SQLiteCursorDriver sQLiteCursorDriver, String str, SQLiteQuery sQLiteQuery) {
            this.f9283a.a(new d(sQLiteQuery));
            return new SQLiteCursor(sQLiteCursorDriver, str, sQLiteQuery);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class b implements SQLiteDatabase.CursorFactory {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ c6.e f9285a;

        b(c6.e eVar) {
            this.f9285a = eVar;
        }

        @Override // android.database.sqlite.SQLiteDatabase.CursorFactory
        public Cursor newCursor(SQLiteDatabase sQLiteDatabase, SQLiteCursorDriver sQLiteCursorDriver, String str, SQLiteQuery sQLiteQuery) {
            this.f9285a.a(new d(sQLiteQuery));
            return new SQLiteCursor(sQLiteCursorDriver, str, sQLiteQuery);
        }
    }

    a(SQLiteDatabase sQLiteDatabase) {
        this.f9282p = sQLiteDatabase;
    }

    @Override // c6.b
    public Cursor D(String str) {
        return W(new c6.a(str));
    }

    @Override // c6.b
    public void G() {
        this.f9282p.endTransaction();
    }

    @Override // c6.b
    public String J() {
        return this.f9282p.getPath();
    }

    @Override // c6.b
    public boolean Q() {
        return this.f9282p.inTransaction();
    }

    @Override // c6.b
    public Cursor W(c6.e eVar) {
        return this.f9282p.rawQueryWithFactory(new C0149a(eVar), eVar.b(), f9281r, null);
    }

    boolean a(SQLiteDatabase sQLiteDatabase) {
        return this.f9282p == sQLiteDatabase;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f9282p.close();
    }

    @Override // c6.b
    public void e() {
        this.f9282p.beginTransaction();
    }

    @Override // c6.b
    public List h() {
        return this.f9282p.getAttachedDbs();
    }

    @Override // c6.b
    public boolean isOpen() {
        return this.f9282p.isOpen();
    }

    @Override // c6.b
    public void j(String str) {
        this.f9282p.execSQL(str);
    }

    @Override // c6.b
    public f n(String str) {
        return new e(this.f9282p.compileStatement(str));
    }

    @Override // c6.b
    public Cursor s(c6.e eVar, CancellationSignal cancellationSignal) {
        return this.f9282p.rawQueryWithFactory(new b(eVar), eVar.b(), f9281r, null, cancellationSignal);
    }

    @Override // c6.b
    public void x() {
        this.f9282p.setTransactionSuccessful();
    }

    @Override // c6.b
    public void z(String str, Object[] objArr) {
        this.f9282p.execSQL(str, objArr);
    }
}
