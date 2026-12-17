package androidx.appcompat.view;

import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.view.menu.j;
import androidx.appcompat.view.menu.o;
import java.util.ArrayList;
import p.e1;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class f extends ActionMode {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Context f1286a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final b f1287b;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static class a implements b.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final ActionMode.Callback f1288a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Context f1289b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final ArrayList f1290c = new ArrayList();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final e1 f1291d = new e1();

        public a(Context context, ActionMode.Callback callback) {
            this.f1289b = context;
            this.f1288a = callback;
        }

        private Menu f(Menu menu) {
            Menu menu2 = (Menu) this.f1291d.get(menu);
            if (menu2 != null) {
                return menu2;
            }
            o oVar = new o(this.f1289b, (w3.a) menu);
            this.f1291d.put(menu, oVar);
            return oVar;
        }

        @Override // androidx.appcompat.view.b.a
        public void a(b bVar) {
            this.f1288a.onDestroyActionMode(e(bVar));
        }

        @Override // androidx.appcompat.view.b.a
        public boolean b(b bVar, Menu menu) {
            return this.f1288a.onCreateActionMode(e(bVar), f(menu));
        }

        @Override // androidx.appcompat.view.b.a
        public boolean c(b bVar, Menu menu) {
            return this.f1288a.onPrepareActionMode(e(bVar), f(menu));
        }

        @Override // androidx.appcompat.view.b.a
        public boolean d(b bVar, MenuItem menuItem) {
            return this.f1288a.onActionItemClicked(e(bVar), new j(this.f1289b, (w3.b) menuItem));
        }

        public ActionMode e(b bVar) {
            int size = this.f1290c.size();
            for (int i10 = 0; i10 < size; i10++) {
                f fVar = (f) this.f1290c.get(i10);
                if (fVar != null && fVar.f1287b == bVar) {
                    return fVar;
                }
            }
            f fVar2 = new f(this.f1289b, bVar);
            this.f1290c.add(fVar2);
            return fVar2;
        }
    }

    public f(Context context, b bVar) {
        this.f1286a = context;
        this.f1287b = bVar;
    }

    @Override // android.view.ActionMode
    public void finish() {
        this.f1287b.c();
    }

    @Override // android.view.ActionMode
    public View getCustomView() {
        return this.f1287b.d();
    }

    @Override // android.view.ActionMode
    public Menu getMenu() {
        return new o(this.f1286a, (w3.a) this.f1287b.e());
    }

    @Override // android.view.ActionMode
    public MenuInflater getMenuInflater() {
        return this.f1287b.f();
    }

    @Override // android.view.ActionMode
    public CharSequence getSubtitle() {
        return this.f1287b.g();
    }

    @Override // android.view.ActionMode
    public Object getTag() {
        return this.f1287b.h();
    }

    @Override // android.view.ActionMode
    public CharSequence getTitle() {
        return this.f1287b.i();
    }

    @Override // android.view.ActionMode
    public boolean getTitleOptionalHint() {
        return this.f1287b.j();
    }

    @Override // android.view.ActionMode
    public void invalidate() {
        this.f1287b.k();
    }

    @Override // android.view.ActionMode
    public boolean isTitleOptional() {
        return this.f1287b.l();
    }

    @Override // android.view.ActionMode
    public void setCustomView(View view) {
        this.f1287b.m(view);
    }

    @Override // android.view.ActionMode
    public void setSubtitle(CharSequence charSequence) {
        this.f1287b.o(charSequence);
    }

    @Override // android.view.ActionMode
    public void setTag(Object obj) {
        this.f1287b.p(obj);
    }

    @Override // android.view.ActionMode
    public void setTitle(CharSequence charSequence) {
        this.f1287b.r(charSequence);
    }

    @Override // android.view.ActionMode
    public void setTitleOptionalHint(boolean z10) {
        this.f1287b.s(z10);
    }

    @Override // android.view.ActionMode
    public void setSubtitle(int i10) {
        this.f1287b.n(i10);
    }

    @Override // android.view.ActionMode
    public void setTitle(int i10) {
        this.f1287b.q(i10);
    }
}
