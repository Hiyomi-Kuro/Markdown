package ub;

import yb.c1;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public interface x {

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a implements x {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f20563a = new a();

        private a() {
        }

        @Override // ub.x
        public yb.r0 a(bb.r rVar, String str, c1 c1Var, c1 c1Var2) {
            m9.t.e(rVar, "proto");
            m9.t.e(str, "flexibleId");
            m9.t.e(c1Var, "lowerBound");
            m9.t.e(c1Var2, "upperBound");
            throw new IllegalArgumentException("This method should not be used.");
        }
    }

    yb.r0 a(bb.r rVar, String str, c1 c1Var, c1 c1Var2);
}
