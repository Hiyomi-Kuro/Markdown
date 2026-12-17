package androidx.emoji2.text;

import android.text.Editable;
import android.text.Selection;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.method.MetaKeyKeyListener;
import android.view.KeyEvent;
import android.view.inputmethod.InputConnection;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Set;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final androidx.emoji2.text.f.j f4252a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final n f4253b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private androidx.emoji2.text.f.e f4254c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f4255d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int[] f4256e;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static final class a {
        static int a(CharSequence charSequence, int i10, int i11) {
            int length = charSequence.length();
            if (i10 < 0 || length < i10 || i11 < 0) {
                return -1;
            }
            while (true) {
                boolean z10 = false;
                while (i11 != 0) {
                    i10--;
                    if (i10 < 0) {
                        return z10 ? -1 : 0;
                    }
                    char cCharAt = charSequence.charAt(i10);
                    if (z10) {
                        if (!Character.isHighSurrogate(cCharAt)) {
                            return -1;
                        }
                        i11--;
                    } else if (!Character.isSurrogate(cCharAt)) {
                        i11--;
                    } else {
                        if (Character.isHighSurrogate(cCharAt)) {
                            return -1;
                        }
                        z10 = true;
                    }
                }
                return i10;
            }
        }

        static int b(CharSequence charSequence, int i10, int i11) {
            int length = charSequence.length();
            if (i10 < 0 || length < i10 || i11 < 0) {
                return -1;
            }
            while (true) {
                boolean z10 = false;
                while (i11 != 0) {
                    if (i10 >= length) {
                        if (z10) {
                            return -1;
                        }
                        return length;
                    }
                    char cCharAt = charSequence.charAt(i10);
                    if (z10) {
                        if (!Character.isLowSurrogate(cCharAt)) {
                            return -1;
                        }
                        i11--;
                        i10++;
                    } else if (!Character.isSurrogate(cCharAt)) {
                        i11--;
                        i10++;
                    } else {
                        if (Character.isLowSurrogate(cCharAt)) {
                            return -1;
                        }
                        i10++;
                        z10 = true;
                    }
                }
                return i10;
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static class b implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public t f4257a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final androidx.emoji2.text.f.j f4258b;

        b(t tVar, androidx.emoji2.text.f.j jVar) {
            this.f4257a = tVar;
            this.f4258b = jVar;
        }

        @Override // androidx.emoji2.text.i.c
        public boolean b(CharSequence charSequence, int i10, int i11, __NativeAlias_p_e112dc pVar) {
            if (pVar.k()) {
                return true;
            }
            if (this.f4257a == null) {
                this.f4257a = new t(charSequence instanceof Spannable ? (Spannable) charSequence : new SpannableString(charSequence));
            }
            this.f4257a.setSpan(this.f4258b.a(pVar), i10, i11, 33);
            return true;
        }

        @Override // androidx.emoji2.text.i.c
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public t a() {
            return this.f4257a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private interface c {
        Object a();

        boolean b(CharSequence charSequence, int i10, int i11, __NativeAlias_p_e112dc pVar);
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static class d implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f4259a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f4260b = -1;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f4261c = -1;

        d(int i10) {
            this.f4259a = i10;
        }

        @Override // androidx.emoji2.text.i.c
        public boolean b(CharSequence charSequence, int i10, int i11, __NativeAlias_p_e112dc pVar) {
            int i12 = this.f4259a;
            if (i10 > i12 || i12 >= i11) {
                return i11 <= i12;
            }
            this.f4260b = i10;
            this.f4261c = i11;
            return false;
        }

        @Override // androidx.emoji2.text.i.c
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public d a() {
            return this;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static class e implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f4262a;

        e(String str) {
            this.f4262a = str;
        }

        @Override // androidx.emoji2.text.i.c
        public boolean b(CharSequence charSequence, int i10, int i11, __NativeAlias_p_e112dc pVar) {
            if (!TextUtils.equals(charSequence.subSequence(i10, i11), this.f4262a)) {
                return true;
            }
            pVar.l(true);
            return false;
        }

        @Override // androidx.emoji2.text.i.c
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public e a() {
            return this;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f4263a = 1;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final n.a f4264b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private n.a f4265c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private n.a f4266d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f4267e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f4268f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final boolean f4269g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final int[] f4270h;

        f(n.a aVar, boolean z10, int[] iArr) {
            this.f4264b = aVar;
            this.f4265c = aVar;
            this.f4269g = z10;
            this.f4270h = iArr;
        }

        private static boolean d(int i10) {
            return i10 == 65039;
        }

        private static boolean f(int i10) {
            return i10 == 65038;
        }

        private int g() {
            this.f4263a = 1;
            this.f4265c = this.f4264b;
            this.f4268f = 0;
            return 1;
        }

        private boolean h() {
            if (this.f4265c.b().j() || d(this.f4267e)) {
                return true;
            }
            if (this.f4269g) {
                if (this.f4270h == null) {
                    return true;
                }
                if (Arrays.binarySearch(this.f4270h, this.f4265c.b().b(0)) < 0) {
                    return true;
                }
            }
            return false;
        }

        int a(int i10) {
            n.a aVarA = this.f4265c.a(i10);
            int iG = 2;
            if (this.f4263a != 2) {
                if (aVarA == null) {
                    iG = g();
                } else {
                    this.f4263a = 2;
                    this.f4265c = aVarA;
                    this.f4268f = 1;
                }
            } else if (aVarA != null) {
                this.f4265c = aVarA;
                this.f4268f++;
            } else if (f(i10)) {
                iG = g();
            } else if (!d(i10)) {
                if (this.f4265c.b() != null) {
                    iG = 3;
                    if (this.f4268f != 1 || h()) {
                        this.f4266d = this.f4265c;
                        g();
                    } else {
                        iG = g();
                    }
                } else {
                    iG = g();
                }
            }
            this.f4267e = i10;
            return iG;
        }

        __NativeAlias_p_e112dc b() {
            return this.f4265c.b();
        }

        __NativeAlias_p_e112dc c() {
            return this.f4266d.b();
        }

        boolean e() {
            if (this.f4263a != 2 || this.f4265c.b() == null) {
                return false;
            }
            return this.f4268f > 1 || h();
        }
    }

    i(n nVar, androidx.emoji2.text.f.j jVar, androidx.emoji2.text.f.e eVar, boolean z10, int[] iArr, Set set) {
        this.f4252a = jVar;
        this.f4253b = nVar;
        this.f4254c = eVar;
        this.f4255d = z10;
        this.f4256e = iArr;
        i(set);
    }

    private static boolean a(Editable editable, KeyEvent keyEvent, boolean z10) {
        j[] jVarArr;
        if (h(keyEvent)) {
            return false;
        }
        int selectionStart = Selection.getSelectionStart(editable);
        int selectionEnd = Selection.getSelectionEnd(editable);
        if (!g(selectionStart, selectionEnd) && (jVarArr = (j[]) editable.getSpans(selectionStart, selectionEnd, j.class)) != null && jVarArr.length > 0) {
            for (j jVar : jVarArr) {
                int spanStart = editable.getSpanStart(jVar);
                int spanEnd = editable.getSpanEnd(jVar);
                if ((z10 && spanStart == selectionStart) || ((!z10 && spanEnd == selectionStart) || (selectionStart > spanStart && selectionStart < spanEnd))) {
                    editable.delete(spanStart, spanEnd);
                    return true;
                }
            }
        }
        return false;
    }

    static boolean d(InputConnection inputConnection, Editable editable, int i10, int i11, boolean z10) {
        int iMax;
        int iMin;
        if (editable != null && inputConnection != null && i10 >= 0 && i11 >= 0) {
            int selectionStart = Selection.getSelectionStart(editable);
            int selectionEnd = Selection.getSelectionEnd(editable);
            if (g(selectionStart, selectionEnd)) {
                return false;
            }
            if (z10) {
                iMax = a.a(editable, selectionStart, Math.max(i10, 0));
                iMin = a.b(editable, selectionEnd, Math.max(i11, 0));
                if (iMax == -1 || iMin == -1) {
                    return false;
                }
            } else {
                iMax = Math.max(selectionStart - i10, 0);
                iMin = Math.min(selectionEnd + i11, editable.length());
            }
            j[] jVarArr = (j[]) editable.getSpans(iMax, iMin, j.class);
            if (jVarArr != null && jVarArr.length > 0) {
                for (j jVar : jVarArr) {
                    int spanStart = editable.getSpanStart(jVar);
                    int spanEnd = editable.getSpanEnd(jVar);
                    iMax = Math.min(spanStart, iMax);
                    iMin = Math.max(spanEnd, iMin);
                }
                int iMax2 = Math.max(iMax, 0);
                int iMin2 = Math.min(iMin, editable.length());
                inputConnection.beginBatchEdit();
                editable.delete(iMax2, iMin2);
                inputConnection.endBatchEdit();
                return true;
            }
        }
        return false;
    }

    static boolean e(Editable editable, int i10, KeyEvent keyEvent) {
        boolean zA;
        if (i10 != 67) {
            zA = i10 != 112 ? false : a(editable, keyEvent, true);
        } else {
            zA = a(editable, keyEvent, false);
        }
        if (!zA) {
            return false;
        }
        MetaKeyKeyListener.adjustMetaAfterKeypress(editable);
        return true;
    }

    private boolean f(CharSequence charSequence, int i10, int i11, __NativeAlias_p_e112dc pVar) {
        if (pVar.d() == 0) {
            pVar.m(this.f4254c.a(charSequence, i10, i11, pVar.h()));
        }
        return pVar.d() == 2;
    }

    private static boolean g(int i10, int i11) {
        return i10 == -1 || i11 == -1 || i10 != i11;
    }

    private static boolean h(KeyEvent keyEvent) {
        return !KeyEvent.metaStateHasNoModifiers(keyEvent.getMetaState());
    }

    private void i(Set set) {
        if (set.isEmpty()) {
            return;
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            int[] iArr = (int[]) it.next();
            String str = new String(iArr, 0, iArr.length);
            k(str, 0, str.length(), 1, true, new e(str));
        }
    }

    private Object k(CharSequence charSequence, int i10, int i11, int i12, boolean z10, c cVar) {
        f fVar = new f(this.f4253b.f(), this.f4255d, this.f4256e);
        int iCodePointAt = Character.codePointAt(charSequence, i10);
        int i13 = 0;
        boolean zB = true;
        int iCharCount = i10;
        do {
            iCharCount = i10;
            while (i10 < i11 && i13 < i12 && zB) {
                int iA = fVar.a(iCodePointAt);
                if (iA == 1) {
                    iCharCount += Character.charCount(Character.codePointAt(charSequence, iCharCount));
                    if (iCharCount < i11) {
                        iCodePointAt = Character.codePointAt(charSequence, iCharCount);
                    }
                    i10 = iCharCount;
                } else if (iA == 2) {
                    i10 += Character.charCount(iCodePointAt);
                    if (i10 < i11) {
                        iCodePointAt = Character.codePointAt(charSequence, i10);
                    }
                } else if (iA == 3) {
                    if (!z10 && f(charSequence, iCharCount, i10, fVar.c())) {
                        break;
                    }
                    zB = cVar.b(charSequence, iCharCount, i10, fVar.c());
                    i13++;
                    break;
                }
            }
        } while (i10 < i11 && i13 < i12 && zB);
        if (fVar.e() && i13 < i12 && zB && (z10 || !f(charSequence, iCharCount, i10, fVar.b()))) {
            cVar.b(charSequence, iCharCount, i10, fVar.b());
        }
        return cVar.a();
    }

    int b(CharSequence charSequence, int i10) {
        if (i10 < 0 || i10 >= charSequence.length()) {
            return -1;
        }
        if (charSequence instanceof Spanned) {
            Spanned spanned = (Spanned) charSequence;
            j[] jVarArr = (j[]) spanned.getSpans(i10, i10 + 1, j.class);
            if (jVarArr.length > 0) {
                return spanned.getSpanEnd(jVarArr[0]);
            }
        }
        return ((d) k(charSequence, Math.max(0, i10 - 16), Math.min(charSequence.length(), i10 + 16), IntCompanionObject.MAX_VALUE, true, new d(i10))).f4261c;
    }

    int c(CharSequence charSequence, int i10) {
        if (i10 < 0 || i10 >= charSequence.length()) {
            return -1;
        }
        if (charSequence instanceof Spanned) {
            Spanned spanned = (Spanned) charSequence;
            j[] jVarArr = (j[]) spanned.getSpans(i10, i10 + 1, j.class);
            if (jVarArr.length > 0) {
                return spanned.getSpanStart(jVarArr[0]);
            }
        }
        return ((d) k(charSequence, Math.max(0, i10 - 16), Math.min(charSequence.length(), i10 + 16), IntCompanionObject.MAX_VALUE, true, new d(i10))).f4260b;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x004b A[Catch: all -> 0x002a, TryCatch #2 {all -> 0x002a, blocks: (B:7:0x000e, B:10:0x0013, B:12:0x0017, B:14:0x0024, B:22:0x003c, B:24:0x0044, B:26:0x0047, B:28:0x004b, B:30:0x0057, B:31:0x005a, B:41:0x0078), top: B:70:0x000e }] */
    /* JADX WARN: Code duplicated, block: B:30:0x0057 A[Catch: all -> 0x002a, TryCatch #2 {all -> 0x002a, blocks: (B:7:0x000e, B:10:0x0013, B:12:0x0017, B:14:0x0024, B:22:0x003c, B:24:0x0044, B:26:0x0047, B:28:0x004b, B:30:0x0057, B:31:0x005a, B:41:0x0078), top: B:70:0x000e }] */
    /* JADX WARN: Code duplicated, block: B:37:0x006f  */
    /* JADX WARN: Code duplicated, block: B:61:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:62:0x00b9 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:64:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:73:? A[SYNTHETIC] */
    <T extends Throwable> CharSequence j(CharSequence charSequence, int i10, int i11, int i12, boolean z10) throws T {
        t tVar;
        CharSequence charSequence2;
        Throwable th;
        int i13;
        int i14;
        o oVar;
        j[] jVarArr;
        int i15;
        int spanStart;
        boolean z11 = charSequence instanceof o;
        if (z11) {
            ((o) charSequence).a();
        }
        charSequence2 = charSequence;
        try {
            if (z11) {
                tVar = new t((Spannable) charSequence);
            } else if (charSequence instanceof Spannable) {
                tVar = new t((Spannable) charSequence);
            } else if ((charSequence instanceof Spanned) && ((Spanned) charSequence).nextSpanTransition(i10 + (-1), i11 + 1, j.class) <= i11) {
                tVar = new t(charSequence);
            } else {
                tVar = null;
            }
            if (tVar != null && (jVarArr = (j[]) tVar.getSpans(i10, i11, j.class)) != null && jVarArr.length > 0) {
                for (i15 = 0; i15 < jVarArr.length; i15++) {
                    j jVar = jVarArr[i15];
                    spanStart = tVar.getSpanStart(jVar);
                    int spanEnd = tVar.getSpanEnd(jVar);
                    if (spanStart != i11) {
                        tVar.removeSpan(jVar);
                    }
                    i10 = Math.min(spanStart, i10);
                    i11 = Math.max(spanEnd, i11);
                }
            }
            i13 = i10;
            i14 = i11;
            if (i13 != i14 && i13 < charSequence.length()) {
                if (i12 != Integer.MAX_VALUE && tVar != null) {
                    i12 -= ((j[]) tVar.getSpans(0, tVar.length(), j.class)).length;
                }
                t tVar2 = (t) k(charSequence2, i13, i14, i12, z10, new b(tVar, this.f4252a));
                if (tVar2 != null) {
                    Spannable spannableB = tVar2.b();
                    if (z11) {
                        ((o) charSequence2).d();
                    }
                    return spannableB;
                }
            }
            if (z11) {
                ((o) charSequence2).d();
            }
            return charSequence2;
        } catch (Throwable th4) {
            th = th4;
            if (z11) {
                ((o) charSequence2).d();
            }
            throw (T) th;
        }
    }
}
