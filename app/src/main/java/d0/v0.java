package d0;

import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class v0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Integer f8951a;

    public final Integer a(KeyEvent keyEvent) {
        int iC = b2.d.c(keyEvent);
        if ((Integer.MIN_VALUE & iC) != 0) {
            this.f8951a = Integer.valueOf(iC & IntCompanionObject.MAX_VALUE);
            return null;
        }
        Integer num = this.f8951a;
        if (num == null) {
            return Integer.valueOf(iC);
        }
        this.f8951a = null;
        Integer numValueOf = Integer.valueOf(KeyCharacterMap.getDeadChar(num.intValue(), iC));
        Integer num2 = numValueOf.intValue() != 0 ? numValueOf : null;
        if (num2 != null) {
            iC = num2.intValue();
        }
        return Integer.valueOf(iC);
    }
}
