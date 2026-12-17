package g4;

import android.os.Build;
import android.os.Bundle;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityNodeProvider;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class l0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f10713a;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static class a extends AccessibilityNodeProvider {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final l0 f10714a;

        a(l0 l0Var) {
            this.f10714a = l0Var;
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public AccessibilityNodeInfo createAccessibilityNodeInfo(int i10) {
            k0 k0VarB = this.f10714a.b(i10);
            if (k0VarB == null) {
                return null;
            }
            return k0VarB.Z0();
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public List findAccessibilityNodeInfosByText(String str, int i10) {
            List listC = this.f10714a.c(str, i10);
            if (listC == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            int size = listC.size();
            for (int i11 = 0; i11 < size; i11++) {
                arrayList.add(((k0) listC.get(i11)).Z0());
            }
            return arrayList;
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public AccessibilityNodeInfo findFocus(int i10) {
            k0 k0VarD = this.f10714a.d(i10);
            if (k0VarD == null) {
                return null;
            }
            return k0VarD.Z0();
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public boolean performAction(int i10, int i11, Bundle bundle) {
            return this.f10714a.f(i10, i11, bundle);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static class b extends a {
        b(l0 l0Var) {
            super(l0Var);
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public void addExtraDataToAccessibilityNodeInfo(int i10, AccessibilityNodeInfo accessibilityNodeInfo, String str, Bundle bundle) {
            this.f10714a.a(i10, k0.a1(accessibilityNodeInfo), str, bundle);
        }
    }

    public l0() {
        if (Build.VERSION.SDK_INT >= 26) {
            this.f10713a = new b(this);
        } else {
            this.f10713a = new a(this);
        }
    }

    public void a(int i10, k0 k0Var, String str, Bundle bundle) {
    }

    public k0 b(int i10) {
        return null;
    }

    public List c(String str, int i10) {
        return null;
    }

    public k0 d(int i10) {
        return null;
    }

    public Object e() {
        return this.f10713a;
    }

    public boolean f(int i10, int i11, Bundle bundle) {
        return false;
    }

    public l0(Object obj) {
        this.f10713a = obj;
    }
}
