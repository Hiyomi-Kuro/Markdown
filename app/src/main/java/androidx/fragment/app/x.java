package androidx.fragment.app;

import android.view.ViewGroup;
import java.lang.reflect.Modifier;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final m f4583a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ClassLoader f4584b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f4586d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    int f4587e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    int f4588f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    int f4589g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    int f4590h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    boolean f4591i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    String f4593k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    int f4594l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    CharSequence f4595m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    int f4596n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    CharSequence f4597o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    ArrayList f4598p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    ArrayList f4599q;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    ArrayList f4601s;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    ArrayList f4585c = new ArrayList();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    boolean f4592j = true;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    boolean f4600r = false;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f4602a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        androidx.fragment.app.i f4603b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f4604c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f4605d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f4606e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f4607f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int f4608g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        androidx.lifecycle.l.b f4609h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        androidx.lifecycle.l.b f4610i;

        a() {
        }

        a(int i10, androidx.fragment.app.i iVar) {
            this.f4602a = i10;
            this.f4603b = iVar;
            this.f4604c = false;
            androidx.lifecycle.l.b bVar = androidx.lifecycle.l.b.RESUMED;
            this.f4609h = bVar;
            this.f4610i = bVar;
        }

        a(int i10, androidx.fragment.app.i iVar, boolean z10) {
            this.f4602a = i10;
            this.f4603b = iVar;
            this.f4604c = z10;
            androidx.lifecycle.l.b bVar = androidx.lifecycle.l.b.RESUMED;
            this.f4609h = bVar;
            this.f4610i = bVar;
        }
    }

    x(m mVar, ClassLoader classLoader) {
        this.f4583a = mVar;
        this.f4584b = classLoader;
    }

    public x b(int i10, androidx.fragment.app.i iVar, String str) {
        j(i10, iVar, str, 1);
        return this;
    }

    x c(ViewGroup viewGroup, androidx.fragment.app.i iVar, String str) {
        iVar.W = viewGroup;
        return b(viewGroup.getId(), iVar, str);
    }

    void d(a aVar) {
        this.f4585c.add(aVar);
        aVar.f4605d = this.f4586d;
        aVar.f4606e = this.f4587e;
        aVar.f4607f = this.f4588f;
        aVar.f4608g = this.f4589g;
    }

    public abstract int e();

    public abstract int f();

    public abstract void g();

    public abstract void h();

    public x i() {
        if (this.f4591i) {
            throw new IllegalStateException("This transaction is already being added to the back stack");
        }
        this.f4592j = false;
        return this;
    }

    void j(int i10, androidx.fragment.app.i iVar, String str, int i11) {
        String str2 = iVar.f4424g0;
        if (str2 != null) {
            x4.c.f(iVar, str2);
        }
        Class<?> cls = iVar.getClass();
        int modifiers = cls.getModifiers();
        if (cls.isAnonymousClass() || !Modifier.isPublic(modifiers) || (cls.isMemberClass() && !Modifier.isStatic(modifiers))) {
            throw new IllegalStateException("Fragment " + cls.getCanonicalName() + " must be a public static class to be  properly recreated from instance state.");
        }
        if (str != null) {
            String str3 = iVar.O;
            if (str3 != null && !str.equals(str3)) {
                throw new IllegalStateException("Can't change tag of fragment " + iVar + ": was " + iVar.O + " now " + str);
            }
            iVar.O = str;
        }
        if (i10 != 0) {
            if (i10 == -1) {
                throw new IllegalArgumentException("Can't add fragment " + iVar + " with tag " + str + " to container view with no id");
            }
            int i12 = iVar.M;
            if (i12 != 0 && i12 != i10) {
                throw new IllegalStateException("Can't change container ID of fragment " + iVar + ": was " + iVar.M + " now " + i10);
            }
            iVar.M = i10;
            iVar.N = i10;
        }
        d(new a(i11, iVar));
    }

    public x k(androidx.fragment.app.i iVar) {
        d(new a(3, iVar));
        return this;
    }

    public x l(int i10, androidx.fragment.app.i iVar) {
        return m(i10, iVar, null);
    }

    public x m(int i10, androidx.fragment.app.i iVar, String str) {
        if (i10 == 0) {
            throw new IllegalArgumentException("Must use non-zero containerViewId");
        }
        j(i10, iVar, str, 2);
        return this;
    }

    public x n(boolean z10) {
        this.f4600r = z10;
        return this;
    }
}
