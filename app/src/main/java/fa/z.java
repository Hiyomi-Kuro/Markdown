package fa;

import yb.d2;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class z implements ca.e {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final a f10498p = new a(null);

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {
        public /* synthetic */ a(m9.k kVar) {
            this();
        }

        public final rb.k a(ca.e eVar, d2 d2Var, zb.g gVar) {
            rb.k kVarM;
            m9.t.e(eVar, "<this>");
            m9.t.e(d2Var, "typeSubstitution");
            m9.t.e(gVar, "kotlinTypeRefiner");
            z zVar = eVar instanceof z ? (z) eVar : null;
            if (zVar != null && (kVarM = zVar.M(d2Var, gVar)) != null) {
                return kVarM;
            }
            rb.k kVarC = eVar.C(d2Var);
            m9.t.d(kVarC, "getMemberScope(...)");
            return kVarC;
        }

        public final rb.k b(ca.e eVar, zb.g gVar) {
            rb.k kVarH0;
            m9.t.e(eVar, "<this>");
            m9.t.e(gVar, "kotlinTypeRefiner");
            z zVar = eVar instanceof z ? (z) eVar : null;
            if (zVar != null && (kVarH0 = zVar.h0(gVar)) != null) {
                return kVarH0;
            }
            rb.k kVarJ0 = eVar.J0();
            m9.t.d(kVarJ0, "getUnsubstitutedMemberScope(...)");
            return kVarJ0;
        }

        private a() {
        }
    }

    protected abstract rb.k M(d2 d2Var, zb.g gVar);

    protected abstract rb.k h0(zb.g gVar);
}
