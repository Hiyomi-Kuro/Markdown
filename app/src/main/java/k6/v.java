package k6;

import android.os.Build;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.LongCompanionObject;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private UUID f13333a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private s6.p f13334b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Set f13335c;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static abstract class a {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        s6.p f13338c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Class f13340e;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        boolean f13336a = false;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Set f13339d = new HashSet();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        UUID f13337b = UUID.randomUUID();

        a(Class cls) {
            this.f13340e = cls;
            this.f13338c = new s6.p(this.f13337b.toString(), cls.getName());
            a(cls.getName());
        }

        public final a a(String str) {
            this.f13339d.add(str);
            return d();
        }

        public final v b() {
            v vVarC = c();
            b bVar = this.f13338c.f18228j;
            int i10 = Build.VERSION.SDK_INT;
            boolean z10 = (i10 >= 24 && bVar.e()) || bVar.f() || bVar.g() || (i10 >= 23 && bVar.h());
            s6.p pVar = this.f13338c;
            if (pVar.f18235q) {
                if (z10) {
                    throw new IllegalArgumentException("Expedited jobs only support network and storage constraints");
                }
                if (pVar.f18225g > 0) {
                    throw new IllegalArgumentException("Expedited jobs cannot be delayed");
                }
            }
            this.f13337b = UUID.randomUUID();
            s6.p pVar2 = new s6.p(this.f13338c);
            this.f13338c = pVar2;
            pVar2.f18219a = this.f13337b.toString();
            return vVarC;
        }

        abstract v c();

        abstract a d();

        public final a e(b bVar) {
            this.f13338c.f18228j = bVar;
            return d();
        }

        public a f(long j10, TimeUnit timeUnit) {
            this.f13338c.f18225g = timeUnit.toMillis(j10);
            if (LongCompanionObject.MAX_VALUE - System.currentTimeMillis() > this.f13338c.f18225g) {
                return d();
            }
            throw new IllegalArgumentException("The given initial delay is too large and will cause an overflow!");
        }

        public final a g(androidx.work.b bVar) {
            this.f13338c.f18223e = bVar;
            return d();
        }
    }

    protected v(UUID uuid, s6.p pVar, Set set) {
        this.f13333a = uuid;
        this.f13334b = pVar;
        this.f13335c = set;
    }

    public String a() {
        return this.f13333a.toString();
    }

    public Set b() {
        return this.f13335c;
    }

    public s6.p c() {
        return this.f13334b;
    }
}
