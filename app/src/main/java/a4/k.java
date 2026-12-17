package a4;

import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.CancellationSignal;
import android.os.Handler;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class k {

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Uri f67a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f68b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f69c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final boolean f70d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int f71e;

        public b(Uri uri, int i10, int i11, boolean z10, int i12) {
            this.f67a = (Uri) e4.h.g(uri);
            this.f68b = i10;
            this.f69c = i11;
            this.f70d = z10;
            this.f71e = i12;
        }

        static b a(Uri uri, int i10, int i11, boolean z10, int i12) {
            return new b(uri, i10, i11, z10, i12);
        }

        public int b() {
            return this.f71e;
        }

        public int c() {
            return this.f68b;
        }

        public Uri d() {
            return this.f67a;
        }

        public int e() {
            return this.f69c;
        }

        public boolean f() {
            return this.f70d;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public abstract static class c {
        public abstract void a(int i10);

        public abstract void b(Typeface typeface);
    }

    public static Typeface a(Context context, CancellationSignal cancellationSignal, b[] bVarArr) {
        return u3.l.b(context, cancellationSignal, bVarArr, 0);
    }

    public static a b(Context context, CancellationSignal cancellationSignal, i iVar) throws PackageManager.NameNotFoundException {
        return e.e(context, u3.k.a(new Object[]{iVar}), cancellationSignal);
    }

    public static Typeface c(Context context, List list, int i10, boolean z10, int i11, Handler handler, c cVar) {
        a4.a aVar = new a4.a(cVar, l.b(handler));
        if (!z10) {
            return j.d(context, list, i10, null, aVar);
        }
        if (list.size() <= 1) {
            return j.e(context, (i) list.get(0), aVar, i10, i11);
        }
        throw new IllegalArgumentException("Fallbacks with blocking fetches are not supported for performance reasons");
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f65a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final List f66b;

        public a(int i10, b[] bVarArr) {
            this.f65a = i10;
            this.f66b = Collections.singletonList(bVarArr);
        }

        static a a(int i10, List list) {
            return new a(i10, list);
        }

        static a b(int i10, b[] bVarArr) {
            return new a(i10, bVarArr);
        }

        public b[] c() {
            return (b[]) this.f66b.get(0);
        }

        public List d() {
            return this.f66b;
        }

        public int e() {
            return this.f65a;
        }

        boolean f() {
            return this.f66b.size() > 1;
        }

        a(int i10, List list) {
            this.f65a = i10;
            this.f66b = list;
        }
    }
}
