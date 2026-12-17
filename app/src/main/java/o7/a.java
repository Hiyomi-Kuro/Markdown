package o7;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class a extends IllegalStateException {
    private a(String str, Throwable th) {
        super(str, th);
    }

    public static IllegalStateException a(f fVar) {
        String strConcat;
        if (!fVar.g()) {
            return new IllegalStateException("DuplicateTaskCompletionException can only be created from completed Task.");
        }
        Exception excD = fVar.d();
        if (excD != null) {
            strConcat = "failure";
        } else if (fVar.h()) {
            strConcat = "result ".concat(String.valueOf(fVar.e()));
        } else {
            strConcat = fVar.f() ? "cancellation" : "unknown issue";
        }
        return new a("Complete with: ".concat(strConcat), excD);
    }
}
