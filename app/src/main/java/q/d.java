package q;

import java.util.NoSuchElementException;
import m9.t;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class d {
    public static final void a(String str) {
        t.e(str, "message");
        throw new IllegalArgumentException(str);
    }

    public static final void b(String str) {
        t.e(str, "message");
        throw new IllegalStateException(str);
    }

    public static final void c(String str) {
        t.e(str, "message");
        throw new IndexOutOfBoundsException(str);
    }

    public static final void d(String str) {
        t.e(str, "message");
        throw new NoSuchElementException(str);
    }
}
