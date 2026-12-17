package s6;

import android.database.Cursor;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class i implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final androidx.room.h f18200a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final w5.a f18201b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final w5.d f18202c;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class a extends w5.a {
        a(androidx.room.h hVar) {
            super(hVar);
        }

        @Override // w5.d
        public String d() {
            return "INSERT OR REPLACE INTO `SystemIdInfo` (`work_spec_id`,`system_id`) VALUES (?,?)";
        }


        @Override // w5.a
        public void g(c6.f fVar, Object obj) {
            i(fVar, (g) obj);
        }

        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public void i(c6.f fVar, g gVar) {
            String str = gVar.f18198a;
            if (str == null) {
                fVar.H(1);
            } else {
                fVar.k(1, str);
            }
            fVar.w(2, gVar.f18199b);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class b extends w5.d {
        b(androidx.room.h hVar) {
            super(hVar);
        }

        @Override // w5.d
        public String d() {
            return "DELETE FROM SystemIdInfo where work_spec_id=?";
        }
    }

    public i(androidx.room.h hVar) {
        this.f18200a = hVar;
        this.f18201b = new a(hVar);
        this.f18202c = new b(hVar);
    }

    @Override // s6.h
    public List a() {
        w5.c cVarC = w5.c.c("SELECT DISTINCT work_spec_id FROM SystemIdInfo", 0);
        this.f18200a.b();
        Cursor cursorB = y5.c.b(this.f18200a, cVarC, false, null);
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

    @Override // s6.h
    public void b(g gVar) {
        this.f18200a.b();
        this.f18200a.c();
        try {
            this.f18201b.h(gVar);
            this.f18200a.r();
        } finally {
            this.f18200a.g();
        }
    }

    @Override // s6.h
    public g c(String str) {
        w5.c cVarC = w5.c.c("SELECT `SystemIdInfo`.`work_spec_id` AS `work_spec_id`, `SystemIdInfo`.`system_id` AS `system_id` FROM SystemIdInfo WHERE work_spec_id=?", 1);
        if (str == null) {
            cVarC.H(1);
        } else {
            cVarC.k(1, str);
        }
        this.f18200a.b();
        Cursor cursorB = y5.c.b(this.f18200a, cVarC, false, null);
        try {
            return cursorB.moveToFirst() ? new g(cursorB.getString(y5.b.c(cursorB, "work_spec_id")), cursorB.getInt(y5.b.c(cursorB, "system_id"))) : null;
        } finally {
            cursorB.close();
            cVarC.g();
        }
    }

    @Override // s6.h
    public void d(String str) {
        this.f18200a.b();
        c6.f fVarA = this.f18202c.a();
        if (str == null) {
            fVarA.H(1);
        } else {
            fVarA.k(1, str);
        }
        this.f18200a.c();
        try {
            fVarA.m();
            this.f18200a.r();
        } finally {
            this.f18200a.g();
            this.f18202c.f(fVarA);
        }
    }
}
