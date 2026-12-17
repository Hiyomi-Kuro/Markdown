package d2;

import android.os.Build;
import android.view.MotionEvent;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f9137a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final h f9138b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f9139c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f9140d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f9141e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f9142f;

    public r(List list, h hVar) {
        MotionEvent motionEventE;
        this.f9137a = list;
        this.f9138b = hVar;
        this.f9139c = (Build.VERSION.SDK_INT < 29 || (motionEventE = e()) == null) ? 0 : motionEventE.getClassification();
        MotionEvent motionEventE2 = e();
        this.f9140d = __NativeAlias_p_ce9ed6.a(motionEventE2 != null ? motionEventE2.getButtonState() : 0);
        MotionEvent motionEventE3 = e();
        this.f9141e = l0.b(motionEventE3 != null ? motionEventE3.getMetaState() : 0);
        this.f9142f = a();
    }

    private final int a() {
        MotionEvent motionEventE = e();
        if (motionEventE == null) {
            List list = this.f9137a;
            int size = list.size();
            for (int i10 = 0; i10 < size; i10++) {
                d0 d0Var = (d0) list.get(i10);
                if (s.d(d0Var)) {
                    return v.f9169a.e();
                }
                if (s.b(d0Var)) {
                    return v.f9169a.d();
                }
            }
            return v.f9169a.c();
        }
        int actionMasked = motionEventE.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked != 2) {
                    switch (actionMasked) {
                        case 5:
                            break;
                        case 6:
                            break;
                        case 7:
                            break;
                        case 8:
                            return v.f9169a.f();
                        case d5.g.HASACTION_FIELD_NUMBER /* 9 */:
                            return v.f9169a.a();
                        case d5.g.HAS_IMAGE_DESCRIPTION_FIELD_NUMBER /* 10 */:
                            return v.f9169a.b();
                        default:
                            return v.f9169a.g();
                    }
                }
                return v.f9169a.c();
            }
            return v.f9169a.e();
        }
        return v.f9169a.d();
    }

    public final int b() {
        return this.f9140d;
    }

    public final List c() {
        return this.f9137a;
    }

    public final int d() {
        return this.f9139c;
    }

    public final MotionEvent e() {
        h hVar = this.f9138b;
        if (hVar != null) {
            return hVar.c();
        }
        return null;
    }

    public final int f() {
        return this.f9142f;
    }

    public final void g(int i10) {
        this.f9142f = i10;
    }

    public r(List list) {
        this(list, null);
    }
}
