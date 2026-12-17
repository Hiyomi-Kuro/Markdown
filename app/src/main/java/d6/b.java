package d6;

import android.content.Context;
import android.database.DatabaseErrorHandler;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.os.Build;
import java.io.File;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
class b implements c6.c {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final Context f9287p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final String f9288q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final c6.c.a f9289r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final boolean f9290s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final Object f9291t = new Object();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private a f9292u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f9293v;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static class a extends SQLiteOpenHelper {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final d6.a[] f9294p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final c6.c.a f9295q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private boolean f9296r;

        /* JADX INFO: renamed from: d6.b$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        static class C0150a implements DatabaseErrorHandler {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ c6.c.a f9297a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ d6.a[] f9298b;

            C0150a(c6.c.a aVar, d6.a[] aVarArr) {
                this.f9297a = aVar;
                this.f9298b = aVarArr;
            }

            @Override // android.database.DatabaseErrorHandler
            public void onCorruption(SQLiteDatabase sQLiteDatabase) {
                this.f9297a.c(a.b(this.f9298b, sQLiteDatabase));
            }
        }

        a(Context context, String str, d6.a[] aVarArr, c6.c.a aVar) {
            super(context, str, null, aVar.f7074a, new C0150a(aVar, aVarArr));
            this.f9295q = aVar;
            this.f9294p = aVarArr;
        }

        static d6.a b(d6.a[] aVarArr, SQLiteDatabase sQLiteDatabase) {
            d6.a aVar = aVarArr[0];
            if (aVar == null || !aVar.a(sQLiteDatabase)) {
                aVarArr[0] = new d6.a(sQLiteDatabase);
            }
            return aVarArr[0];
        }

        d6.a a(SQLiteDatabase sQLiteDatabase) {
            return b(this.f9294p, sQLiteDatabase);
        }

        synchronized c6.b c() {
            this.f9296r = false;
            SQLiteDatabase writableDatabase = super.getWritableDatabase();
            if (!this.f9296r) {
                return a(writableDatabase);
            }
            close();
            return c();
        }

        @Override // android.database.sqlite.SQLiteOpenHelper, java.lang.AutoCloseable
        public synchronized void close() {
            super.close();
            this.f9294p[0] = null;
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onConfigure(SQLiteDatabase sQLiteDatabase) {
            this.f9295q.b(a(sQLiteDatabase));
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onCreate(SQLiteDatabase sQLiteDatabase) {
            this.f9295q.d(a(sQLiteDatabase));
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onDowngrade(SQLiteDatabase sQLiteDatabase, int i10, int i11) {
            this.f9296r = true;
            this.f9295q.e(a(sQLiteDatabase), i10, i11);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onOpen(SQLiteDatabase sQLiteDatabase) {
            if (this.f9296r) {
                return;
            }
            this.f9295q.f(a(sQLiteDatabase));
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i10, int i11) {
            this.f9296r = true;
            this.f9295q.g(a(sQLiteDatabase), i10, i11);
        }
    }

    b(Context context, String str, c6.c.a aVar, boolean z10) {
        this.f9287p = context;
        this.f9288q = str;
        this.f9289r = aVar;
        this.f9290s = z10;
    }

    private a a() {
        a aVar;
        synchronized (this.f9291t) {
            try {
                if (this.f9292u == null) {
                    d6.a[] aVarArr = new d6.a[1];
                    if (Build.VERSION.SDK_INT < 23 || this.f9288q == null || !this.f9290s) {
                        this.f9292u = new a(this.f9287p, this.f9288q, aVarArr, this.f9289r);
                    } else {
                        this.f9292u = new a(this.f9287p, new File(this.f9287p.getNoBackupFilesDir(), this.f9288q).getAbsolutePath(), aVarArr, this.f9289r);
                    }
                    this.f9292u.setWriteAheadLoggingEnabled(this.f9293v);
                }
                aVar = this.f9292u;
            } catch (Throwable th) {
                throw th;
            }
        }
        return aVar;
    }

    @Override // c6.c
    public c6.b C() {
        return a().c();
    }

    @Override // c6.c, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        a().close();
    }

    @Override // c6.c
    public String getDatabaseName() {
        return this.f9288q;
    }

    @Override // c6.c
    public void setWriteAheadLoggingEnabled(boolean z10) {
        synchronized (this.f9291t) {
            try {
                a aVar = this.f9292u;
                if (aVar != null) {
                    aVar.setWriteAheadLoggingEnabled(z10);
                }
                this.f9293v = z10;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
