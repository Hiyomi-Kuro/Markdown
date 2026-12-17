package g4;

import android.R;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.style.ClickableSpan;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;

import java.util.Spliterator;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import kotlin.io.ConstantsKt;
import kotlin.uuid.Uuid;

import java.util.Spliterator;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import kotlin.io.ConstantsKt;
import kotlin.uuid.Uuid;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class k0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static int f10680d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AccessibilityNodeInfo f10681a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f10682b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f10683c = -1;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static class a {
        public static final a A;
        public static final a B;
        public static final a C;
        public static final a D;
        public static final a E;
        public static final a F;
        public static final a G;
        public static final a H;
        public static final a I;
        public static final a J;
        public static final a K;
        public static final a L;
        public static final a M;
        public static final a N;
        public static final a O;
        public static final a P;
        public static final a Q;
        public static final a R;
        public static final a S;
        public static final a T;
        public static final a U;
        public static final a V;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final a f10684e = new a(1, null);

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final a f10685f = new a(2, null);

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final a f10686g = new a(4, null);

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final a f10687h = new a(8, null);

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static final a f10688i = new a(16, null);

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public static final a f10689j = new a(32, null);

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public static final a f10690k = new a(64, null);

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final a f10691l = new a(Uuid.SIZE_BITS, null);

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public static final a f10692m = new a(Spliterator.NONNULL, (CharSequence) null, n0.b.class);

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public static final a f10693n = new a(ConstantsKt.MINIMUM_BLOCK_SIZE, (CharSequence) null, n0.b.class);

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public static final a f10694o = new a(Spliterator.IMMUTABLE, (CharSequence) null, n0.c.class);

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public static final a f10695p = new a(2048, (CharSequence) null, n0.c.class);

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final a f10696q = new a(4096, null);

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public static final a f10697r = new a(ConstantsKt.DEFAULT_BUFFER_SIZE, null);

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public static final a f10698s = new a(Spliterator.SUBSIZED, null);

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public static final a f10699t = new a(32768, null);

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public static final a f10700u = new a(Character.MIN_SUPPLEMENTARY_CODE_POINT, null);

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public static final a f10701v = new a(131072, (CharSequence) null, n0.g.class);

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public static final a f10702w = new a(262144, null);

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public static final a f10703x = new a(524288, null);

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public static final a f10704y = new a(1048576, null);

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public static final a f10705z = new a(2097152, (CharSequence) null, n0.h.class);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Object f10706a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f10707b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Class f10708c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        protected final n0 f10709d;

        static {
            int i10 = Build.VERSION.SDK_INT;
            A = new a(i10 >= 23 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_ON_SCREEN : null, android.R.id.accessibilityActionShowOnScreen, null, null, null);
            B = new a(i10 >= 23 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_TO_POSITION : null, android.R.id.accessibilityActionScrollToPosition, null, null, n0.e.class);
            C = new a(i10 >= 23 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_UP : null, android.R.id.accessibilityActionScrollUp, null, null, null);
            D = new a(i10 >= 23 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_LEFT : null, android.R.id.accessibilityActionScrollLeft, null, null, null);
            E = new a(i10 >= 23 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_DOWN : null, android.R.id.accessibilityActionScrollDown, null, null, null);
            F = new a(i10 >= 23 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_RIGHT : null, android.R.id.accessibilityActionScrollRight, null, null, null);
            G = new a(i10 >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_UP : null, android.R.id.accessibilityActionPageUp, null, null, null);
            H = new a(i10 >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_DOWN : null, android.R.id.accessibilityActionPageDown, null, null, null);
            I = new a(i10 >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_LEFT : null, android.R.id.accessibilityActionPageLeft, null, null, null);
            J = new a(i10 >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_RIGHT : null, android.R.id.accessibilityActionPageRight, null, null, null);
            K = new a(i10 >= 23 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_CONTEXT_CLICK : null, android.R.id.accessibilityActionContextClick, null, null, null);
            L = new a(i10 >= 24 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SET_PROGRESS : null, android.R.id.accessibilityActionSetProgress, null, null, n0.f.class);
            M = new a(i10 >= 26 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_MOVE_WINDOW : null, android.R.id.accessibilityActionMoveWindow, null, null, n0.d.class);
            N = new a(i10 >= 28 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_TOOLTIP : null, android.R.id.accessibilityActionShowTooltip, null, null, null);
            O = new a(i10 >= 28 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_HIDE_TOOLTIP : null, android.R.id.accessibilityActionHideTooltip, null, null, null);
            P = new a(i10 >= 30 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PRESS_AND_HOLD : null, android.R.id.accessibilityActionPressAndHold, null, null, null);
            Q = new a(i10 >= 30 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_IME_ENTER : null, android.R.id.accessibilityActionImeEnter, null, null, null);
            R = new a(i10 >= 32 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_START : null, android.R.id.accessibilityActionDragStart, null, null, null);
            S = new a(i10 >= 32 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_DROP : null, android.R.id.accessibilityActionDragDrop, null, null, null);
            T = new a(i10 >= 32 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_CANCEL : null, android.R.id.accessibilityActionDragCancel, null, null, null);
            U = new a(i10 >= 33 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_TEXT_SUGGESTIONS : null, android.R.id.accessibilityActionShowTextSuggestions, null, null, null);
            V = new a(i10 >= 34 ? d.a() : null, android.R.id.accessibilityActionScrollInDirection, null, null, null);
        }

        public a(int i10, CharSequence charSequence) {
            this(null, i10, charSequence, null, null);
        }

        public a a(CharSequence charSequence, n0 n0Var) {
            return new a(null, this.f10707b, charSequence, n0Var, this.f10708c);
        }

        public int b() {
            return ((AccessibilityNodeInfo.AccessibilityAction) this.f10706a).getId();
        }

        public CharSequence c() {
            return ((AccessibilityNodeInfo.AccessibilityAction) this.f10706a).getLabel();
        }

        public boolean d(View view, Bundle bundle) {
            if (this.f10709d == null) {
                return false;
            }
            Class cls = this.f10708c;
            if (cls != null) {
                try {
                    androidx.appcompat.app.g0.a(cls.getDeclaredConstructor(null).newInstance(null));
                    throw null;
                } catch (Exception e10) {
                    Class cls2 = this.f10708c;
                    Log.e("A11yActionCompat", "Failed to execute command with argument class ViewCommandArgument: " + (cls2 == null ? "null" : cls2.getName()), e10);
                }
            }
            return this.f10709d.a(view, null);
        }

        public boolean equals(Object obj) {
            if (obj == null || !(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            Object obj2 = this.f10706a;
            if (obj2 == null) {
                return aVar.f10706a == null;
            }
            return obj2.equals(aVar.f10706a);
        }

        public int hashCode() {
            Object obj = this.f10706a;
            if (obj != null) {
                return obj.hashCode();
            }
            return 0;
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("AccessibilityActionCompat: ");
            String strI = k0.i(this.f10707b);
            if (strI.equals("ACTION_UNKNOWN") && c() != null) {
                strI = c().toString();
            }
            sb2.append(strI);
            return sb2.toString();
        }

        public a(int i10, CharSequence charSequence, n0 n0Var) {
            this(null, i10, charSequence, n0Var, null);
        }

        a(Object obj) {
            this(obj, 0, null, null, null);
        }

        private a(int i10, CharSequence charSequence, Class cls) {
            this(null, i10, charSequence, null, cls);
        }

        a(Object obj, int i10, CharSequence charSequence, n0 n0Var, Class cls) {
            this.f10707b = i10;
            this.f10709d = n0Var;
            if (obj == null) {
                this.f10706a = new AccessibilityNodeInfo.AccessibilityAction(i10, charSequence);
            } else {
                this.f10706a = obj;
            }
            this.f10708c = cls;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static class b {
        public static CharSequence a(AccessibilityNodeInfo accessibilityNodeInfo) {
            return accessibilityNodeInfo.getStateDescription();
        }

        public static void b(AccessibilityNodeInfo accessibilityNodeInfo, CharSequence charSequence) {
            accessibilityNodeInfo.setStateDescription(charSequence);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static class c {
        public static String a(AccessibilityNodeInfo accessibilityNodeInfo) {
            return accessibilityNodeInfo.getUniqueId();
        }

        public static boolean b(AccessibilityNodeInfo accessibilityNodeInfo) {
            return accessibilityNodeInfo.isTextSelectable();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static class d {
        public static AccessibilityNodeInfo.AccessibilityAction a() {
            return AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_IN_DIRECTION;
        }

        public static void b(AccessibilityNodeInfo accessibilityNodeInfo, Rect rect) {
            accessibilityNodeInfo.getBoundsInWindow(rect);
        }

        public static CharSequence c(AccessibilityNodeInfo accessibilityNodeInfo) {
            return accessibilityNodeInfo.getContainerTitle();
        }

        public static boolean d(AccessibilityNodeInfo accessibilityNodeInfo) {
            return accessibilityNodeInfo.isAccessibilityDataSensitive();
        }

        public static void e(AccessibilityNodeInfo accessibilityNodeInfo, boolean z10) {
            accessibilityNodeInfo.setAccessibilityDataSensitive(z10);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Object f10710a;

        e(Object obj) {
            this.f10710a = obj;
        }

        public static e a(int i10, int i11, boolean z10, int i12) {
            return new e(AccessibilityNodeInfo.CollectionInfo.obtain(i10, i11, z10, i12));
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Object f10711a;

        f(Object obj) {
            this.f10711a = obj;
        }

        public static f a(int i10, int i11, int i12, int i13, boolean z10, boolean z11) {
            return new f(AccessibilityNodeInfo.CollectionItemInfo.obtain(i10, i11, i12, i13, z10, z11));
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Object f10712a;

        g(Object obj) {
            this.f10712a = obj;
        }

        public static g a(int i10, float f10, float f11, float f12) {
            return new g(AccessibilityNodeInfo.RangeInfo.obtain(i10, f10, f11, f12));
        }
    }

    private k0(AccessibilityNodeInfo accessibilityNodeInfo) {
        this.f10681a = accessibilityNodeInfo;
    }

    private boolean F() {
        return !g("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY").isEmpty();
    }

    private int G(ClickableSpan clickableSpan, SparseArray sparseArray) {
        if (sparseArray != null) {
            for (int i10 = 0; i10 < sparseArray.size(); i10++) {
                if (clickableSpan.equals((ClickableSpan) ((WeakReference) sparseArray.valueAt(i10)).get())) {
                    return sparseArray.keyAt(i10);
                }
            }
        }
        int i11 = f10680d;
        f10680d = i11 + 1;
        return i11;
    }

    public static k0 Y() {
        return a1(AccessibilityNodeInfo.obtain());
    }

    public static k0 Z(View view) {
        return a1(AccessibilityNodeInfo.obtain(view));
    }

    public static k0 a0(k0 k0Var) {
        return a1(AccessibilityNodeInfo.obtain(k0Var.f10681a));
    }

    public static k0 a1(AccessibilityNodeInfo accessibilityNodeInfo) {
        return new k0(accessibilityNodeInfo);
    }

    private void d(ClickableSpan clickableSpan, Spanned spanned, int i10) {
        g("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY").add(Integer.valueOf(spanned.getSpanStart(clickableSpan)));
        g("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_END_KEY").add(Integer.valueOf(spanned.getSpanEnd(clickableSpan)));
        g("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_FLAGS_KEY").add(Integer.valueOf(spanned.getSpanFlags(clickableSpan)));
        g("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ID_KEY").add(Integer.valueOf(i10));
    }

    private void d0(View view) {
        SparseArray sparseArrayZ = z(view);
        if (sparseArrayZ != null) {
            ArrayList arrayList = new ArrayList();
            for (int i10 = 0; i10 < sparseArrayZ.size(); i10++) {
                if (((WeakReference) sparseArrayZ.valueAt(i10)).get() == null) {
                    arrayList.add(Integer.valueOf(i10));
                }
            }
            for (int i11 = 0; i11 < arrayList.size(); i11++) {
                sparseArrayZ.remove(((Integer) arrayList.get(i11)).intValue());
            }
        }
    }

    private void f() {
        this.f10681a.getExtras().remove("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY");
        this.f10681a.getExtras().remove("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_END_KEY");
        this.f10681a.getExtras().remove("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_FLAGS_KEY");
        this.f10681a.getExtras().remove("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ID_KEY");
    }

    private List g(String str) {
        ArrayList<Integer> integerArrayList = this.f10681a.getExtras().getIntegerArrayList(str);
        if (integerArrayList != null) {
            return integerArrayList;
        }
        ArrayList<Integer> arrayList = new ArrayList<>();
        this.f10681a.getExtras().putIntegerArrayList(str, arrayList);
        return arrayList;
    }

    private void h0(int i10, boolean z10) {
        Bundle bundleU = u();
        if (bundleU != null) {
            int i11 = bundleU.getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", 0) & (~i10);
            if (!z10) {
                i10 = 0;
            }
            bundleU.putInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", i10 | i11);
        }
    }

    static String i(int i10) {
        if (i10 == 1) {
            return "ACTION_FOCUS";
        }
        if (i10 == 2) {
            return "ACTION_CLEAR_FOCUS";
        }
        switch (i10) {
            case 4:
                return "ACTION_SELECT";
            case 8:
                return "ACTION_CLEAR_SELECTION";
            case 16:
                return "ACTION_CLICK";
            case 32:
                return "ACTION_LONG_CLICK";
            case 64:
                return "ACTION_ACCESSIBILITY_FOCUS";
            case Uuid.SIZE_BITS /* 128 */:
                return "ACTION_CLEAR_ACCESSIBILITY_FOCUS";
            case Spliterator.NONNULL /* 256 */:
                return "ACTION_NEXT_AT_MOVEMENT_GRANULARITY";
            case ConstantsKt.MINIMUM_BLOCK_SIZE /* 512 */:
                return "ACTION_PREVIOUS_AT_MOVEMENT_GRANULARITY";
            case Spliterator.IMMUTABLE /* 1024 */:
                return "ACTION_NEXT_HTML_ELEMENT";
            case 2048:
                return "ACTION_PREVIOUS_HTML_ELEMENT";
            case 4096:
                return "ACTION_SCROLL_FORWARD";
            case ConstantsKt.DEFAULT_BUFFER_SIZE /* 8192 */:
                return "ACTION_SCROLL_BACKWARD";
            case Spliterator.SUBSIZED /* 16384 */:
                return "ACTION_COPY";
            case 32768:
                return "ACTION_PASTE";
            case Character.MIN_SUPPLEMENTARY_CODE_POINT /* 65536 */:
                return "ACTION_CUT";
            case 131072:
                return "ACTION_SET_SELECTION";
            case 262144:
                return "ACTION_EXPAND";
            case 524288:
                return "ACTION_COLLAPSE";
            case 2097152:
                return "ACTION_SET_TEXT";
            case R.id.accessibilityActionMoveWindow:
                return "ACTION_MOVE_WINDOW";
            case R.id.accessibilityActionScrollInDirection:
                return "ACTION_SCROLL_IN_DIRECTION";
            default:
                switch (i10) {
                    case R.id.accessibilityActionShowOnScreen:
                        return "ACTION_SHOW_ON_SCREEN";
                    case R.id.accessibilityActionScrollToPosition:
                        return "ACTION_SCROLL_TO_POSITION";
                    case R.id.accessibilityActionScrollUp:
                        return "ACTION_SCROLL_UP";
                    case R.id.accessibilityActionScrollLeft:
                        return "ACTION_SCROLL_LEFT";
                    case R.id.accessibilityActionScrollDown:
                        return "ACTION_SCROLL_DOWN";
                    case R.id.accessibilityActionScrollRight:
                        return "ACTION_SCROLL_RIGHT";
                    case R.id.accessibilityActionContextClick:
                        return "ACTION_CONTEXT_CLICK";
                    case R.id.accessibilityActionSetProgress:
                        return "ACTION_SET_PROGRESS";
                    default:
                        switch (i10) {
                            case R.id.accessibilityActionShowTooltip:
                                return "ACTION_SHOW_TOOLTIP";
                            case R.id.accessibilityActionHideTooltip:
                                return "ACTION_HIDE_TOOLTIP";
                            case R.id.accessibilityActionPageUp:
                                return "ACTION_PAGE_UP";
                            case R.id.accessibilityActionPageDown:
                                return "ACTION_PAGE_DOWN";
                            case R.id.accessibilityActionPageLeft:
                                return "ACTION_PAGE_LEFT";
                            case R.id.accessibilityActionPageRight:
                                return "ACTION_PAGE_RIGHT";
                            case R.id.accessibilityActionPressAndHold:
                                return "ACTION_PRESS_AND_HOLD";
                            default:
                                switch (i10) {
                                    case R.id.accessibilityActionImeEnter:
                                        return "ACTION_IME_ENTER";
                                    case R.id.accessibilityActionDragStart:
                                        return "ACTION_DRAG_START";
                                    case R.id.accessibilityActionDragDrop:
                                        return "ACTION_DRAG_DROP";
                                    case R.id.accessibilityActionDragCancel:
                                        return "ACTION_DRAG_CANCEL";
                                    default:
                                        return "ACTION_UNKNOWN";
                                }
                        }
                }
        }
    }

    private boolean k(int i10) {
        Bundle bundleU = u();
        return bundleU != null && (bundleU.getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", 0) & i10) == i10;
    }

    public static ClickableSpan[] q(CharSequence charSequence) {
        if (charSequence instanceof Spanned) {
            return (ClickableSpan[]) ((Spanned) charSequence).getSpans(0, charSequence.length(), ClickableSpan.class);
        }
        return null;
    }

    private SparseArray x(View view) {
        SparseArray sparseArrayZ = z(view);
        if (sparseArrayZ != null) {
            return sparseArrayZ;
        }
        SparseArray sparseArray = new SparseArray();
        view.setTag(p3.b.I, sparseArray);
        return sparseArray;
    }

    private SparseArray z(View view) {
        return (SparseArray) view.getTag(p3.b.I);
    }

    public CharSequence A() {
        return Build.VERSION.SDK_INT >= 30 ? b.a(this.f10681a) : this.f10681a.getExtras().getCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.STATE_DESCRIPTION_KEY");
    }

    public void A0(boolean z10) {
        if (Build.VERSION.SDK_INT >= 24) {
            this.f10681a.setImportantForAccessibility(z10);
        }
    }

    public CharSequence B() {
        if (!F()) {
            return this.f10681a.getText();
        }
        List listG = g("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY");
        List listG2 = g("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_END_KEY");
        List listG3 = g("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_FLAGS_KEY");
        List listG4 = g("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ID_KEY");
        SpannableString spannableString = new SpannableString(TextUtils.substring(this.f10681a.getText(), 0, this.f10681a.getText().length()));
        for (int i10 = 0; i10 < listG.size(); i10++) {
            spannableString.setSpan(new g4.a(((Integer) listG4.get(i10)).intValue(), this, u().getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ACTION_ID_KEY")), ((Integer) listG.get(i10)).intValue(), ((Integer) listG2.get(i10)).intValue(), ((Integer) listG3.get(i10)).intValue());
        }
        return spannableString;
    }

    public void B0(View view) {
        this.f10681a.setLabelFor(view);
    }

    public CharSequence C() {
        return Build.VERSION.SDK_INT >= 28 ? this.f10681a.getTooltipText() : this.f10681a.getExtras().getCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.TOOLTIP_TEXT_KEY");
    }

    public void C0(boolean z10) {
        this.f10681a.setLongClickable(z10);
    }

    public String D() {
        return Build.VERSION.SDK_INT >= 33 ? c.a(this.f10681a) : this.f10681a.getExtras().getString("androidx.view.accessibility.AccessibilityNodeInfoCompat.UNIQUE_ID_KEY");
    }

    public void D0(int i10) {
        this.f10681a.setMaxTextLength(i10);
    }

    public String E() {
        return this.f10681a.getViewIdResourceName();
    }

    public void E0(int i10) {
        this.f10681a.setMovementGranularities(i10);
    }

    public void F0(CharSequence charSequence) {
        this.f10681a.setPackageName(charSequence);
    }

    public void G0(CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.f10681a.setPaneTitle(charSequence);
        } else {
            this.f10681a.getExtras().putCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.PANE_TITLE_KEY", charSequence);
        }
    }

    public boolean H() {
        return Build.VERSION.SDK_INT >= 34 ? d.d(this.f10681a) : k(64);
    }

    public void H0(View view) {
        this.f10682b = -1;
        this.f10681a.setParent(view);
    }

    public boolean I() {
        return this.f10681a.isCheckable();
    }

    public void I0(View view, int i10) {
        this.f10682b = i10;
        this.f10681a.setParent(view, i10);
    }

    public boolean J() {
        return this.f10681a.isChecked();
    }

    public void J0(boolean z10) {
        this.f10681a.setPassword(z10);
    }

    public boolean K() {
        return this.f10681a.isClickable();
    }

    public void K0(g gVar) {
        this.f10681a.setRangeInfo((AccessibilityNodeInfo.RangeInfo) gVar.f10712a);
    }

    public boolean L() {
        if (Build.VERSION.SDK_INT >= 23) {
            return this.f10681a.isContextClickable();
        }
        return false;
    }

    public void L0(CharSequence charSequence) {
        this.f10681a.getExtras().putCharSequence("AccessibilityNodeInfo.roleDescription", charSequence);
    }

    public boolean M() {
        return this.f10681a.isEnabled();
    }

    public void M0(boolean z10) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.f10681a.setScreenReaderFocusable(z10);
        } else {
            h0(1, z10);
        }
    }

    public boolean N() {
        return this.f10681a.isFocusable();
    }

    public void N0(boolean z10) {
        this.f10681a.setScrollable(z10);
    }

    public boolean O() {
        return this.f10681a.isFocused();
    }

    public void O0(boolean z10) {
        this.f10681a.setSelected(z10);
    }

    public boolean P() {
        return k(67108864);
    }

    public void P0(boolean z10) {
        if (Build.VERSION.SDK_INT >= 26) {
            this.f10681a.setShowingHintText(z10);
        } else {
            h0(4, z10);
        }
    }

    public boolean Q() {
        if (Build.VERSION.SDK_INT >= 24) {
            return this.f10681a.isImportantForAccessibility();
        }
        return true;
    }

    public void Q0(View view, int i10) {
        this.f10683c = i10;
        this.f10681a.setSource(view, i10);
    }

    public boolean R() {
        return this.f10681a.isLongClickable();
    }

    public void R0(CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 30) {
            b.b(this.f10681a, charSequence);
        } else {
            this.f10681a.getExtras().putCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.STATE_DESCRIPTION_KEY", charSequence);
        }
    }

    public boolean S() {
        return this.f10681a.isPassword();
    }

    public void S0(CharSequence charSequence) {
        this.f10681a.setText(charSequence);
    }

    public boolean T() {
        return this.f10681a.isScrollable();
    }

    public void T0(int i10, int i11) {
        this.f10681a.setTextSelection(i10, i11);
    }

    public boolean U() {
        return this.f10681a.isSelected();
    }

    public void U0(View view) {
        this.f10681a.setTraversalAfter(view);
    }

    public boolean V() {
        return Build.VERSION.SDK_INT >= 26 ? this.f10681a.isShowingHintText() : k(4);
    }

    public void V0(View view) {
        this.f10681a.setTraversalBefore(view);
    }

    public boolean W() {
        return Build.VERSION.SDK_INT >= 33 ? c.b(this.f10681a) : k(8388608);
    }

    public void W0(View view, int i10) {
        this.f10681a.setTraversalBefore(view, i10);
    }

    public boolean X() {
        return this.f10681a.isVisibleToUser();
    }

    public void X0(String str) {
        this.f10681a.setViewIdResourceName(str);
    }

    public void Y0(boolean z10) {
        this.f10681a.setVisibleToUser(z10);
    }

    public AccessibilityNodeInfo Z0() {
        return this.f10681a;
    }

    public void a(int i10) {
        this.f10681a.addAction(i10);
    }

    public void b(a aVar) {
        this.f10681a.addAction((AccessibilityNodeInfo.AccessibilityAction) aVar.f10706a);
    }

    public boolean b0(int i10, Bundle bundle) {
        return this.f10681a.performAction(i10, bundle);
    }

    public void c(View view, int i10) {
        this.f10681a.addChild(view, i10);
    }

    public void c0() {
    }

    public void e(CharSequence charSequence, View view) {
        if (Build.VERSION.SDK_INT < 26) {
            f();
            d0(view);
            ClickableSpan[] clickableSpanArrQ = q(charSequence);
            if (clickableSpanArrQ == null || clickableSpanArrQ.length <= 0) {
                return;
            }
            u().putInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ACTION_ID_KEY", p3.b.f15845a);
            SparseArray sparseArrayX = x(view);
            for (int i10 = 0; i10 < clickableSpanArrQ.length; i10++) {
                int iG = G(clickableSpanArrQ[i10], sparseArrayX);
                sparseArrayX.put(iG, new WeakReference(clickableSpanArrQ[i10]));
                d(clickableSpanArrQ[i10], (Spanned) charSequence, iG);
            }
        }
    }

    public void e0(boolean z10) {
        if (Build.VERSION.SDK_INT >= 34) {
            d.e(this.f10681a, z10);
        } else {
            h0(64, z10);
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof k0)) {
            return false;
        }
        k0 k0Var = (k0) obj;
        AccessibilityNodeInfo accessibilityNodeInfo = this.f10681a;
        if (accessibilityNodeInfo == null) {
            if (k0Var.f10681a != null) {
                return false;
            }
        } else if (!accessibilityNodeInfo.equals(k0Var.f10681a)) {
            return false;
        }
        return this.f10683c == k0Var.f10683c && this.f10682b == k0Var.f10682b;
    }

    public void f0(boolean z10) {
        this.f10681a.setAccessibilityFocused(z10);
    }

    public void g0(List list) {
        if (Build.VERSION.SDK_INT >= 26) {
            this.f10681a.setAvailableExtraData(list);
        }
    }

    public List h() {
        List<AccessibilityNodeInfo.AccessibilityAction> actionList = this.f10681a.getActionList();
        ArrayList arrayList = new ArrayList();
        int size = actionList.size();
        for (int i10 = 0; i10 < size; i10++) {
            arrayList.add(new a(actionList.get(i10)));
        }
        return arrayList;
    }

    public int hashCode() {
        AccessibilityNodeInfo accessibilityNodeInfo = this.f10681a;
        if (accessibilityNodeInfo == null) {
            return 0;
        }
        return accessibilityNodeInfo.hashCode();
    }

    public void i0(Rect rect) {
        this.f10681a.setBoundsInParent(rect);
    }

    public int j() {
        return this.f10681a.getActions();
    }

    public void j0(Rect rect) {
        this.f10681a.setBoundsInScreen(rect);
    }

    public void k0(boolean z10) {
        this.f10681a.setCheckable(z10);
    }

    public void l(Rect rect) {
        this.f10681a.getBoundsInParent(rect);
    }

    public void l0(boolean z10) {
        this.f10681a.setChecked(z10);
    }

    public void m(Rect rect) {
        this.f10681a.getBoundsInScreen(rect);
    }

    public void m0(CharSequence charSequence) {
        this.f10681a.setClassName(charSequence);
    }

    public void n(Rect rect) {
        if (Build.VERSION.SDK_INT >= 34) {
            d.b(this.f10681a, rect);
            return;
        }
        Rect rect2 = (Rect) this.f10681a.getExtras().getParcelable("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOUNDS_IN_WINDOW_KEY");
        if (rect2 != null) {
            rect.set(rect2.left, rect2.top, rect2.right, rect2.bottom);
        }
    }

    public void n0(boolean z10) {
        this.f10681a.setClickable(z10);
    }

    public int o() {
        return this.f10681a.getChildCount();
    }

    public void o0(Object obj) {
        this.f10681a.setCollectionInfo(obj == null ? null : (AccessibilityNodeInfo.CollectionInfo) ((e) obj).f10710a);
    }

    public CharSequence p() {
        return this.f10681a.getClassName();
    }

    public void p0(Object obj) {
        this.f10681a.setCollectionItemInfo(obj == null ? null : (AccessibilityNodeInfo.CollectionItemInfo) ((f) obj).f10711a);
    }

    public void q0(CharSequence charSequence) {
        this.f10681a.setContentDescription(charSequence);
    }

    public CharSequence r() {
        return Build.VERSION.SDK_INT >= 34 ? d.c(this.f10681a) : this.f10681a.getExtras().getCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.CONTAINER_TITLE_KEY");
    }

    public void r0(boolean z10) {
        this.f10681a.setContentInvalid(z10);
    }

    public CharSequence s() {
        return this.f10681a.getContentDescription();
    }

    public void s0(int i10) {
        if (Build.VERSION.SDK_INT >= 24) {
            this.f10681a.setDrawingOrder(i10);
        }
    }

    public CharSequence t() {
        return this.f10681a.getError();
    }

    public void t0(boolean z10) {
        this.f10681a.setEditable(z10);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(super.toString());
        Rect rect = new Rect();
        l(rect);
        sb2.append("; boundsInParent: " + rect);
        m(rect);
        sb2.append("; boundsInScreen: " + rect);
        n(rect);
        sb2.append("; boundsInWindow: " + rect);
        sb2.append("; packageName: ");
        sb2.append(y());
        sb2.append("; className: ");
        sb2.append(p());
        sb2.append("; text: ");
        sb2.append(B());
        sb2.append("; error: ");
        sb2.append(t());
        sb2.append("; maxTextLength: ");
        sb2.append(v());
        sb2.append("; stateDescription: ");
        sb2.append(A());
        sb2.append("; contentDescription: ");
        sb2.append(s());
        sb2.append("; tooltipText: ");
        sb2.append(C());
        sb2.append("; viewIdResName: ");
        sb2.append(E());
        sb2.append("; uniqueId: ");
        sb2.append(D());
        sb2.append("; checkable: ");
        sb2.append(I());
        sb2.append("; checked: ");
        sb2.append(J());
        sb2.append("; focusable: ");
        sb2.append(N());
        sb2.append("; focused: ");
        sb2.append(O());
        sb2.append("; selected: ");
        sb2.append(U());
        sb2.append("; clickable: ");
        sb2.append(K());
        sb2.append("; longClickable: ");
        sb2.append(R());
        sb2.append("; contextClickable: ");
        sb2.append(L());
        sb2.append("; enabled: ");
        sb2.append(M());
        sb2.append("; password: ");
        sb2.append(S());
        sb2.append("; scrollable: " + T());
        sb2.append("; containerTitle: ");
        sb2.append(r());
        sb2.append("; granularScrollingSupported: ");
        sb2.append(P());
        sb2.append("; importantForAccessibility: ");
        sb2.append(Q());
        sb2.append("; visible: ");
        sb2.append(X());
        sb2.append("; isTextSelectable: ");
        sb2.append(W());
        sb2.append("; accessibilityDataSensitive: ");
        sb2.append(H());
        sb2.append("; [");
        List listH = h();
        for (int i10 = 0; i10 < listH.size(); i10++) {
            a aVar = (a) listH.get(i10);
            String strI = i(aVar.b());
            if (strI.equals("ACTION_UNKNOWN") && aVar.c() != null) {
                strI = aVar.c().toString();
            }
            sb2.append(strI);
            if (i10 != listH.size() - 1) {
                sb2.append(", ");
            }
        }
        sb2.append("]");
        return sb2.toString();
    }

    public Bundle u() {
        return this.f10681a.getExtras();
    }

    public void u0(boolean z10) {
        this.f10681a.setEnabled(z10);
    }

    public int v() {
        return this.f10681a.getMaxTextLength();
    }

    public void v0(CharSequence charSequence) {
        this.f10681a.setError(charSequence);
    }

    public int w() {
        return this.f10681a.getMovementGranularities();
    }

    public void w0(boolean z10) {
        this.f10681a.setFocusable(z10);
    }

    public void x0(boolean z10) {
        this.f10681a.setFocused(z10);
    }

    public CharSequence y() {
        return this.f10681a.getPackageName();
    }

    public void y0(boolean z10) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.f10681a.setHeading(z10);
        } else {
            h0(2, z10);
        }
    }

    public void z0(CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 26) {
            this.f10681a.setHintText(charSequence);
        } else {
            this.f10681a.getExtras().putCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.HINT_TEXT_KEY", charSequence);
        }
    }
}
