package androidx.appcompat.view.menu;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.ActionProvider;
import android.view.ContextMenu;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.LinearLayout;



/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class i implements w3.b {
    private View A;
    private f4.b B;
    private MenuItem.OnActionExpandListener C;
    private ContextMenu.ContextMenuInfo E;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f1456a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f1457b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f1458c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f1459d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private CharSequence f1460e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private CharSequence f1461f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Intent f1462g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private char f1463h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private char f1465j;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private Drawable f1467l;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    g f1469n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private r f1470o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private Runnable f1471p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private MenuItem.OnMenuItemClickListener f1472q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private CharSequence f1473r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private CharSequence f1474s;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f1481z;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f1464i = 4096;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f1466k = 4096;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f1468m = 0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private ColorStateList f1475t = null;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private PorterDuff.Mode f1476u = null;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f1477v = false;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f1478w = false;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f1479x = false;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f1480y = 16;
    private boolean D = false;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class a implements f4.b.InterfaceC0172b {
        a() {
        }

        @Override // f4.b.InterfaceC0172b
        public void onActionProviderVisibilityChanged(boolean z10) {
            i iVar = i.this;
            iVar.f1469n.J(iVar);
        }
    }

    i(g gVar, int i10, int i11, int i12, int i13, CharSequence charSequence, int i14) {
        this.f1469n = gVar;
        this.f1456a = i11;
        this.f1457b = i10;
        this.f1458c = i12;
        this.f1459d = i13;
        this.f1460e = charSequence;
        this.f1481z = i14;
    }

    private static void d(StringBuilder sb2, int i10, int i11, String str) {
        if ((i10 & i11) == i11) {
            sb2.append(str);
        }
    }

    private Drawable e(Drawable drawable) {
        if (drawable != null && this.f1479x && (this.f1477v || this.f1478w)) {
            drawable = v3.a.r(drawable).mutate();
            if (this.f1477v) {
                v3.a.o(drawable, this.f1475t);
            }
            if (this.f1478w) {
                v3.a.p(drawable, this.f1476u);
            }
            this.f1479x = false;
        }
        return drawable;
    }

    boolean A() {
        return this.f1469n.H() && g() != 0;
    }

    public boolean B() {
        return (this.f1481z & 4) == 4;
    }

    @Override // w3.b
    public w3.b a(f4.b bVar) {
        f4.b bVar2 = this.B;
        if (bVar2 != null) {
            bVar2.g();
        }
        this.A = null;
        this.B = bVar;
        this.f1469n.K(true);
        f4.b bVar3 = this.B;
        if (bVar3 != null) {
            bVar3.i(new a());
        }
        return this;
    }

    @Override // w3.b
    public f4.b b() {
        return this.B;
    }

    public void c() {
        this.f1469n.I(this);
    }

    @Override // w3.b, android.view.MenuItem
    public boolean collapseActionView() {
        if ((this.f1481z & 8) == 0) {
            return false;
        }
        if (this.A == null) {
            return true;
        }
        MenuItem.OnActionExpandListener onActionExpandListener = this.C;
        if (onActionExpandListener == null || onActionExpandListener.onMenuItemActionCollapse(this)) {
            return this.f1469n.f(this);
        }
        return false;
    }

    @Override // w3.b, android.view.MenuItem
    public boolean expandActionView() {
        if (!j()) {
            return false;
        }
        MenuItem.OnActionExpandListener onActionExpandListener = this.C;
        if (onActionExpandListener == null || onActionExpandListener.onMenuItemActionExpand(this)) {
            return this.f1469n.k(this);
        }
        return false;
    }

    public int f() {
        return this.f1459d;
    }

    char g() {
        return this.f1469n.G() ? this.f1465j : this.f1463h;
    }

    @Override // android.view.MenuItem
    public ActionProvider getActionProvider() {
        throw new UnsupportedOperationException("This is not supported, use MenuItemCompat.getActionProvider()");
    }

    @Override // w3.b, android.view.MenuItem
    public View getActionView() {
        View view = this.A;
        if (view != null) {
            return view;
        }
        f4.b bVar = this.B;
        if (bVar == null) {
            return null;
        }
        View viewC = bVar.c(this);
        this.A = viewC;
        return viewC;
    }

    @Override // w3.b, android.view.MenuItem
    public int getAlphabeticModifiers() {
        return this.f1466k;
    }

    @Override // android.view.MenuItem
    public char getAlphabeticShortcut() {
        return this.f1465j;
    }

    @Override // w3.b, android.view.MenuItem
    public CharSequence getContentDescription() {
        return this.f1473r;
    }

    @Override // android.view.MenuItem
    public int getGroupId() {
        return this.f1457b;
    }

    @Override // android.view.MenuItem
    public Drawable getIcon() {
        Drawable drawable = this.f1467l;
        if (drawable != null) {
            return e(drawable);
        }
        if (this.f1468m == 0) {
            return null;
        }
        Drawable drawableB = migration.probe.alias.__NativeAliasRootI.b(this.f1469n.u(), this.f1468m);
        this.f1468m = 0;
        this.f1467l = drawableB;
        return e(drawableB);
    }

    @Override // w3.b, android.view.MenuItem
    public ColorStateList getIconTintList() {
        return this.f1475t;
    }

    @Override // w3.b, android.view.MenuItem
    public PorterDuff.Mode getIconTintMode() {
        return this.f1476u;
    }

    @Override // android.view.MenuItem
    public Intent getIntent() {
        return this.f1462g;
    }

    @Override // android.view.MenuItem
    public int getItemId() {
        return this.f1456a;
    }

    @Override // android.view.MenuItem
    public ContextMenu.ContextMenuInfo getMenuInfo() {
        return this.E;
    }

    @Override // w3.b, android.view.MenuItem
    public int getNumericModifiers() {
        return this.f1464i;
    }

    @Override // android.view.MenuItem
    public char getNumericShortcut() {
        return this.f1463h;
    }

    @Override // android.view.MenuItem
    public int getOrder() {
        return this.f1458c;
    }

    @Override // android.view.MenuItem
    public SubMenu getSubMenu() {
        return this.f1470o;
    }

    @Override // android.view.MenuItem
    public CharSequence getTitle() {
        return this.f1460e;
    }

    @Override // android.view.MenuItem
    public CharSequence getTitleCondensed() {
        CharSequence charSequence = this.f1461f;
        return charSequence != null ? charSequence : this.f1460e;
    }

    @Override // w3.b, android.view.MenuItem
    public CharSequence getTooltipText() {
        return this.f1474s;
    }

    String h() {
        char cG = g();
        if (cG == 0) {
            return "";
        }
        Resources resources = this.f1469n.u().getResources();
        StringBuilder sb2 = new StringBuilder();
        if (ViewConfiguration.get(this.f1469n.u()).hasPermanentMenuKey()) {
            sb2.append(resources.getString(h.h.f11202k));
        }
        int i10 = this.f1469n.G() ? this.f1466k : this.f1464i;
        d(sb2, i10, Character.MIN_SUPPLEMENTARY_CODE_POINT, resources.getString(h.h.f11198g));
        d(sb2, i10, 4096, resources.getString(h.h.f11194c));
        d(sb2, i10, 2, resources.getString(h.h.f11193b));
        d(sb2, i10, 1, resources.getString(h.h.f11199h));
        d(sb2, i10, 4, resources.getString(h.h.f11201j));
        d(sb2, i10, 8, resources.getString(h.h.f11197f));
        if (cG == '\b') {
            sb2.append(resources.getString(h.h.f11195d));
        } else if (cG == '\n') {
            sb2.append(resources.getString(h.h.f11196e));
        } else if (cG != ' ') {
            sb2.append(cG);
        } else {
            sb2.append(resources.getString(h.h.f11200i));
        }
        return sb2.toString();
    }

    @Override // android.view.MenuItem
    public boolean hasSubMenu() {
        return this.f1470o != null;
    }

    CharSequence i(n.a aVar) {
        return (aVar == null || !aVar.c()) ? getTitle() : getTitleCondensed();
    }

    @Override // w3.b, android.view.MenuItem
    public boolean isActionViewExpanded() {
        return this.D;
    }

    @Override // android.view.MenuItem
    public boolean isCheckable() {
        return (this.f1480y & 1) == 1;
    }

    @Override // android.view.MenuItem
    public boolean isChecked() {
        return (this.f1480y & 2) == 2;
    }

    @Override // android.view.MenuItem
    public boolean isEnabled() {
        return (this.f1480y & 16) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isVisible() {
        f4.b bVar = this.B;
        if (bVar == null || !bVar.f()) {
            return (this.f1480y & 8) == 0;
        }
        return (this.f1480y & 8) == 0 && this.B.b();
    }

    public boolean j() {
        f4.b bVar;
        if ((this.f1481z & 8) != 0) {
            if (this.A == null && (bVar = this.B) != null) {
                this.A = bVar.c(this);
            }
            if (this.A != null) {
                return true;
            }
        }
        return false;
    }

    public boolean k() {
        MenuItem.OnMenuItemClickListener onMenuItemClickListener = this.f1472q;
        if (onMenuItemClickListener != null && onMenuItemClickListener.onMenuItemClick(this)) {
            return true;
        }
        g gVar = this.f1469n;
        if (gVar.h(gVar, this)) {
            return true;
        }
        Runnable runnable = this.f1471p;
        if (runnable != null) {
            runnable.run();
            return true;
        }
        if (this.f1462g != null) {
            try {
                this.f1469n.u().startActivity(this.f1462g);
                return true;
            } catch (ActivityNotFoundException e10) {
                Log.e("MenuItemImpl", "Can't find activity to handle intent; ignoring", e10);
            }
        }
        f4.b bVar = this.B;
        return bVar != null && bVar.d();
    }

    public boolean l() {
        return (this.f1480y & 32) == 32;
    }

    public boolean m() {
        return (this.f1480y & 4) != 0;
    }

    public boolean n() {
        return (this.f1481z & 1) == 1;
    }

    public boolean o() {
        return (this.f1481z & 2) == 2;
    }

    @Override // w3.b, android.view.MenuItem
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public w3.b setActionView(int i10) {
        Context contextU = this.f1469n.u();
        setActionView(LayoutInflater.from(contextU).inflate(i10, (ViewGroup) new LinearLayout(contextU), false));
        return this;
    }

    @Override // w3.b, android.view.MenuItem
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public w3.b setActionView(View view) {
        int i10;
        this.A = view;
        this.B = null;
        if (view != null && view.getId() == -1 && (i10 = this.f1456a) > 0) {
            view.setId(i10);
        }
        this.f1469n.I(this);
        return this;
    }

    public void r(boolean z10) {
        this.D = z10;
        this.f1469n.K(false);
    }

    void s(boolean z10) {
        int i10 = this.f1480y;
        int i11 = (z10 ? 2 : 0) | (i10 & (-3));
        this.f1480y = i11;
        if (i10 != i11) {
            this.f1469n.K(false);
        }
    }

    @Override // android.view.MenuItem
    public MenuItem setActionProvider(ActionProvider actionProvider) {
        throw new UnsupportedOperationException("This is not supported, use MenuItemCompat.setActionProvider()");
    }

    @Override // android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c10) {
        if (this.f1465j == c10) {
            return this;
        }
        this.f1465j = Character.toLowerCase(c10);
        this.f1469n.K(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setCheckable(boolean z10) {
        int i10 = this.f1480y;
        int i11 = (z10 ? 1 : 0) | (i10 & (-2));
        this.f1480y = i11;
        if (i10 != i11) {
            this.f1469n.K(false);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setChecked(boolean z10) {
        if ((this.f1480y & 4) != 0) {
            this.f1469n.T(this);
            return this;
        }
        s(z10);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setEnabled(boolean z10) {
        if (z10) {
            this.f1480y |= 16;
        } else {
            this.f1480y &= -17;
        }
        this.f1469n.K(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(Drawable drawable) {
        this.f1468m = 0;
        this.f1467l = drawable;
        this.f1479x = true;
        this.f1469n.K(false);
        return this;
    }

    @Override // w3.b, android.view.MenuItem
    public MenuItem setIconTintList(ColorStateList colorStateList) {
        this.f1475t = colorStateList;
        this.f1477v = true;
        this.f1479x = true;
        this.f1469n.K(false);
        return this;
    }

    @Override // w3.b, android.view.MenuItem
    public MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.f1476u = mode;
        this.f1478w = true;
        this.f1479x = true;
        this.f1469n.K(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIntent(Intent intent) {
        this.f1462g = intent;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setNumericShortcut(char c10) {
        if (this.f1463h == c10) {
            return this;
        }
        this.f1463h = c10;
        this.f1469n.K(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        this.C = onActionExpandListener;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.f1472q = onMenuItemClickListener;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setShortcut(char c10, char c11) {
        this.f1463h = c10;
        this.f1465j = Character.toLowerCase(c11);
        this.f1469n.K(false);
        return this;
    }

    @Override // w3.b, android.view.MenuItem
    public void setShowAsAction(int i10) {
        int i11 = i10 & 3;
        if (i11 != 0 && i11 != 1 && i11 != 2) {
            throw new IllegalArgumentException("SHOW_AS_ACTION_ALWAYS, SHOW_AS_ACTION_IF_ROOM, and SHOW_AS_ACTION_NEVER are mutually exclusive.");
        }
        this.f1481z = i10;
        this.f1469n.I(this);
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(CharSequence charSequence) {
        this.f1460e = charSequence;
        this.f1469n.K(false);
        r rVar = this.f1470o;
        if (rVar != null) {
            rVar.setHeaderTitle(charSequence);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitleCondensed(CharSequence charSequence) {
        this.f1461f = charSequence;
        this.f1469n.K(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setVisible(boolean z10) {
        if (y(z10)) {
            this.f1469n.J(this);
        }
        return this;
    }

    public void t(boolean z10) {
        this.f1480y = (z10 ? 4 : 0) | (this.f1480y & (-5));
    }

    public String toString() {
        CharSequence charSequence = this.f1460e;
        if (charSequence != null) {
            return charSequence.toString();
        }
        return null;
    }

    public void u(boolean z10) {
        if (z10) {
            this.f1480y |= 32;
        } else {
            this.f1480y &= -33;
        }
    }

    void v(ContextMenu.ContextMenuInfo contextMenuInfo) {
        this.E = contextMenuInfo;
    }

    @Override // w3.b, android.view.MenuItem
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public w3.b setShowAsActionFlags(int i10) {
        setShowAsAction(i10);
        return this;
    }

    public void x(r rVar) {
        this.f1470o = rVar;
        rVar.setHeaderTitle(getTitle());
    }

    boolean y(boolean z10) {
        int i10 = this.f1480y;
        int i11 = (z10 ? 0 : 8) | (i10 & (-9));
        this.f1480y = i11;
        return i10 != i11;
    }

    public boolean z() {
        return this.f1469n.A();
    }

    @Override // android.view.MenuItem
    public w3.b setContentDescription(CharSequence charSequence) {
        this.f1473r = charSequence;
        this.f1469n.K(false);
        return this;
    }

    @Override // android.view.MenuItem
    public w3.b setTooltipText(CharSequence charSequence) {
        this.f1474s = charSequence;
        this.f1469n.K(false);
        return this;
    }

    @Override // w3.b, android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c10, int i10) {
        if (this.f1465j == c10 && this.f1466k == i10) {
            return this;
        }
        this.f1465j = Character.toLowerCase(c10);
        this.f1466k = KeyEvent.normalizeMetaState(i10);
        this.f1469n.K(false);
        return this;
    }

    @Override // w3.b, android.view.MenuItem
    public MenuItem setNumericShortcut(char c10, int i10) {
        if (this.f1463h == c10 && this.f1464i == i10) {
            return this;
        }
        this.f1463h = c10;
        this.f1464i = KeyEvent.normalizeMetaState(i10);
        this.f1469n.K(false);
        return this;
    }

    @Override // w3.b, android.view.MenuItem
    public MenuItem setShortcut(char c10, char c11, int i10, int i11) {
        this.f1463h = c10;
        this.f1464i = KeyEvent.normalizeMetaState(i10);
        this.f1465j = Character.toLowerCase(c11);
        this.f1466k = KeyEvent.normalizeMetaState(i11);
        this.f1469n.K(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(int i10) {
        this.f1467l = null;
        this.f1468m = i10;
        this.f1479x = true;
        this.f1469n.K(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(int i10) {
        return setTitle(this.f1469n.u().getString(i10));
    }
}
