package d6;

import android.database.sqlite.SQLiteStatement;
import c6.f;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
class e extends d implements f {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final SQLiteStatement f9300q;

    e(SQLiteStatement sQLiteStatement) {
        super(sQLiteStatement);
        this.f9300q = sQLiteStatement;
    }

    @Override // c6.f
    public long Y() {
        return this.f9300q.executeInsert();
    }

    @Override // c6.f
    public int m() {
        return this.f9300q.executeUpdateDelete();
    }
}
