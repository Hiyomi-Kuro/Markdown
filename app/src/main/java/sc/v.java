package sc;

import kotlin.jvm.internal.IntCompanionObject;
import rc.e0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
final class v extends rc.v implements e0 {
    public v(int i10) {
        super(1, IntCompanionObject.MAX_VALUE, qc.a.DROP_OLDEST);
        p(Integer.valueOf(i10));
    }

    @Override // rc.e0
    /* JADX INFO: renamed from: a0, reason: merged with bridge method [inline-methods] */
    public Integer getValue() {
        Integer numValueOf;
        synchronized (this) {
            numValueOf = Integer.valueOf(((Number) N()).intValue());
        }
        return numValueOf;
    }

    public final boolean b0(int i10) {
        boolean zP;
        synchronized (this) {
            zP = p(Integer.valueOf(((Number) N()).intValue() + i10));
        }
        return zP;
    }
}
