package n0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class i {
    public static final int a(int i10) {
        return Character.charCount(i10);
    }

    public static final int b(CharSequence charSequence, int i10) {
        return Character.codePointAt(charSequence, i10);
    }

    public static final int c(CharSequence charSequence, int i10) {
        return Character.codePointBefore(charSequence, i10);
    }
}
