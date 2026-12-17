package q3;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class p implements Iterable {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final ArrayList f16814p = new ArrayList();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Context f16815q;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public interface a {
        Intent m();
    }

    private p(Context context) {
        this.f16815q = context;
    }

    public static p l(Context context) {
        return new p(context);
    }

    public p e(Intent intent) {
        this.f16814p.add(intent);
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public p h(Activity activity) {
        Intent intentM = activity instanceof a ? ((a) activity).m() : null;
        if (intentM == null) {
            intentM = i.a(activity);
        }
        if (intentM != null) {
            ComponentName component = intentM.getComponent();
            if (component == null) {
                component = intentM.resolveActivity(this.f16815q.getPackageManager());
            }
            j(component);
            e(intentM);
        }
        return this;
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        return this.f16814p.iterator();
    }

    public p j(ComponentName componentName) {
        int size = this.f16814p.size();
        try {
            Intent intentB = i.b(this.f16815q, componentName);
            while (intentB != null) {
                this.f16814p.add(size, intentB);
                intentB = i.b(this.f16815q, intentB.getComponent());
            }
            return this;
        } catch (PackageManager.NameNotFoundException e10) {
            Log.e("TaskStackBuilder", "Bad ComponentName while traversing activity parent metadata");
            throw new IllegalArgumentException(e10);
        }
    }

    public void m() {
        p(null);
    }

    public void p(Bundle bundle) {
        if (this.f16814p.isEmpty()) {
            throw new IllegalStateException("No intents added to TaskStackBuilder; cannot startActivities");
        }
        Intent[] intentArr = (Intent[]) this.f16814p.toArray(new Intent[0]);
        intentArr[0] = new Intent(intentArr[0]).addFlags(268484608);
        if (r3.a.g(this.f16815q, intentArr, bundle)) {
            return;
        }
        Intent intent = new Intent(intentArr[intentArr.length - 1]);
        intent.addFlags(268435456);
        this.f16815q.startActivity(intent);
    }
}
