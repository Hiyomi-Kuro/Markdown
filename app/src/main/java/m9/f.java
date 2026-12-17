package m9;

import java.io.Serializable;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class f implements t9.b, Serializable {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final Object f14402v = a.f14409p;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private transient t9.b f14403p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    protected final Object f14404q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final Class f14405r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final String f14406s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final String f14407t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final boolean f14408u;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static class a implements Serializable {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private static final a f14409p = new a();

        private a() {
        }
    }

    protected f(Object obj, Class cls, String str, String str2, boolean z10) {
        this.f14404q = obj;
        this.f14405r = cls;
        this.f14406s = str;
        this.f14407t = str2;
        this.f14408u = z10;
    }

    @Override // t9.b
    public List a() {
        return o().a();
    }

    public t9.b f() {
        t9.b bVar = this.f14403p;
        if (bVar != null) {
            return bVar;
        }
        t9.b bVarH = h();
        this.f14403p = bVarH;
        return bVarH;
    }

    @Override // t9.b
    public t9.o g() {
        return o().g();
    }

    @Override // t9.b
    public String getName() {
        return this.f14406s;
    }

    protected abstract t9.b h();

    public Object i() {
        return this.f14404q;
    }

    public t9.e n() {
        Class cls = this.f14405r;
        if (cls == null) {
            return null;
        }
        return this.f14408u ? p0.c(cls) : p0.b(cls);
    }

    protected t9.b o() {
        t9.b bVarF = f();
        if (bVarF != this) {
            return bVarF;
        }
        throw new k9.b();
    }

    public String p() {
        return this.f14407t;
    }
    public Object c(Object... args) {
        throw new AbstractMethodError();
    }

    public boolean x() {
        throw new AbstractMethodError();
    }
}
