package androidx.compose.ui.platform;

import android.os.Build;
import android.view.ActionMode;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class u0 implements m4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final View f3119a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ActionMode f3120b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final l2.d f3121c = new l2.d(new a(this), null, null, null, null, null, null, 126, null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private o4 f3122d = o4.Hidden;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class a extends m9.v implements l9.a {
        final u0 owner;

        a(u0 owner) {
            super(0);
            this.owner = owner;
        }

        public final void a() {
            this.owner.f3120b = null;
        }

        @Override // l9.a
        public /* bridge */ /* synthetic */ Object b() {
            a();
            return y8.n0.f23721a;
        }
    }

    public u0(View view) {
        this.f3119a = view;
    }

    @Override // androidx.compose.ui.platform.m4
    public void a() {
        this.f3122d = o4.Hidden;
        ActionMode actionMode = this.f3120b;
        if (actionMode != null) {
            actionMode.finish();
        }
        this.f3120b = null;
    }

    @Override // androidx.compose.ui.platform.m4
    public void b(q1.g gVar, l9.a aVar, l9.a aVar2, l9.a aVar3, l9.a aVar4, l9.a aVar5) {
        this.f3121c.m(gVar);
        this.f3121c.i(aVar);
        this.f3121c.j(aVar3);
        this.f3121c.k(aVar2);
        this.f3121c.l(aVar4);
        this.f3121c.h(aVar5);
        ActionMode actionMode = this.f3120b;
        if (actionMode == null) {
            this.f3122d = o4.Shown;
            this.f3120b = Build.VERSION.SDK_INT >= 23 ? n4.f3014a.a(this.f3119a, new l2.a(this.f3121c), 1) : this.f3119a.startActionMode(new l2.c(this.f3121c));
        } else if (actionMode != null) {
            actionMode.invalidate();
        }
    }

    @Override // androidx.compose.ui.platform.m4
    public o4 c() {
        return this.f3122d;
    }
}
