package androidx.compose.ui.draganddrop;

import android.view.DragEvent;
import android.view.View;
import j2.b1;
import java.util.Iterator;
import k1.n;
import l9.q;
import n1.c;
import n1.d;
import n1.f;
import p.b;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class AndroidDragAndDropManager implements View.OnDragListener, c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final q f2299a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final d f2300b = new d(null, null, 3, null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b f2301c = new b(0, 1, null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final n f2302d = new modifier$1(this);

    public static d c(AndroidDragAndDropManager owner) {
        return owner.f2300b;
    }

    public static final class modifier$1 extends b1 {
        final AndroidDragAndDropManager b;

        modifier$1(AndroidDragAndDropManager owner) {
            this.b = owner;
        }

        @Override
        public d g() {
            return AndroidDragAndDropManager.c(this.b);
        }

        @Override
        public void i(k1.n.c node) {
            k((d) node);
        }

        public void k(d node) {
        }

        @Override
        public boolean equals(Object other) {
            return other == this;
        }

        @Override
        public int hashCode() {
            return AndroidDragAndDropManager.c(this.b).hashCode();
        }
    }

    public AndroidDragAndDropManager(q qVar) {
        this.f2299a = qVar;
    }

    @Override // n1.c
    public boolean a(f fVar) {
        return this.f2301c.contains(fVar);
    }

    @Override // n1.c
    public void b(f fVar) {
        this.f2301c.add(fVar);
    }

    public n d() {
        return this.f2302d;
    }

    @Override // android.view.View.OnDragListener
    public boolean onDrag(View view, DragEvent dragEvent) {
        n1.b bVar = new n1.b(dragEvent);
        switch (dragEvent.getAction()) {
            case 1:
                boolean zE2 = this.f2300b.e2(bVar);
                Iterator<?> it = this.f2301c.iterator();
                while (it.hasNext()) {
                    ((f) it.next()).M0(bVar);
                }
                return zE2;
            case 2:
                this.f2300b.J0(bVar);
                return false;
            case 3:
                return this.f2300b.P0(bVar);
            case 4:
                this.f2300b.M(bVar);
                this.f2301c.clear();
                return false;
            case 5:
                this.f2300b.y0(bVar);
                return false;
            case 6:
                this.f2300b.e0(bVar);
                return false;
            default:
                return false;
        }
    }
}
