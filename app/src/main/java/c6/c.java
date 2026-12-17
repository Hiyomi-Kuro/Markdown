package c6;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public interface c extends Closeable {

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static abstract class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f7074a;

        public a(int i10) {
            this.f7074a = i10;
        }

        private void a(String str) {
            if (str.equalsIgnoreCase(":memory:") || str.trim().length() == 0) {
                return;
            }
            Log.w("SupportSQLite", "deleting the database file: " + str);
            try {
                SQLiteDatabase.deleteDatabase(new File(str));
            } catch (Exception e10) {
                Log.w("SupportSQLite", "delete failed: ", e10);
            }
        }

        public void b(c6.b bVar) {
        }

        public void c(c6.b bVar) {
            Log.e("SupportSQLite", "Corruption reported by sqlite on database: " + bVar.J());
            if (!bVar.isOpen()) {
                a(bVar.J());
                return;
            }
            List listH = null;
            try {
                try {
                    listH = bVar.h();
                } catch (SQLiteException unused) {
                }
                try {
                    bVar.close();
                } catch (IOException unused2) {
                }
            } finally {
                if (listH != null) {
                    Iterator it = listH.iterator();
                    while (it.hasNext()) {
                        a((String) ((Pair) it.next()).second);
                    }
                } else {
                    a(bVar.J());
                }
            }
        }

        public abstract void d(c6.b bVar);

        public abstract void e(c6.b bVar, int i10, int i11);

        public void f(c6.b bVar) {
        }

        public abstract void g(c6.b bVar, int i10, int i11);
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Context f7075a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f7076b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final c6.c.a f7077c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final boolean f7078d;

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        public static class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            Context f7079a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            String f7080b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            c6.c.a f7081c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            boolean f7082d;

            a(Context context) {
                this.f7079a = context;
            }

            public b a() {
                if (this.f7081c == null) {
                    throw new IllegalArgumentException("Must set a callback to create the configuration.");
                }
                if (this.f7079a == null) {
                    throw new IllegalArgumentException("Must set a non-null context to create the configuration.");
                }
                if (this.f7082d && TextUtils.isEmpty(this.f7080b)) {
                    throw new IllegalArgumentException("Must set a non-null database name to a configuration that uses the no backup directory.");
                }
                return new b(this.f7079a, this.f7080b, this.f7081c, this.f7082d);
            }

            public a b(c6.c.a aVar) {
                this.f7081c = aVar;
                return this;
            }

            public a c(String str) {
                this.f7080b = str;
                return this;
            }

            public a d(boolean z10) {
                this.f7082d = z10;
                return this;
            }
        }

        b(Context context, String str, c6.c.a aVar, boolean z10) {
            this.f7075a = context;
            this.f7076b = str;
            this.f7077c = aVar;
            this.f7078d = z10;
        }

        public static a a(Context context) {
            return new a(context);
        }
    }

    /* JADX INFO: renamed from: c6.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public interface InterfaceC0118c {
        c a(b bVar);
    }

    c6.b C();

    @Override // java.io.Closeable, java.lang.AutoCloseable
    void close();

    String getDatabaseName();

    void setWriteAheadLoggingEnabled(boolean z10);
}
