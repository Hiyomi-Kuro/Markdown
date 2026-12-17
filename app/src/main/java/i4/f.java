package i4;

import android.content.ClipDescription;
import android.net.Uri;
import android.os.Build;
import android.view.inputmethod.InputContentInfo;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f11917a;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static final class b implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Uri f11919a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final ClipDescription f11920b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Uri f11921c;

        b(Uri uri, ClipDescription clipDescription, Uri uri2) {
            this.f11919a = uri;
            this.f11920b = clipDescription;
            this.f11921c = uri2;
        }

        @Override // i4.f.c
        public Uri a() {
            return this.f11919a;
        }

        @Override // i4.f.c
        public void b() {
        }

        @Override // i4.f.c
        public Uri c() {
            return this.f11921c;
        }

        @Override // i4.f.c
        public Object d() {
            return null;
        }

        @Override // i4.f.c
        public ClipDescription getDescription() {
            return this.f11920b;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private interface c {
        Uri a();

        void b();

        Uri c();

        Object d();

        ClipDescription getDescription();
    }

    public f(Uri uri, ClipDescription clipDescription, Uri uri2) {
        if (Build.VERSION.SDK_INT >= 25) {
            this.f11917a = new a(uri, clipDescription, uri2);
        } else {
            this.f11917a = new b(uri, clipDescription, uri2);
        }
    }

    public static f f(Object obj) {
        if (obj != null && Build.VERSION.SDK_INT >= 25) {
            return new f(new a(obj));
        }
        return null;
    }

    public Uri a() {
        return this.f11917a.a();
    }

    public ClipDescription b() {
        return this.f11917a.getDescription();
    }

    public Uri c() {
        return this.f11917a.c();
    }

    public void d() {
        this.f11917a.b();
    }

    public Object e() {
        return this.f11917a.d();
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static final class a implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final InputContentInfo f11918a;

        a(Object obj) {
            this.f11918a = (InputContentInfo) obj;
        }

        @Override // i4.f.c
        public Uri a() {
            return this.f11918a.getContentUri();
        }

        @Override // i4.f.c
        public void b() {
            this.f11918a.requestPermission();
        }

        @Override // i4.f.c
        public Uri c() {
            return this.f11918a.getLinkUri();
        }

        @Override // i4.f.c
        public Object d() {
            return this.f11918a;
        }

        @Override // i4.f.c
        public ClipDescription getDescription() {
            return this.f11918a.getDescription();
        }

        a(Uri uri, ClipDescription clipDescription, Uri uri2) {
            this.f11918a = new InputContentInfo(uri, clipDescription, uri2);
        }
    }

    private f(c cVar) {
        this.f11917a = cVar;
    }
}
