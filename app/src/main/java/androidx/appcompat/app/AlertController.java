package androidx.appcompat.app;

import android.R;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.TypedArray;
import android.database.Cursor;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStub;
import android.view.Window;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckedTextView;
import android.widget.CursorAdapter;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.SimpleCursorAdapter;
import android.widget.TextView;
import androidx.appcompat.widget.r0;
import androidx.core.widget.NestedScrollView;
import f4.u0;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
class AlertController {
    NestedScrollView A;
    private Drawable C;
    private ImageView D;
    private TextView E;
    private TextView F;
    private View G;
    ListAdapter H;
    private int J;
    private int K;
    int L;
    int M;
    int N;
    int O;
    private boolean P;
    Handler R;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f1029a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final w f1030b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Window f1031c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f1032d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private CharSequence f1033e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private CharSequence f1034f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    ListView f1035g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private View f1036h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f1037i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f1038j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f1039k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f1040l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f1041m;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    Button f1043o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private CharSequence f1044p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    Message f1045q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private Drawable f1046r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    Button f1047s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private CharSequence f1048t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    Message f1049u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private Drawable f1050v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    Button f1051w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private CharSequence f1052x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    Message f1053y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private Drawable f1054z;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f1042n = false;
    private int B = 0;
    int I = -1;
    private int Q = 0;
    private final View.OnClickListener S = new a();

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static class RecycleListView extends ListView {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private final int f1055p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final int f1056q;

        public RecycleListView(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, com.android.markdown.migration.ProbeResourceOwners.get_h_j_f11221c2());
            this.f1056q = typedArrayObtainStyledAttributes.getDimensionPixelOffset(com.android.markdown.migration.ProbeResourceOwners.get_h_j_f11226d2(), -1);
            this.f1055p = typedArrayObtainStyledAttributes.getDimensionPixelOffset(com.android.markdown.migration.ProbeResourceOwners.get_h_j_f11231e2(), -1);
        }

