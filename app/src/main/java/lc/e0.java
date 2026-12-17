package lc;

import java.util.NoSuchElementException;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class e0 extends d0 {
    public static String N0(String str, int i10) {
        m9.t.e(str, "<this>");
        if (i10 >= 0) {
            String strSubstring = str.substring(s9.g.h(i10, str.length()));
            m9.t.d(strSubstring, "substring(...)");
            return strSubstring;
        }
        throw new IllegalArgumentException(("Requested character count " + i10 + " is less than zero.").toString());
    }

    public static char O0(CharSequence charSequence) {
        m9.t.e(charSequence, "<this>");
        if (charSequence.length() != 0) {
            return charSequence.charAt(c0.Y(charSequence));
        }
        throw new NoSuchElementException("Char sequence is empty.");
    }

    public static char P0(CharSequence charSequence) {
        m9.t.e(charSequence, "<this>");
        int length = charSequence.length();
        if (length == 0) {
            throw new NoSuchElementException("Char sequence is empty.");
        }
        if (length == 1) {
            return charSequence.charAt(0);
        }
        throw new IllegalArgumentException("Char sequence has more than one element.");
    }
}
