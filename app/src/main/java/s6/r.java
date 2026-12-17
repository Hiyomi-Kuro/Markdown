package s6;

import android.database.Cursor;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class r implements q {
    @SuppressWarnings("unchecked")
    private static <T extends Throwable> RuntimeException __r977Rethrow(Throwable failure) throws T {
        throw (T) failure;
    }


    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final androidx.room.h f18245a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final w5.a f18246b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final w5.d f18247c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final w5.d f18248d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final w5.d f18249e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final w5.d f18250f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final w5.d f18251g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final w5.d f18252h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final w5.d f18253i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final w5.d f18254j;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class a extends w5.a {
        a(androidx.room.h hVar) {
            super(hVar);
        }

        @Override // w5.d
        public String d() {
            return "INSERT OR IGNORE INTO `WorkSpec` (`id`,`state`,`worker_class_name`,`input_merger_class_name`,`input`,`output`,`initial_delay`,`interval_duration`,`flex_duration`,`run_attempt_count`,`backoff_policy`,`backoff_delay_duration`,`period_start_time`,`minimum_retention_duration`,`schedule_requested_at`,`run_in_foreground`,`out_of_quota_policy`,`required_network_type`,`requires_charging`,`requires_device_idle`,`requires_battery_not_low`,`requires_storage_not_low`,`trigger_content_update_delay`,`trigger_max_content_delay`,`content_uri_triggers`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
        }


        @Override // w5.a
        public void g(c6.f fVar, Object obj) {
            i(fVar, (p) obj);
        }

        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public void i(c6.f fVar, p pVar) {
            String str = pVar.f18219a;
            if (str == null) {
                fVar.H(1);
            } else {
                fVar.k(1, str);
            }
            fVar.w(2, v.j(pVar.f18220b));
            String str2 = pVar.f18221c;
            if (str2 == null) {
                fVar.H(3);
            } else {
                fVar.k(3, str2);
            }
            String str3 = pVar.f18222d;
            if (str3 == null) {
                fVar.H(4);
            } else {
                fVar.k(4, str3);
            }
            byte[] bArrK = androidx.work.b.k(pVar.f18223e);
            if (bArrK == null) {
                fVar.H(5);
            } else {
                fVar.B(5, bArrK);
            }
            byte[] bArrK2 = androidx.work.b.k(pVar.f18224f);
            if (bArrK2 == null) {
                fVar.H(6);
            } else {
                fVar.B(6, bArrK2);
            }
            fVar.w(7, pVar.f18225g);
            fVar.w(8, pVar.f18226h);
            fVar.w(9, pVar.f18227i);
            fVar.w(10, pVar.f18229k);
            fVar.w(11, v.a(pVar.f18230l));
            fVar.w(12, pVar.f18231m);
            fVar.w(13, pVar.f18232n);
            fVar.w(14, pVar.f18233o);
            fVar.w(15, pVar.f18234p);
            fVar.w(16, pVar.f18235q ? 1L : 0L);
            fVar.w(17, v.i(pVar.f18236r));
            k6.b bVar = pVar.f18228j;
            if (bVar == null) {
                fVar.H(18);
                fVar.H(19);
                fVar.H(20);
                fVar.H(21);
                fVar.H(22);
                fVar.H(23);
                fVar.H(24);
                fVar.H(25);
                return;
            }
            fVar.w(18, v.h(bVar.b()));
            fVar.w(19, bVar.g() ? 1L : 0L);
            fVar.w(20, bVar.h() ? 1L : 0L);
            fVar.w(21, bVar.f() ? 1L : 0L);
            fVar.w(22, bVar.i() ? 1L : 0L);
            fVar.w(23, bVar.c());
            fVar.w(24, bVar.d());
            byte[] bArrC;
            try { bArrC = v.c(bVar.a()); } catch (Throwable failure) { throw y8.y.nativeRethrow(failure); }
            if (bArrC == null) {
                fVar.H(25);
            } else {
                fVar.B(25, bArrC);
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class b extends w5.d {
        b(androidx.room.h hVar) {
            super(hVar);
        }

        @Override // w5.d
        public String d() {
            return "DELETE FROM workspec WHERE id=?";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class c extends w5.d {
        c(androidx.room.h hVar) {
            super(hVar);
        }

        @Override // w5.d
        public String d() {
            return "UPDATE workspec SET output=? WHERE id=?";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class d extends w5.d {
        d(androidx.room.h hVar) {
            super(hVar);
        }

        @Override // w5.d
        public String d() {
            return "UPDATE workspec SET period_start_time=? WHERE id=?";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class e extends w5.d {
        e(androidx.room.h hVar) {
            super(hVar);
        }

        @Override // w5.d
        public String d() {
            return "UPDATE workspec SET run_attempt_count=run_attempt_count+1 WHERE id=?";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class f extends w5.d {
        f(androidx.room.h hVar) {
            super(hVar);
        }

        @Override // w5.d
        public String d() {
            return "UPDATE workspec SET run_attempt_count=0 WHERE id=?";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class g extends w5.d {
        g(androidx.room.h hVar) {
            super(hVar);
        }

        @Override // w5.d
        public String d() {
            return "UPDATE workspec SET schedule_requested_at=? WHERE id=?";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class h extends w5.d {
        h(androidx.room.h hVar) {
            super(hVar);
        }

        @Override // w5.d
        public String d() {
            return "UPDATE workspec SET schedule_requested_at=-1 WHERE state NOT IN (2, 3, 5)";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class i extends w5.d {
        i(androidx.room.h hVar) {
            super(hVar);
        }

        @Override // w5.d
        public String d() {
            return "DELETE FROM workspec WHERE state IN (2, 3, 5) AND (SELECT COUNT(*)=0 FROM dependency WHERE     prerequisite_id=id AND     work_spec_id NOT IN         (SELECT id FROM workspec WHERE state IN (2, 3, 5)))";
        }
    }

    public r(androidx.room.h hVar) {
        this.f18245a = hVar;
        this.f18246b = new a(hVar);
        this.f18247c = new b(hVar);
        this.f18248d = new c(hVar);
        this.f18249e = new d(hVar);
        this.f18250f = new e(hVar);
        this.f18251g = new f(hVar);
        this.f18252h = new g(hVar);
        this.f18253i = new h(hVar);
        this.f18254j = new i(hVar);
    }

    private void v(java.util.Map aVar) {
        ArrayList arrayList;
        int i10;
        Set<String> setKeySet = aVar.keySet();
        if (setKeySet.isEmpty()) {
            return;
        }
        if (aVar.size() > 999) {
            java.util.Map aVar2 = new java.util.LinkedHashMap(999);
            java.util.List<java.util.Map.Entry> entries = new ArrayList<>(aVar.entrySet());
            int size = entries.size();
            int i11 = 0;
            loop0: while (true) {
                i10 = 0;
                do {
                    if (i11 >= size) {
                        break loop0;
                    }
                    java.util.Map.Entry mapEntry = entries.get(i11);
                    aVar2.put((String) mapEntry.getKey(), (ArrayList) mapEntry.getValue());
                    i11++;
                    i10++;
                } while (i10 != 999);
                v(aVar2);
                aVar2 = new java.util.LinkedHashMap(999);
            }
            if (i10 > 0) {
                v(aVar2);
                return;
            }
            return;
        }
        StringBuilder sbB = y5.e.b();
        sbB.append("SELECT `progress`,`work_spec_id` FROM `WorkProgress` WHERE `work_spec_id` IN (");
        int size2 = setKeySet.size();
        y5.e.a(sbB, size2);
        sbB.append(")");
        w5.c cVarC = w5.c.c(sbB.toString(), size2);
        int i12 = 1;
        for (String str : setKeySet) {
            if (str == null) {
                cVarC.H(i12);
            } else {
                cVarC.k(i12, str);
            }
            i12++;
        }
        Cursor cursorB = y5.c.b(this.f18245a, cVarC, false, null);
        try {
            int iB = y5.b.b(cursorB, "work_spec_id");
            if (iB == -1) {
                cursorB.close();
                return;
            }
            while (cursorB.moveToNext()) {
                if (!cursorB.isNull(iB) && (arrayList = (ArrayList) aVar.get(cursorB.getString(iB))) != null) {
                    arrayList.add(androidx.work.b.g(cursorB.getBlob(0)));
                }
            }
            cursorB.close();
        } catch (Throwable th) {
            cursorB.close();
            throw __r977Rethrow(th);
        }
    }

    private void w(java.util.Map aVar) {
        ArrayList arrayList;
        int i10;
        Set<String> setKeySet = aVar.keySet();
        if (setKeySet.isEmpty()) {
            return;
        }
        if (aVar.size() > 999) {
            java.util.Map aVar2 = new java.util.LinkedHashMap(999);
            java.util.List<java.util.Map.Entry> entries = new ArrayList<>(aVar.entrySet());
            int size = entries.size();
            int i11 = 0;
            loop0: while (true) {
                i10 = 0;
                do {
                    if (i11 >= size) {
                        break loop0;
                    }
                    java.util.Map.Entry mapEntry = entries.get(i11);
                    aVar2.put((String) mapEntry.getKey(), (ArrayList) mapEntry.getValue());
                    i11++;
                    i10++;
                } while (i10 != 999);
                w(aVar2);
                aVar2 = new java.util.LinkedHashMap(999);
            }
            if (i10 > 0) {
                w(aVar2);
                return;
            }
            return;
        }
        StringBuilder sbB = y5.e.b();
        sbB.append("SELECT `tag`,`work_spec_id` FROM `WorkTag` WHERE `work_spec_id` IN (");
        int size2 = setKeySet.size();
        y5.e.a(sbB, size2);
        sbB.append(")");
        w5.c cVarC = w5.c.c(sbB.toString(), size2);
        int i12 = 1;
        for (String str : setKeySet) {
            if (str == null) {
                cVarC.H(i12);
            } else {
                cVarC.k(i12, str);
            }
            i12++;
        }
        Cursor cursorB = y5.c.b(this.f18245a, cVarC, false, null);
        try {
            int iB = y5.b.b(cursorB, "work_spec_id");
            if (iB == -1) {
                cursorB.close();
                return;
            }
            while (cursorB.moveToNext()) {
                if (!cursorB.isNull(iB) && (arrayList = (ArrayList) aVar.get(cursorB.getString(iB))) != null) {
                    arrayList.add(cursorB.getString(0));
                }
            }
            cursorB.close();
        } catch (Throwable th) {
            cursorB.close();
            throw th;
        }
    }

    @Override // s6.q
    public void a(String str) {
        this.f18245a.b();
        c6.f fVarA = this.f18247c.a();
        if (str == null) {
            fVarA.H(1);
        } else {
            fVarA.k(1, str);
        }
        this.f18245a.c();
        try {
            fVarA.m();
            this.f18245a.r();
        } finally {
            this.f18245a.g();
            this.f18247c.f(fVarA);
        }
    }

    @Override // s6.q
    public int b(String str, long j10) {
        this.f18245a.b();
        c6.f fVarA = this.f18252h.a();
        fVarA.w(1, j10);
        if (str == null) {
            fVarA.H(2);
        } else {
            fVarA.k(2, str);
        }
        this.f18245a.c();
        try {
            int iM = fVarA.m();
            this.f18245a.r();
            return iM;
        } finally {
            this.f18245a.g();
            this.f18252h.f(fVarA);
        }
    }

    @Override // s6.q
    public List c(String str) {
        w5.c cVarC = w5.c.c("SELECT id, state FROM workspec WHERE id IN (SELECT work_spec_id FROM workname WHERE name=?)", 1);
        if (str == null) {
            cVarC.H(1);
        } else {
            cVarC.k(1, str);
        }
        this.f18245a.b();
        Cursor cursorB = y5.c.b(this.f18245a, cVarC, false, null);
        try {
            int iC = y5.b.c(cursorB, "id");
            int iC2 = y5.b.c(cursorB, "state");
            ArrayList arrayList = new ArrayList(cursorB.getCount());
            while (cursorB.moveToNext()) {
                p.b bVar = new p.b();
                bVar.f18237a = cursorB.getString(iC);
                bVar.f18238b = v.g(cursorB.getInt(iC2));
                arrayList.add(bVar);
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

    @Override // s6.q
    public List d(long j10) {
        w5.c cVar;
        w5.c cVarC = w5.c.c("SELECT `required_network_type`, `requires_charging`, `requires_device_idle`, `requires_battery_not_low`, `requires_storage_not_low`, `trigger_content_update_delay`, `trigger_max_content_delay`, `content_uri_triggers`, `WorkSpec`.`id` AS `id`, `WorkSpec`.`state` AS `state`, `WorkSpec`.`worker_class_name` AS `worker_class_name`, `WorkSpec`.`input_merger_class_name` AS `input_merger_class_name`, `WorkSpec`.`input` AS `input`, `WorkSpec`.`output` AS `output`, `WorkSpec`.`initial_delay` AS `initial_delay`, `WorkSpec`.`interval_duration` AS `interval_duration`, `WorkSpec`.`flex_duration` AS `flex_duration`, `WorkSpec`.`run_attempt_count` AS `run_attempt_count`, `WorkSpec`.`backoff_policy` AS `backoff_policy`, `WorkSpec`.`backoff_delay_duration` AS `backoff_delay_duration`, `WorkSpec`.`period_start_time` AS `period_start_time`, `WorkSpec`.`minimum_retention_duration` AS `minimum_retention_duration`, `WorkSpec`.`schedule_requested_at` AS `schedule_requested_at`, `WorkSpec`.`run_in_foreground` AS `run_in_foreground`, `WorkSpec`.`out_of_quota_policy` AS `out_of_quota_policy` FROM workspec WHERE period_start_time >= ? AND state IN (2, 3, 5) ORDER BY period_start_time DESC", 1);
        cVarC.w(1, j10);
        this.f18245a.b();
        Cursor cursorB = y5.c.b(this.f18245a, cVarC, false, null);
        try {
            int iC = y5.b.c(cursorB, "required_network_type");
            int iC2 = y5.b.c(cursorB, "requires_charging");
            int iC3 = y5.b.c(cursorB, "requires_device_idle");
            int iC4 = y5.b.c(cursorB, "requires_battery_not_low");
            int iC5 = y5.b.c(cursorB, "requires_storage_not_low");
            int iC6 = y5.b.c(cursorB, "trigger_content_update_delay");
            int iC7 = y5.b.c(cursorB, "trigger_max_content_delay");
            int iC8 = y5.b.c(cursorB, "content_uri_triggers");
            int iC9 = y5.b.c(cursorB, "id");
            int iC10 = y5.b.c(cursorB, "state");
            int iC11 = y5.b.c(cursorB, "worker_class_name");
            int iC12 = y5.b.c(cursorB, "input_merger_class_name");
            int iC13 = y5.b.c(cursorB, "input");
            int iC14 = y5.b.c(cursorB, "output");
            cVar = cVarC;
            try {
                int iC15 = y5.b.c(cursorB, "initial_delay");
                int iC16 = y5.b.c(cursorB, "interval_duration");
                int iC17 = y5.b.c(cursorB, "flex_duration");
                int iC18 = y5.b.c(cursorB, "run_attempt_count");
                int iC19 = y5.b.c(cursorB, "backoff_policy");
                int iC20 = y5.b.c(cursorB, "backoff_delay_duration");
                int iC21 = y5.b.c(cursorB, "period_start_time");
                int iC22 = y5.b.c(cursorB, "minimum_retention_duration");
                int iC23 = y5.b.c(cursorB, "schedule_requested_at");
                int iC24 = y5.b.c(cursorB, "run_in_foreground");
                int iC25 = y5.b.c(cursorB, "out_of_quota_policy");
                int i10 = iC14;
                ArrayList arrayList = new ArrayList(cursorB.getCount());
                while (cursorB.moveToNext()) {
                    String string = cursorB.getString(iC9);
                    int i11 = iC9;
                    String string2 = cursorB.getString(iC11);
                    int i12 = iC11;
                    k6.b bVar = new k6.b();
                    int i13 = iC;
                    bVar.k(v.e(cursorB.getInt(iC)));
                    bVar.m(cursorB.getInt(iC2) != 0);
                    bVar.n(cursorB.getInt(iC3) != 0);
                    bVar.l(cursorB.getInt(iC4) != 0);
                    bVar.o(cursorB.getInt(iC5) != 0);
                    int i14 = iC2;
                    int i15 = iC3;
                    bVar.p(cursorB.getLong(iC6));
                    bVar.q(cursorB.getLong(iC7));
                    bVar.j(v.b(cursorB.getBlob(iC8)));
                    p pVar = new p(string, string2);
                    pVar.f18220b = v.g(cursorB.getInt(iC10));
                    pVar.f18222d = cursorB.getString(iC12);
                    pVar.f18223e = androidx.work.b.g(cursorB.getBlob(iC13));
                    int i16 = i10;
                    pVar.f18224f = androidx.work.b.g(cursorB.getBlob(i16));
                    int i17 = iC15;
                    i10 = i16;
                    pVar.f18225g = cursorB.getLong(i17);
                    int i18 = iC12;
                    int i19 = iC16;
                    pVar.f18226h = cursorB.getLong(i19);
                    int i20 = iC4;
                    int i21 = iC17;
                    pVar.f18227i = cursorB.getLong(i21);
                    int i22 = iC18;
                    pVar.f18229k = cursorB.getInt(i22);
                    int i23 = iC19;
                    pVar.f18230l = v.d(cursorB.getInt(i23));
                    iC17 = i21;
                    int i24 = iC20;
                    pVar.f18231m = cursorB.getLong(i24);
                    int i25 = iC21;
                    pVar.f18232n = cursorB.getLong(i25);
                    iC21 = i25;
                    int i26 = iC22;
                    pVar.f18233o = cursorB.getLong(i26);
                    int i27 = iC23;
                    pVar.f18234p = cursorB.getLong(i27);
                    int i28 = iC24;
                    pVar.f18235q = cursorB.getInt(i28) != 0;
                    int i29 = iC25;
                    pVar.f18236r = v.f(cursorB.getInt(i29));
                    pVar.f18228j = bVar;
                    arrayList.add(pVar);
                    iC20 = i24;
                    iC4 = i20;
                    iC19 = i23;
                    iC2 = i14;
                    iC25 = i29;
                    iC12 = i18;
                    iC15 = i17;
                    iC16 = i19;
                    iC18 = i22;
                    iC23 = i27;
                    iC9 = i11;
                    iC11 = i12;
                    iC = i13;
                    iC24 = i28;
                    iC22 = i26;
                    iC3 = i15;
                }
                cursorB.close();
                cVar.g();
                return arrayList;
            } catch (Throwable th) {
                th = th;
                cursorB.close();
                cVar.g();
                throw r.<RuntimeException>sneakyThrow(th);
            }
        } catch (Throwable th2) {
            cursorB.close();
            cVarC.g();
            throw r.<RuntimeException>sneakyThrow(th2);
        }
    }

    @Override // s6.q
    public void e(p pVar) {
        this.f18245a.b();
        this.f18245a.c();
        try {
            this.f18246b.h(pVar);
            this.f18245a.r();
        } finally {
            this.f18245a.g();
        }
    }

    @Override // s6.q
    public List f(int i10) {
        w5.c cVar;
        w5.c cVarC = w5.c.c("SELECT `required_network_type`, `requires_charging`, `requires_device_idle`, `requires_battery_not_low`, `requires_storage_not_low`, `trigger_content_update_delay`, `trigger_max_content_delay`, `content_uri_triggers`, `WorkSpec`.`id` AS `id`, `WorkSpec`.`state` AS `state`, `WorkSpec`.`worker_class_name` AS `worker_class_name`, `WorkSpec`.`input_merger_class_name` AS `input_merger_class_name`, `WorkSpec`.`input` AS `input`, `WorkSpec`.`output` AS `output`, `WorkSpec`.`initial_delay` AS `initial_delay`, `WorkSpec`.`interval_duration` AS `interval_duration`, `WorkSpec`.`flex_duration` AS `flex_duration`, `WorkSpec`.`run_attempt_count` AS `run_attempt_count`, `WorkSpec`.`backoff_policy` AS `backoff_policy`, `WorkSpec`.`backoff_delay_duration` AS `backoff_delay_duration`, `WorkSpec`.`period_start_time` AS `period_start_time`, `WorkSpec`.`minimum_retention_duration` AS `minimum_retention_duration`, `WorkSpec`.`schedule_requested_at` AS `schedule_requested_at`, `WorkSpec`.`run_in_foreground` AS `run_in_foreground`, `WorkSpec`.`out_of_quota_policy` AS `out_of_quota_policy` FROM workspec WHERE state=0 AND schedule_requested_at=-1 ORDER BY period_start_time LIMIT (SELECT MAX(?-COUNT(*), 0) FROM workspec WHERE schedule_requested_at<>-1 AND state NOT IN (2, 3, 5))", 1);
        cVarC.w(1, i10);
        this.f18245a.b();
        Cursor cursorB = y5.c.b(this.f18245a, cVarC, false, null);
        try {
            int iC = y5.b.c(cursorB, "required_network_type");
            int iC2 = y5.b.c(cursorB, "requires_charging");
            int iC3 = y5.b.c(cursorB, "requires_device_idle");
            int iC4 = y5.b.c(cursorB, "requires_battery_not_low");
            int iC5 = y5.b.c(cursorB, "requires_storage_not_low");
            int iC6 = y5.b.c(cursorB, "trigger_content_update_delay");
            int iC7 = y5.b.c(cursorB, "trigger_max_content_delay");
            int iC8 = y5.b.c(cursorB, "content_uri_triggers");
            int iC9 = y5.b.c(cursorB, "id");
            int iC10 = y5.b.c(cursorB, "state");
            int iC11 = y5.b.c(cursorB, "worker_class_name");
            int iC12 = y5.b.c(cursorB, "input_merger_class_name");
            int iC13 = y5.b.c(cursorB, "input");
            int iC14 = y5.b.c(cursorB, "output");
            cVar = cVarC;
            try {
                int iC15 = y5.b.c(cursorB, "initial_delay");
                int iC16 = y5.b.c(cursorB, "interval_duration");
                int iC17 = y5.b.c(cursorB, "flex_duration");
                int iC18 = y5.b.c(cursorB, "run_attempt_count");
                int iC19 = y5.b.c(cursorB, "backoff_policy");
                int iC20 = y5.b.c(cursorB, "backoff_delay_duration");
                int iC21 = y5.b.c(cursorB, "period_start_time");
                int iC22 = y5.b.c(cursorB, "minimum_retention_duration");
                int iC23 = y5.b.c(cursorB, "schedule_requested_at");
                int iC24 = y5.b.c(cursorB, "run_in_foreground");
                int iC25 = y5.b.c(cursorB, "out_of_quota_policy");
                int i11 = iC14;
                ArrayList arrayList = new ArrayList(cursorB.getCount());
                while (cursorB.moveToNext()) {
                    String string = cursorB.getString(iC9);
                    int i12 = iC9;
                    String string2 = cursorB.getString(iC11);
                    int i13 = iC11;
                    k6.b bVar = new k6.b();
                    int i14 = iC;
                    bVar.k(v.e(cursorB.getInt(iC)));
                    bVar.m(cursorB.getInt(iC2) != 0);
                    bVar.n(cursorB.getInt(iC3) != 0);
                    bVar.l(cursorB.getInt(iC4) != 0);
                    bVar.o(cursorB.getInt(iC5) != 0);
                    int i15 = iC2;
                    int i16 = iC3;
                    bVar.p(cursorB.getLong(iC6));
                    bVar.q(cursorB.getLong(iC7));
                    bVar.j(v.b(cursorB.getBlob(iC8)));
                    p pVar = new p(string, string2);
                    pVar.f18220b = v.g(cursorB.getInt(iC10));
                    pVar.f18222d = cursorB.getString(iC12);
                    pVar.f18223e = androidx.work.b.g(cursorB.getBlob(iC13));
                    int i17 = i11;
                    pVar.f18224f = androidx.work.b.g(cursorB.getBlob(i17));
                    i11 = i17;
                    int i18 = iC15;
                    pVar.f18225g = cursorB.getLong(i18);
                    int i19 = iC12;
                    int i20 = iC16;
                    pVar.f18226h = cursorB.getLong(i20);
                    int i21 = iC4;
                    int i22 = iC17;
                    pVar.f18227i = cursorB.getLong(i22);
                    int i23 = iC18;
                    pVar.f18229k = cursorB.getInt(i23);
                    int i24 = iC19;
                    pVar.f18230l = v.d(cursorB.getInt(i24));
                    iC17 = i22;
                    int i25 = iC20;
                    pVar.f18231m = cursorB.getLong(i25);
                    int i26 = iC21;
                    pVar.f18232n = cursorB.getLong(i26);
                    iC21 = i26;
                    int i27 = iC22;
                    pVar.f18233o = cursorB.getLong(i27);
                    int i28 = iC23;
                    pVar.f18234p = cursorB.getLong(i28);
                    int i29 = iC24;
                    pVar.f18235q = cursorB.getInt(i29) != 0;
                    int i30 = iC25;
                    pVar.f18236r = v.f(cursorB.getInt(i30));
                    pVar.f18228j = bVar;
                    arrayList.add(pVar);
                    iC20 = i25;
                    iC4 = i21;
                    iC19 = i24;
                    iC25 = i30;
                    iC2 = i15;
                    iC12 = i19;
                    iC15 = i18;
                    iC16 = i20;
                    iC18 = i23;
                    iC23 = i28;
                    iC9 = i12;
                    iC11 = i13;
                    iC = i14;
                    iC24 = i29;
                    iC22 = i27;
                    iC3 = i16;
                }
                cursorB.close();
                cVar.g();
                return arrayList;
            } catch (Throwable th) {
                th = th;
                cursorB.close();
                cVar.g();
                throw r.<RuntimeException>sneakyThrow(th);
            }
        } catch (Throwable th2) {
            cursorB.close();
            cVarC.g();
            throw r.<RuntimeException>sneakyThrow(th2);
        }
    }

    @Override // s6.q
    public List g() {
        w5.c cVar;
        w5.c cVarC = w5.c.c("SELECT `required_network_type`, `requires_charging`, `requires_device_idle`, `requires_battery_not_low`, `requires_storage_not_low`, `trigger_content_update_delay`, `trigger_max_content_delay`, `content_uri_triggers`, `WorkSpec`.`id` AS `id`, `WorkSpec`.`state` AS `state`, `WorkSpec`.`worker_class_name` AS `worker_class_name`, `WorkSpec`.`input_merger_class_name` AS `input_merger_class_name`, `WorkSpec`.`input` AS `input`, `WorkSpec`.`output` AS `output`, `WorkSpec`.`initial_delay` AS `initial_delay`, `WorkSpec`.`interval_duration` AS `interval_duration`, `WorkSpec`.`flex_duration` AS `flex_duration`, `WorkSpec`.`run_attempt_count` AS `run_attempt_count`, `WorkSpec`.`backoff_policy` AS `backoff_policy`, `WorkSpec`.`backoff_delay_duration` AS `backoff_delay_duration`, `WorkSpec`.`period_start_time` AS `period_start_time`, `WorkSpec`.`minimum_retention_duration` AS `minimum_retention_duration`, `WorkSpec`.`schedule_requested_at` AS `schedule_requested_at`, `WorkSpec`.`run_in_foreground` AS `run_in_foreground`, `WorkSpec`.`out_of_quota_policy` AS `out_of_quota_policy` FROM workspec WHERE state=0 AND schedule_requested_at<>-1", 0);
        this.f18245a.b();
        Cursor cursorB = y5.c.b(this.f18245a, cVarC, false, null);
        try {
            int iC = y5.b.c(cursorB, "required_network_type");
            int iC2 = y5.b.c(cursorB, "requires_charging");
            int iC3 = y5.b.c(cursorB, "requires_device_idle");
            int iC4 = y5.b.c(cursorB, "requires_battery_not_low");
            int iC5 = y5.b.c(cursorB, "requires_storage_not_low");
            int iC6 = y5.b.c(cursorB, "trigger_content_update_delay");
            int iC7 = y5.b.c(cursorB, "trigger_max_content_delay");
            int iC8 = y5.b.c(cursorB, "content_uri_triggers");
            int iC9 = y5.b.c(cursorB, "id");
            int iC10 = y5.b.c(cursorB, "state");
            int iC11 = y5.b.c(cursorB, "worker_class_name");
            int iC12 = y5.b.c(cursorB, "input_merger_class_name");
            int iC13 = y5.b.c(cursorB, "input");
            int iC14 = y5.b.c(cursorB, "output");
            cVar = cVarC;
            try {
                int iC15 = y5.b.c(cursorB, "initial_delay");
                int iC16 = y5.b.c(cursorB, "interval_duration");
                int iC17 = y5.b.c(cursorB, "flex_duration");
                int iC18 = y5.b.c(cursorB, "run_attempt_count");
                int iC19 = y5.b.c(cursorB, "backoff_policy");
                int iC20 = y5.b.c(cursorB, "backoff_delay_duration");
                int iC21 = y5.b.c(cursorB, "period_start_time");
                int iC22 = y5.b.c(cursorB, "minimum_retention_duration");
                int iC23 = y5.b.c(cursorB, "schedule_requested_at");
                int iC24 = y5.b.c(cursorB, "run_in_foreground");
                int iC25 = y5.b.c(cursorB, "out_of_quota_policy");
                int i10 = iC14;
                ArrayList arrayList = new ArrayList(cursorB.getCount());
                while (cursorB.moveToNext()) {
                    String string = cursorB.getString(iC9);
                    int i11 = iC9;
                    String string2 = cursorB.getString(iC11);
                    int i12 = iC11;
                    k6.b bVar = new k6.b();
                    int i13 = iC;
                    bVar.k(v.e(cursorB.getInt(iC)));
                    bVar.m(cursorB.getInt(iC2) != 0);
                    bVar.n(cursorB.getInt(iC3) != 0);
                    bVar.l(cursorB.getInt(iC4) != 0);
                    bVar.o(cursorB.getInt(iC5) != 0);
                    int i14 = iC2;
                    int i15 = iC3;
                    bVar.p(cursorB.getLong(iC6));
                    bVar.q(cursorB.getLong(iC7));
                    bVar.j(v.b(cursorB.getBlob(iC8)));
                    p pVar = new p(string, string2);
                    pVar.f18220b = v.g(cursorB.getInt(iC10));
                    pVar.f18222d = cursorB.getString(iC12);
                    pVar.f18223e = androidx.work.b.g(cursorB.getBlob(iC13));
                    int i16 = i10;
                    pVar.f18224f = androidx.work.b.g(cursorB.getBlob(i16));
                    i10 = i16;
                    int i17 = iC15;
                    pVar.f18225g = cursorB.getLong(i17);
                    int i18 = iC13;
                    int i19 = iC16;
                    pVar.f18226h = cursorB.getLong(i19);
                    int i20 = iC4;
                    int i21 = iC17;
                    pVar.f18227i = cursorB.getLong(i21);
                    int i22 = iC18;
                    pVar.f18229k = cursorB.getInt(i22);
                    int i23 = iC19;
                    pVar.f18230l = v.d(cursorB.getInt(i23));
                    iC17 = i21;
                    int i24 = iC20;
                    pVar.f18231m = cursorB.getLong(i24);
                    int i25 = iC21;
                    pVar.f18232n = cursorB.getLong(i25);
                    iC21 = i25;
                    int i26 = iC22;
                    pVar.f18233o = cursorB.getLong(i26);
                    int i27 = iC23;
                    pVar.f18234p = cursorB.getLong(i27);
                    int i28 = iC24;
                    pVar.f18235q = cursorB.getInt(i28) != 0;
                    int i29 = iC25;
                    pVar.f18236r = v.f(cursorB.getInt(i29));
                    pVar.f18228j = bVar;
                    arrayList.add(pVar);
                    iC20 = i24;
                    iC4 = i20;
                    iC19 = i23;
                    iC25 = i29;
                    iC2 = i14;
                    iC13 = i18;
                    iC15 = i17;
                    iC16 = i19;
                    iC18 = i22;
                    iC23 = i27;
                    iC9 = i11;
                    iC11 = i12;
                    iC = i13;
                    iC24 = i28;
                    iC22 = i26;
                    iC3 = i15;
                }
                cursorB.close();
                cVar.g();
                return arrayList;
            } catch (Throwable th) {
                th = th;
                cursorB.close();
                cVar.g();
                throw r.<RuntimeException>sneakyThrow(th);
            }
        } catch (Throwable th2) {
            cursorB.close();
            cVarC.g();
            throw r.<RuntimeException>sneakyThrow(th2);
        }
    }

    @Override // s6.q
    public void h(String str, androidx.work.b bVar) {
        this.f18245a.b();
        c6.f fVarA = this.f18248d.a();
        byte[] bArrK = androidx.work.b.k(bVar);
        if (bArrK == null) {
            fVarA.H(1);
        } else {
            fVarA.B(1, bArrK);
        }
        if (str == null) {
            fVarA.H(2);
        } else {
            fVarA.k(2, str);
        }
        this.f18245a.c();
        try {
            fVarA.m();
            this.f18245a.r();
        } finally {
            this.f18245a.g();
            this.f18248d.f(fVarA);
        }
    }

    @Override // s6.q
    public List i() {
        w5.c cVar;
        w5.c cVarC = w5.c.c("SELECT `required_network_type`, `requires_charging`, `requires_device_idle`, `requires_battery_not_low`, `requires_storage_not_low`, `trigger_content_update_delay`, `trigger_max_content_delay`, `content_uri_triggers`, `WorkSpec`.`id` AS `id`, `WorkSpec`.`state` AS `state`, `WorkSpec`.`worker_class_name` AS `worker_class_name`, `WorkSpec`.`input_merger_class_name` AS `input_merger_class_name`, `WorkSpec`.`input` AS `input`, `WorkSpec`.`output` AS `output`, `WorkSpec`.`initial_delay` AS `initial_delay`, `WorkSpec`.`interval_duration` AS `interval_duration`, `WorkSpec`.`flex_duration` AS `flex_duration`, `WorkSpec`.`run_attempt_count` AS `run_attempt_count`, `WorkSpec`.`backoff_policy` AS `backoff_policy`, `WorkSpec`.`backoff_delay_duration` AS `backoff_delay_duration`, `WorkSpec`.`period_start_time` AS `period_start_time`, `WorkSpec`.`minimum_retention_duration` AS `minimum_retention_duration`, `WorkSpec`.`schedule_requested_at` AS `schedule_requested_at`, `WorkSpec`.`run_in_foreground` AS `run_in_foreground`, `WorkSpec`.`out_of_quota_policy` AS `out_of_quota_policy` FROM workspec WHERE state=1", 0);
        this.f18245a.b();
        Cursor cursorB = y5.c.b(this.f18245a, cVarC, false, null);
        try {
            int iC = y5.b.c(cursorB, "required_network_type");
            int iC2 = y5.b.c(cursorB, "requires_charging");
            int iC3 = y5.b.c(cursorB, "requires_device_idle");
            int iC4 = y5.b.c(cursorB, "requires_battery_not_low");
            int iC5 = y5.b.c(cursorB, "requires_storage_not_low");
            int iC6 = y5.b.c(cursorB, "trigger_content_update_delay");
            int iC7 = y5.b.c(cursorB, "trigger_max_content_delay");
            int iC8 = y5.b.c(cursorB, "content_uri_triggers");
            int iC9 = y5.b.c(cursorB, "id");
            int iC10 = y5.b.c(cursorB, "state");
            int iC11 = y5.b.c(cursorB, "worker_class_name");
            int iC12 = y5.b.c(cursorB, "input_merger_class_name");
            int iC13 = y5.b.c(cursorB, "input");
            int iC14 = y5.b.c(cursorB, "output");
            cVar = cVarC;
            try {
                int iC15 = y5.b.c(cursorB, "initial_delay");
                int iC16 = y5.b.c(cursorB, "interval_duration");
                int iC17 = y5.b.c(cursorB, "flex_duration");
                int iC18 = y5.b.c(cursorB, "run_attempt_count");
                int iC19 = y5.b.c(cursorB, "backoff_policy");
                int iC20 = y5.b.c(cursorB, "backoff_delay_duration");
                int iC21 = y5.b.c(cursorB, "period_start_time");
                int iC22 = y5.b.c(cursorB, "minimum_retention_duration");
                int iC23 = y5.b.c(cursorB, "schedule_requested_at");
                int iC24 = y5.b.c(cursorB, "run_in_foreground");
                int iC25 = y5.b.c(cursorB, "out_of_quota_policy");
                int i10 = iC14;
                ArrayList arrayList = new ArrayList(cursorB.getCount());
                while (cursorB.moveToNext()) {
                    String string = cursorB.getString(iC9);
                    int i11 = iC9;
                    String string2 = cursorB.getString(iC11);
                    int i12 = iC11;
                    k6.b bVar = new k6.b();
                    int i13 = iC;
                    bVar.k(v.e(cursorB.getInt(iC)));
                    bVar.m(cursorB.getInt(iC2) != 0);
                    bVar.n(cursorB.getInt(iC3) != 0);
                    bVar.l(cursorB.getInt(iC4) != 0);
                    bVar.o(cursorB.getInt(iC5) != 0);
                    int i14 = iC2;
                    int i15 = iC3;
                    bVar.p(cursorB.getLong(iC6));
                    bVar.q(cursorB.getLong(iC7));
                    bVar.j(v.b(cursorB.getBlob(iC8)));
                    p pVar = new p(string, string2);
                    pVar.f18220b = v.g(cursorB.getInt(iC10));
                    pVar.f18222d = cursorB.getString(iC12);
                    pVar.f18223e = androidx.work.b.g(cursorB.getBlob(iC13));
                    int i16 = i10;
                    pVar.f18224f = androidx.work.b.g(cursorB.getBlob(i16));
                    i10 = i16;
                    int i17 = iC15;
                    pVar.f18225g = cursorB.getLong(i17);
                    int i18 = iC13;
                    int i19 = iC16;
                    pVar.f18226h = cursorB.getLong(i19);
                    int i20 = iC4;
                    int i21 = iC17;
                    pVar.f18227i = cursorB.getLong(i21);
                    int i22 = iC18;
                    pVar.f18229k = cursorB.getInt(i22);
                    int i23 = iC19;
                    pVar.f18230l = v.d(cursorB.getInt(i23));
                    iC17 = i21;
                    int i24 = iC20;
                    pVar.f18231m = cursorB.getLong(i24);
                    int i25 = iC21;
                    pVar.f18232n = cursorB.getLong(i25);
                    iC21 = i25;
                    int i26 = iC22;
                    pVar.f18233o = cursorB.getLong(i26);
                    int i27 = iC23;
                    pVar.f18234p = cursorB.getLong(i27);
                    int i28 = iC24;
                    pVar.f18235q = cursorB.getInt(i28) != 0;
                    int i29 = iC25;
                    pVar.f18236r = v.f(cursorB.getInt(i29));
                    pVar.f18228j = bVar;
                    arrayList.add(pVar);
                    iC20 = i24;
                    iC4 = i20;
                    iC19 = i23;
                    iC25 = i29;
                    iC2 = i14;
                    iC13 = i18;
                    iC15 = i17;
                    iC16 = i19;
                    iC18 = i22;
                    iC23 = i27;
                    iC9 = i11;
                    iC11 = i12;
                    iC = i13;
                    iC24 = i28;
                    iC22 = i26;
                    iC3 = i15;
                }
                cursorB.close();
                cVar.g();
                return arrayList;
            } catch (Throwable th) {
                th = th;
                cursorB.close();
                cVar.g();
                throw r.<RuntimeException>sneakyThrow(th);
            }
        } catch (Throwable th2) {
            cursorB.close();
            cVarC.g();
            throw r.<RuntimeException>sneakyThrow(th2);
        }
    }

    @Override // s6.q
    public boolean j() {
        boolean z10 = false;
        w5.c cVarC = w5.c.c("SELECT COUNT(*) > 0 FROM workspec WHERE state NOT IN (2, 3, 5) LIMIT 1", 0);
        this.f18245a.b();
        Cursor cursorB = y5.c.b(this.f18245a, cVarC, false, null);
        try {
            if (cursorB.moveToFirst() && cursorB.getInt(0) != 0) {
                z10 = true;
            }
            return z10;
        } finally {
            cursorB.close();
            cVarC.g();
        }
    }

    @Override // s6.q
    public List k(String str) {
        w5.c cVarC = w5.c.c("SELECT id FROM workspec WHERE state NOT IN (2, 3, 5) AND id IN (SELECT work_spec_id FROM workname WHERE name=?)", 1);
        if (str == null) {
            cVarC.H(1);
        } else {
            cVarC.k(1, str);
        }
        this.f18245a.b();
        Cursor cursorB = y5.c.b(this.f18245a, cVarC, false, null);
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

    @Override // s6.q
    public int l(k6.t.a aVar, String... strArr) {
        this.f18245a.b();
        StringBuilder sbB = y5.e.b();
        sbB.append("UPDATE workspec SET state=");
        sbB.append("?");
        sbB.append(" WHERE id IN (");
        y5.e.a(sbB, strArr.length);
        sbB.append(")");
        c6.f fVarD = this.f18245a.d(sbB.toString());
        fVarD.w(1, v.j(aVar));
        int i10 = 2;
        for (String str : strArr) {
            if (str == null) {
                fVarD.H(i10);
            } else {
                fVarD.k(i10, str);
            }
            i10++;
        }
        this.f18245a.c();
        try {
            int iM = fVarD.m();
            this.f18245a.r();
            return iM;
        } finally {
            this.f18245a.g();
        }
    }

    @Override // s6.q
    public k6.t.a m(String str) {
        w5.c cVarC = w5.c.c("SELECT state FROM workspec WHERE id=?", 1);
        if (str == null) {
            cVarC.H(1);
        } else {
            cVarC.k(1, str);
        }
        this.f18245a.b();
        Cursor cursorB = y5.c.b(this.f18245a, cVarC, false, null);
        try {
            return cursorB.moveToFirst() ? v.g(cursorB.getInt(0)) : null;
        } finally {
            cursorB.close();
            cVarC.g();
        }
    }

    @Override // s6.q
    public p n(String str) {
        w5.c cVar;
        p pVar;
        w5.c cVarC = w5.c.c("SELECT `required_network_type`, `requires_charging`, `requires_device_idle`, `requires_battery_not_low`, `requires_storage_not_low`, `trigger_content_update_delay`, `trigger_max_content_delay`, `content_uri_triggers`, `WorkSpec`.`id` AS `id`, `WorkSpec`.`state` AS `state`, `WorkSpec`.`worker_class_name` AS `worker_class_name`, `WorkSpec`.`input_merger_class_name` AS `input_merger_class_name`, `WorkSpec`.`input` AS `input`, `WorkSpec`.`output` AS `output`, `WorkSpec`.`initial_delay` AS `initial_delay`, `WorkSpec`.`interval_duration` AS `interval_duration`, `WorkSpec`.`flex_duration` AS `flex_duration`, `WorkSpec`.`run_attempt_count` AS `run_attempt_count`, `WorkSpec`.`backoff_policy` AS `backoff_policy`, `WorkSpec`.`backoff_delay_duration` AS `backoff_delay_duration`, `WorkSpec`.`period_start_time` AS `period_start_time`, `WorkSpec`.`minimum_retention_duration` AS `minimum_retention_duration`, `WorkSpec`.`schedule_requested_at` AS `schedule_requested_at`, `WorkSpec`.`run_in_foreground` AS `run_in_foreground`, `WorkSpec`.`out_of_quota_policy` AS `out_of_quota_policy` FROM workspec WHERE id=?", 1);
        if (str == null) {
            cVarC.H(1);
        } else {
            cVarC.k(1, str);
        }
        this.f18245a.b();
        Cursor cursorB = y5.c.b(this.f18245a, cVarC, false, null);
        try {
            int iC = y5.b.c(cursorB, "required_network_type");
            int iC2 = y5.b.c(cursorB, "requires_charging");
            int iC3 = y5.b.c(cursorB, "requires_device_idle");
            int iC4 = y5.b.c(cursorB, "requires_battery_not_low");
            int iC5 = y5.b.c(cursorB, "requires_storage_not_low");
            int iC6 = y5.b.c(cursorB, "trigger_content_update_delay");
            int iC7 = y5.b.c(cursorB, "trigger_max_content_delay");
            int iC8 = y5.b.c(cursorB, "content_uri_triggers");
            int iC9 = y5.b.c(cursorB, "id");
            int iC10 = y5.b.c(cursorB, "state");
            int iC11 = y5.b.c(cursorB, "worker_class_name");
            int iC12 = y5.b.c(cursorB, "input_merger_class_name");
            int iC13 = y5.b.c(cursorB, "input");
            int iC14 = y5.b.c(cursorB, "output");
            cVar = cVarC;
            try {
                int iC15 = y5.b.c(cursorB, "initial_delay");
                int iC16 = y5.b.c(cursorB, "interval_duration");
                int iC17 = y5.b.c(cursorB, "flex_duration");
                int iC18 = y5.b.c(cursorB, "run_attempt_count");
                int iC19 = y5.b.c(cursorB, "backoff_policy");
                int iC20 = y5.b.c(cursorB, "backoff_delay_duration");
                int iC21 = y5.b.c(cursorB, "period_start_time");
                int iC22 = y5.b.c(cursorB, "minimum_retention_duration");
                int iC23 = y5.b.c(cursorB, "schedule_requested_at");
                int iC24 = y5.b.c(cursorB, "run_in_foreground");
                int iC25 = y5.b.c(cursorB, "out_of_quota_policy");
                if (cursorB.moveToFirst()) {
                    String string = cursorB.getString(iC9);
                    String string2 = cursorB.getString(iC11);
                    k6.b bVar = new k6.b();
                    bVar.k(v.e(cursorB.getInt(iC)));
                    bVar.m(cursorB.getInt(iC2) != 0);
                    bVar.n(cursorB.getInt(iC3) != 0);
                    bVar.l(cursorB.getInt(iC4) != 0);
                    bVar.o(cursorB.getInt(iC5) != 0);
                    bVar.p(cursorB.getLong(iC6));
                    bVar.q(cursorB.getLong(iC7));
                    bVar.j(v.b(cursorB.getBlob(iC8)));
                    p pVar2 = new p(string, string2);
                    pVar2.f18220b = v.g(cursorB.getInt(iC10));
                    pVar2.f18222d = cursorB.getString(iC12);
                    pVar2.f18223e = androidx.work.b.g(cursorB.getBlob(iC13));
                    pVar2.f18224f = androidx.work.b.g(cursorB.getBlob(iC14));
                    pVar2.f18225g = cursorB.getLong(iC15);
                    pVar2.f18226h = cursorB.getLong(iC16);
                    pVar2.f18227i = cursorB.getLong(iC17);
                    pVar2.f18229k = cursorB.getInt(iC18);
                    pVar2.f18230l = v.d(cursorB.getInt(iC19));
                    pVar2.f18231m = cursorB.getLong(iC20);
                    pVar2.f18232n = cursorB.getLong(iC21);
                    pVar2.f18233o = cursorB.getLong(iC22);
                    pVar2.f18234p = cursorB.getLong(iC23);
                    pVar2.f18235q = cursorB.getInt(iC24) != 0;
                    pVar2.f18236r = v.f(cursorB.getInt(iC25));
                    pVar2.f18228j = bVar;
                    pVar = pVar2;
                } else {
                    pVar = null;
                }
                cursorB.close();
                cVar.g();
                return pVar;
            } catch (Throwable th) {
                th = th;
                cursorB.close();
                cVar.g();
                throw r.<RuntimeException>sneakyThrow(th);
            }
        } catch (Throwable th2) {
            cursorB.close();
            cVarC.g();
            throw r.<RuntimeException>sneakyThrow(th2);
        }
    }

    @Override // s6.q
    public int o(String str) {
        this.f18245a.b();
        c6.f fVarA = this.f18251g.a();
        if (str == null) {
            fVarA.H(1);
        } else {
            fVarA.k(1, str);
        }
        this.f18245a.c();
        try {
            int iM = fVarA.m();
            this.f18245a.r();
            return iM;
        } finally {
            this.f18245a.g();
            this.f18251g.f(fVarA);
        }
    }

    @Override // s6.q
    public List p(String str) {
        w5.c cVarC = w5.c.c("SELECT output FROM workspec WHERE id IN (SELECT prerequisite_id FROM dependency WHERE work_spec_id=?)", 1);
        if (str == null) {
            cVarC.H(1);
        } else {
            cVarC.k(1, str);
        }
        this.f18245a.b();
        Cursor cursorB = y5.c.b(this.f18245a, cVarC, false, null);
        try {
            ArrayList arrayList = new ArrayList(cursorB.getCount());
            while (cursorB.moveToNext()) {
                arrayList.add(androidx.work.b.g(cursorB.getBlob(0)));
            }
            cursorB.close();
            cVarC.g();
            return arrayList;
        } catch (Throwable th) {
            cursorB.close();
            cVarC.g();
            throw __r977Rethrow(th);
        }
    }

    @Override // s6.q
    public int q(String str) {
        this.f18245a.b();
        c6.f fVarA = this.f18250f.a();
        if (str == null) {
            fVarA.H(1);
        } else {
            fVarA.k(1, str);
        }
        this.f18245a.c();
        try {
            int iM = fVarA.m();
            this.f18245a.r();
            return iM;
        } finally {
            this.f18245a.g();
            this.f18250f.f(fVarA);
        }
    }

    @Override // s6.q
    public void r(String str, long j10) {
        this.f18245a.b();
        c6.f fVarA = this.f18249e.a();
        fVarA.w(1, j10);
        if (str == null) {
            fVarA.H(2);
        } else {
            fVarA.k(2, str);
        }
        this.f18245a.c();
        try {
            fVarA.m();
            this.f18245a.r();
        } finally {
            this.f18245a.g();
            this.f18249e.f(fVarA);
        }
    }

    @Override // s6.q
    public List s(String str) {
        w5.c cVarC = w5.c.c("SELECT id, state, output, run_attempt_count FROM workspec WHERE id IN (SELECT work_spec_id FROM workname WHERE name=?)", 1);
        if (str == null) {
            cVarC.H(1);
        } else {
            cVarC.k(1, str);
        }
        this.f18245a.b();
        this.f18245a.c();
        try {
            Cursor cursorB = y5.c.b(this.f18245a, cVarC, true, null);
            try {
                int iC = y5.b.c(cursorB, "id");
                int iC2 = y5.b.c(cursorB, "state");
                int iC3 = y5.b.c(cursorB, "output");
                int iC4 = y5.b.c(cursorB, "run_attempt_count");
                java.util.Map aVar = new java.util.LinkedHashMap();
                java.util.Map aVar2 = new java.util.LinkedHashMap();
                while (cursorB.moveToNext()) {
                    if (!cursorB.isNull(iC)) {
                        String string = cursorB.getString(iC);
                        if (((ArrayList) aVar.get(string)) == null) {
                            aVar.put(string, new ArrayList());
                        }
                    }
                    if (!cursorB.isNull(iC)) {
                        String string2 = cursorB.getString(iC);
                        if (((ArrayList) aVar2.get(string2)) == null) {
                            aVar2.put(string2, new ArrayList());
                        }
                    }
                }
                cursorB.moveToPosition(-1);
                w(aVar);
                v(aVar2);
                ArrayList arrayList = new ArrayList(cursorB.getCount());
                while (cursorB.moveToNext()) {
                    ArrayList arrayList2 = !cursorB.isNull(iC) ? (ArrayList) aVar.get(cursorB.getString(iC)) : null;
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList();
                    }
                    ArrayList arrayList3 = !cursorB.isNull(iC) ? (ArrayList) aVar2.get(cursorB.getString(iC)) : null;
                    if (arrayList3 == null) {
                        arrayList3 = new ArrayList();
                    }
                    p.c cVar = new p.c();
                    cVar.f18239a = cursorB.getString(iC);
                    cVar.f18240b = v.g(cursorB.getInt(iC2));
                    cVar.f18241c = androidx.work.b.g(cursorB.getBlob(iC3));
                    cVar.f18242d = cursorB.getInt(iC4);
                    cVar.f18243e = arrayList2;
                    cVar.f18244f = arrayList3;
                    arrayList.add(cVar);
                }
                this.f18245a.r();
                cursorB.close();
                cVarC.g();
                this.f18245a.g();
                return arrayList;
            } catch (Throwable th) {
                cursorB.close();
                cVarC.g();
                throw th;
            }
        } catch (Throwable th2) {
            this.f18245a.g();
            throw __r977Rethrow(th2);
        }
    }

    @Override // s6.q
    public List t(int i10) {
        w5.c cVar;
        w5.c cVarC = w5.c.c("SELECT `required_network_type`, `requires_charging`, `requires_device_idle`, `requires_battery_not_low`, `requires_storage_not_low`, `trigger_content_update_delay`, `trigger_max_content_delay`, `content_uri_triggers`, `WorkSpec`.`id` AS `id`, `WorkSpec`.`state` AS `state`, `WorkSpec`.`worker_class_name` AS `worker_class_name`, `WorkSpec`.`input_merger_class_name` AS `input_merger_class_name`, `WorkSpec`.`input` AS `input`, `WorkSpec`.`output` AS `output`, `WorkSpec`.`initial_delay` AS `initial_delay`, `WorkSpec`.`interval_duration` AS `interval_duration`, `WorkSpec`.`flex_duration` AS `flex_duration`, `WorkSpec`.`run_attempt_count` AS `run_attempt_count`, `WorkSpec`.`backoff_policy` AS `backoff_policy`, `WorkSpec`.`backoff_delay_duration` AS `backoff_delay_duration`, `WorkSpec`.`period_start_time` AS `period_start_time`, `WorkSpec`.`minimum_retention_duration` AS `minimum_retention_duration`, `WorkSpec`.`schedule_requested_at` AS `schedule_requested_at`, `WorkSpec`.`run_in_foreground` AS `run_in_foreground`, `WorkSpec`.`out_of_quota_policy` AS `out_of_quota_policy` FROM workspec WHERE state=0 ORDER BY period_start_time LIMIT ?", 1);
        cVarC.w(1, i10);
        this.f18245a.b();
        Cursor cursorB = y5.c.b(this.f18245a, cVarC, false, null);
        try {
            int iC = y5.b.c(cursorB, "required_network_type");
            int iC2 = y5.b.c(cursorB, "requires_charging");
            int iC3 = y5.b.c(cursorB, "requires_device_idle");
            int iC4 = y5.b.c(cursorB, "requires_battery_not_low");
            int iC5 = y5.b.c(cursorB, "requires_storage_not_low");
            int iC6 = y5.b.c(cursorB, "trigger_content_update_delay");
            int iC7 = y5.b.c(cursorB, "trigger_max_content_delay");
            int iC8 = y5.b.c(cursorB, "content_uri_triggers");
            int iC9 = y5.b.c(cursorB, "id");
            int iC10 = y5.b.c(cursorB, "state");
            int iC11 = y5.b.c(cursorB, "worker_class_name");
            int iC12 = y5.b.c(cursorB, "input_merger_class_name");
            int iC13 = y5.b.c(cursorB, "input");
            int iC14 = y5.b.c(cursorB, "output");
            cVar = cVarC;
            try {
                int iC15 = y5.b.c(cursorB, "initial_delay");
                int iC16 = y5.b.c(cursorB, "interval_duration");
                int iC17 = y5.b.c(cursorB, "flex_duration");
                int iC18 = y5.b.c(cursorB, "run_attempt_count");
                int iC19 = y5.b.c(cursorB, "backoff_policy");
                int iC20 = y5.b.c(cursorB, "backoff_delay_duration");
                int iC21 = y5.b.c(cursorB, "period_start_time");
                int iC22 = y5.b.c(cursorB, "minimum_retention_duration");
                int iC23 = y5.b.c(cursorB, "schedule_requested_at");
                int iC24 = y5.b.c(cursorB, "run_in_foreground");
                int iC25 = y5.b.c(cursorB, "out_of_quota_policy");
                int i11 = iC14;
                ArrayList arrayList = new ArrayList(cursorB.getCount());
                while (cursorB.moveToNext()) {
                    String string = cursorB.getString(iC9);
                    int i12 = iC9;
                    String string2 = cursorB.getString(iC11);
                    int i13 = iC11;
                    k6.b bVar = new k6.b();
                    int i14 = iC;
                    bVar.k(v.e(cursorB.getInt(iC)));
                    bVar.m(cursorB.getInt(iC2) != 0);
                    bVar.n(cursorB.getInt(iC3) != 0);
                    bVar.l(cursorB.getInt(iC4) != 0);
                    bVar.o(cursorB.getInt(iC5) != 0);
                    int i15 = iC2;
                    int i16 = iC3;
                    bVar.p(cursorB.getLong(iC6));
                    bVar.q(cursorB.getLong(iC7));
                    bVar.j(v.b(cursorB.getBlob(iC8)));
                    p pVar = new p(string, string2);
                    pVar.f18220b = v.g(cursorB.getInt(iC10));
                    pVar.f18222d = cursorB.getString(iC12);
                    pVar.f18223e = androidx.work.b.g(cursorB.getBlob(iC13));
                    int i17 = i11;
                    pVar.f18224f = androidx.work.b.g(cursorB.getBlob(i17));
                    i11 = i17;
                    int i18 = iC15;
                    pVar.f18225g = cursorB.getLong(i18);
                    int i19 = iC12;
                    int i20 = iC16;
                    pVar.f18226h = cursorB.getLong(i20);
                    int i21 = iC4;
                    int i22 = iC17;
                    pVar.f18227i = cursorB.getLong(i22);
                    int i23 = iC18;
                    pVar.f18229k = cursorB.getInt(i23);
                    int i24 = iC19;
                    pVar.f18230l = v.d(cursorB.getInt(i24));
                    iC17 = i22;
                    int i25 = iC20;
                    pVar.f18231m = cursorB.getLong(i25);
                    int i26 = iC21;
                    pVar.f18232n = cursorB.getLong(i26);
                    iC21 = i26;
                    int i27 = iC22;
                    pVar.f18233o = cursorB.getLong(i27);
                    int i28 = iC23;
                    pVar.f18234p = cursorB.getLong(i28);
                    int i29 = iC24;
                    pVar.f18235q = cursorB.getInt(i29) != 0;
                    int i30 = iC25;
                    pVar.f18236r = v.f(cursorB.getInt(i30));
                    pVar.f18228j = bVar;
                    arrayList.add(pVar);
                    iC20 = i25;
                    iC4 = i21;
                    iC19 = i24;
                    iC25 = i30;
                    iC2 = i15;
                    iC12 = i19;
                    iC15 = i18;
                    iC16 = i20;
                    iC18 = i23;
                    iC23 = i28;
                    iC9 = i12;
                    iC11 = i13;
                    iC = i14;
                    iC24 = i29;
                    iC22 = i27;
                    iC3 = i16;
                }
                cursorB.close();
                cVar.g();
                return arrayList;
            } catch (Throwable th) {
                th = th;
                cursorB.close();
                cVar.g();
                throw r.<RuntimeException>sneakyThrow(th);
            }
        } catch (Throwable th2) {
            cursorB.close();
            cVarC.g();
            throw r.<RuntimeException>sneakyThrow(th2);
        }
    }

    @Override // s6.q
    public int u() {
        this.f18245a.b();
        c6.f fVarA = this.f18253i.a();
        this.f18245a.c();
        try {
            int iM = fVarA.m();
            this.f18245a.r();
            return iM;
        } finally {
            this.f18245a.g();
            this.f18253i.f(fVarA);
        }
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> RuntimeException sneakyThrow(Throwable failure) throws T {
        throw (T) failure;
    }
}
