package androidx.appcompat.view.menu;

import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.ActionProvider;
import android.view.ContextMenu;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class a implements w3.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f1356a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f1357b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f1358c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private CharSequence f1359d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private CharSequence f1360e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Intent f1361f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private char f1362g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private char f1364i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Drawable f1366k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private Context f1367l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private MenuItem.OnMenuItemClickListener f1368m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private CharSequence f1369n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private CharSequence f1370o;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f1363h = 4096;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f1365j = 4096;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private ColorStateList f1371p = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private PorterDuff.Mode f1372q = null;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f1373r = false;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f1374s = false;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f1375t = 16;

    public a(Context context, int i10, int i11, int i12, int i13, CharSequence charSequence) {
        this.f1367l = context;
        this.f1356a = i11;
        this.f1357b = i10;
        this.f1358c = i13;
        this.f1359d = charSequence;
    }

    private void c() {
        Drawable drawable = this.f1366k;
        if (drawable != null) {
            if (this.f1373r || this.f1374s) {
                Drawable drawableR = v3.a.r(drawable);
                this.f1366k = drawableR;
                Drawable drawableMutate = drawableR.mutate();
                this.f1366k = drawableMutate;
                if (this.f1373r) {
                    v3.a.o(drawableMutate, this.f1371p);
                }
                if (this.f1374s) {
                    v3.a.p(this.f1366k, this.f1372q);
                }
            }
        }
    }

    @Override // w3.b
    public w3.b a(f4.b bVar) {
        throw new UnsupportedOperationException();
    }

    @Override // w3.b
    public f4.b b() {
        return null;
    }

    @Override // w3.b, android.view.MenuItem
    public boolean collapseActionView() {
        return false;
    }

    @Override // w3.b, android.view.MenuItem
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public w3.b setActionView(int i10) {
        throw new UnsupportedOperationException();
    }

    @Override // w3.b, android.view.MenuItem
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public w3.b setActionView(View view) {
        throw new UnsupportedOperationException();
    }

    @Override // w3.b, android.view.MenuItem
    public boolean expandActionView() {
        return false;
    }

    @Override // w3.b, android.view.MenuItem
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public w3.b setShowAsActionFlags(int i10) {
        setShowAsAction(i10);
        return this;
    }

    @Override // android.view.MenuItem
    public ActionProvider getActionProvider() {
        throw new UnsupportedOperationException();
    }

    @Override // w3.b, android.view.MenuItem
    public View getActionView() {
        return null;
    }

    @Override // w3.b, android.view.MenuItem
    public int getAlphabeticModifiers() {
        return this.f1365j;
    }

    @Override // android.view.MenuItem
    public char getAlphabeticShortcut() {
        return this.f1364i;
    }

    @Override // w3.b, android.view.MenuItem
    public CharSequence getContentDescription() {
        return this.f1369n;
    }

    @Override // android.view.MenuItem
    public int getGroupId() {
        return this.f1357b;
    }

    @Override // android.view.MenuItem
    public Drawable getIcon() {
        return this.f1366k;
    }

    @Override // w3.b, android.view.MenuItem
    public ColorStateList getIconTintList() {
        return this.f1371p;
    }

    @Override // w3.b, android.view.MenuItem
    public PorterDuff.Mode getIconTintMode() {
        return this.f1372q;
    }

    @Override // android.view.MenuItem
    public Intent getIntent() {
        return this.f1361f;
    }

    @Override // android.view.MenuItem
    public int getItemId() {
        return this.f1356a;
    }

    @Override // android.view.MenuItem
    public ContextMenu.ContextMenuInfo getMenuInfo() {
        return null;
    }

    @Override // w3.b, android.view.MenuItem
    public int getNumericModifiers() {
        return this.f1363h;
    }

    @Override // android.view.MenuItem
    public char getNumericShortcut() {
        return this.f1362g;
    }

    @Override // android.view.MenuItem
    public int getOrder() {
        return this.f1358c;
    }

    @Override // android.view.MenuItem
    public SubMenu getSubMenu() {
        return null;
    }

    @Override // android.view.MenuItem
    public CharSequence getTitle() {
        return this.f1359d;
    }

    @Override // android.view.MenuItem
    public CharSequence getTitleCondensed() {
        CharSequence charSequence = this.f1360e;
        return charSequence != null ? charSequence : this.f1359d;
    }

    @Override // w3.b, android.view.MenuItem
    public CharSequence getTooltipText() {
        return this.f1370o;
    }

    @Override // android.view.MenuItem
    public boolean hasSubMenu() {
        return false;
    }

    @Override // w3.b, android.view.MenuItem
    public boolean isActionViewExpanded() {
        return false;
    }

    @Override // android.view.MenuItem
    public boolean isCheckable() {
        return (this.f1375t & 1) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isChecked() {
        return (this.f1375t & 2) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isEnabled() {
        return (this.f1375t & 16) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isVisible() {
        return (this.f1375t & 8) == 0;
    }

    @Override // android.view.MenuItem
    public MenuItem setActionProvider(ActionProvider actionProvider) {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c10) {
        this.f1364i = Character.toLowerCase(c10);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setCheckable(boolean z10) {
        this.f1375t = (z10 ? 1 : 0) | (this.f1375t & (-2));
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setChecked(boolean z10) {
        this.f1375t = (z10 ? 2 : 0) | (this.f1375t & (-3));
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setEnabled(boolean z10) {
        this.f1375t = (z10 ? 16 : 0) | (this.f1375t & (-17));
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(Drawable drawable) {
        this.f1366k = drawable;
        c();
        return this;
    }

    @Override // w3.b, android.view.MenuItem
    public MenuItem setIconTintList(ColorStateList colorStateList) {
        this.f1371p = colorStateList;
        this.f1373r = true;
        c();
        return this;
    }

    @Override // w3.b, android.view.MenuItem
    public MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.f1372q = mode;
        this.f1374s = true;
        c();
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIntent(Intent intent) {
        this.f1361f = intent;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setNumericShortcut(char c10) {
        this.f1362g = c10;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.f1368m = onMenuItemClickListener;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setShortcut(char c10, char c11) {
        this.f1362g = c10;
        this.f1364i = Character.toLowerCase(c11);
        return this;
    }

    @Override // w3.b, android.view.MenuItem
    public void setShowAsAction(int i10) {
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(CharSequence charSequence) {
        this.f1359d = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitleCondensed(CharSequence charSequence) {
        this.f1360e = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setVisible(boolean z10) {
        this.f1375t = (this.f1375t & 8) | (z10 ? 0 : 8);
        return this;
    }

    @Override // w3.b, android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c10, int i10) {
        this.f1364i = Character.toLowerCase(c10);
        this.f1365j = KeyEvent.normalizeMetaState(i10);
        return this;
    }

    @Override // android.view.MenuItem
    public w3.b setContentDescription(CharSequence charSequence) {
        this.f1369n = charSequence;
        return this;
    }

    @Override // w3.b, android.view.MenuItem
    public MenuItem setNumericShortcut(char c10, int i10) {
        this.f1362g = c10;
        this.f1363h = KeyEvent.normalizeMetaState(i10);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(int i10) {
        this.f1359d = this.f1367l.getResources().getString(i10);
        return this;
    }

    @Override // android.view.MenuItem
    public w3.b setTooltipText(CharSequence charSequence) {
        this.f1370o = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(int i10) {
        this.f1366k = r3.a.d(this.f1367l, i10);
        c();
        return this;
    }

    @Override // w3.b, android.view.MenuItem
    public MenuItem setShortcut(char c10, char c11, int i10, int i11) {
        this.f1362g = c10;
        this.f1363h = KeyEvent.normalizeMetaState(i10);
        this.f1364i = Character.toLowerCase(c11);
        this.f1365j = KeyEvent.normalizeMetaState(i11);
        return this;
    }
}
