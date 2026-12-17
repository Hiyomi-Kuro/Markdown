package oc;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class b2 extends f0 {
    public abstract b2 e0();

    protected final String f0() {
        b2 b2VarE0;
        b2 b2VarC = x0.c();
        if (this == b2VarC) {
            return "Dispatchers.Main";
        }
        try {
            b2VarE0 = b2VarC.e0();
        } catch (UnsupportedOperationException unused) {
            b2VarE0 = null;
        }
        if (this == b2VarE0) {
            return "Dispatchers.Main.immediate";
        }
        return null;
    }
}
