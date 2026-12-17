package i0;

import android.R;
import android.app.PendingIntent;
import android.app.RemoteAction;
import android.content.Context;
import android.view.Menu;
import android.view.MenuItem;
import android.view.textclassifier.TextClassification;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class p1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p1 f11774a = new p1();

    private p1() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean d(Context context, TextClassification textClassification, MenuItem menuItem) {
        s0.f11787a.a(context, textClassification);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean g(RemoteAction remoteAction, MenuItem menuItem) {
        s0.f11787a.b(remoteAction.getActionIntent());
        return true;
    }

    public final void c(Menu menu, int i10, final Context context, final TextClassification textClassification) {
        MenuItem menuItemAdd = menu.add(R.id.textAssist, R.id.textAssist, i10, textClassification.getLabel());
        menuItemAdd.setShowAsAction(2);
        menuItemAdd.setIcon(textClassification.getIcon());
        menuItemAdd.setOnMenuItemClickListener(new MenuItem.OnMenuItemClickListener() { // from class: i0.n1
            @Override // android.view.MenuItem.OnMenuItemClickListener
            public final boolean onMenuItemClick(MenuItem menuItem) {
                return p1.d(context, textClassification, menuItem);
            }
        });
    }

    public final void e(Menu menu, int i10, Context context, TextClassification textClassification, int i11) {
        if (i11 < 0) {
            c(menu, i10, context, textClassification);
        } else {
            f(menu, i10, context, i11 == 0, v0.a(textClassification.getActions().get(i11)));
        }
    }

    public final void f(Menu menu, int i10, Context context, boolean z10, final RemoteAction remoteAction) {
        MenuItem menuItemAdd = menu.add(R.id.textAssist, z10 ? R.id.textAssist : 0, i10, remoteAction.getTitle());
        menuItemAdd.setShowAsAction(z10 ? 2 : 0);
        if (z10 || remoteAction.shouldShowIcon()) {
            menuItemAdd.setIcon(remoteAction.getIcon().loadDrawable(context));
        }
        menuItemAdd.setOnMenuItemClickListener(new MenuItem.OnMenuItemClickListener() { // from class: i0.o1
            @Override // android.view.MenuItem.OnMenuItemClickListener
            public final boolean onMenuItemClick(MenuItem menuItem) {
                return p1.g(remoteAction, menuItem);
            }
        });
    }
}
