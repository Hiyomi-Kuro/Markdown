package androidx.appcompat.view.menu;

import android.content.DialogInterface;
import android.os.IBinder;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
class __NativeAlias_h_9e8cfb implements DialogInterface.OnKeyListener, DialogInterface.OnClickListener, DialogInterface.OnDismissListener, m.a {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private g f1452p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private androidx.appcompat.app.b f1453q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    e f1454r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private m.a f1455s;

    public __NativeAlias_h_9e8cfb(g gVar) {
        this.f1452p = gVar;
    }

    public void a() {
        androidx.appcompat.app.b bVar = this.f1453q;
        if (bVar != null) {
            bVar.dismiss();
        }
    }

    public void b(IBinder iBinder) {
        g gVar = this.f1452p;
        androidx.appcompat.app.b.a aVar = new androidx.appcompat.app.b.a(gVar.u());
        e eVar = new e(aVar.b(), h.g.f11181j);
        this.f1454r = eVar;
        eVar.h(this);
        this.f1452p.b(this.f1454r);
        aVar.c(this.f1454r.a(), this);
        View viewY = gVar.y();
        if (viewY != null) {
            aVar.d(viewY);
        } else {
            aVar.e(gVar.w()).h(gVar.x());
        }
        aVar.f(this);
        androidx.appcompat.app.b bVarA = aVar.a();
        this.f1453q = bVarA;
        bVarA.setOnDismissListener(this);
        WindowManager.LayoutParams attributes = this.f1453q.getWindow().getAttributes();
        attributes.type = 1003;
        if (iBinder != null) {
            attributes.token = iBinder;
        }
        attributes.flags |= 131072;
        this.f1453q.show();
    }

    @Override // androidx.appcompat.view.menu.m.a
    public void c(g gVar, boolean z10) {
        if (z10 || gVar == this.f1452p) {
            a();
        }
        m.a aVar = this.f1455s;
        if (aVar != null) {
            aVar.c(gVar, z10);
        }
    }

    @Override // androidx.appcompat.view.menu.m.a
    public boolean d(g gVar) {
        m.a aVar = this.f1455s;
        if (aVar != null) {
            return aVar.d(gVar);
        }
        return false;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i10) {
        this.f1452p.L((i) this.f1454r.a().getItem(i10), 0);
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        this.f1454r.c(this.f1452p, true);
    }

    @Override // android.content.DialogInterface.OnKeyListener
    public boolean onKey(DialogInterface dialogInterface, int i10, KeyEvent keyEvent) {
        Window window;
        View decorView;
        KeyEvent.DispatcherState keyDispatcherState;
        View decorView2;
        KeyEvent.DispatcherState keyDispatcherState2;
        if (i10 == 82 || i10 == 4) {
            if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                Window window2 = this.f1453q.getWindow();
                if (window2 != null && (decorView2 = window2.getDecorView()) != null && (keyDispatcherState2 = decorView2.getKeyDispatcherState()) != null) {
                    keyDispatcherState2.startTracking(keyEvent, this);
                    return true;
                }
            } else if (keyEvent.getAction() == 1 && !keyEvent.isCanceled() && (window = this.f1453q.getWindow()) != null && (decorView = window.getDecorView()) != null && (keyDispatcherState = decorView.getKeyDispatcherState()) != null && keyDispatcherState.isTracking(keyEvent)) {
                this.f1452p.e(true);
                dialogInterface.dismiss();
                return true;
            }
        }
        return this.f1452p.performShortcut(i10, keyEvent, 0);
    }
}
