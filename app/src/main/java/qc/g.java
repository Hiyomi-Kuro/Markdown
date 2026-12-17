package qc;

import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class g {
    public static final d a(int i10, a aVar, l9.l lVar) {
        if (i10 == -2) {
            return aVar == a.SUSPEND ? new b(d.f17087l.a(), lVar) : new o(1, aVar, lVar);
        }
        if (i10 == -1) {
            if (aVar == a.SUSPEND) {
                return new o(1, a.DROP_OLDEST, lVar);
            }
            throw new IllegalArgumentException("CONFLATED capacity cannot be used with non-default onBufferOverflow");
        }
        if (i10 == 0) {
            return aVar == a.SUSPEND ? new b(0, lVar) : new o(1, aVar, lVar);
        }
        if (i10 != Integer.MAX_VALUE) {
            return aVar == a.SUSPEND ? new b(i10, lVar) : new o(i10, aVar, lVar);
        }
        return new b(IntCompanionObject.MAX_VALUE, lVar);
    }

    public static /* synthetic */ d b(int i10, a aVar, l9.l lVar, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = 0;
        }
        if ((i11 & 2) != 0) {
            aVar = a.SUSPEND;
        }
        if ((i11 & 4) != 0) {
            lVar = null;
        }
        return a(i10, aVar, lVar);
    }
}
