package androidx.appcompat.widget;

import android.app.PendingIntent;
import android.app.SearchableInfo;
import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.database.Cursor;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Editable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.style.ImageSpan;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.TouchDelegate;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputMethodManager;
import android.widget.AdapterView;
import android.widget.AutoCompleteTextView;
import android.widget.ImageView;
import android.widget.TextView;
import java.lang.reflect.Method;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class SearchView extends r0 implements androidx.appcompat.view.c {
    static final o C0;
    private final AdapterView.OnItemSelectedListener A0;
    private TextWatcher B0;
    final SearchAutoComplete E;
    private final View F;
    private final View G;
    private final View H;
    final ImageView I;
    final ImageView J;
    final ImageView K;
    final ImageView L;
    private final View M;
    private q N;
    private Rect O;
    private Rect P;
    private int[] Q;
    private int[] R;
    private final ImageView S;
    private final Drawable T;
    private final int U;
    private final int V;
    private final Intent W;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private final Intent f1571a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private final CharSequence f1572b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    View.OnFocusChangeListener f1573c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private View.OnClickListener f1574d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    private boolean f1575e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private boolean f1576f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    k4.a f1577g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private boolean f1578h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private CharSequence f1579i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private boolean f1580j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private boolean f1581k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private int f1582l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private boolean f1583m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private CharSequence f1584n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private CharSequence f1585o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private boolean f1586p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private int f1587q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    SearchableInfo f1588r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    private Bundle f1589s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    private final Runnable f1590t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    private Runnable f1591u0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    private final WeakHashMap f1592v0;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    private final View.OnClickListener f1593w0;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    View.OnKeyListener f1594x0;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    private final TextView.OnEditorActionListener f1595y0;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    private final AdapterView.OnItemClickListener f1596z0;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static class SearchAutoComplete extends androidx.appcompat.widget.d {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private int f1597t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private SearchView f1598u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private boolean f1599v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final Runnable f1600w;

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                SearchAutoComplete.this.d();
            }
        }

        public SearchAutoComplete(Context context, AttributeSet attributeSet) {
            this(context, attributeSet, com.android.markdown.migration.ProbeResourceOwners.get_h_a_f11084m());
        }

        private int getSearchViewTextMinWidthDp() {
            Configuration configuration = getResources().getConfiguration();
            int i10 = configuration.screenWidthDp;
            int i11 = configuration.screenHeightDp;
            if (i10 >= 960 && i11 >= 720 && configuration.orientation == 2) {
                return 256;
            }
            if (i10 < 600) {
                return (i10 < 640 || i11 < 480) ? 160 : 192;
            }
            return 192;
        }

        void b() {
            if (Build.VERSION.SDK_INT < 29) {
                SearchView.C0.c(this);
                return;
            }
            k.b(this, 1);
            if (enoughToFilter()) {
                showDropDown();
            }
        }

        boolean c() {
            return TextUtils.getTrimmedLength(getText()) == 0;
        }

        void d() {
            if (this.f1599v) {
                ((InputMethodManager) getContext().getSystemService("input_method")).showSoftInput(this, 0);
                this.f1599v = false;
            }
        }

        @Override // android.widget.AutoCompleteTextView
        public boolean enoughToFilter() {
            return this.f1597t <= 0 || super.enoughToFilter();
        }

        @Override // androidx.appcompat.widget.d, android.widget.TextView, android.view.View
        public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
            InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
            if (this.f1599v) {
                removeCallbacks(this.f1600w);
                post(this.f1600w);
            }
            return inputConnectionOnCreateInputConnection;
        }

        @Override // android.view.View
        protected void onFinishInflate() {
            super.onFinishInflate();
            setMinWidth((int) TypedValue.applyDimension(1, getSearchViewTextMinWidthDp(), getResources().getDisplayMetrics()));
        }

        @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
        protected void onFocusChanged(boolean z10, int i10, Rect rect) {
            super.onFocusChanged(z10, i10, rect);
            this.f1598u.X();
        }

        @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
        public boolean onKeyPreIme(int i10, KeyEvent keyEvent) {
            if (i10 == 4) {
                if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                    KeyEvent.DispatcherState keyDispatcherState = getKeyDispatcherState();
                    if (keyDispatcherState != null) {
                        keyDispatcherState.startTracking(keyEvent, this);
                    }
                    return true;
                }
                if (keyEvent.getAction() == 1) {
                    KeyEvent.DispatcherState keyDispatcherState2 = getKeyDispatcherState();
                    if (keyDispatcherState2 != null) {
                        keyDispatcherState2.handleUpEvent(keyEvent);
                    }
                    if (keyEvent.isTracking() && !keyEvent.isCanceled()) {
                        this.f1598u.clearFocus();
                        setImeVisibility(false);
                        return true;
                    }
                }
            }
            return super.onKeyPreIme(i10, keyEvent);
        }

        @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
        public void onWindowFocusChanged(boolean z10) {
            super.onWindowFocusChanged(z10);
            if (z10 && this.f1598u.hasFocus() && getVisibility() == 0) {
                this.f1599v = true;
                if (SearchView.K(getContext())) {
                    b();
                }
            }
        }

        @Override // android.widget.AutoCompleteTextView
        public void performCompletion() {
        }

        @Override // android.widget.AutoCompleteTextView
        protected void replaceText(CharSequence charSequence) {
        }

        void setImeVisibility(boolean z10) {
            InputMethodManager inputMethodManager = (InputMethodManager) getContext().getSystemService("input_method");
            if (!z10) {
                this.f1599v = false;
                removeCallbacks(this.f1600w);
                inputMethodManager.hideSoftInputFromWindow(getWindowToken(), 0);
            } else {
                if (!inputMethodManager.isActive(this)) {
                    this.f1599v = true;
                    return;
                }
                this.f1599v = false;
                removeCallbacks(this.f1600w);
                inputMethodManager.showSoftInput(this, 0);
            }
        }

        void setSearchView(SearchView searchView) {
            this.f1598u = searchView;
        }

        @Override // android.widget.AutoCompleteTextView
        public void setThreshold(int i10) {
            super.setThreshold(i10);
            this.f1597t = i10;
        }

        public SearchAutoComplete(Context context, AttributeSet attributeSet, int i10) {
            super(context, attributeSet, i10);
            this.f1600w = new a();
            this.f1597t = getThreshold();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class a implements TextWatcher {
        a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            SearchView.this.W(charSequence);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            SearchView.this.d0();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            k4.a aVar = SearchView.this.f1577g0;
            if (aVar instanceof z0) {
                aVar.a(null);
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class d implements View.OnFocusChangeListener {
        d() {
        }

        @Override // android.view.View.OnFocusChangeListener
        public void onFocusChange(View view, boolean z10) {
            SearchView searchView = SearchView.this;
            View.OnFocusChangeListener onFocusChangeListener = searchView.f1573c0;
            if (onFocusChangeListener != null) {
                onFocusChangeListener.onFocusChange(searchView, z10);
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class e implements View.OnLayoutChangeListener {
        e() {
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
            SearchView.this.z();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class f implements View.OnClickListener {
        f() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            SearchView searchView = SearchView.this;
            if (view == searchView.I) {
                searchView.T();
                return;
            }
            if (view == searchView.K) {
                searchView.P();
                return;
            }
            if (view == searchView.J) {
                searchView.U();
            } else if (view == searchView.L) {
                searchView.Y();
            } else if (view == searchView.E) {
                searchView.F();
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class g implements View.OnKeyListener {
        g() {
        }

        @Override // android.view.View.OnKeyListener
        public boolean onKey(View view, int i10, KeyEvent keyEvent) {
            SearchView searchView = SearchView.this;
            if (searchView.f1588r0 == null) {
                return false;
            }
            if (searchView.E.isPopupShowing() && SearchView.this.E.getListSelection() != -1) {
                return SearchView.this.V(view, i10, keyEvent);
            }
            if (SearchView.this.E.c() || !keyEvent.hasNoModifiers() || keyEvent.getAction() != 1 || i10 != 66) {
                return false;
            }
            view.cancelLongPress();
            SearchView searchView2 = SearchView.this;
            searchView2.N(0, null, searchView2.E.getText().toString());
            return true;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class h implements TextView.OnEditorActionListener {
        h() {
        }

        @Override // android.widget.TextView.OnEditorActionListener
        public boolean onEditorAction(TextView textView, int i10, KeyEvent keyEvent) {
            SearchView.this.U();
            return true;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class i implements AdapterView.OnItemClickListener {
        i() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView adapterView, View view, int i10, long j10) {
            SearchView.this.Q(i10, 0, null);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class j implements AdapterView.OnItemSelectedListener {
        j() {
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onItemSelected(AdapterView adapterView, View view, int i10, long j10) {
            SearchView.this.R(i10);
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onNothingSelected(AdapterView adapterView) {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static class k {
        static void a(AutoCompleteTextView autoCompleteTextView) {
            autoCompleteTextView.refreshAutoCompleteResults();
        }

        static void b(SearchAutoComplete searchAutoComplete, int i10) {
            searchAutoComplete.setInputMethodMode(i10);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public interface l {
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public interface m {
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public interface n {
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static class o {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Method f1612a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Method f1613b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Method f1614c;

        o() {
            this.f1612a = null;
            this.f1613b = null;
            this.f1614c = null;
            d();
            try {
                Method declaredMethod = AutoCompleteTextView.class.getDeclaredMethod("doBeforeTextChanged", null);
                this.f1612a = declaredMethod;
                declaredMethod.setAccessible(true);
            } catch (NoSuchMethodException unused) {
            }
            try {
                Method declaredMethod2 = AutoCompleteTextView.class.getDeclaredMethod("doAfterTextChanged", null);
                this.f1613b = declaredMethod2;
                declaredMethod2.setAccessible(true);
            } catch (NoSuchMethodException unused2) {
            }
            try {
                Method method = AutoCompleteTextView.class.getMethod("ensureImeVisible", Boolean.TYPE);
                this.f1614c = method;
                method.setAccessible(true);
            } catch (NoSuchMethodException unused3) {
            }
        }

        private static void d() {
            if (Build.VERSION.SDK_INT >= 29) {
                throw new UnsupportedClassVersionError("This function can only be used for API Level < 29.");
            }
        }

        void a(AutoCompleteTextView autoCompleteTextView) {
            d();
            Method method = this.f1613b;
            if (method != null) {
                try {
                    method.invoke(autoCompleteTextView, null);
                } catch (Exception unused) {
                }
            }
        }

        void b(AutoCompleteTextView autoCompleteTextView) {
            d();
            Method method = this.f1612a;
            if (method != null) {
                try {
                    method.invoke(autoCompleteTextView, null);
                } catch (Exception unused) {
                }
            }
        }

        void c(AutoCompleteTextView autoCompleteTextView) {
            d();
            Method method = this.f1614c;
            if (method != null) {
                try {
                    method.invoke(autoCompleteTextView, Boolean.TRUE);
                } catch (Exception unused) {
                }
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static class p extends m4.a {
        public static final Parcelable.Creator<p> CREATOR = new a();

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        boolean f1615r;

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        static class a implements Parcelable.ClassLoaderCreator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public p createFromParcel(Parcel parcel) {
                return new p(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public p createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new p(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public p[] newArray(int i10) {
                return new p[i10];
            }
        }

        p(Parcelable parcelable) {
            super(parcelable);
        }

        public String toString() {
            return "SearchView.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " isIconified=" + this.f1615r + "}";
        }

        @Override // m4.a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeValue(Boolean.valueOf(this.f1615r));
        }

        public p(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f1615r = ((Boolean) parcel.readValue(null)).booleanValue();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static class q extends TouchDelegate {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final View f1616a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Rect f1617b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Rect f1618c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final Rect f1619d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int f1620e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f1621f;

        public q(Rect rect, Rect rect2, View view) {
            super(rect, view);
            this.f1620e = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
            this.f1617b = new Rect();
            this.f1619d = new Rect();
            this.f1618c = new Rect();
            a(rect, rect2);
            this.f1616a = view;
        }

        public void a(Rect rect, Rect rect2) {
            this.f1617b.set(rect);
            this.f1619d.set(rect);
            Rect rect3 = this.f1619d;
            int i10 = this.f1620e;
            rect3.inset(-i10, -i10);
            this.f1618c.set(rect2);
        }

        /* JADX WARN: Code duplicated, block: B:20:0x003c  */
        @Override
        public boolean onTouchEvent(MotionEvent event) {
            int x = (int) event.getX();
            int y = (int) event.getY();
            int action = event.getAction();
            boolean send;
            boolean hit = true;
            if (action == 0) {
                send = f1617b.contains(x, y);
                if (send) f1621f = true;
            } else if (action == 1 || action == 2) {
                send = f1621f;
                if (send && !f1619d.contains(x, y)) hit = false;
            } else if (action == 3) {
                send = f1621f;
                f1621f = false;
            } else {
                send = false;
            }
            if (!send) return false;
            if (!hit || f1618c.contains(x, y)) {
                event.setLocation(x - f1618c.left, y - f1618c.top);
            } else {
                event.setLocation(f1616a.getWidth() / 2, f1616a.getHeight() / 2);
            }
            return f1616a.dispatchTouchEvent(event);
        }
    }

    static {
        C0 = Build.VERSION.SDK_INT < 29 ? new o() : null;
    }

    public SearchView(Context context) {
        this(context, null);
    }

    private Intent A(String str, Uri uri, String str2, String str3, int i10, String str4) {
        Intent intent = new Intent(str);
        intent.addFlags(268435456);
        if (uri != null) {
            intent.setData(uri);
        }
        intent.putExtra("user_query", this.f1585o0);
        if (str3 != null) {
            intent.putExtra("query", str3);
        }
        if (str2 != null) {
            intent.putExtra("intent_extra_data_key", str2);
        }
        Bundle bundle = this.f1589s0;
        if (bundle != null) {
            intent.putExtra("app_data", bundle);
        }
        if (i10 != 0) {
            intent.putExtra("action_key", i10);
            intent.putExtra("action_msg", str4);
        }
        intent.setComponent(this.f1588r0.getSearchActivity());
        return intent;
    }

    private Intent B(Cursor cursor, int i10, String str) {
        int position;
        String strN;
        try {
            String strN2 = z0.n(cursor, "suggest_intent_action");
            if (strN2 == null) {
                strN2 = this.f1588r0.getSuggestIntentAction();
            }
            if (strN2 == null) {
                strN2 = "android.intent.action.SEARCH";
            }
            String str2 = strN2;
            String strN3 = z0.n(cursor, "suggest_intent_data");
            if (strN3 == null) {
                strN3 = this.f1588r0.getSuggestIntentData();
            }
            if (strN3 != null && (strN = z0.n(cursor, "suggest_intent_data_id")) != null) {
                strN3 = strN3 + "/" + Uri.encode(strN);
            }
            return A(str2, strN3 == null ? null : Uri.parse(strN3), z0.n(cursor, "suggest_intent_extra_data"), z0.n(cursor, "suggest_intent_query"), i10, str);
        } catch (RuntimeException e10) {
            try {
                position = cursor.getPosition();
            } catch (RuntimeException unused) {
                position = -1;
            }
            Log.w("SearchView", "Search suggestions cursor at row " + position + " returned exception.", e10);
            return null;
        }
    }

    private Intent C(Intent intent, SearchableInfo searchableInfo) {
        ComponentName searchActivity = searchableInfo.getSearchActivity();
        Intent intent2 = new Intent("android.intent.action.SEARCH");
        intent2.setComponent(searchActivity);
        PendingIntent activity = PendingIntent.getActivity(getContext(), 0, intent2, 1107296256);
        Bundle bundle = new Bundle();
        Bundle bundle2 = this.f1589s0;
        if (bundle2 != null) {
            bundle.putParcelable("app_data", bundle2);
        }
        Intent intent3 = new Intent(intent);
        Resources resources = getResources();
        String string = searchableInfo.getVoiceLanguageModeId() != 0 ? resources.getString(searchableInfo.getVoiceLanguageModeId()) : "free_form";
        String string2 = searchableInfo.getVoicePromptTextId() != 0 ? resources.getString(searchableInfo.getVoicePromptTextId()) : null;
        String string3 = searchableInfo.getVoiceLanguageId() != 0 ? resources.getString(searchableInfo.getVoiceLanguageId()) : null;
        int voiceMaxResults = searchableInfo.getVoiceMaxResults() != 0 ? searchableInfo.getVoiceMaxResults() : 1;
        intent3.putExtra("android.speech.extra.LANGUAGE_MODEL", string);
        intent3.putExtra("android.speech.extra.PROMPT", string2);
        intent3.putExtra("android.speech.extra.LANGUAGE", string3);
        intent3.putExtra("android.speech.extra.MAX_RESULTS", voiceMaxResults);
        intent3.putExtra("calling_package", searchActivity != null ? searchActivity.flattenToShortString() : null);
        intent3.putExtra("android.speech.extra.RESULTS_PENDINGINTENT", activity);
        intent3.putExtra("android.speech.extra.RESULTS_PENDINGINTENT_BUNDLE", bundle);
        return intent3;
    }

    private Intent D(Intent intent, SearchableInfo searchableInfo) {
        Intent intent2 = new Intent(intent);
        ComponentName searchActivity = searchableInfo.getSearchActivity();
        intent2.putExtra("calling_package", searchActivity == null ? null : searchActivity.flattenToShortString());
        return intent2;
    }

    private void E() {
        this.E.dismissDropDown();
    }

    private void G(View view, Rect rect) {
        view.getLocationInWindow(this.Q);
        getLocationInWindow(this.R);
        int[] iArr = this.Q;
        int i10 = iArr[1];
        int[] iArr2 = this.R;
        int i11 = i10 - iArr2[1];
        int i12 = iArr[0] - iArr2[0];
        rect.set(i12, i11, view.getWidth() + i12, view.getHeight() + i11);
    }

    private CharSequence H(CharSequence charSequence) {
        if (!this.f1575e0 || this.T == null) {
            return charSequence;
        }
        int textSize = (int) (((double) this.E.getTextSize()) * 1.25d);
        this.T.setBounds(0, 0, textSize, textSize);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("   ");
        spannableStringBuilder.setSpan(new ImageSpan(this.T), 1, 2, 33);
        spannableStringBuilder.append(charSequence);
        return spannableStringBuilder;
    }

    private boolean I() {
        Intent intent;
        SearchableInfo searchableInfo = this.f1588r0;
        if (searchableInfo != null && searchableInfo.getVoiceSearchEnabled()) {
            if (this.f1588r0.getVoiceSearchLaunchWebSearch()) {
                intent = this.W;
            } else {
                intent = this.f1588r0.getVoiceSearchLaunchRecognizer() ? this.f1571a0 : null;
            }
            if (intent != null && getContext().getPackageManager().resolveActivity(intent, PackageManager.MATCH_DEFAULT_ONLY) != null) {
                return true;
            }
        }
        return false;
    }

    static boolean K(Context context) {
        return context.getResources().getConfiguration().orientation == 2;
    }

    private boolean L() {
        return (this.f1578h0 || this.f1583m0) && !J();
    }

    private void M(Intent intent) {
        if (intent == null) {
            return;
        }
        try {
            getContext().startActivity(intent);
        } catch (RuntimeException e10) {
            Log.e("SearchView", "Failed launch activity: " + intent, e10);
        }
    }

    private boolean O(int i10, int i11, String str) {
        Cursor cursorB = this.f1577g0.b();
        if (cursorB == null || !cursorB.moveToPosition(i10)) {
            return false;
        }
        M(B(cursorB, i11, str));
        return true;
    }

    private void Z() {
        post(this.f1590t0);
    }

    private void a0(int i10) {
        Editable text = this.E.getText();
        Cursor cursorB = this.f1577g0.b();
        if (cursorB == null) {
            return;
        }
        if (!cursorB.moveToPosition(i10)) {
            setQuery(text);
            return;
        }
        CharSequence charSequenceConvertToString = this.f1577g0.convertToString(cursorB);
        if (charSequenceConvertToString != null) {
            setQuery(charSequenceConvertToString);
        } else {
            setQuery(text);
        }
    }

    private void c0() {
        boolean zIsEmpty = TextUtils.isEmpty(this.E.getText());
        this.K.setVisibility(!zIsEmpty || (this.f1575e0 && !this.f1586p0) ? 0 : 8);
        Drawable drawable = this.K.getDrawable();
        if (drawable != null) {
            drawable.setState(!zIsEmpty ? ViewGroup.ENABLED_STATE_SET : ViewGroup.EMPTY_STATE_SET);
        }
    }

    private void e0() {
        CharSequence queryHint = getQueryHint();
        SearchAutoComplete searchAutoComplete = this.E;
        if (queryHint == null) {
            queryHint = "";
        }
        searchAutoComplete.setHint(H(queryHint));
    }

    private void f0() {
        this.E.setThreshold(this.f1588r0.getSuggestThreshold());
        this.E.setImeOptions(this.f1588r0.getImeOptions());
        int inputType = this.f1588r0.getInputType();
        if ((inputType & 15) == 1) {
            inputType &= -65537;
            if (this.f1588r0.getSuggestAuthority() != null) {
                inputType |= 589824;
            }
        }
        this.E.setInputType(inputType);
        k4.a aVar = this.f1577g0;
        if (aVar != null) {
            aVar.a(null);
        }
        if (this.f1588r0.getSuggestAuthority() != null) {
            z0 z0Var = new z0(getContext(), this, this.f1588r0, this.f1592v0);
            this.f1577g0 = z0Var;
            this.E.setAdapter(z0Var);
            ((z0) this.f1577g0).w(this.f1580j0 ? 2 : 1);
        }
    }

    private void g0() {
        this.H.setVisibility((L() && (this.J.getVisibility() == 0 || this.L.getVisibility() == 0)) ? 0 : 8);
    }

    private int getPreferredHeight() {
        return getContext().getResources().getDimensionPixelSize(com.android.markdown.migration.ProbeResourceOwners.get_h_d_f11111e());
    }

    private int getPreferredWidth() {
        return getContext().getResources().getDimensionPixelSize(com.android.markdown.migration.ProbeResourceOwners.get_h_d_f11112f());
    }

    private void h0(boolean z10) {
        this.J.setVisibility((this.f1578h0 && L() && hasFocus() && (z10 || !this.f1583m0)) ? 0 : 8);
    }

    private void i0(boolean z10) {
        this.f1576f0 = z10;
        int i10 = 8;
        int i11 = z10 ? 0 : 8;
        boolean zIsEmpty = TextUtils.isEmpty(this.E.getText());
        this.I.setVisibility(i11);
        h0(!zIsEmpty);
        this.F.setVisibility(z10 ? 8 : 0);
        if (this.S.getDrawable() != null && !this.f1575e0) {
            i10 = 0;
        }
        this.S.setVisibility(i10);
        c0();
        j0(zIsEmpty);
        g0();
    }

    private void j0(boolean z10) {
        int i10 = 8;
        if (this.f1583m0 && !J() && z10) {
            this.J.setVisibility(8);
            i10 = 0;
        }
        this.L.setVisibility(i10);
    }

    private void setQuery(CharSequence charSequence) {
        this.E.setText(charSequence);
        this.E.setSelection(TextUtils.isEmpty(charSequence) ? 0 : charSequence.length());
    }

    void F() {
        if (Build.VERSION.SDK_INT >= 29) {
            k.a(this.E);
            return;
        }
        o oVar = C0;
        oVar.b(this.E);
        oVar.a(this.E);
    }

    public boolean J() {
        return this.f1576f0;
    }

    void N(int i10, String str, String str2) {
        getContext().startActivity(A("android.intent.action.SEARCH", null, null, str2, i10, str));
    }

    void P() {
        if (!TextUtils.isEmpty(this.E.getText())) {
            this.E.setText("");
            this.E.requestFocus();
            this.E.setImeVisibility(true);
        } else if (this.f1575e0) {
            clearFocus();
            i0(true);
        }
    }

    boolean Q(int i10, int i11, String str) {
        O(i10, 0, null);
        this.E.setImeVisibility(false);
        E();
        return true;
    }

    boolean R(int i10) {
        a0(i10);
        return true;
    }

    protected void S(CharSequence charSequence) {
        setQuery(charSequence);
    }

    void T() {
        i0(false);
        this.E.requestFocus();
        this.E.setImeVisibility(true);
        View.OnClickListener onClickListener = this.f1574d0;
        if (onClickListener != null) {
            onClickListener.onClick(this);
        }
    }

    void U() {
        Editable text = this.E.getText();
        if (text == null || TextUtils.getTrimmedLength(text) <= 0) {
            return;
        }
        if (this.f1588r0 != null) {
            N(0, null, text.toString());
        }
        this.E.setImeVisibility(false);
        E();
    }

    boolean V(View view, int i10, KeyEvent keyEvent) {
        if (this.f1588r0 != null && this.f1577g0 != null && keyEvent.getAction() == 0 && keyEvent.hasNoModifiers()) {
            if (i10 == 66 || i10 == 84 || i10 == 61) {
                return Q(this.E.getListSelection(), 0, null);
            }
            if (i10 == 21 || i10 == 22) {
                this.E.setSelection(i10 == 21 ? 0 : this.E.length());
                this.E.setListSelection(0);
                this.E.clearListSelection();
                this.E.b();
                return true;
            }
            if (i10 == 19) {
                this.E.getListSelection();
                return false;
            }
        }
        return false;
    }

    void W(CharSequence charSequence) {
        Editable text = this.E.getText();
        this.f1585o0 = text;
        boolean zIsEmpty = TextUtils.isEmpty(text);
        h0(!zIsEmpty);
        j0(zIsEmpty);
        c0();
        g0();
        this.f1584n0 = charSequence.toString();
    }

    void X() {
        i0(J());
        Z();
        if (this.E.hasFocus()) {
            F();
        }
    }

    void Y() {
        SearchableInfo searchableInfo = this.f1588r0;
        if (searchableInfo == null) {
            return;
        }
        try {
            if (searchableInfo.getVoiceSearchLaunchWebSearch()) {
                getContext().startActivity(D(this.W, searchableInfo));
            } else if (searchableInfo.getVoiceSearchLaunchRecognizer()) {
                getContext().startActivity(C(this.f1571a0, searchableInfo));
            }
        } catch (ActivityNotFoundException unused) {
            Log.w("SearchView", "Could not find voice search activity");
        }
    }

    public void b0(CharSequence charSequence, boolean z10) {
        this.E.setText(charSequence);
        if (charSequence != null) {
            SearchAutoComplete searchAutoComplete = this.E;
            searchAutoComplete.setSelection(searchAutoComplete.length());
            this.f1585o0 = charSequence;
        }
        if (!z10 || TextUtils.isEmpty(charSequence)) {
            return;
        }
        U();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void clearFocus() {
        this.f1581k0 = true;
        super.clearFocus();
        this.E.clearFocus();
        this.E.setImeVisibility(false);
        this.f1581k0 = false;
    }

    void d0() {
        int[] iArr = this.E.hasFocus() ? ViewGroup.FOCUSED_STATE_SET : ViewGroup.EMPTY_STATE_SET;
        Drawable background = this.G.getBackground();
        if (background != null) {
            background.setState(iArr);
        }
        Drawable background2 = this.H.getBackground();
        if (background2 != null) {
            background2.setState(iArr);
        }
        invalidate();
    }

    public int getImeOptions() {
        return this.E.getImeOptions();
    }

    public int getInputType() {
        return this.E.getInputType();
    }

    public int getMaxWidth() {
        return this.f1582l0;
    }

    public CharSequence getQuery() {
        return this.E.getText();
    }

    public CharSequence getQueryHint() {
        CharSequence charSequence = this.f1579i0;
        if (charSequence != null) {
            return charSequence;
        }
        SearchableInfo searchableInfo = this.f1588r0;
        return (searchableInfo == null || searchableInfo.getHintId() == 0) ? this.f1572b0 : getContext().getText(this.f1588r0.getHintId());
    }

    int getSuggestionCommitIconResId() {
        return this.V;
    }

    int getSuggestionRowLayout() {
        return this.U;
    }

    public k4.a getSuggestionsAdapter() {
        return this.f1577g0;
    }

    @Override // androidx.appcompat.view.c
    public void onActionViewCollapsed() {
        b0("", false);
        clearFocus();
        i0(true);
        this.E.setImeOptions(this.f1587q0);
        this.f1586p0 = false;
    }

    @Override // androidx.appcompat.view.c
    public void onActionViewExpanded() {
        if (this.f1586p0) {
            return;
        }
        this.f1586p0 = true;
        int imeOptions = this.E.getImeOptions();
        this.f1587q0 = imeOptions;
        this.E.setImeOptions(imeOptions | 33554432);
        this.E.setText("");
        setIconified(false);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        removeCallbacks(this.f1590t0);
        post(this.f1591u0);
        super.onDetachedFromWindow();
    }

    @Override // androidx.appcompat.widget.r0, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        if (z10) {
            G(this.E, this.O);
            Rect rect = this.P;
            Rect rect2 = this.O;
            rect.set(rect2.left, 0, rect2.right, i13 - i11);
            q qVar = this.N;
            if (qVar != null) {
                qVar.a(this.P, this.O);
                return;
            }
            q qVar2 = new q(this.P, this.O, this.E);
            this.N = qVar2;
            setTouchDelegate(qVar2);
        }
    }

    @Override // androidx.appcompat.widget.r0, android.view.View
    protected void onMeasure(int i10, int i11) {
        int i12;
        if (J()) {
            super.onMeasure(i10, i11);
            return;
        }
        int mode = View.MeasureSpec.getMode(i10);
        int size = View.MeasureSpec.getSize(i10);
        if (mode == Integer.MIN_VALUE) {
            int i13 = this.f1582l0;
            size = i13 > 0 ? Math.min(i13, size) : Math.min(getPreferredWidth(), size);
        } else if (mode == 0) {
            size = this.f1582l0;
            if (size <= 0) {
                size = getPreferredWidth();
            }
        } else if (mode == 1073741824 && (i12 = this.f1582l0) > 0) {
            size = Math.min(i12, size);
        }
        int mode2 = View.MeasureSpec.getMode(i11);
        int size2 = View.MeasureSpec.getSize(i11);
        if (mode2 == Integer.MIN_VALUE) {
            size2 = Math.min(getPreferredHeight(), size2);
        } else if (mode2 == 0) {
            size2 = getPreferredHeight();
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof p)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        p pVar = (p) parcelable;
        super.onRestoreInstanceState(pVar.a());
        i0(pVar.f1615r);
        requestLayout();
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        p pVar = new p(super.onSaveInstanceState());
        pVar.f1615r = J();
        return pVar;
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z10) {
        super.onWindowFocusChanged(z10);
        Z();
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean requestFocus(int i10, Rect rect) {
        if (this.f1581k0 || !isFocusable()) {
            return false;
        }
        if (J()) {
            return super.requestFocus(i10, rect);
        }
        boolean zRequestFocus = this.E.requestFocus(i10, rect);
        if (zRequestFocus) {
            i0(false);
        }
        return zRequestFocus;
    }

    public void setAppSearchData(Bundle bundle) {
        this.f1589s0 = bundle;
    }

    public void setIconified(boolean z10) {
        if (z10) {
            P();
        } else {
            T();
        }
    }

    public void setIconifiedByDefault(boolean z10) {
        if (this.f1575e0 == z10) {
            return;
        }
        this.f1575e0 = z10;
        i0(z10);
        e0();
    }

    public void setImeOptions(int i10) {
        this.E.setImeOptions(i10);
    }

    public void setInputType(int i10) {
        this.E.setInputType(i10);
    }

    public void setMaxWidth(int i10) {
        this.f1582l0 = i10;
        requestLayout();
    }

    public void setOnCloseListener(l lVar) {
    }

    public void setOnQueryTextFocusChangeListener(View.OnFocusChangeListener onFocusChangeListener) {
        this.f1573c0 = onFocusChangeListener;
    }

    public void setOnQueryTextListener(m mVar) {
    }

    public void setOnSearchClickListener(View.OnClickListener onClickListener) {
        this.f1574d0 = onClickListener;
    }

    public void setOnSuggestionListener(n nVar) {
    }

    public void setQueryHint(CharSequence charSequence) {
        this.f1579i0 = charSequence;
        e0();
    }

    public void setQueryRefinementEnabled(boolean z10) {
        this.f1580j0 = z10;
        k4.a aVar = this.f1577g0;
        if (aVar instanceof z0) {
            ((z0) aVar).w(z10 ? 2 : 1);
        }
    }

    public void setSearchableInfo(SearchableInfo searchableInfo) {
        this.f1588r0 = searchableInfo;
        if (searchableInfo != null) {
            f0();
            e0();
        }
        boolean zI = I();
        this.f1583m0 = zI;
        if (zI) {
            this.E.setPrivateImeOptions("nm");
        }
        i0(J());
    }

    public void setSubmitButtonEnabled(boolean z10) {
        this.f1578h0 = z10;
        i0(J());
    }

    public void setSuggestionsAdapter(k4.a aVar) {
        this.f1577g0 = aVar;
        this.E.setAdapter(aVar);
    }

    void z() {
        if (this.M.getWidth() > 1) {
            Resources resources = getContext().getResources();
            int paddingLeft = this.G.getPaddingLeft();
            Rect rect = new Rect();
            boolean zB = p1.b(this);
            int dimensionPixelSize = this.f1575e0 ? resources.getDimensionPixelSize(com.android.markdown.migration.ProbeResourceOwners.get_h_d_f11109c()) + resources.getDimensionPixelSize(com.android.markdown.migration.ProbeResourceOwners.get_h_d_f11110d()) : 0;
            this.E.getDropDownBackground().getPadding(rect);
            this.E.setDropDownHorizontalOffset(zB ? -rect.left : paddingLeft - (rect.left + dimensionPixelSize));
            this.E.setDropDownWidth((((this.M.getWidth() + rect.left) + rect.right) + dimensionPixelSize) - paddingLeft);
        }
    }

    public SearchView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, com.android.markdown.migration.ProbeResourceOwners.get_h_a_F());
    }

    public SearchView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.O = new Rect();
        this.P = new Rect();
        this.Q = new int[2];
        this.R = new int[2];
        this.f1590t0 = new b();
        this.f1591u0 = new c();
        this.f1592v0 = new WeakHashMap();
        f fVar = new f();
        this.f1593w0 = fVar;
        this.f1594x0 = new g();
        h hVar = new h();
        this.f1595y0 = hVar;
        i iVar = new i();
        this.f1596z0 = iVar;
        j jVar = new j();
        this.A0 = jVar;
        this.B0 = new a();
        e1 e1VarV = e1.v(context, attributeSet, com.android.markdown.migration.ProbeResourceOwners.get_h_j_f11236f2(), i10, 0);
        f4.u0.m0(this, context, com.android.markdown.migration.ProbeResourceOwners.get_h_j_f11236f2(), attributeSet, e1VarV.r(), i10, 0);
        LayoutInflater.from(context).inflate(e1VarV.n(com.android.markdown.migration.ProbeResourceOwners.get_h_j_f11286p2(), com.android.markdown.migration.ProbeResourceOwners.get_h_g_f11189r()), (ViewGroup) this, true);
        SearchAutoComplete searchAutoComplete = (SearchAutoComplete) findViewById(com.android.markdown.migration.ProbeResourceOwners.get_h_f_D());
        this.E = searchAutoComplete;
        searchAutoComplete.setSearchView(this);
        this.F = findViewById(com.android.markdown.migration.ProbeResourceOwners.get_h_f_f11171z());
        View viewFindViewById = findViewById(com.android.markdown.migration.ProbeResourceOwners.get_h_f_C());
        this.G = viewFindViewById;
        View viewFindViewById2 = findViewById(com.android.markdown.migration.ProbeResourceOwners.get_h_f_J());
        this.H = viewFindViewById2;
        ImageView imageView = (ImageView) findViewById(com.android.markdown.migration.ProbeResourceOwners.get_h_f_f11169x());
        this.I = imageView;
        ImageView imageView2 = (ImageView) findViewById(com.android.markdown.migration.ProbeResourceOwners.get_h_f_A());
        this.J = imageView2;
        ImageView imageView3 = (ImageView) findViewById(com.android.markdown.migration.ProbeResourceOwners.get_h_f_f11170y());
        this.K = imageView3;
        ImageView imageView4 = (ImageView) findViewById(com.android.markdown.migration.ProbeResourceOwners.get_h_f_E());
        this.L = imageView4;
        ImageView imageView5 = (ImageView) findViewById(com.android.markdown.migration.ProbeResourceOwners.get_h_f_B());
        this.S = imageView5;
        f4.u0.s0(viewFindViewById, e1VarV.g(com.android.markdown.migration.ProbeResourceOwners.get_h_j_f11291q2()));
        f4.u0.s0(viewFindViewById2, e1VarV.g(com.android.markdown.migration.ProbeResourceOwners.get_h_j_f11311u2()));
        imageView.setImageDrawable(e1VarV.g(com.android.markdown.migration.ProbeResourceOwners.get_h_j_f11306t2()));
        imageView2.setImageDrawable(e1VarV.g(com.android.markdown.migration.ProbeResourceOwners.get_h_j_f11276n2()));
        imageView3.setImageDrawable(e1VarV.g(com.android.markdown.migration.ProbeResourceOwners.get_h_j_f11261k2()));
        imageView4.setImageDrawable(e1VarV.g(com.android.markdown.migration.ProbeResourceOwners.get_h_j_f11321w2()));
        imageView5.setImageDrawable(e1VarV.g(com.android.markdown.migration.ProbeResourceOwners.get_h_j_f11306t2()));
        this.T = e1VarV.g(com.android.markdown.migration.ProbeResourceOwners.get_h_j_f11301s2());
        j1.a(imageView, getResources().getString(com.android.markdown.migration.ProbeResourceOwners.get_h_h_f11203l()));
        this.U = e1VarV.n(com.android.markdown.migration.ProbeResourceOwners.get_h_j_f11316v2(), com.android.markdown.migration.ProbeResourceOwners.get_h_g_f11188q());
        this.V = e1VarV.n(com.android.markdown.migration.ProbeResourceOwners.get_h_j_f11266l2(), 0);
        imageView.setOnClickListener(fVar);
        imageView3.setOnClickListener(fVar);
        imageView2.setOnClickListener(fVar);
        imageView4.setOnClickListener(fVar);
        searchAutoComplete.setOnClickListener(fVar);
        searchAutoComplete.addTextChangedListener(this.B0);
        searchAutoComplete.setOnEditorActionListener(hVar);
        searchAutoComplete.setOnItemClickListener(iVar);
        searchAutoComplete.setOnItemSelectedListener(jVar);
        searchAutoComplete.setOnKeyListener(this.f1594x0);
        searchAutoComplete.setOnFocusChangeListener(new d());
        setIconifiedByDefault(e1VarV.a(com.android.markdown.migration.ProbeResourceOwners.get_h_j_f11281o2(), true));
        int iF = e1VarV.f(com.android.markdown.migration.ProbeResourceOwners.get_h_j_f11246h2(), -1);
        if (iF != -1) {
            setMaxWidth(iF);
        }
        this.f1572b0 = e1VarV.p(com.android.markdown.migration.ProbeResourceOwners.get_h_j_f11271m2());
        this.f1579i0 = e1VarV.p(com.android.markdown.migration.ProbeResourceOwners.get_h_j_f11296r2());
        int iK = e1VarV.k(com.android.markdown.migration.ProbeResourceOwners.get_h_j_f11256j2(), -1);
        if (iK != -1) {
            setImeOptions(iK);
        }
        int iK2 = e1VarV.k(com.android.markdown.migration.ProbeResourceOwners.get_h_j_f11251i2(), -1);
        if (iK2 != -1) {
            setInputType(iK2);
        }
        setFocusable(e1VarV.a(com.android.markdown.migration.ProbeResourceOwners.get_h_j_f11241g2(), true));
        e1VarV.w();
        Intent intent = new Intent("android.speech.action.WEB_SEARCH");
        this.W = intent;
        intent.addFlags(268435456);
        intent.putExtra("android.speech.extra.LANGUAGE_MODEL", "web_search");
        Intent intent2 = new Intent("android.speech.action.RECOGNIZE_SPEECH");
        this.f1571a0 = intent2;
        intent2.addFlags(268435456);
        View viewFindViewById3 = findViewById(searchAutoComplete.getDropDownAnchor());
        this.M = viewFindViewById3;
        if (viewFindViewById3 != null) {
            viewFindViewById3.addOnLayoutChangeListener(new e());
        }
        i0(this.f1575e0);
        e0();
    }
}
