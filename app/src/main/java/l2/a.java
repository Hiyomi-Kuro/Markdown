package l2;

import android.graphics.Rect;
import android.view.ActionMode;

import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import q1.g;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class a extends ActionMode.Callback2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d f13613a;

    public a(d dVar) {
        this.f13613a = dVar;
    }


    public boolean onActionItemClicked(ActionMode actionMode, MenuItem menuItem) {
        return this.f13613a.d(actionMode, menuItem);
    }


    public boolean onCreateActionMode(ActionMode actionMode, Menu menu) {
        return this.f13613a.e(actionMode, menu);
    }


    public void onDestroyActionMode(ActionMode actionMode) {
        this.f13613a.f();
    }

    public void onGetContentRect(ActionMode actionMode, View view, Rect rect) {
        g gVarC = this.f13613a.c();
        if (rect != null) {
            rect.set((int) gVarC.h(), (int) gVarC.k(), (int) gVarC.i(), (int) gVarC.e());
        }
    }


    public boolean onPrepareActionMode(ActionMode actionMode, Menu menu) {
        return this.f13613a.g(actionMode, menu);
    }
}