        public void a(boolean z10, boolean z11) {
            if (z11 && z10) {
                return;
            }
            setPadding(getPaddingLeft(), z10 ? getPaddingTop() : this.f1055p, getPaddingRight(), z11 ? getPaddingBottom() : this.f1056q);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Message messageObtain;
            Message message;
            Message message2;
            Message message3;
            AlertController alertController = AlertController.this;
            if (view == alertController.f1043o && (message3 = alertController.f1045q) != null) {
                messageObtain = Message.obtain(message3);
            } else if (view != alertController.f1047s || (message2 = alertController.f1049u) == null) {
                messageObtain = (view != alertController.f1051w || (message = alertController.f1053y) == null) ? null : Message.obtain(message);
            } else {
                messageObtain = Message.obtain(message2);
            }
            if (messageObtain != null) {
                messageObtain.sendToTarget();
            }
            AlertController alertController2 = AlertController.this;
            alertController2.R.obtainMessage(1, alertController2.f1030b).sendToTarget();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class b implements NestedScrollView.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f1058a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ View f1059b;

        b(View view, View view2) {
            this.f1058a = view;
            this.f1059b = view2;
        }

        @Override // androidx.core.widget.NestedScrollView.e
        public void a(NestedScrollView nestedScrollView, int i10, int i11, int i12, int i13) {
            AlertController.f(nestedScrollView, this.f1058a, this.f1059b);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class c implements Runnable {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ View f1061p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ View f1062q;

        c(View view, View view2) {
            this.f1061p = view;
            this.f1062q = view2;
        }

        @Override // java.lang.Runnable
        public void run() {
            AlertController.f(AlertController.this.A, this.f1061p, this.f1062q);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class d implements AbsListView.OnScrollListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f1064a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ View f1065b;

        d(View view, View view2) {
            this.f1064a = view;
            this.f1065b = view2;
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScroll(AbsListView absListView, int i10, int i11, int i12) {
            AlertController.f(absListView, this.f1064a, this.f1065b);
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScrollStateChanged(AbsListView absListView, int i10) {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class e implements Runnable {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ View f1067p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ View f1068q;

        e(View view, View view2) {
            this.f1067p = view;
            this.f1068q = view2;
        }

        @Override // java.lang.Runnable
        public void run() {
            AlertController.f(AlertController.this.f1035g, this.f1067p, this.f1068q);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static class f {
        public int A;
        public int B;
        public int C;
        public int D;
        public boolean[] F;
        public boolean G;
        public boolean H;
        public DialogInterface.OnMultiChoiceClickListener J;
        public Cursor K;
        public String L;
        public String M;
        public AdapterView.OnItemSelectedListener N;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Context f1070a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final LayoutInflater f1071b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Drawable f1073d;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public CharSequence f1075f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public View f1076g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public CharSequence f1077h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public CharSequence f1078i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public Drawable f1079j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public DialogInterface.OnClickListener f1080k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public CharSequence f1081l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public Drawable f1082m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public DialogInterface.OnClickListener f1083n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public CharSequence f1084o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public Drawable f1085p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public DialogInterface.OnClickListener f1086q;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public DialogInterface.OnCancelListener f1088s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public DialogInterface.OnDismissListener f1089t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public DialogInterface.OnKeyListener f1090u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public CharSequence[] f1091v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public ListAdapter f1092w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public DialogInterface.OnClickListener f1093x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public int f1094y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public View f1095z;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f1072c = 0;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f1074e = 0;
        public boolean E = false;
        public int I = -1;
        public boolean O = true;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public boolean f1087r = true;

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        class a extends ArrayAdapter {

            /* JADX INFO: renamed from: p, reason: collision with root package name */
            final /* synthetic */ RecycleListView f1096p;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(Context context, int i10, int i11, CharSequence[] charSequenceArr, RecycleListView recycleListView) {
                super(context, i10, i11, charSequenceArr);
                this.f1096p = recycleListView;
            }

            @Override // android.widget.ArrayAdapter, android.widget.Adapter
            public View getView(int i10, View view, ViewGroup viewGroup) {
                View view2 = super.getView(i10, view, viewGroup);
                boolean[] zArr = f.this.F;
                if (zArr != null && zArr[i10]) {
                    this.f1096p.setItemChecked(i10, true);
                }
                return view2;
            }
        }

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        class b extends CursorAdapter {

            /* JADX INFO: renamed from: p, reason: collision with root package name */
            private final int f1098p;

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            private final int f1099q;

            /* JADX INFO: renamed from: r, reason: collision with root package name */
            final /* synthetic */ RecycleListView f1100r;

            /* JADX INFO: renamed from: s, reason: collision with root package name */
            final /* synthetic */ AlertController f1101s;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(Context context, Cursor cursor, boolean z10, RecycleListView recycleListView, AlertController alertController) {
                super(context, cursor, z10);
                this.f1100r = recycleListView;
                this.f1101s = alertController;
                Cursor cursor2 = getCursor();
                this.f1098p = cursor2.getColumnIndexOrThrow(f.this.L);
                this.f1099q = cursor2.getColumnIndexOrThrow(f.this.M);
            }

            @Override // android.widget.CursorAdapter
            public void bindView(View view, Context context, Cursor cursor) {
                ((CheckedTextView) view.findViewById(android.R.id.text1)).setText(cursor.getString(this.f1098p));
                this.f1100r.setItemChecked(cursor.getPosition(), cursor.getInt(this.f1099q) == 1);
            }

            @Override // android.widget.CursorAdapter
            public View newView(Context context, Cursor cursor, ViewGroup viewGroup) {
                return f.this.f1071b.inflate(this.f1101s.M, viewGroup, false);
            }
        }

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        class c implements AdapterView.OnItemClickListener {

            /* JADX INFO: renamed from: p, reason: collision with root package name */
            final /* synthetic */ AlertController f1103p;

            c(AlertController alertController) {
                this.f1103p = alertController;
            }

            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView adapterView, View view, int i10, long j10) {
                f.this.f1093x.onClick(this.f1103p.f1030b, i10);
                if (f.this.H) {
                    return;
                }
                this.f1103p.f1030b.dismiss();
            }
        }

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        class d implements AdapterView.OnItemClickListener {

            /* JADX INFO: renamed from: p, reason: collision with root package name */
            final /* synthetic */ RecycleListView f1105p;

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            final /* synthetic */ AlertController f1106q;

            d(RecycleListView recycleListView, AlertController alertController) {
                this.f1105p = recycleListView;
                this.f1106q = alertController;
            }

            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView adapterView, View view, int i10, long j10) {
                boolean[] zArr = f.this.F;
                if (zArr != null) {
                    zArr[i10] = this.f1105p.isItemChecked(i10);
                }
                f.this.J.onClick(this.f1106q.f1030b, i10, this.f1105p.isItemChecked(i10));
            }
        }

        public f(Context context) {
            this.f1070a = context;
            this.f1071b = (LayoutInflater) context.getSystemService("layout_inflater");
        }

        private void b(AlertController alertController) {
            f fVar;
            AlertController alertController2;
            ListAdapter hVar;
            RecycleListView recycleListView = (RecycleListView) this.f1071b.inflate(alertController.L, (ViewGroup) null);
            if (!this.G) {
                fVar = this;
                alertController2 = alertController;
                int i10 = fVar.H ? alertController2.N : alertController2.O;
                if (fVar.K != null) {
                    hVar = new SimpleCursorAdapter(fVar.f1070a, i10, fVar.K, new String[]{fVar.L}, new int[]{android.R.id.text1});
                } else {
                    hVar = fVar.f1092w;
                    if (hVar == null) {
                        hVar = new h(fVar.f1070a, i10, android.R.id.text1, fVar.f1091v);
                    }
                }
            } else if (this.K == null) {
                fVar = this;
                hVar = fVar.new a(this.f1070a, alertController.M, android.R.id.text1, this.f1091v, recycleListView);
                recycleListView = recycleListView;
                alertController2 = alertController;
            } else {
                fVar = this;
                alertController2 = alertController;
                hVar = fVar.new b(fVar.f1070a, fVar.K, false, recycleListView, alertController2);
            }
            alertController2.H = hVar;
            alertController2.I = fVar.I;
            if (fVar.f1093x != null) {
                recycleListView.setOnItemClickListener(new c(alertController2));
            } else if (fVar.J != null) {
                recycleListView.setOnItemClickListener(new d(recycleListView, alertController2));
            }
            AdapterView.OnItemSelectedListener onItemSelectedListener = fVar.N;
            if (onItemSelectedListener != null) {
                recycleListView.setOnItemSelectedListener(onItemSelectedListener);
            }
            if (fVar.H) {
                recycleListView.setChoiceMode(1);
            } else if (fVar.G) {
                recycleListView.setChoiceMode(2);
            }
            alertController2.f1035g = recycleListView;
        }

        public void a(AlertController alertController) {
            AlertController alertController2;
            View view = this.f1076g;
            if (view != null) {
                alertController.l(view);
            } else {
                CharSequence charSequence = this.f1075f;
                if (charSequence != null) {
                    alertController.q(charSequence);
                }
                Drawable drawable = this.f1073d;
                if (drawable != null) {
                    alertController.n(drawable);
                }
                int i10 = this.f1072c;
                if (i10 != 0) {
                    alertController.m(i10);
                }
                int i11 = this.f1074e;
                if (i11 != 0) {
                    alertController.m(alertController.c(i11));
                }
            }
            CharSequence charSequence2 = this.f1077h;
            if (charSequence2 != null) {
                alertController.o(charSequence2);
            }
            CharSequence charSequence3 = this.f1078i;
            if (charSequence3 == null && this.f1079j == null) {
                alertController2 = alertController;
            } else {
                alertController.k(-1, charSequence3, this.f1080k, null, this.f1079j);
                alertController2 = alertController;
            }
            CharSequence charSequence4 = this.f1081l;
            if (charSequence4 != null || this.f1082m != null) {
                alertController2.k(-2, charSequence4, this.f1083n, null, this.f1082m);
            }
            CharSequence charSequence5 = this.f1084o;
            if (charSequence5 != null || this.f1085p != null) {
                alertController2.k(-3, charSequence5, this.f1086q, null, this.f1085p);
            }
            if (this.f1091v != null || this.K != null || this.f1092w != null) {
                b(alertController2);
            }
            View view2 = this.f1095z;
            if (view2 != null) {
                if (this.E) {
                    alertController2.t(view2, this.A, this.B, this.C, this.D);
                    return;
                } else {
                    alertController2.s(view2);
                    return;
                }
            }
            int i12 = this.f1094y;
            if (i12 != 0) {
                alertController2.r(i12);
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static final class g extends Handler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private WeakReference f1108a;

        public g(DialogInterface dialogInterface) {
            this.f1108a = new WeakReference(dialogInterface);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int i10 = message.what;
            if (i10 == -3 || i10 == -2 || i10 == -1) {
                ((DialogInterface.OnClickListener) message.obj).onClick((DialogInterface) this.f1108a.get(), message.what);
            } else {
                if (i10 != 1) {
                    return;
                }
                ((DialogInterface) message.obj).dismiss();
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static class h extends ArrayAdapter {
        public h(Context context, int i10, int i11, CharSequence[] charSequenceArr) {
            super(context, i10, i11, charSequenceArr);
        }

        @Override // android.widget.ArrayAdapter, android.widget.Adapter
        public long getItemId(int i10) {
            return i10;
        }

        @Override // android.widget.BaseAdapter, android.widget.Adapter
        public boolean hasStableIds() {
            return true;
        }
    }

    public AlertController(Context context, w wVar, Window window) {
        this.f1029a = context;
        this.f1030b = wVar;
        this.f1031c = window;
        this.R = new g(wVar);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(null, com.android.markdown.migration.ProbeResourceOwners.get_h_j_F(), com.android.markdown.migration.ProbeResourceOwners.get_h_a_f11082k(), 0);
        this.J = typedArrayObtainStyledAttributes.getResourceId(com.android.markdown.migration.ProbeResourceOwners.get_h_j_G(), 0);
        this.K = typedArrayObtainStyledAttributes.getResourceId(com.android.markdown.migration.ProbeResourceOwners.get_h_j_I(), 0);
        this.L = typedArrayObtainStyledAttributes.getResourceId(com.android.markdown.migration.ProbeResourceOwners.get_h_j_K(), 0);
        this.M = typedArrayObtainStyledAttributes.getResourceId(com.android.markdown.migration.ProbeResourceOwners.get_h_j_L(), 0);
        this.N = typedArrayObtainStyledAttributes.getResourceId(com.android.markdown.migration.ProbeResourceOwners.get_h_j_N(), 0);
        this.O = typedArrayObtainStyledAttributes.getResourceId(com.android.markdown.migration.ProbeResourceOwners.get_h_j_J(), 0);
        this.P = typedArrayObtainStyledAttributes.getBoolean(com.android.markdown.migration.ProbeResourceOwners.get_h_j_M(), true);
        this.f1032d = typedArrayObtainStyledAttributes.getDimensionPixelSize(com.android.markdown.migration.ProbeResourceOwners.get_h_j_H(), 0);
        typedArrayObtainStyledAttributes.recycle();
        wVar.k(1);
    }

    static boolean a(View view) {
        if (view.onCheckIsTextEditor()) {
            return true;
        }
        if (!(view instanceof ViewGroup)) {
            return false;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        while (childCount > 0) {
            childCount--;
            if (a(viewGroup.getChildAt(childCount))) {
                return true;
            }
        }
        return false;
    }

    private void b(Button button) {
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) button.getLayoutParams();
        layoutParams.gravity = 1;
        layoutParams.weight = 0.5f;
        button.setLayoutParams(layoutParams);
    }

    static void f(View view, View view2, View view3) {
        if (view2 != null) {
            view2.setVisibility(view.canScrollVertically(-1) ? 0 : 4);
        }
        if (view3 != null) {
            view3.setVisibility(view.canScrollVertically(1) ? 0 : 4);
        }
    }

    private ViewGroup i(View view, View view2) {
        if (view == null) {
            if (view2 instanceof ViewStub) {
                view2 = ((ViewStub) view2).inflate();
            }
            return (ViewGroup) view2;
        }
        if (view2 != null) {
            ViewParent parent = view2.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(view2);
            }
        }
        if (view instanceof ViewStub) {
            view = ((ViewStub) view).inflate();
        }
        return (ViewGroup) view;
    }

    private int j() {
        int i10 = this.K;
        if (i10 == 0) {
            return this.J;
        }
        return this.Q == 1 ? i10 : this.J;
    }

    private void p(ViewGroup viewGroup, View view, int i10, int i11) {
        View viewFindViewById = this.f1031c.findViewById(com.android.markdown.migration.ProbeResourceOwners.get_h_f_f11167v());
        View viewFindViewById2 = this.f1031c.findViewById(com.android.markdown.migration.ProbeResourceOwners.get_h_f_f11166u());
        if (Build.VERSION.SDK_INT >= 23) {
            u0.F0(view, i10, i11);
            if (viewFindViewById != null) {
                viewGroup.removeView(viewFindViewById);
            }
            if (viewFindViewById2 != null) {
                viewGroup.removeView(viewFindViewById2);
                return;
            }
            return;
        }
        if (viewFindViewById != null && (i10 & 1) == 0) {
            viewGroup.removeView(viewFindViewById);
            viewFindViewById = null;
        }
        if (viewFindViewById2 != null && (i10 & 2) == 0) {
            viewGroup.removeView(viewFindViewById2);
            viewFindViewById2 = null;
        }
        if (viewFindViewById == null && viewFindViewById2 == null) {
            return;
        }
        if (this.f1034f != null) {
            this.A.setOnScrollChangeListener(new b(viewFindViewById, viewFindViewById2));
            this.A.post(new c(viewFindViewById, viewFindViewById2));
            return;
        }
        ListView listView = this.f1035g;
        if (listView != null) {
            listView.setOnScrollListener(new d(viewFindViewById, viewFindViewById2));
            this.f1035g.post(new e(viewFindViewById, viewFindViewById2));
            return;
        }
        if (viewFindViewById != null) {
            viewGroup.removeView(viewFindViewById);
        }
        if (viewFindViewById2 != null) {
            viewGroup.removeView(viewFindViewById2);
        }
    }

    private void u(ViewGroup viewGroup) {
        int i10;
        Button button = (Button) viewGroup.findViewById(android.R.id.button1);
        this.f1043o = button;
        button.setOnClickListener(this.S);
        if (TextUtils.isEmpty(this.f1044p) && this.f1046r == null) {
            this.f1043o.setVisibility(8);
            i10 = 0;
        } else {
            this.f1043o.setText(this.f1044p);
            Drawable drawable = this.f1046r;
            if (drawable != null) {
                int i11 = this.f1032d;
                drawable.setBounds(0, 0, i11, i11);
                this.f1043o.setCompoundDrawables(this.f1046r, null, null, null);
            }
            this.f1043o.setVisibility(0);
            i10 = 1;
        }
        Button button2 = (Button) viewGroup.findViewById(android.R.id.button2);
        this.f1047s = button2;
        button2.setOnClickListener(this.S);
        if (TextUtils.isEmpty(this.f1048t) && this.f1050v == null) {
            this.f1047s.setVisibility(8);
        } else {
            this.f1047s.setText(this.f1048t);
            Drawable drawable2 = this.f1050v;
            if (drawable2 != null) {
                int i12 = this.f1032d;
                drawable2.setBounds(0, 0, i12, i12);
                this.f1047s.setCompoundDrawables(this.f1050v, null, null, null);
            }
            this.f1047s.setVisibility(0);
            i10 |= 2;
        }
        Button button3 = (Button) viewGroup.findViewById(android.R.id.button3);
        this.f1051w = button3;
        button3.setOnClickListener(this.S);
        if (TextUtils.isEmpty(this.f1052x) && this.f1054z == null) {
            this.f1051w.setVisibility(8);
        } else {
            this.f1051w.setText(this.f1052x);
            Drawable drawable3 = this.f1054z;
            if (drawable3 != null) {
                int i13 = this.f1032d;
                drawable3.setBounds(0, 0, i13, i13);
                this.f1051w.setCompoundDrawables(this.f1054z, null, null, null);
            }
            this.f1051w.setVisibility(0);
            i10 |= 4;
        }
        if (z(this.f1029a)) {
            if (i10 == 1) {
                b(this.f1043o);
            } else if (i10 == 2) {
                b(this.f1047s);
            } else if (i10 == 4) {
                b(this.f1051w);
            }
        }
        if (i10 != 0) {
            return;
        }
        viewGroup.setVisibility(8);
    }

    private void v(ViewGroup viewGroup) {
        NestedScrollView nestedScrollView = (NestedScrollView) this.f1031c.findViewById(com.android.markdown.migration.ProbeResourceOwners.get_h_f_f11168w());
        this.A = nestedScrollView;
        nestedScrollView.setFocusable(false);
        this.A.setNestedScrollingEnabled(false);
        TextView textView = (TextView) viewGroup.findViewById(android.R.id.message);
        this.F = textView;
        if (textView == null) {
            return;
        }
        CharSequence charSequence = this.f1034f;
        if (charSequence != null) {
            textView.setText(charSequence);
            return;
        }
        textView.setVisibility(8);
        this.A.removeView(this.F);
        if (this.f1035g == null) {
            viewGroup.setVisibility(8);
            return;
        }
        ViewGroup viewGroup2 = (ViewGroup) this.A.getParent();
        int iIndexOfChild = viewGroup2.indexOfChild(this.A);
        viewGroup2.removeViewAt(iIndexOfChild);
        viewGroup2.addView(this.f1035g, iIndexOfChild, new ViewGroup.LayoutParams(-1, -1));
    }

    private void w(ViewGroup viewGroup) {
        View viewInflate = this.f1036h;
        if (viewInflate == null) {
            viewInflate = this.f1037i != 0 ? LayoutInflater.from(this.f1029a).inflate(this.f1037i, viewGroup, false) : null;
        }
        boolean z10 = viewInflate != null;
        if (!z10 || !a(viewInflate)) {
            this.f1031c.setFlags(131072, 131072);
        }
        if (!z10) {
            viewGroup.setVisibility(8);
            return;
        }
        FrameLayout frameLayout = (FrameLayout) this.f1031c.findViewById(com.android.markdown.migration.ProbeResourceOwners.get_h_f_f11159n());
        frameLayout.addView(viewInflate, new ViewGroup.LayoutParams(-1, -1));
        if (this.f1042n) {
            frameLayout.setPadding(this.f1038j, this.f1039k, this.f1040l, this.f1041m);
        }
        if (this.f1035g != null) {
            ((LinearLayout.LayoutParams) ((r0.a) viewGroup.getLayoutParams())).weight = 0.0f;
        }
    }

    private void x(ViewGroup viewGroup) {
        if (this.G != null) {
            viewGroup.addView(this.G, 0, new ViewGroup.LayoutParams(-1, -2));
            this.f1031c.findViewById(com.android.markdown.migration.ProbeResourceOwners.get_h_f_O()).setVisibility(8);
            return;
        }
        this.D = (ImageView) this.f1031c.findViewById(android.R.id.icon);
        if (TextUtils.isEmpty(this.f1033e) || !this.P) {
            this.f1031c.findViewById(com.android.markdown.migration.ProbeResourceOwners.get_h_f_O()).setVisibility(8);
            this.D.setVisibility(8);
            viewGroup.setVisibility(8);
            return;
        }
        TextView textView = (TextView) this.f1031c.findViewById(com.android.markdown.migration.ProbeResourceOwners.get_h_f_f11155j());
        this.E = textView;
        textView.setText(this.f1033e);
        int i10 = this.B;
        if (i10 != 0) {
            this.D.setImageResource(i10);
            return;
        }
        Drawable drawable = this.C;
        if (drawable != null) {
            this.D.setImageDrawable(drawable);
        } else {
            this.E.setPadding(this.D.getPaddingLeft(), this.D.getPaddingTop(), this.D.getPaddingRight(), this.D.getPaddingBottom());
            this.D.setVisibility(8);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void y() {
        View viewFindViewById;
        ListAdapter listAdapter;
        View viewFindViewById2;
        View viewFindViewById3 = this.f1031c.findViewById(com.android.markdown.migration.ProbeResourceOwners.get_h_f_f11165t());
        View viewFindViewById4 = viewFindViewById3.findViewById(com.android.markdown.migration.ProbeResourceOwners.get_h_f_P());
        View viewFindViewById5 = viewFindViewById3.findViewById(com.android.markdown.migration.ProbeResourceOwners.get_h_f_f11158m());
        View viewFindViewById6 = viewFindViewById3.findViewById(com.android.markdown.migration.ProbeResourceOwners.get_h_f_f11156k());
        ViewGroup viewGroup = (ViewGroup) viewFindViewById3.findViewById(com.android.markdown.migration.ProbeResourceOwners.get_h_f_f11160o());
        w(viewGroup);
        View viewFindViewById7 = viewGroup.findViewById(com.android.markdown.migration.ProbeResourceOwners.get_h_f_P());
        View viewFindViewById8 = viewGroup.findViewById(com.android.markdown.migration.ProbeResourceOwners.get_h_f_f11158m());
        View viewFindViewById9 = viewGroup.findViewById(com.android.markdown.migration.ProbeResourceOwners.get_h_f_f11156k());
        ViewGroup viewGroupI = i(viewFindViewById7, viewFindViewById4);
        ViewGroup viewGroupI2 = i(viewFindViewById8, viewFindViewById5);
        ViewGroup viewGroupI3 = i(viewFindViewById9, viewFindViewById6);
        v(viewGroupI2);
        u(viewGroupI3);
        x(viewGroupI);
        boolean z10 = viewGroup.getVisibility() != 8;
        boolean z11 = (viewGroupI != null && viewGroupI.getVisibility() != 8);
        boolean z12 = (viewGroupI3 == null || viewGroupI3.getVisibility() == 8) ? false : true;
        if (!z12 && viewGroupI2 != null && (viewFindViewById2 = viewGroupI2.findViewById(com.android.markdown.migration.ProbeResourceOwners.get_h_f_K())) != null) {
            viewFindViewById2.setVisibility(0);
        }
        if (z11) {
            NestedScrollView nestedScrollView = this.A;
            if (nestedScrollView != null) {
                nestedScrollView.setClipToPadding(true);
            }
            View viewFindViewById10 = (this.f1034f == null && this.f1035g == null) ? null : viewGroupI.findViewById(com.android.markdown.migration.ProbeResourceOwners.get_h_f_N());
            if (viewFindViewById10 != null) {
                viewFindViewById10.setVisibility(0);
            }
        } else if (viewGroupI2 != null && (viewFindViewById = viewGroupI2.findViewById(com.android.markdown.migration.ProbeResourceOwners.get_h_f_L())) != null) {
            viewFindViewById.setVisibility(0);
        }
        ListView listView = this.f1035g;
        if (listView instanceof RecycleListView) {
            ((RecycleListView) listView).a(z11, z12);
        }
        if (!z10) {
            View view = this.f1035g;
            if (view == null) {
                view = this.A;
            }
            if (view != null) {
                p(viewGroupI2, view, (z11 ? 1 : 0) | (z12 ? 2 : 0), 3);
            }
        }
        ListView listView2 = this.f1035g;
        if (listView2 == null || (listAdapter = this.H) == null) {
            return;
        }
        listView2.setAdapter(listAdapter);
        int i10 = this.I;
        if (i10 > -1) {
            listView2.setItemChecked(i10, true);
            listView2.setSelection(i10);
        }
    }

    private static boolean z(Context context) {
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(com.android.markdown.migration.ProbeResourceOwners.get_h_a_f11081j(), typedValue, true);
        return typedValue.data != 0;
    }

    public int c(int i10) {
        TypedValue typedValue = new TypedValue();
        this.f1029a.getTheme().resolveAttribute(i10, typedValue, true);
        return typedValue.resourceId;
    }

    public ListView d() {
        return this.f1035g;
    }

    public void e() {
        this.f1030b.setContentView(j());
        y();
    }

    public boolean g(int i10, KeyEvent keyEvent) {
        NestedScrollView nestedScrollView = this.A;
        return nestedScrollView != null && nestedScrollView.t(keyEvent);
    }

    public boolean h(int i10, KeyEvent keyEvent) {
        NestedScrollView nestedScrollView = this.A;
        return nestedScrollView != null && nestedScrollView.t(keyEvent);
    }

    public void k(int i10, CharSequence charSequence, DialogInterface.OnClickListener onClickListener, Message message, Drawable drawable) {
        if (message == null && onClickListener != null) {
            message = this.R.obtainMessage(i10, onClickListener);
        }
        if (i10 == -3) {
            this.f1052x = charSequence;
            this.f1053y = message;
            this.f1054z = drawable;
        } else if (i10 == -2) {
            this.f1048t = charSequence;
            this.f1049u = message;
            this.f1050v = drawable;
        } else {
            if (i10 != -1) {
                throw new IllegalArgumentException("Button does not exist");
            }
            this.f1044p = charSequence;
            this.f1045q = message;
            this.f1046r = drawable;
        }
    }

    public void l(View view) {
        this.G = view;
    }

    public void m(int i10) {
        this.C = null;
        this.B = i10;
        ImageView imageView = this.D;
        if (imageView != null) {
            if (i10 == 0) {
                imageView.setVisibility(8);
            } else {
                imageView.setVisibility(0);
                this.D.setImageResource(this.B);
            }
        }
    }

    public void n(Drawable drawable) {
        this.C = drawable;
        this.B = 0;
        ImageView imageView = this.D;
        if (imageView != null) {
            if (drawable == null) {
                imageView.setVisibility(8);
            } else {
                imageView.setVisibility(0);
                this.D.setImageDrawable(drawable);
            }
        }
    }

    public void o(CharSequence charSequence) {
        this.f1034f = charSequence;
        TextView textView = this.F;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    public void q(CharSequence charSequence) {
        this.f1033e = charSequence;
        TextView textView = this.E;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    public void r(int i10) {
        this.f1036h = null;
        this.f1037i = i10;
        this.f1042n = false;
    }

    public void s(View view) {
        this.f1036h = view;
        this.f1037i = 0;
        this.f1042n = false;
    }

    public void t(View view, int i10, int i11, int i12, int i13) {
        this.f1036h = view;
        this.f1037i = 0;
        this.f1042n = true;
        this.f1038j = i10;
        this.f1039k = i11;
        this.f1040l = i12;
        this.f1041m = i13;
    }

}
