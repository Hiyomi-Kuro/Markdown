package androidx.room;

import l.c;

import android.app.ActivityManager;
import android.content.Context;
import android.database.Cursor;
import android.os.CancellationSignal;
import android.os.Looper;
import android.util.Log;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected volatile c6.b f5598a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Executor f5599b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Executor f5600c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private c6.c f5601d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f5603f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    boolean f5604g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected List f5605h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final ReentrantReadWriteLock f5606i = new ReentrantReadWriteLock();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final ThreadLocal f5607j = new ThreadLocal();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final Map f5608k = new ConcurrentHashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final e f5602e = e();

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Class f5609a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f5610b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Context f5611c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private ArrayList f5612d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Executor f5613e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private Executor f5614f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private c6.c.InterfaceC0118c f5615g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private boolean f5616h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private boolean f5618j;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private boolean f5620l;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private Set f5622n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private Set f5623o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private String f5624p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private File f5625q;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private JournalMode f5617i = JournalMode.AUTOMATIC;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private boolean f5619k = true;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private final d f5621m = new d();

        a(Context context, Class cls, String str) {
            this.f5611c = context;
            this.f5609a = cls;
            this.f5610b = str;
        }

        public a a(b bVar) {
            if (this.f5612d == null) {
                this.f5612d = new ArrayList();
            }
            this.f5612d.add(bVar);
            return this;
        }

        public a b(x5.a... aVarArr) {
            if (this.f5623o == null) {
                this.f5623o = new HashSet();
            }
            for (x5.a aVar : aVarArr) {
                this.f5623o.add(Integer.valueOf(aVar.f23116a));
                this.f5623o.add(Integer.valueOf(aVar.f23117b));
            }
            this.f5621m.b(aVarArr);
            return this;
        }

        public a c() {
            this.f5616h = true;
            return this;
        }

        public h d() {
            Executor executor;
            if (this.f5611c == null) {
                throw new IllegalArgumentException("Cannot provide null context for the database.");
            }
            if (this.f5609a == null) {
                throw new IllegalArgumentException("Must provide an abstract class that extends RoomDatabase");
            }
            Executor executor2 = this.f5613e;
            if (executor2 == null && this.f5614f == null) {
                Executor executorF = c.f();
                this.f5614f = executorF;
                this.f5613e = executorF;
            } else if (executor2 != null && this.f5614f == null) {
                this.f5614f = executor2;
            } else if (executor2 == null && (executor = this.f5614f) != null) {
                this.f5613e = executor;
            }
            Set<Integer> set = this.f5623o;
            if (set != null && this.f5622n != null) {
                for (Integer num : set) {
                    if (this.f5622n.contains(num)) {
                        throw new IllegalArgumentException("Inconsistency detected. A Migration was supplied to addMigration(Migration... migrations) that has a start or end version equal to a start version supplied to fallbackToDestructiveMigrationFrom(int... startVersions). Start version: " + num);
                    }
                }
            }
            if (this.f5615g == null) {
                this.f5615g = new d6.c();
            }
            String str = this.f5624p;
            if (str != null || this.f5625q != null) {
                if (this.f5610b == null) {
                    throw new IllegalArgumentException("Cannot create from asset or file for an in-memory database.");
                }
                if (str != null && this.f5625q != null) {
                    throw new IllegalArgumentException("Both createFromAsset() and createFromFile() was called on this Builder but the database can only be created using one of the two configurations.");
                }
                this.f5615g = new k(str, this.f5625q, this.f5615g);
            }
            Context context = this.f5611c;
            androidx.room.a aVar = new androidx.room.a(context, this.f5610b, this.f5615g, this.f5621m, this.f5612d, this.f5616h, this.f5617i.f(context), this.f5613e, this.f5614f, this.f5618j, this.f5619k, this.f5620l, this.f5622n, this.f5624p, this.f5625q);
            h hVar = (h) g.b(this.f5609a, "_Impl");
            hVar.l(aVar);
            return hVar;
        }

        public a e() {
            this.f5619k = false;
            this.f5620l = true;
            return this;
        }

        public a f(c6.c.InterfaceC0118c interfaceC0118c) {
            this.f5615g = interfaceC0118c;
            return this;
        }

        public a g(Executor executor) {
            this.f5613e = executor;
            return this;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static abstract class b {
        public void a(c6.b bVar) {
        }

        public void b(c6.b bVar) {
        }

        public void c(c6.b bVar) {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public enum JournalMode {
        AUTOMATIC,
        TRUNCATE,
        WRITE_AHEAD_LOGGING;

        private static boolean a(ActivityManager activityManager) {
            return activityManager.isLowRamDevice();
        }

        JournalMode f(Context context) {
            if (this != AUTOMATIC) {
                return this;
            }
            ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
            return (activityManager == null || a(activityManager)) ? TRUNCATE : WRITE_AHEAD_LOGGING;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private HashMap f5630a = new HashMap();

        private void a(x5.a aVar) {
            int i10 = aVar.f23116a;
            int i11 = aVar.f23117b;
            TreeMap treeMap = (TreeMap) this.f5630a.get(Integer.valueOf(i10));
            if (treeMap == null) {
                treeMap = new TreeMap();
                this.f5630a.put(Integer.valueOf(i10), treeMap);
            }
            x5.a aVar2 = (x5.a) treeMap.get(Integer.valueOf(i11));
            if (aVar2 != null) {
                Log.w("ROOM", "Overriding migration " + aVar2 + " with " + aVar);
            }
            treeMap.put(Integer.valueOf(i11), aVar);
        }

        /* JADX WARN: Code duplicated, block: B:10:0x0019  */
        /* JADX WARN: Code duplicated, block: B:11:0x001e  */
        /* JADX WARN: Code duplicated, block: B:15:0x002c  */
        /* JADX WARN: Code duplicated, block: B:26:0x0050 A[LOOP:0: B:2:0x0000->B:26:0x0050, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:30:0x0016 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:31:0x004f A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:32:0x003d A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:34:0x004a A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:36:0x0038 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:9:0x0017 A[DONT_INVERT] */
        private List d(List list, boolean z10, int i10, int i11) {
            TreeMap treeMap;
            Set setKeySet;
            Iterator it;
            int iIntValue;
            boolean z11;
            while (true) {
                if (z10) {
                    if (i10 >= i11) {
                        break;
                    }
                    treeMap = (TreeMap) this.f5630a.get(Integer.valueOf(i10));
                    if (treeMap == null) {
                        return null;
                    }
                    if (z10) {
                        setKeySet = treeMap.descendingKeySet();
                    } else {
                        setKeySet = treeMap.keySet();
                    }
                    it = setKeySet.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            iIntValue = i10;
                            z11 = false;
                            break;
                        }
                        Integer num = (Integer) it.next();
                        iIntValue = num.intValue();
                        if (!z10) {
                            if (iIntValue >= i11 && iIntValue < i10) {
                                list.add(treeMap.get(num));
                                z11 = true;
                                break;
                            }
                        } else if (iIntValue <= i11 && iIntValue > i10) {
                            list.add(treeMap.get(num));
                            z11 = true;
                            break;
                        }
                    }
                    if (!z11) {
                        return null;
                    }
                    i10 = iIntValue;
                } else {
                    if (i10 <= i11) {
                        break;
                    }
                    treeMap = (TreeMap) this.f5630a.get(Integer.valueOf(i10));
                    if (treeMap == null) {
                        return null;
                    }
                    if (z10) {
                        setKeySet = treeMap.descendingKeySet();
                    } else {
                        setKeySet = treeMap.keySet();
                    }
                    it = setKeySet.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            iIntValue = i10;
                            z11 = false;
                            break;
                        }
                        Integer num2 = (Integer) it.next();
                        iIntValue = num2.intValue();
                        if (!z10) {
                            if (iIntValue <= i11) {
                                continue;
                            }
                        } else if (iIntValue >= i11) {
                            continue;
                        }
                    }
                    if (!z11) {
                        return null;
                    }
                    i10 = iIntValue;
                }
            }
            return list;
        }

        public void b(x5.a... aVarArr) {
            for (x5.a aVar : aVarArr) {
                a(aVar);
            }
        }

        public List c(int i10, int i11) {
            if (i10 == i11) {
                return Collections.EMPTY_LIST;
            }
            return d(new ArrayList(), i11 > i10, i10, i11);
        }
    }

    private static boolean n() {
        return Looper.getMainLooper().getThread() == Thread.currentThread();
    }

    public void a() {
        if (!this.f5603f && n()) {
            throw new IllegalStateException("Cannot access database on the main thread since it may potentially lock the UI for a long period of time.");
        }
    }

    public void b() {
        if (!k() && this.f5607j.get() != null) {
            throw new IllegalStateException("Cannot access database on a different coroutine context inherited from a suspending transaction.");
        }
    }

    public void c() {
        a();
        c6.b bVarC = this.f5601d.C();
        this.f5602e.m(bVarC);
        bVarC.e();
    }

    public c6.f d(String str) {
        a();
        b();
        return this.f5601d.C().n(str);
    }

    protected abstract e e();

    protected abstract c6.c f(androidx.room.a aVar);

    public void g() {
        this.f5601d.C().G();
        if (k()) {
            return;
        }
        this.f5602e.f();
    }

    Lock h() {
        return this.f5606i.readLock();
    }

    public c6.c i() {
        return this.f5601d;
    }

    public Executor j() {
        return this.f5599b;
    }

    public boolean k() {
        return this.f5601d.C().Q();
    }

    public void l(androidx.room.a aVar) {
        c6.c cVarF = f(aVar);
        this.f5601d = cVarF;
        if (cVarF instanceof j) {
            ((j) cVarF).b(aVar);
        }
        boolean z10 = aVar.f5540g == JournalMode.WRITE_AHEAD_LOGGING;
        this.f5601d.setWriteAheadLoggingEnabled(z10);
        this.f5605h = aVar.f5538e;
        this.f5599b = aVar.f5541h;
        this.f5600c = new l(aVar.f5542i);
        this.f5603f = aVar.f5539f;
        this.f5604g = z10;
        if (aVar.f5543j) {
            this.f5602e.i(aVar.f5535b, aVar.f5536c);
        }
    }

    protected void m(c6.b bVar) {
        this.f5602e.d(bVar);
    }

    public boolean o() {
        c6.b bVar = this.f5598a;
        return bVar != null && bVar.isOpen();
    }

    public Cursor p(c6.e eVar) {
        return q(eVar, null);
    }

    public Cursor q(c6.e eVar, CancellationSignal cancellationSignal) {
        a();
        b();
        return cancellationSignal != null ? this.f5601d.C().s(eVar, cancellationSignal) : this.f5601d.C().W(eVar);
    }

    public void r() {
        this.f5601d.C().x();
    }
}
