package v2;

import android.text.SegmentFinder;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f20790a = new a();

    /* JADX INFO: renamed from: v2.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class C0366a extends SegmentFinder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ f f20791a;

        C0366a(f fVar) {
            this.f20791a = fVar;
        }

        public int nextEndBoundary(int i10) {
            return this.f20791a.d(i10);
        }

        public int nextStartBoundary(int i10) {
            return this.f20791a.a(i10);
        }

        public int previousEndBoundary(int i10) {
            return this.f20791a.b(i10);
        }

        public int previousStartBoundary(int i10) {
            return this.f20791a.c(i10);
        }
    }

    private a() {
    }

    public final SegmentFinder a(f fVar) {
        return u2.a.a(new C0366a(fVar));
    }
}
