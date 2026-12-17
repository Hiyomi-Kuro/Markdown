package s6;

import android.database.Cursor;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class c implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final androidx.room.h f18190a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final w5.a f18191b;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class a extends w5.a {
        a(androidx.room.h hVar) {
            super(hVar);
        }

        @Override // w5.d
        public String d() {
            return "INSERT OR IGNORE INTO `Dependency` (`work_spec_id`,`prerequisite_id`) VALUES (?,?)";
        }


        @Override // w5.a
        public void g(c6.f fVar, Object obj) {
            i(fVar, (s6.a) obj);
        }

        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public void i(c6.f fVar, s6.a aVar) {
            String str = aVar.f18188a;
            if (str == null) {
                fVar.H(1);
            } else {
                fVar.k(1, str);
            }
            String str2 = aVar.f18189b;
            if (str2 == null) {
                fVar.H(2);
            } else {
                fVar.k(2, str2);
            }
        }
    }

    public c(androidx.room.h hVar) {
        this.f18190a = hVar;
        this.f18191b = new a(hVar);
    }

    @Override // s6.b
    public List a(String str) {
        w5.c cVarC = w5.c.c("SELECT work_spec_id FROM dependency WHERE prerequisite_id=?", 1);
        if (str == null) {
            cVarC.H(1);
        } else {
            cVarC.k(1, str);
        }
        this.f18190a.b();
        Cursor cursorB = y5.c.b(this.f18190a, cVarC, false, null);
        try {
            ArrayList arrayList = new ArrayList(cursorB.getCount());
            while (cursorB.moveToNext()) {
                arrayList.add(cursorB.getString(0));
            }
            cursorB.close();
            cVarC.g();
            return arrayList;
        } catch (Throwable th) {
            cursorB.close();
            cVarC.g();
            throw th;
        }
    }

    @Override // s6.b
    public boolean b(String str) {
        w5.c cVarC = w5.c.c("SELECT COUNT(*)=0 FROM dependency WHERE work_spec_id=? AND prerequisite_id IN (SELECT id FROM workspec WHERE state!=2)", 1);
        if (str == null) {
            cVarC.H(1);
        } else {
            cVarC.k(1, str);
        }
        this.f18190a.b();
        boolean z10 = false;
        Cursor cursorB = y5.c.b(this.f18190a, cVarC, false, null);
        try {
            if (cursorB.moveToFirst()) {
                z10 = cursorB.getInt(0) != 0;
            }
            return z10;
        } finally {
            cursorB.close();
            cVarC.g();
        }
    }

    @Override // s6.b
    public void c(s6.a aVar) {
        this.f18190a.b();
        this.f18190a.c();
        try {
            this.f18191b.h(aVar);
            this.f18190a.r();
        } finally {
            this.f18190a.g();
        }
    }

    @Override // s6.b
    public boolean d(String str) {
        w5.c cVarC = w5.c.c("SELECT COUNT(*)>0 FROM dependency WHERE prerequisite_id=?", 1);
        if (str == null) {
            cVarC.H(1);
        } else {
            cVarC.k(1, str);
        }
        this.f18190a.b();
        boolean z10 = false;
        Cursor cursorB = y5.c.b(this.f18190a, cVarC, false, null);
        try {
            if (cursorB.moveToFirst()) {
                z10 = cursorB.getInt(0) != 0;
            }
            return z10;
        } finally {
            cursorB.close();
            cVarC.g();
        }
    }
}
