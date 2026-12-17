package androidx.appcompat.view.menu;

import android.content.Context;
import android.view.MenuItem;
import android.view.SubMenu;
import p.e1;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Context f1386a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private e1 f1387b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private e1 f1388c;

    c(Context context) {
        this.f1386a = context;
    }

    final MenuItem c(MenuItem menuItem) {
        if (!(menuItem instanceof w3.b)) {
            return menuItem;
        }
        w3.b bVar = (w3.b) menuItem;
        if (this.f1387b == null) {
            this.f1387b = new e1();
        }
        MenuItem menuItem2 = (MenuItem) this.f1387b.get(bVar);
        if (menuItem2 != null) {
            return menuItem2;
        }
        j jVar = new j(this.f1386a, bVar);
        this.f1387b.put(bVar, jVar);
        return jVar;
    }

    final SubMenu d(SubMenu subMenu) {
        return subMenu;
    }

    final void e() {
        e1 e1Var = this.f1387b;
        if (e1Var != null) {
            e1Var.clear();
        }
        e1 e1Var2 = this.f1388c;
        if (e1Var2 != null) {
            e1Var2.clear();
        }
    }

    final void f(int i10) {
        if (this.f1387b == null) {
            return;
        }
        int i11 = 0;
        while (i11 < this.f1387b.size()) {
            if (((w3.b) this.f1387b.f(i11)).getGroupId() == i10) {
                this.f1387b.h(i11);
                i11--;
            }
            i11++;
        }
    }

    final void g(int i10) {
        if (this.f1387b == null) {
            return;
        }
        for (int i11 = 0; i11 < this.f1387b.size(); i11++) {
            if (((w3.b) this.f1387b.f(i11)).getItemId() == i10) {
                this.f1387b.h(i11);
                return;
            }
        }
    }
}
