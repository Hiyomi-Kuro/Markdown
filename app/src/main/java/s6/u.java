package s6;

import android.database.Cursor;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class u implements t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final androidx.room.h f18266a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final w5.a f18267b;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class a extends w5.a {
        a(androidx.room.h hVar) {
            super(hVar);
        }

        @Override // w5.d
        public String d() {
            return "INSERT OR IGNORE INTO `WorkTag` (`tag`,`work_spec_id`) VALUES (?,?)";
        }


        @Override // w5.a
        public void g(c6.f fVar, Object obj) {
            i(fVar, (s) obj);
        }

        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public void i(c6.f fVar, s sVar) {
            String str = sVar.f18264a;
            if (str == null) {
                fVar.H(1);
            } else {
                fVar.k(1, str);
            }
            String str2 = sVar.f18265b;
            if (str2 == null) {
                fVar.H(2);
            } else {
                fVar.k(2, str2);
            }
        }
    }

    public u(androidx.room.h hVar) {
        this.f18266a = hVar;
        this.f18267b = new a(hVar);
    }

    @Override // s6.t
    public void a(s sVar) {
        this.f18266a.b();
        this.f18266a.c();
        try {
            this.f18267b.h(sVar);
            this.f18266a.r();
        } finally {
            this.f18266a.g();
        }
    }

    @Override // s6.t
    public List b(String str) {
        w5.c cVarC = w5.c.c("SELECT DISTINCT tag FROM worktag WHERE work_spec_id=?", 1);
        if (str == null) {
            cVarC.H(1);
        } else {
            cVarC.k(1, str);
        }
        this.f18266a.b();
        Cursor cursorB = y5.c.b(this.f18266a, cVarC, false, null);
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
}
