package a1;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public interface d extends List, b, n9.a {

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class a extends z8.d implements d {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final d f4q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private final int f5r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private final int f6s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private int f7t;

        public a(d dVar, int i10, int i11) {
            this.f4q = dVar;
            this.f5r = i10;
            this.f6s = i11;
            e1.d.c(i10, i11, dVar.size());
            this.f7t = i11 - i10;
        }

        @Override // z8.d, java.util.List
        public Object get(int i10) {
            e1.d.a(i10, this.f7t);
            return this.f4q.get(this.f5r + i10);
        }

        @Override // z8.b
        public int h() {
            return this.f7t;
        }

        @Override // z8.d, java.util.List
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public d subList(int i10, int i11) {
            e1.d.c(i10, i11, this.f7t);
            d dVar = this.f4q;
            int i12 = this.f5r;
            return new a1.d.a(dVar, i10 + i12, i12 + i11);
        }
    }
}
