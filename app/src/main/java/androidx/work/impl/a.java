package androidx.work.impl;

import android.content.Context;
import android.os.Build;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static x5.a f5842a = new C0092a(1, 2);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static x5.a f5843b = new b(3, 4);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static x5.a f5844c = new c(4, 5);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static x5.a f5845d = new d(6, 7);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static x5.a f5846e = new e(7, 8);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static x5.a f5847f = new f(8, 9);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static x5.a f5848g = new g(11, 12);

    /* JADX INFO: renamed from: androidx.work.impl.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static class C0092a extends x5.a {
        C0092a(int i10, int i11) {
            super(i10, i11);
        }

        @Override // x5.a
        public void a(c6.b bVar) {
            bVar.j("CREATE TABLE IF NOT EXISTS `SystemIdInfo` (`work_spec_id` TEXT NOT NULL, `system_id` INTEGER NOT NULL, PRIMARY KEY(`work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
            bVar.j("INSERT INTO SystemIdInfo(work_spec_id, system_id) SELECT work_spec_id, alarm_id AS system_id FROM alarmInfo");
            bVar.j("DROP TABLE IF EXISTS alarmInfo");
            bVar.j("INSERT OR IGNORE INTO worktag(tag, work_spec_id) SELECT worker_class_name AS tag, id AS work_spec_id FROM workspec");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static class b extends x5.a {
        b(int i10, int i11) {
            super(i10, i11);
        }

        @Override // x5.a
        public void a(c6.b bVar) {
            if (Build.VERSION.SDK_INT >= 23) {
                bVar.j("UPDATE workspec SET schedule_requested_at=0 WHERE state NOT IN (2, 3, 5) AND schedule_requested_at=-1 AND interval_duration<>0");
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static class c extends x5.a {
        c(int i10, int i11) {
            super(i10, i11);
        }

        @Override // x5.a
        public void a(c6.b bVar) {
            bVar.j("ALTER TABLE workspec ADD COLUMN `trigger_content_update_delay` INTEGER NOT NULL DEFAULT -1");
            bVar.j("ALTER TABLE workspec ADD COLUMN `trigger_max_content_delay` INTEGER NOT NULL DEFAULT -1");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static class d extends x5.a {
        d(int i10, int i11) {
            super(i10, i11);
        }

        @Override // x5.a
        public void a(c6.b bVar) {
            bVar.j("CREATE TABLE IF NOT EXISTS `WorkProgress` (`work_spec_id` TEXT NOT NULL, `progress` BLOB NOT NULL, PRIMARY KEY(`work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static class e extends x5.a {
        e(int i10, int i11) {
            super(i10, i11);
        }

        @Override // x5.a
        public void a(c6.b bVar) {
            bVar.j("CREATE INDEX IF NOT EXISTS `index_WorkSpec_period_start_time` ON `workspec` (`period_start_time`)");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static class f extends x5.a {
        f(int i10, int i11) {
            super(i10, i11);
        }

        @Override // x5.a
        public void a(c6.b bVar) {
            bVar.j("ALTER TABLE workspec ADD COLUMN `run_in_foreground` INTEGER NOT NULL DEFAULT 0");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static class g extends x5.a {
        g(int i10, int i11) {
            super(i10, i11);
        }

        @Override // x5.a
        public void a(c6.b bVar) {
            bVar.j("ALTER TABLE workspec ADD COLUMN `out_of_quota_policy` INTEGER NOT NULL DEFAULT 0");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static class h extends x5.a {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final Context f5849c;

        public h(Context context, int i10, int i11) {
            super(i10, i11);
            this.f5849c = context;
        }

        @Override // x5.a
        public void a(c6.b bVar) {
            if (this.f23117b >= 10) {
                bVar.z("INSERT OR REPLACE INTO `Preference` (`key`, `long_value`) VALUES (@key, @long_value)", new Object[]{"reschedule_needed", 1});
            } else {
                this.f5849c.getSharedPreferences("androidx.work.util.preferences", 0).edit().putBoolean("reschedule_needed", true).apply();
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static class i extends x5.a {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final Context f5850c;

        public i(Context context) {
            super(9, 10);
            this.f5850c = context;
        }

        @Override // x5.a
        public void a(c6.b bVar) {
            bVar.j("CREATE TABLE IF NOT EXISTS `Preference` (`key` TEXT NOT NULL, `long_value` INTEGER, PRIMARY KEY(`key`))");
            t6.h.b(this.f5850c, bVar);
            t6.f.a(this.f5850c, bVar);
        }
    }
}
