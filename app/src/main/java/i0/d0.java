package i0;

import android.graphics.Rect;
import android.view.ActionMode;

import android.view.Menu;
import android.view.MenuItem;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class d0 extends ActionMode.Callback2 implements ActionMode.Callback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final l0 f11696a;

    public d0(l0 l0Var) {
        this.f11696a = l0Var;
    }

    @Override // android.view.ActionMode.Callback
    public boolean onActionItemClicked(ActionMode actionMode, MenuItem menuItem) {
        return this.f11696a.onActionItemClicked(actionMode, menuItem);
    }

    @Override // android.view.ActionMode.Callback
    public boolean onCreateActionMode(ActionMode actionMode, Menu menu) {
        return this.f11696a.onCreateActionMode(actionMode, menu);
    }

    @Override // android.view.ActionMode.Callback
    public void onDestroyActionMode(ActionMode actionMode) {
        this.f11696a.onDestroyActionMode(actionMode);
    }

    public void onGetContentRect(ActionMode actionMode, View view, Rect rect) {
        q1.g gVarA = this.f11696a.a(actionMode, view);
        rect.set(Math.round(gVarA.h()), Math.round(gVarA.k()), Math.round(gVarA.i()), Math.round(gVarA.e()));
    }

    @Override // android.view.ActionMode.Callback
    public boolean onPrepareActionMode(ActionMode actionMode, Menu menu) {
        return this.f11696a.onPrepareActionMode(actionMode, menu);
    }
}
