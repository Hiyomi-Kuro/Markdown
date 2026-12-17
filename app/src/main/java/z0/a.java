package z0;

import java.util.NoSuchElementException;
import p.l0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    public static final Object a(l0 l0Var) {
        if (l0Var.g()) {
            throw new NoSuchElementException("List is empty.");
        }
        int iE = l0Var.e() - 1;
        Object objD = l0Var.d(iE);
        l0Var.B(iE);
        return objD;
    }
}
