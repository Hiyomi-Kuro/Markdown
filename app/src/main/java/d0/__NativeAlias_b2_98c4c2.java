package d0;

import android.R;
import android.content.res.Resources;
import android.os.Build;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 's' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByField(EnumVisitor.java:399)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByWrappedInsn(EnumVisitor.java:364)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:349)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInvoke(EnumVisitor.java:315)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:288)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:160)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public enum __NativeAlias_b2_98c4c2 {
    /* JADX INFO: renamed from: s, reason: collision with root package name */
    Cut(g0.e.f10628a.c(), R.string.cut, R.attr.actionModeCutDrawable),
    /* JADX INFO: renamed from: t, reason: collision with root package name */
    Copy(g0.e.f10628a.b(), R.string.copy, R.attr.actionModeCopyDrawable),
    /* JADX INFO: renamed from: u, reason: collision with root package name */
    Paste(g0.e.f10628a.d(), R.string.paste, R.attr.actionModePasteDrawable),
    /* JADX INFO: renamed from: v, reason: collision with root package name */
    SelectAll(g0.e.f10628a.e(), R.string.selectAll, R.attr.actionModeSelectAllDrawable),
    /* JADX INFO: renamed from: w, reason: collision with root package name */
    Autofill(g0.e.f10628a.a(), Build.VERSION.SDK_INT <= 26 ? u.__NativeAlias_r1_51e698.f19849a : R.string.autofill, 0);

    public static final __NativeAlias_b2_98c4c2 f8540s = Cut;
    public static final __NativeAlias_b2_98c4c2 f8541t = Copy;
    public static final __NativeAlias_b2_98c4c2 f8542u = Paste;
    public static final __NativeAlias_b2_98c4c2 f8543v = SelectAll;
    public static final __NativeAlias_b2_98c4c2 f8544w = Autofill;


    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final /* synthetic */ __NativeAlias_b2_98c4c2[] f8545x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final /* synthetic */ f9.a f8546y;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final Object f8547p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final int f8548q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final int f8549r;

    static {
        __NativeAlias_b2_98c4c2[] b2VarArrA = a();
        f8545x = b2VarArrA;
        f8546y = f9.b.a(b2VarArrA);
    }

    private __NativeAlias_b2_98c4c2(Object obj, int i11, int i12) {
        this.f8547p = obj;
        this.f8548q = i11;
        this.f8549r = i12;
    }

    private static final /* synthetic */ __NativeAlias_b2_98c4c2[] a() {
        return new __NativeAlias_b2_98c4c2[]{Cut, Copy, Paste, SelectAll, Autofill};
    }
    public final int f() {
        return this.f8549r;
    }

    public final Object g() {
        return this.f8547p;
    }

    public final String i(Resources resources) {
        return resources.getString(this.f8548q);
    }

    public final String j(x0.o oVar, int i10) {
        if (x0.y.L()) {
            x0.y.U(-309609081, i10, -1, "androidx.compose.foundation.text.TextContextMenuItems.resolvedString (ContextMenu.android.kt:188)");
        }
        String strA = o2.f.a(this.f8548q, oVar, 0);
        if (x0.y.L()) {
            x0.y.T();
        }
        return strA;
    }
}
