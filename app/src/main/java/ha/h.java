package ha;

import kotlin.text.Typography;
import lc.p;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class h {
    /* JADX INFO: Access modifiers changed from: private */
    public static final String b(gb.b bVar) {
        String strH = p.H(bVar.g().a(), '.', Typography.dollar, false, 4, null);
        if (bVar.f().c()) {
            return strH;
        }
        return new StringBuilder().append(bVar.f()).append('.').append(strH).toString();
    }
}
