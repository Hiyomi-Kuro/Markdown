package g6;

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class s {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public View f10862b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map f10861a = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final ArrayList f10863c = new ArrayList();

    public s(View view) {
        this.f10862b = view;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof s)) {
            return false;
        }
        s sVar = (s) obj;
        return this.f10862b == sVar.f10862b && this.f10861a.equals(sVar.f10861a);
    }

    public int hashCode() {
        return (this.f10862b.hashCode() * 31) + this.f10861a.hashCode();
    }

    public String toString() {
        String str = (("TransitionValues@" + Integer.toHexString(hashCode()) + ":\n") + "    view = " + this.f10862b + "\n") + "    values:";
        for (String str2 : (java.util.Set<String>) this.f10861a.keySet()) {
            str = str + "    " + str2 + ": " + this.f10861a.get(str2) + "\n";
        }
        return str;
    }
}
