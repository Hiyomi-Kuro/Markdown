package androidx.room;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import android.util.Log;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.Lock;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class e {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final String[] f5553m = {"UPDATE", "DELETE", "INSERT"};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final String[] f5555b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Map f5556c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final h f5557d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    volatile c6.f f5560g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private b f5561h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final androidx.room.d f5562i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private f f5564k;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    AtomicBoolean f5558e = new AtomicBoolean(false);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private volatile boolean f5559f = false;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final m.b f5563j = new m.b();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    Runnable f5565l = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final HashMap f5554a = new HashMap();

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class a implements Runnable {
        a() {
        }

        private Set a() {
            HashSet hashSet = new HashSet();
            Cursor cursorP = e.this.f5557d.p(new c6.a("SELECT * FROM room_table_modification_log WHERE invalidated = 1;"));
            while (true) {
                try {
                    if (!cursorP.moveToNext()) {
                        break;
                    }
                    hashSet.add(Integer.valueOf(cursorP.getInt(0)));
                } catch (Throwable th) {
                    cursorP.close();
                    throw th;
                }
            }
            cursorP.close();
            if (!hashSet.isEmpty()) {
                e.this.f5560g.m();
            }
            return hashSet;
        }

        @Override // java.lang.Runnable
        public void run() {
            Lock lockH = e.this.f5557d.h();
            Set setA = null;
            boolean earlyExit = false;
            try {
                lockH.lock();
                if (!e.this.c()) {
                    earlyExit = true;
                } else if (!e.this.f5558e.compareAndSet(true, false)) {
                    earlyExit = true;
                } else if (e.this.f5557d.k()) {
                    earlyExit = true;
                } else {
                    h hVar = e.this.f5557d;
                    if (hVar.f5604g) {
                        c6.b bVarC = hVar.i().C();
                        bVarC.e();
                        try {
                            setA = a();
                            bVarC.x();
                        } catch (Throwable th) {
                            bVarC.G();
                            throw th;
                        }
                        bVarC.G();
                    } else {
                        setA = a();
                    }
                }
            } catch (SQLiteException | IllegalStateException e10) {
                try {
                    Log.e("ROOM", "Cannot run invalidation tracker. Is the db closed?", e10);
                } catch (Throwable th2) {
                    lockH.unlock();
                    throw th2;
                }
            } catch (Throwable th3) {
                lockH.unlock();
                throw th3;
            }
            lockH.unlock();
            if (earlyExit || setA == null || setA.isEmpty()) {
                return;
            }
            synchronized (e.this.f5563j) {
                Iterator it = e.this.f5563j.iterator();
                while (it.hasNext()) {
                    ((d) ((Map.Entry) it.next()).getValue()).a(setA);
                }
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final long[] f5567a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final boolean[] f5568b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final int[] f5569c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f5570d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        boolean f5571e;

        b(int i10) {
            long[] jArr = new long[i10];
            this.f5567a = jArr;
            boolean[] zArr = new boolean[i10];
            this.f5568b = zArr;
            this.f5569c = new int[i10];
            Arrays.fill(jArr, 0L);
            Arrays.fill(zArr, false);
        }

        int[] a() {
            synchronized (this) {
                try {
                    if (this.f5570d && !this.f5571e) {
                        int length = this.f5567a.length;
                        int i10 = 0;
                        while (true) {
                            int i11 = 1;
                            if (i10 >= length) {
                                this.f5571e = true;
                                this.f5570d = false;
                                return this.f5569c;
                            }
                            boolean z10 = this.f5567a[i10] > 0;
                            boolean[] zArr = this.f5568b;
                            if (z10 != zArr[i10]) {
                                int[] iArr = this.f5569c;
                                if (!z10) {
                                    i11 = 2;
                                }
                                iArr[i10] = i11;
                            } else {
                                this.f5569c[i10] = 0;
                            }
                            zArr[i10] = z10;
                            i10++;
                        }
                    }
                    return null;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        boolean b(int... iArr) {
            boolean z10;
            synchronized (this) {
                try {
                    z10 = false;
                    for (int i10 : iArr) {
                        long[] jArr = this.f5567a;
                        long j10 = jArr[i10];
                        jArr[i10] = 1 + j10;
                        if (j10 == 0) {
                            z10 = true;
                            this.f5570d = true;
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return z10;
        }

        boolean c(int... iArr) {
            boolean z10;
            synchronized (this) {
                try {
                    z10 = false;
                    for (int i10 : iArr) {
                        long[] jArr = this.f5567a;
                        long j10 = jArr[i10];
                        jArr[i10] = j10 - 1;
                        if (j10 == 1) {
                            z10 = true;
                            this.f5570d = true;
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return z10;
        }

        void d() {
            synchronized (this) {
                this.f5571e = false;
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static abstract class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final String[] f5572a;

        public c(String[] strArr) {
            this.f5572a = (String[]) Arrays.copyOf(strArr, strArr.length);
        }

        abstract boolean a();

        public abstract void b(Set set);
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final int[] f5573a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String[] f5574b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final c f5575c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final Set f5576d;

        d(c cVar, int[] iArr, String[] strArr) {
            this.f5575c = cVar;
            this.f5573a = iArr;
            this.f5574b = strArr;
            if (iArr.length != 1) {
                this.f5576d = null;
                return;
            }
            HashSet hashSet = new HashSet();
            hashSet.add(strArr[0]);
            this.f5576d = Collections.unmodifiableSet(hashSet);
        }

        void a(Set set) {
            int length = this.f5573a.length;
            Set hashSet = null;
            for (int i10 = 0; i10 < length; i10++) {
                if (set.contains(Integer.valueOf(this.f5573a[i10]))) {
                    if (length == 1) {
                        hashSet = this.f5576d;
                    } else {
                        if (hashSet == null) {
                            hashSet = new HashSet(length);
                        }
                        hashSet.add(this.f5574b[i10]);
                    }
                }
            }
            if (hashSet != null) {
                this.f5575c.b(hashSet);
            }
        }

        void b(String[] strArr) {
            Set set = null;
            if (this.f5574b.length == 1) {
                for (String str : strArr) {
                    if (str.equalsIgnoreCase(this.f5574b[0])) {
                        set = this.f5576d;
                        break;
                    }
                }
            } else {
                HashSet hashSet = new HashSet();
                for (String str2 : strArr) {
                    for (String str3 : this.f5574b) {
                        if (str3.equalsIgnoreCase(str2)) {
                            hashSet.add(str3);
                            break;
                        }
                    }
                }
                if (hashSet.size() > 0) {
                    set = hashSet;
                }
            }
            if (set != null) {
                this.f5575c.b(set);
            }
        }
    }

    public e(h hVar, Map map, Map map2, String... strArr) {
        this.f5557d = hVar;
        this.f5561h = new b(strArr.length);
        this.f5556c = map2;
        this.f5562i = new androidx.room.d(hVar);
        int length = strArr.length;
        this.f5555b = new String[length];
        for (int i10 = 0; i10 < length; i10++) {
            String str = strArr[i10];
            Locale locale = Locale.US;
            String lowerCase = str.toLowerCase(locale);
            this.f5554a.put(lowerCase, Integer.valueOf(i10));
            String str2 = (String) map.get(strArr[i10]);
            if (str2 != null) {
                this.f5555b[i10] = str2.toLowerCase(locale);
            } else {
                this.f5555b[i10] = lowerCase;
            }
        }
        for (Object entryObject : map.entrySet()) {
            Map.Entry entry = (Map.Entry) entryObject;
            String str3 = (String) entry.getValue();
            Locale locale2 = Locale.US;
            String lowerCase2 = str3.toLowerCase(locale2);
            if (this.f5554a.containsKey(lowerCase2)) {
                String lowerCase3 = ((String) entry.getKey()).toLowerCase(locale2);
                HashMap map3 = this.f5554a;
                map3.put(lowerCase3, map3.get(lowerCase2));
            }
        }
    }

    private static void b(StringBuilder sb2, String str, String str2) {
        sb2.append("`");
        sb2.append("room_table_modification_trigger_");
        sb2.append(str);
        sb2.append("_");
        sb2.append(str2);
        sb2.append("`");
    }

    private String[] h(String[] strArr) {
        HashSet hashSet = new HashSet();
        for (String str : strArr) {
            String lowerCase = str.toLowerCase(Locale.US);
            if (this.f5556c.containsKey(lowerCase)) {
                hashSet.addAll((Collection) this.f5556c.get(lowerCase));
            } else {
                hashSet.add(str);
            }
        }
        return (String[]) hashSet.toArray(new String[hashSet.size()]);
    }

    private void j(c6.b bVar, int i10) {
        bVar.j("INSERT OR IGNORE INTO room_table_modification_log VALUES(" + i10 + ", 0)");
        String str = this.f5555b[i10];
        StringBuilder sb2 = new StringBuilder();
        for (String str2 : f5553m) {
            sb2.setLength(0);
            sb2.append("CREATE TEMP TRIGGER IF NOT EXISTS ");
            b(sb2, str, str2);
            sb2.append(" AFTER ");
            sb2.append(str2);
            sb2.append(" ON `");
            sb2.append(str);
            sb2.append("` BEGIN UPDATE ");
            sb2.append("room_table_modification_log");
            sb2.append(" SET ");
            sb2.append("invalidated");
            sb2.append(" = 1");
            sb2.append(" WHERE ");
            sb2.append("table_id");
            sb2.append(" = ");
            sb2.append(i10);
            sb2.append(" AND ");
            sb2.append("invalidated");
            sb2.append(" = 0");
            sb2.append("; END");
            bVar.j(sb2.toString());
        }
    }

    private void k(c6.b bVar, int i10) {
        String str = this.f5555b[i10];
        StringBuilder sb2 = new StringBuilder();
        for (String str2 : f5553m) {
            sb2.setLength(0);
            sb2.append("DROP TRIGGER IF EXISTS ");
            b(sb2, str, str2);
            bVar.j(sb2.toString());
        }
    }

    public void a(c cVar) {
        d dVar;
        String[] strArrH = h(cVar.f5572a);
        int[] iArr = new int[strArrH.length];
        int length = strArrH.length;
        for (int i10 = 0; i10 < length; i10++) {
            Integer num = (Integer) this.f5554a.get(strArrH[i10].toLowerCase(Locale.US));
            if (num == null) {
                throw new IllegalArgumentException("There is no table with name " + strArrH[i10]);
            }
            iArr[i10] = num.intValue();
        }
        d dVar2 = new d(cVar, iArr, strArrH);
        synchronized (this.f5563j) {
            dVar = (d) this.f5563j.p(cVar, dVar2);
        }
        if (dVar == null && this.f5561h.b(iArr)) {
            l();
        }
    }

    boolean c() {
        if (!this.f5557d.o()) {
            return false;
        }
        if (!this.f5559f) {
            this.f5557d.i().C();
        }
        if (this.f5559f) {
            return true;
        }
        Log.e("ROOM", "database is not initialized even though it is open");
        return false;
    }

    void d(c6.b bVar) {
        synchronized (this) {
            try {
                if (this.f5559f) {
                    Log.e("ROOM", "Invalidation tracker is initialized twice :/.");
                    return;
                }
                bVar.j("PRAGMA temp_store = MEMORY;");
                bVar.j("PRAGMA recursive_triggers='ON';");
                bVar.j("CREATE TEMP TABLE room_table_modification_log(table_id INTEGER PRIMARY KEY, invalidated INTEGER NOT NULL DEFAULT 0)");
                m(bVar);
                this.f5560g = bVar.n("UPDATE room_table_modification_log SET invalidated = 0 WHERE invalidated = 1 ");
                this.f5559f = true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void e(String... strArr) {
        synchronized (this.f5563j) {
            try {
                for (Object entryObject : this.f5563j) {
                    Map.Entry entry = (Map.Entry) entryObject;
                    if (!((c) entry.getKey()).a()) {
                        ((d) entry.getValue()).b(strArr);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void f() {
        if (this.f5558e.compareAndSet(false, true)) {
            this.f5557d.j().execute(this.f5565l);
        }
    }

    public void g(c cVar) {
        d dVar;
        synchronized (this.f5563j) {
            dVar = (d) this.f5563j.r(cVar);
        }
        if (dVar == null || !this.f5561h.c(dVar.f5573a)) {
            return;
        }
        l();
    }

    void i(Context context, String str) {
        this.f5564k = new f(context, str, this, this.f5557d.j());
    }

    void l() {
        if (this.f5557d.o()) {
            m(this.f5557d.i().C());
        }
    }

    void m(c6.b bVar) {
        if (bVar.Q()) {
            return;
        }
        while (true) {
            try {
                Lock lockH = this.f5557d.h();
                lockH.lock();
                try {
                    int[] iArrA = this.f5561h.a();
                    if (iArrA == null) {
                        lockH.unlock();
                        return;
                    }
                    int length = iArrA.length;
                    bVar.e();
                    for (int i10 = 0; i10 < length; i10++) {
                        try {
                            int i11 = iArrA[i10];
                            if (i11 == 1) {
                                j(bVar, i10);
                            } else if (i11 == 2) {
                                k(bVar, i10);
                            }
                        } catch (Throwable th) {
                            bVar.G();
                            throw th;
                        }
                    }
                    bVar.x();
                    bVar.G();
                    this.f5561h.d();
                    lockH.unlock();
                } catch (Throwable th2) {
                    lockH.unlock();
                    throw th2;
                }
            } catch (SQLiteException | IllegalStateException e10) {
                Log.e("ROOM", "Cannot run invalidation tracker. Is the db closed?", e10);
                return;
            }
        }
    }
}
