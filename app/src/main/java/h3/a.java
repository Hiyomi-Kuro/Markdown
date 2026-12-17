package h3;

import java.io.IOException;
import java.util.List;
import java.util.NoSuchElementException;
import l9.l;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    private static final void a(Appendable appendable, Object obj, l lVar) {
        try {
            if (lVar != null) {
                appendable.append((CharSequence) lVar.m(obj));
                return;
            }
            if (obj == null ? true : obj instanceof CharSequence) {
                appendable.append((CharSequence) obj);
            } else if (obj instanceof Character) {
                appendable.append(((Character) obj).charValue());
            } else {
                appendable.append(obj.toString());
            }
        } catch (IOException failure) {
            throw a.<RuntimeException>__nativeRethrow(failure);
        }
    }

    private static final Appendable b(List list, Appendable appendable, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i10, CharSequence charSequence4, l lVar) {
        try {
            appendable.append(charSequence2);
            int size = list.size();
            int i11 = 0;
            for (int i12 = 0; i12 < size; i12++) {
                Object obj = list.get(i12);
                i11++;
                if (i11 > 1) {
                    appendable.append(charSequence);
                }
                if (i10 >= 0 && i11 > i10) {
                    break;
                }
                a(appendable, obj, lVar);
            }
            if (i10 >= 0 && i11 > i10) {
                appendable.append(charSequence4);
            }
            appendable.append(charSequence3);
            return appendable;
        } catch (IOException failure) {
            throw a.<RuntimeException>__nativeRethrow(failure);
        }
    }

    public static final String c(List list, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i10, CharSequence charSequence4, l lVar) {
        return ((StringBuilder) b(list, new StringBuilder(), charSequence, charSequence2, charSequence3, i10, charSequence4, lVar)).toString();
    }

    public static /* synthetic */ String d(List list, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i10, CharSequence charSequence4, l lVar, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            charSequence = ", ";
        }
        if ((i11 & 2) != 0) {
            charSequence2 = "";
        }
        if ((i11 & 4) != 0) {
            charSequence3 = "";
        }
        if ((i11 & 8) != 0) {
            i10 = -1;
        }
        if ((i11 & 16) != 0) {
            charSequence4 = "...";
        }
        if ((i11 & 32) != 0) {
            lVar = null;
        }
        CharSequence charSequence5 = charSequence4;
        l lVar2 = lVar;
        return c(list, charSequence, charSequence2, charSequence3, i10, charSequence5, lVar2);
    }

    public static final Void e(String str) {
        throw new NoSuchElementException(str);
    }

    public static final void f(String str) {
        throw new UnsupportedOperationException(str);
    }
    @SuppressWarnings("unchecked")
    private static <T extends Throwable> RuntimeException __nativeRethrow(Throwable failure) throws T {
        throw (T) failure;
    }

}
