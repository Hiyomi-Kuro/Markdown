package androidx.room;

import android.database.Cursor;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class i extends c6.c.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private androidx.room.a f5631b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a f5632c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f5633d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f5634e;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static abstract class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f5635a;

        public a(int i10) {
            this.f5635a = i10;
        }

        protected abstract void a(c6.b bVar);

        protected abstract void b(c6.b bVar);

        protected abstract void c(c6.b bVar);

        protected abstract void d(c6.b bVar);

        protected abstract void e(c6.b bVar);

        protected abstract void f(c6.b bVar);

        protected abstract b g(c6.b bVar);
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final boolean f5636a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f5637b;

        public b(boolean z10, String str) {
            this.f5636a = z10;
            this.f5637b = str;
        }
    }

    public i(androidx.room.a aVar, a aVar2, String str, String str2) {
        super(aVar2.f5635a);
        this.f5631b = aVar;
        this.f5632c = aVar2;
        this.f5633d = str;
        this.f5634e = str2;
    }

    private void h(c6.b bVar) {
        if (!k(bVar)) {
            b bVarG = this.f5632c.g(bVar);
            if (bVarG.f5636a) {
                this.f5632c.e(bVar);
                l(bVar);
                return;
            } else {
                throw new IllegalStateException("Pre-packaged database has an invalid schema: " + bVarG.f5637b);
            }
        }
        Cursor cursorW = bVar.W(new c6.a("SELECT identity_hash FROM room_master_table WHERE id = 42 LIMIT 1"));
        try {
            String string = cursorW.moveToFirst() ? cursorW.getString(0) : null;
            cursorW.close();
            if (!this.f5633d.equals(string) && !this.f5634e.equals(string)) {
                throw new IllegalStateException("Room cannot verify the data integrity. Looks like you've changed schema but forgot to update the version number. You can simply fix this by increasing the version number.");
            }
        } catch (Throwable th) {
            cursorW.close();
            throw th;
        }
    }

    private void i(c6.b bVar) {
        bVar.j("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
    }

    private static boolean j(c6.b bVar) {
        Cursor cursorD = bVar.D("SELECT count(*) FROM sqlite_master WHERE name != 'android_metadata'");
        try {
            boolean z10 = false;
            if (cursorD.moveToFirst() && cursorD.getInt(0) == 0) {
                z10 = true;
            }
            return z10;
        } finally {
            cursorD.close();
        }
    }

    private static boolean k(c6.b bVar) {
        Cursor cursorD = bVar.D("SELECT 1 FROM sqlite_master WHERE type = 'table' AND name='room_master_table'");
        try {
            boolean z10 = false;
            if (cursorD.moveToFirst() && cursorD.getInt(0) != 0) {
                z10 = true;
            }
            return z10;
        } finally {
            cursorD.close();
        }
    }

    private void l(c6.b bVar) {
        i(bVar);
        bVar.j(w5.b.a(this.f5633d));
    }

    @Override // c6.c.a
    public void b(c6.b bVar) {
        super.b(bVar);
    }

    @Override // c6.c.a
    public void d(c6.b bVar) {
        boolean zJ = j(bVar);
        this.f5632c.a(bVar);
        if (!zJ) {
            b bVarG = this.f5632c.g(bVar);
            if (!bVarG.f5636a) {
                throw new IllegalStateException("Pre-packaged database has an invalid schema: " + bVarG.f5637b);
            }
        }
        l(bVar);
        this.f5632c.c(bVar);
    }

    @Override // c6.c.a
    public void e(c6.b bVar, int i10, int i11) {
        g(bVar, i10, i11);
    }

    @Override // c6.c.a
    public void f(c6.b bVar) {
        super.f(bVar);
        h(bVar);
        this.f5632c.d(bVar);
        this.f5631b = null;
    }

    @Override // c6.c.a
    public void g(c6.b bVar, int i10, int i11) {
        List listC;
        androidx.room.a aVar = this.f5631b;
        if (aVar == null || (listC = aVar.f5537d.c(i10, i11)) == null) {
            androidx.room.a aVar2 = this.f5631b;
            if (aVar2 != null && !aVar2.a(i10, i11)) {
                this.f5632c.b(bVar);
                this.f5632c.a(bVar);
                return;
            }
            throw new IllegalStateException("A migration from " + i10 + " to " + i11 + " was required but not found. Please provide the necessary Migration path via RoomDatabase.Builder.addMigration(Migration ...) or allow for destructive migrations via one of the RoomDatabase.Builder.fallbackToDestructiveMigration* methods.");
        }
        this.f5632c.f(bVar);
        Iterator it = listC.iterator();
        while (it.hasNext()) {
            ((x5.a) it.next()).a(bVar);
        }
        b bVarG = this.f5632c.g(bVar);
        if (bVarG.f5636a) {
            this.f5632c.e(bVar);
            l(bVar);
        } else {
            throw new IllegalStateException("Migration didn't properly handle: " + bVarG.f5637b);
        }
    }
}
