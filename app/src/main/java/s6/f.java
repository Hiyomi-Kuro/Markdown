package s6;

import android.database.Cursor;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class f implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final androidx.room.h f18195a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final w5.a f18196b;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class a extends w5.a {
        a(androidx.room.h hVar) {
            super(hVar);
        }

        @Override // w5.d
        public String d() {
            return "INSERT OR REPLACE INTO `Preference` (`key`,`long_value`) VALUES (?,?)";
        }


        @Override // w5.a
        public void g(c6.f fVar, Object obj) {
            i(fVar, (d) obj);
        }

        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public void i(c6.f fVar, d dVar) {
            String str = dVar.f18193a;
            if (str == null) {
                fVar.H(1);
            } else {
                fVar.k(1, str);
            }
            Long l10 = dVar.f18194b;
            if (l10 == null) {
                fVar.H(2);
            } else {
                fVar.w(2, l10.longValue());
            }
        }
    }

    public f(androidx.room.h hVar) {
        this.f18195a = hVar;
        this.f18196b = new a(hVar);
    }

    @Override // s6.e
    public void a(d dVar) {
        this.f18195a.b();
        this.f18195a.c();
        try {
            this.f18196b.h(dVar);
            this.f18195a.r();
        } finally {
            this.f18195a.g();
        }
    }

    @Override // s6.e
    public Long b(String str) {
        w5.c cVarC = w5.c.c("SELECT long_value FROM Preference where `key`=?", 1);
        if (str == null) {
            cVarC.H(1);
        } else {
            cVarC.k(1, str);
        }
        this.f18195a.b();
        Long lValueOf = null;
        Cursor cursorB = y5.c.b(this.f18195a, cVarC, false, null);
        try {
            if (cursorB.moveToFirst() && !cursorB.isNull(0)) {
                lValueOf = Long.valueOf(cursorB.getLong(0));
            }
            return lValueOf;
        } finally {
            cursorB.close();
            cVarC.g();
        }
    }
}
