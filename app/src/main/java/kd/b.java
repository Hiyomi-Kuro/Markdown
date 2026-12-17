package kd;

import bd.j;
import cd.a0;
import cd.d1;
import cd.n1;
import cd.r1;
import cd.w0;
import cd.z;
import cd.z0;
import java.lang.annotation.Annotation;
import kotlin.Metadata;
import m9.p0;
import m9.t;
import y8.o;
import y8.p;
import y8.s;
import yc.h;
import yc.k;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bw\u0018\u0000 \u00022\u00020\u0001:\u0007\u0003\u0004\u0005\u0006\u0007\b\t\u0082\u0001\u0005\n\u000b\f\r\u000e¨\u0006\u000fÀ\u0006\u0003"}, d2 = {"Lkd/b;", "", "Companion", "g", "c", "e", "d", "b", "f", "a", "Lkd/b$b;", "Lkd/b$c;", "Lkd/b$d;", "Lkd/b$e;", "Lkd/b$f;", "app_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface b {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.f13496a;

    /* JADX INFO: renamed from: kd.b$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class Companion {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ Companion f13496a = new Companion();

        private Companion() {
        }

        public final yc.b serializer() {
            return new h("md.obsidian.entrypoints.base.domain.QuickAction", p0.b(b.class), new t9.c[]{p0.b(Daily.class), p0.b(New.class), p0.b(d.class), p0.b(OpenNote.class), p0.b(Search.class)}, new yc.b[]{Daily.a.f13498a, New.a.f13501a, new w0("md.obsidian.entrypoints.base.domain.QuickAction.OpenApp", d.INSTANCE, new Annotation[0]), OpenNote.a.f13507a, Search.a.f13511a}, new Annotation[0]);
        }
    }

    /* JADX INFO: renamed from: kd.b$b, reason: collision with other inner class name and from toString */
    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u0000 #2\u00020\u00012\u00020\u0002:\u0002 \"B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006B%\b\u0010\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0005\u0010\u000bJ'\u0010\u0012\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001¢\u0006\u0004\b\u0016\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bHÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010\u0018¨\u0006$"}, d2 = {"Lkd/b$b;", "Lkd/b;", "Lkd/b$g;", "", "vaultName", "<init>", "(Ljava/lang/String;)V", "", "seen0", "Lcd/n1;", "serializationConstructorMarker", "(ILjava/lang/String;Lcd/n1;)V", "self", "Lbd/f;", "output", "Lad/f;", "serialDesc", "Ly8/n0;", "e", "(Lkd/b$b;Lbd/f;Lad/f;)V", "d", "(Ljava/lang/String;)Lkd/b$b;", "c", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "b", "Companion", "app_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Daily implements b, g {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final String vaultName;

        /* JADX INFO: renamed from: kd.b$b$a */
        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        public static final /* synthetic */ class a implements a0 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final a f13498a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public static final int f13499b;
            private static final ad.f descriptor;

            static {
                a aVar = new a();
                f13498a = aVar;
                d1 d1Var = new d1("md.obsidian.entrypoints.base.domain.QuickAction.Daily", aVar, 1);
                d1Var.f("vaultName", false);
                descriptor = d1Var;
                f13499b = 8;
            }

            private a() {
            }

            @Override // yc.b, yc.j, yc.a
            public final ad.f a() {
                return descriptor;
            }

            @Override // cd.a0
            public /* bridge */ yc.b[] b() {
                return z.a(this);
            }

            @Override // cd.a0
            public final yc.b[] c() {
                return new yc.b[]{r1.f7340a};
            }

            @Override // yc.a
            /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
            public final Daily e(bd.h hVar) {
                String strA;
                t.e(hVar, "decoder");
                ad.f fVar = descriptor;
                bd.d dVarC = hVar.c(fVar);
                int i10 = 1;
                n1 n1Var = null;
                if (dVarC.w()) {
                    strA = dVarC.A(fVar, 0);
                } else {
                    strA = null;
                    boolean z10 = true;
                    int i11 = 0;
                    while (z10) {
                        int iR = dVarC.r(fVar);
                        if (iR == -1) {
                            z10 = false;
                        } else {
                            if (iR != 0) {
                                throw new k(iR);
                            }
                            strA = dVarC.A(fVar, 0);
                            i11 = 1;
                        }
                    }
                    i10 = i11;
                }
                dVarC.a(fVar);
                return new Daily(i10, strA, n1Var);
            }

            @Override
            public void d(j jVar, Object erasedValue) {
                d(jVar, (Daily) erasedValue);
            }

            /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
            public final void d(j jVar, Daily daily) {
                t.e(jVar, "encoder");
                t.e(daily, "value");
                ad.f fVar = descriptor;
                bd.f fVarC = jVar.c(fVar);
                Daily.e(daily, fVarC, fVar);
                fVarC.a(fVar);
            }
        }

        /* JADX INFO: renamed from: kd.b$b$b, reason: collision with other inner class name and from kotlin metadata */
        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        public static final class Companion {
            public /* synthetic */ Companion(m9.k kVar) {
                this();
            }

            public final yc.b serializer() {
                return a.f13498a;
            }

            private Companion() {
            }
        }

        public /* synthetic */ Daily(int i10, String str, n1 n1Var) {
            if (1 != (i10 & 1)) {
                z0.a(i10, 1, a.f13498a.a());
            }
            this.vaultName = str;
        }

        public static final /* synthetic */ void e(Daily self, bd.f output, ad.f serialDesc) {
            output.u(serialDesc, 0, self.getVaultName());
        }

        @Override // kd.b.g
        /* JADX INFO: renamed from: b, reason: from getter */
        public String getVaultName() {
            return this.vaultName;
        }

        public final Daily c(String vaultName) {
            t.e(vaultName, "vaultName");
            return new Daily(vaultName);
        }

        @Override // kd.b.g
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public Daily a(String vaultName) {
            t.e(vaultName, "vaultName");
            return c(vaultName);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Daily) && t.a(this.vaultName, ((Daily) other).vaultName);
        }

        public int hashCode() {
            return this.vaultName.hashCode();
        }

        public String toString() {
            return "Daily(vaultName=" + this.vaultName + ")";
        }

        public Daily(String str) {
            t.e(str, "vaultName");
            this.vaultName = str;
        }
    }

    /* JADX INFO: renamed from: kd.b$c, reason: from toString */
    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u0000 #2\u00020\u00012\u00020\u0002:\u0002 \"B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006B%\b\u0010\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0005\u0010\u000bJ'\u0010\u0012\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001¢\u0006\u0004\b\u0016\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bHÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010\u0018¨\u0006$"}, d2 = {"Lkd/b$c;", "Lkd/b;", "Lkd/b$g;", "", "vaultName", "<init>", "(Ljava/lang/String;)V", "", "seen0", "Lcd/n1;", "serializationConstructorMarker", "(ILjava/lang/String;Lcd/n1;)V", "self", "Lbd/f;", "output", "Lad/f;", "serialDesc", "Ly8/n0;", "e", "(Lkd/b$c;Lbd/f;Lad/f;)V", "d", "(Ljava/lang/String;)Lkd/b$c;", "c", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "b", "Companion", "app_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class New implements b, g {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final String vaultName;

        /* JADX INFO: renamed from: kd.b$c$a */
        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        public static final /* synthetic */ class a implements a0 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final a f13501a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public static final int f13502b;
            private static final ad.f descriptor;

            static {
                a aVar = new a();
                f13501a = aVar;
                d1 d1Var = new d1("md.obsidian.entrypoints.base.domain.QuickAction.New", aVar, 1);
                d1Var.f("vaultName", false);
                descriptor = d1Var;
                f13502b = 8;
            }

            private a() {
            }

            @Override // yc.b, yc.j, yc.a
            public final ad.f a() {
                return descriptor;
            }

            @Override // cd.a0
            public /* bridge */ yc.b[] b() {
                return z.a(this);
            }

            @Override // cd.a0
            public final yc.b[] c() {
                return new yc.b[]{r1.f7340a};
            }

            @Override // yc.a
            /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
            public final New e(bd.h hVar) {
                String strA;
                t.e(hVar, "decoder");
                ad.f fVar = descriptor;
                bd.d dVarC = hVar.c(fVar);
                int i10 = 1;
                n1 n1Var = null;
                if (dVarC.w()) {
                    strA = dVarC.A(fVar, 0);
                } else {
                    strA = null;
                    boolean z10 = true;
                    int i11 = 0;
                    while (z10) {
                        int iR = dVarC.r(fVar);
                        if (iR == -1) {
                            z10 = false;
                        } else {
                            if (iR != 0) {
                                throw new k(iR);
                            }
                            strA = dVarC.A(fVar, 0);
                            i11 = 1;
                        }
                    }
                    i10 = i11;
                }
                dVarC.a(fVar);
                return new New(i10, strA, n1Var);
            }

            @Override
            public void d(j jVar, Object erasedValue) {
                d(jVar, (New) erasedValue);
            }

            /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
            public final void d(j jVar, New r10) {
                t.e(jVar, "encoder");
                t.e(r10, "value");
                ad.f fVar = descriptor;
                bd.f fVarC = jVar.c(fVar);
                New.e(r10, fVarC, fVar);
                fVarC.a(fVar);
            }
        }

        /* JADX INFO: renamed from: kd.b$c$b, reason: collision with other inner class name and from kotlin metadata */
        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        public static final class Companion {
            public /* synthetic */ Companion(m9.k kVar) {
                this();
            }

            public final yc.b serializer() {
                return a.f13501a;
            }

            private Companion() {
            }
        }

        public /* synthetic */ New(int i10, String str, n1 n1Var) {
            if (1 != (i10 & 1)) {
                z0.a(i10, 1, a.f13501a.a());
            }
            this.vaultName = str;
        }

        public static final /* synthetic */ void e(New self, bd.f output, ad.f serialDesc) {
            output.u(serialDesc, 0, self.getVaultName());
        }

        @Override // kd.b.g
        /* JADX INFO: renamed from: b, reason: from getter */
        public String getVaultName() {
            return this.vaultName;
        }

        public final New c(String vaultName) {
            t.e(vaultName, "vaultName");
            return new New(vaultName);
        }

        @Override // kd.b.g
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public New a(String vaultName) {
            t.e(vaultName, "vaultName");
            return c(vaultName);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof New) && t.a(this.vaultName, ((New) other).vaultName);
        }

        public int hashCode() {
            return this.vaultName.hashCode();
        }

        public String toString() {
            return "New(vaultName=" + this.vaultName + ")";
        }

        public New(String str) {
            t.e(str, "vaultName");
            this.vaultName = str;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00000\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lkd/b$d;", "Lkd/b;", "<init>", "()V", "Lyc/b;", "serializer", "()Lyc/b;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "app_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class d implements b {
        public static final d INSTANCE = new d();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final /* synthetic */ o f13503a = p.b(s.PUBLICATION, new l9.a() { // from class: kd.c
            @Override // l9.a
            public final Object b() {
                return b.d.b();
            }
        });

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final int f13504b = 8;

        private d() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ yc.b b() {
            return new w0("md.obsidian.entrypoints.base.domain.QuickAction.OpenApp", INSTANCE, new Annotation[0]);
        }

        private final /* synthetic */ yc.b c() {
            return (yc.b) f13503a.getValue();
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof d);
        }

        public int hashCode() {
            return -1284390230;
        }

        public final yc.b serializer() {
            return c();
        }

        public String toString() {
            return "OpenApp";
        }
    }

    /* JADX INFO: renamed from: kd.b$e, reason: from toString */
    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u0000 &2\u00020\u00012\u00020\u0002:\u0002\"$B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007B/\b\u0010\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0006\u0010\fJ'\u0010\u0013\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J$\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010 \u001a\u00020\u001f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dHÖ\u0003¢\u0006\u0004\b \u0010!R\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010\u001aR\u0017\u0010\u0005\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b$\u0010#\u001a\u0004\b%\u0010\u001a¨\u0006'"}, d2 = {"Lkd/b$e;", "Lkd/b;", "Lkd/b$g;", "", "vaultName", "fileOrPath", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "", "seen0", "Lcd/n1;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Lcd/n1;)V", "self", "Lbd/f;", "output", "Lad/f;", "serialDesc", "Ly8/n0;", "g", "(Lkd/b$e;Lbd/f;Lad/f;)V", "e", "(Ljava/lang/String;)Lkd/b$e;", "c", "(Ljava/lang/String;Ljava/lang/String;)Lkd/b$e;", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "b", "f", "Companion", "app_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class OpenNote implements b, g {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final String vaultName;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
        private final String fileOrPath;

        /* JADX INFO: renamed from: kd.b$e$a */
        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        public static final /* synthetic */ class a implements a0 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final a f13507a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public static final int f13508b;
            private static final ad.f descriptor;

            static {
                a aVar = new a();
                f13507a = aVar;
                d1 d1Var = new d1("md.obsidian.entrypoints.base.domain.QuickAction.OpenNote", aVar, 2);
                d1Var.f("vaultName", false);
                d1Var.f("fileOrPath", false);
                descriptor = d1Var;
                f13508b = 8;
            }

            private a() {
            }

            @Override // yc.b, yc.j, yc.a
            public final ad.f a() {
                return descriptor;
            }

            @Override // cd.a0
            public /* bridge */ yc.b[] b() {
                return z.a(this);
            }

            @Override // cd.a0
            public final yc.b[] c() {
                r1 r1Var = r1.f7340a;
                return new yc.b[]{r1Var, r1Var};
            }

            @Override // yc.a
            /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
            public final OpenNote e(bd.h hVar) {
                String strA;
                String strA2;
                int i10;
                t.e(hVar, "decoder");
                ad.f fVar = descriptor;
                bd.d dVarC = hVar.c(fVar);
                n1 n1Var = null;
                if (dVarC.w()) {
                    strA = dVarC.A(fVar, 0);
                    strA2 = dVarC.A(fVar, 1);
                    i10 = 3;
                } else {
                    strA = null;
                    String strA3 = null;
                    int i11 = 0;
                    boolean z10 = true;
                    while (z10) {
                        int iR = dVarC.r(fVar);
                        if (iR == -1) {
                            z10 = false;
                        } else if (iR == 0) {
                            strA = dVarC.A(fVar, 0);
                            i11 |= 1;
                        } else {
                            if (iR != 1) {
                                throw new k(iR);
                            }
                            strA3 = dVarC.A(fVar, 1);
                            i11 |= 2;
                        }
                    }
                    strA2 = strA3;
                    i10 = i11;
                }
                dVarC.a(fVar);
                return new OpenNote(i10, strA, strA2, n1Var);
            }

            @Override
            public void d(j jVar, Object erasedValue) {
                d(jVar, (OpenNote) erasedValue);
            }

            /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
            public final void d(j jVar, OpenNote openNote) {
                t.e(jVar, "encoder");
                t.e(openNote, "value");
                ad.f fVar = descriptor;
                bd.f fVarC = jVar.c(fVar);
                OpenNote.g(openNote, fVarC, fVar);
                fVarC.a(fVar);
            }
        }

        /* JADX INFO: renamed from: kd.b$e$b, reason: collision with other inner class name and from kotlin metadata */
        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        public static final class Companion {
            public /* synthetic */ Companion(m9.k kVar) {
                this();
            }

            public final yc.b serializer() {
                return a.f13507a;
            }

            private Companion() {
            }
        }

        public /* synthetic */ OpenNote(int i10, String str, String str2, n1 n1Var) {
            if (3 != (i10 & 3)) {
                z0.a(i10, 3, a.f13507a.a());
            }
            this.vaultName = str;
            this.fileOrPath = str2;
        }

        public static /* synthetic */ OpenNote d(OpenNote openNote, String str, String str2, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = openNote.vaultName;
            }
            if ((i10 & 2) != 0) {
                str2 = openNote.fileOrPath;
            }
            return openNote.c(str, str2);
        }

        public static final /* synthetic */ void g(OpenNote self, bd.f output, ad.f serialDesc) {
            output.u(serialDesc, 0, self.getVaultName());
            output.u(serialDesc, 1, self.fileOrPath);
        }

        @Override // kd.b.g
        /* JADX INFO: renamed from: b, reason: from getter */
        public String getVaultName() {
            return this.vaultName;
        }

        public final OpenNote c(String vaultName, String fileOrPath) {
            t.e(vaultName, "vaultName");
            t.e(fileOrPath, "fileOrPath");
            return new OpenNote(vaultName, fileOrPath);
        }

        @Override // kd.b.g
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public OpenNote a(String vaultName) {
            t.e(vaultName, "vaultName");
            return d(this, vaultName, null, 2, null);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OpenNote)) {
                return false;
            }
            OpenNote openNote = (OpenNote) other;
            return t.a(this.vaultName, openNote.vaultName) && t.a(this.fileOrPath, openNote.fileOrPath);
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final String getFileOrPath() {
            return this.fileOrPath;
        }

        public int hashCode() {
            return (this.vaultName.hashCode() * 31) + this.fileOrPath.hashCode();
        }

        public String toString() {
            return "OpenNote(vaultName=" + this.vaultName + ", fileOrPath=" + this.fileOrPath + ")";
        }

        public OpenNote(String str, String str2) {
            t.e(str, "vaultName");
            t.e(str2, "fileOrPath");
            this.vaultName = str;
            this.fileOrPath = str2;
        }
    }

    /* JADX INFO: renamed from: kd.b$f, reason: from toString */
    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u0000 &2\u00020\u00012\u00020\u0002:\u0002\"$B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007B/\b\u0010\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0006\u0010\fJ'\u0010\u0013\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J$\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010 \u001a\u00020\u001f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dHÖ\u0003¢\u0006\u0004\b \u0010!R\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010\u001aR\u0017\u0010\u0005\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b$\u0010#\u001a\u0004\b%\u0010\u001a¨\u0006'"}, d2 = {"Lkd/b$f;", "Lkd/b;", "Lkd/b$g;", "", "vaultName", "query", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "", "seen0", "Lcd/n1;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Lcd/n1;)V", "self", "Lbd/f;", "output", "Lad/f;", "serialDesc", "Ly8/n0;", "g", "(Lkd/b$f;Lbd/f;Lad/f;)V", "e", "(Ljava/lang/String;)Lkd/b$f;", "c", "(Ljava/lang/String;Ljava/lang/String;)Lkd/b$f;", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "b", "f", "Companion", "app_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Search implements b, g {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final String vaultName;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
        private final String query;

        /* JADX INFO: renamed from: kd.b$f$a */
        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        public static final /* synthetic */ class a implements a0 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final a f13511a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public static final int f13512b;
            private static final ad.f descriptor;

            static {
                a aVar = new a();
                f13511a = aVar;
                d1 d1Var = new d1("md.obsidian.entrypoints.base.domain.QuickAction.Search", aVar, 2);
                d1Var.f("vaultName", false);
                d1Var.f("query", false);
                descriptor = d1Var;
                f13512b = 8;
            }

            private a() {
            }

            @Override // yc.b, yc.j, yc.a
            public final ad.f a() {
                return descriptor;
            }

            @Override // cd.a0
            public /* bridge */ yc.b[] b() {
                return z.a(this);
            }

            @Override // cd.a0
            public final yc.b[] c() {
                r1 r1Var = r1.f7340a;
                return new yc.b[]{r1Var, r1Var};
            }

            @Override // yc.a
            /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
            public final Search e(bd.h hVar) {
                String strA;
                String strA2;
                int i10;
                t.e(hVar, "decoder");
                ad.f fVar = descriptor;
                bd.d dVarC = hVar.c(fVar);
                n1 n1Var = null;
                if (dVarC.w()) {
                    strA = dVarC.A(fVar, 0);
                    strA2 = dVarC.A(fVar, 1);
                    i10 = 3;
                } else {
                    strA = null;
                    String strA3 = null;
                    int i11 = 0;
                    boolean z10 = true;
                    while (z10) {
                        int iR = dVarC.r(fVar);
                        if (iR == -1) {
                            z10 = false;
                        } else if (iR == 0) {
                            strA = dVarC.A(fVar, 0);
                            i11 |= 1;
                        } else {
                            if (iR != 1) {
                                throw new k(iR);
                            }
                            strA3 = dVarC.A(fVar, 1);
                            i11 |= 2;
                        }
                    }
                    strA2 = strA3;
                    i10 = i11;
                }
                dVarC.a(fVar);
                return new Search(i10, strA, strA2, n1Var);
            }

            @Override
            public void d(j jVar, Object erasedValue) {
                d(jVar, (Search) erasedValue);
            }

            /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
            public final void d(j jVar, Search search) {
                t.e(jVar, "encoder");
                t.e(search, "value");
                ad.f fVar = descriptor;
                bd.f fVarC = jVar.c(fVar);
                Search.g(search, fVarC, fVar);
                fVarC.a(fVar);
            }
        }

        /* JADX INFO: renamed from: kd.b$f$b, reason: collision with other inner class name and from kotlin metadata */
        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        public static final class Companion {
            public /* synthetic */ Companion(m9.k kVar) {
                this();
            }

            public final yc.b serializer() {
                return a.f13511a;
            }

            private Companion() {
            }
        }

        public /* synthetic */ Search(int i10, String str, String str2, n1 n1Var) {
            if (3 != (i10 & 3)) {
                z0.a(i10, 3, a.f13511a.a());
            }
            this.vaultName = str;
            this.query = str2;
        }

        public static /* synthetic */ Search d(Search search, String str, String str2, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = search.vaultName;
            }
            if ((i10 & 2) != 0) {
                str2 = search.query;
            }
            return search.c(str, str2);
        }

        public static final /* synthetic */ void g(Search self, bd.f output, ad.f serialDesc) {
            output.u(serialDesc, 0, self.getVaultName());
            output.u(serialDesc, 1, self.query);
        }

        @Override // kd.b.g
        /* JADX INFO: renamed from: b, reason: from getter */
        public String getVaultName() {
            return this.vaultName;
        }

        public final Search c(String vaultName, String query) {
            t.e(vaultName, "vaultName");
            t.e(query, "query");
            return new Search(vaultName, query);
        }

        @Override // kd.b.g
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Search a(String vaultName) {
            t.e(vaultName, "vaultName");
            return d(this, vaultName, null, 2, null);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Search)) {
                return false;
            }
            Search search = (Search) other;
            return t.a(this.vaultName, search.vaultName) && t.a(this.query, search.query);
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final String getQuery() {
            return this.query;
        }

        public int hashCode() {
            return (this.vaultName.hashCode() * 31) + this.query.hashCode();
        }

        public String toString() {
            return "Search(vaultName=" + this.vaultName + ", query=" + this.query + ")";
        }

        public Search(String str, String str2) {
            t.e(str, "vaultName");
            t.e(str2, "query");
            this.vaultName = str;
            this.query = str2;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public interface g {
        b a(String str);

        /* JADX INFO: renamed from: b */
        String getVaultName();
    }
}
