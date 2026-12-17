package l2;

import android.os.Build;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import m9.k;
import m9.t;
import q1.g;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final l9.a f13625a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private g f13626b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private l9.a f13627c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private l9.a f13628d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private l9.a f13629e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private l9.a f13630f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private l9.a f13631g;

    public d(l9.a aVar, g gVar, l9.a aVar2, l9.a aVar3, l9.a aVar4, l9.a aVar5, l9.a aVar6) {
        this.f13625a = aVar;
        this.f13626b = gVar;
        this.f13627c = aVar2;
        this.f13628d = aVar3;
        this.f13629e = aVar4;
        this.f13630f = aVar5;
        this.f13631g = aVar6;
    }

    private final void b(Menu menu, b bVar, l9.a aVar) {
        if (aVar != null && menu.findItem(bVar.f()) == null) {
            a(menu, bVar);
        } else {
            if (aVar != null || menu.findItem(bVar.f()) == null) {
                return;
            }
            menu.removeItem(bVar.f());
        }
    }

    public final void a(Menu menu, b bVar) {
        menu.add(0, bVar.f(), bVar.g(), bVar.i()).setShowAsAction(1);
    }

    public final g c() {
        return this.f13626b;
    }

    public final boolean d(ActionMode actionMode, MenuItem menuItem) {
        t.b(menuItem);
        int itemId = menuItem.getItemId();
        if (itemId == b.Copy.f()) {
            l9.a aVar = this.f13627c;
            if (aVar != null) {
                aVar.b();
            }
        } else if (itemId == b.Paste.f()) {
            l9.a aVar2 = this.f13628d;
            if (aVar2 != null) {
                aVar2.b();
            }
        } else if (itemId == b.Cut.f()) {
            l9.a aVar3 = this.f13629e;
            if (aVar3 != null) {
                aVar3.b();
            }
        } else if (itemId == b.SelectAll.f()) {
            l9.a aVar4 = this.f13630f;
            if (aVar4 != null) {
                aVar4.b();
            }
        } else {
            if (itemId != b.Autofill.f()) {
                return false;
            }
            l9.a aVar5 = this.f13631g;
            if (aVar5 != null) {
                aVar5.b();
            }
        }
        if (actionMode == null) {
            return true;
        }
        actionMode.finish();
        return true;
    }

    public final boolean e(ActionMode actionMode, Menu menu) {
        if (menu == null) {
            throw new IllegalArgumentException("onCreateActionMode requires a non-null menu");
        }
        if (actionMode == null) {
            throw new IllegalArgumentException("onCreateActionMode requires a non-null mode");
        }
        if (this.f13627c != null) {
            a(menu, b.Copy);
        }
        if (this.f13628d != null) {
            a(menu, b.Paste);
        }
        if (this.f13629e != null) {
            a(menu, b.Cut);
        }
        if (this.f13630f != null) {
            a(menu, b.SelectAll);
        }
        if (this.f13631g == null || Build.VERSION.SDK_INT < 26) {
            return true;
        }
        a(menu, b.Autofill);
        return true;
    }

    public final void f() {
        l9.a aVar = this.f13625a;
        if (aVar != null) {
            aVar.b();
        }
    }

    public final boolean g(ActionMode actionMode, Menu menu) {
        if (actionMode == null || menu == null) {
            return false;
        }
        n(menu);
        return true;
    }

    public final void h(l9.a aVar) {
        this.f13631g = aVar;
    }

    public final void i(l9.a aVar) {
        this.f13627c = aVar;
    }

    public final void j(l9.a aVar) {
        this.f13629e = aVar;
    }

    public final void k(l9.a aVar) {
        this.f13628d = aVar;
    }

    public final void l(l9.a aVar) {
        this.f13630f = aVar;
    }

    public final void m(g gVar) {
        this.f13626b = gVar;
    }

    public final void n(Menu menu) {
        b(menu, b.Copy, this.f13627c);
        b(menu, b.Paste, this.f13628d);
        b(menu, b.Cut, this.f13629e);
        b(menu, b.SelectAll, this.f13630f);
        b(menu, b.Autofill, this.f13631g);
    }

    public /* synthetic */ d(l9.a aVar, g gVar, l9.a aVar2, l9.a aVar3, l9.a aVar4, l9.a aVar5, l9.a aVar6, int i10, k kVar) {
        this((i10 & 1) != 0 ? null : aVar, (i10 & 2) != 0 ? g.f16611e.a() : gVar, (i10 & 4) != 0 ? null : aVar2, (i10 & 8) != 0 ? null : aVar3, (i10 & 16) != 0 ? null : aVar4, (i10 & 32) != 0 ? null : aVar5, (i10 & 64) != 0 ? null : aVar6);
    }
}
