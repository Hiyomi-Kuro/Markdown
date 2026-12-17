package oc;

import java.io.Closeable;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class i1 extends f0 implements Closeable {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final a f14985r = new a(null);

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a extends c9.b {

        /* JADX INFO: renamed from: oc.i1$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        static final class C0291a extends m9.v implements l9.l {

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            public static final C0291a f14986q = new C0291a();

            C0291a() {
                super(1);
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final i1 a(c9.i.b bVar) {
                if (bVar instanceof i1) {
                    return (i1) bVar;
                }
                return null;
            }

            @Override // l9.l
            public /* bridge */ /* synthetic */ Object m(Object obj) {
                return a((c9.i.b) obj);
            }
        }

        public /* synthetic */ a(m9.k kVar) {
            this();
        }

        private a() {
            super(f0.f14974q, C0291a.f14986q);
        }
    }
}
