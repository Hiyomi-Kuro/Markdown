package a4;

import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Typeface;
import android.os.Build;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import p.e1;
import p.z;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
abstract class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final z f49a = new z(16);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ExecutorService f50b = l.a("fonts-androidx", 10, 10000);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final Object f51c = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final e1 f52d = new e1();

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static class a implements Callable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f53a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Context f54b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ i f55c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f56d;

        a(String str, Context context, i iVar, int i10) {
            this.f53a = str;
            this.f54b = context;
            this.f55c = iVar;
            this.f56d = i10;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Object call() {
            return a();
        }

        public e a() {
            return j.c(this.f53a, this.f54b, u3.k.a(new Object[]{this.f55c}), this.f56d);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static class b implements e4.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ a4.a f57a;

        b(a4.a aVar) {
            this.f57a = aVar;
        }

        @Override // e4.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Object value) {
            a((e) value);
        }

        public void a(e eVar) {
            if (eVar == null) {
                eVar = new e(-3);
            }
            this.f57a.b(eVar);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static class c implements Callable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f58a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Context f59b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ List f60c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f61d;

        c(String str, Context context, List list, int i10) {
            this.f58a = str;
            this.f59b = context;
            this.f60c = list;
            this.f61d = i10;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Object call() {
            return a();
        }

        public e a() {
            try {
                return j.c(this.f58a, this.f59b, this.f60c, this.f61d);
            } catch (Throwable unused) {
                return new e(-3);
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static class d implements e4.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f62a;

        d(String str) {
            this.f62a = str;
        }

        @Override // e4.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Object value) {
            a((e) value);
        }

        public void a(e eVar) {
            synchronized (j.f51c) {
                try {
                    e1 e1Var = j.f52d;
                    ArrayList arrayList = (ArrayList) e1Var.get(this.f62a);
                    if (arrayList == null) {
                        return;
                    }
                    e1Var.remove(this.f62a);
                    for (int i10 = 0; i10 < arrayList.size(); i10++) {
                        ((e4.a) arrayList.get(i10)).accept(eVar);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    private static String a(List list, int i10) {
        StringBuilder sb2 = new StringBuilder();
        for (int i11 = 0; i11 < list.size(); i11++) {
            sb2.append(((i) list.get(i11)).d());
            sb2.append("-");
            sb2.append(i10);
            if (i11 < list.size() - 1) {
                sb2.append(";");
            }
        }
        return sb2.toString();
    }

    private static int b(k.a aVar) {
        int i10 = 1;
        if (aVar.e() != 0) {
            return aVar.e() != 1 ? -3 : -2;
        }
        k.b[] bVarArrC = aVar.c();
        if (bVarArrC != null && bVarArrC.length != 0) {
            i10 = 0;
            for (k.b bVar : bVarArrC) {
                int iB = bVar.b();
                if (iB != 0) {
                    if (iB < 0) {
                        return -3;
                    }
                    return iB;
                }
            }
        }
        return i10;
    }

    static e c(String str, Context context, List list, int i10) {
        f6.a.a("getFontSync");
        try {
            z zVar = f49a;
            Typeface typeface = (Typeface) zVar.c(str);
            if (typeface != null) {
                e eVar = new e(typeface);
                f6.a.b();
                return eVar;
            }
            try {
                k.a aVarE = a4.e.e(context, list, null);
                int iB = b(aVarE);
                if (iB != 0) {
                    e eVar2 = new e(iB);
                    f6.a.b();
                    return eVar2;
                }
                Typeface typefaceB = (!aVarE.f() || Build.VERSION.SDK_INT < 29) ? u3.l.b(context, null, aVarE.c(), i10) : u3.l.c(context, null, aVarE.d(), i10);
                if (typefaceB == null) {
                    e eVar3 = new e(-3);
                    f6.a.b();
                    return eVar3;
                }
                zVar.d(str, typefaceB);
                e eVar4 = new e(typefaceB);
                f6.a.b();
                return eVar4;
            } catch (PackageManager.NameNotFoundException unused) {
                e eVar5 = new e(-1);
                f6.a.b();
                return eVar5;
            }
        } catch (Throwable th) {
            f6.a.b();
            throw th;
        }
    }

    static Typeface d(Context context, List list, int i10, Executor executor, a4.a aVar) {
        String strA = a(list, i10);
        Typeface typeface = (Typeface) f49a.c(strA);
        if (typeface != null) {
            aVar.b(new e(typeface));
            return typeface;
        }
        b bVar = new b(aVar);
        synchronized (f51c) {
            try {
                e1 e1Var = f52d;
                ArrayList arrayList = (ArrayList) e1Var.get(strA);
                if (arrayList != null) {
                    arrayList.add(bVar);
                    return null;
                }
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(bVar);
                e1Var.put(strA, arrayList2);
                c cVar = new c(strA, context, list, i10);
                if (executor == null) {
                    executor = f50b;
                }
                l.c(executor, cVar, new d(strA));
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    static Typeface e(Context context, i iVar, a4.a aVar, int i10, int i11) {
        String strA = a(u3.k.a(new Object[]{iVar}), i10);
        Typeface typeface = (Typeface) f49a.c(strA);
        if (typeface != null) {
            aVar.b(new e(typeface));
            return typeface;
        }
        if (i11 == -1) {
            e eVarC = c(strA, context, u3.k.a(new Object[]{iVar}), i10);
            aVar.b(eVarC);
            return eVarC.f63a;
        }
        try {
            e eVar = (e) l.d(f50b, new a(strA, context, iVar, i10), i11);
            aVar.b(eVar);
            return eVar.f63a;
        } catch (InterruptedException unused) {
            aVar.b(new e(-3));
            return null;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Typeface f63a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f64b;

        e(int i10) {
            this.f63a = null;
            this.f64b = i10;
        }

        boolean a() {
            return this.f64b == 0;
        }

        e(Typeface typeface) {
            this.f63a = typeface;
            this.f64b = 0;
        }
    }
}
