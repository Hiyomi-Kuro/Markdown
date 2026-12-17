package s3;

import android.app.Person;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ShortcutInfo;

import android.net.Uri;
import android.os.Build;
import android.os.PersistableBundle;
import android.os.UserHandle;
import android.text.TextUtils;
import androidx.core.graphics.drawable.IconCompat;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Context f18134a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    String f18135b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    String f18136c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    Intent[] f18137d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    ComponentName f18138e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    CharSequence f18139f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    CharSequence f18140g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    CharSequence f18141h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    IconCompat f18142i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    q3.m[] f18143j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    Set f18144k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    r3.b f18145l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    boolean f18146m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    int f18147n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    PersistableBundle f18148o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    long f18149p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    UserHandle f18150q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    boolean f18151r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    boolean f18152s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    boolean f18153t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    boolean f18154u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    boolean f18155v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    boolean f18156w = true;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    boolean f18157x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    int f18158y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    int f18159z;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static class a {
        static void a(ShortcutInfo.Builder shortcutInfo$Builder, int i10) {
            shortcutInfo$Builder.setExcludedFromSurfaces(i10);
        }
    }

    s() {
    }

    private PersistableBundle a() {
        if (this.f18148o == null) {
            this.f18148o = new PersistableBundle();
        }
        q3.m[] mVarArr = this.f18143j;
        if (mVarArr != null && mVarArr.length > 0) {
            this.f18148o.putInt("extraPersonCount", mVarArr.length);
            int i10 = 0;
            while (i10 < this.f18143j.length) {
                PersistableBundle persistableBundle = this.f18148o;
                StringBuilder sb2 = new StringBuilder();
                sb2.append("extraPerson_");
                int i11 = i10 + 1;
                sb2.append(i11);
                persistableBundle.putPersistableBundle(sb2.toString(), this.f18143j[i10].i());
                i10 = i11;
            }
        }
        r3.b bVar = this.f18145l;
        if (bVar != null) {
            this.f18148o.putString("extraLocusId", bVar.a());
        }
        this.f18148o.putBoolean("extraLongLived", this.f18146m);
        return this.f18148o;
    }

    static r3.b c(ShortcutInfo shortcutInfo) {
        if (Build.VERSION.SDK_INT < 29) {
            return d(shortcutInfo.getExtras());
        }
        if (shortcutInfo.getLocusId() == null) {
            return null;
        }
        return r3.b.d(shortcutInfo.getLocusId());
    }

    private static r3.b d(PersistableBundle persistableBundle) {
        String string;
        if (persistableBundle == null || (string = persistableBundle.getString("extraLocusId")) == null) {
            return null;
        }
        return new r3.b(string);
    }

    static q3.m[] e(PersistableBundle persistableBundle) {
        if (persistableBundle == null || !persistableBundle.containsKey("extraPersonCount")) {
            return null;
        }
        int i10 = persistableBundle.getInt("extraPersonCount");
        q3.m[] mVarArr = new q3.m[i10];
        int i11 = 0;
        while (i11 < i10) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("extraPerson_");
            int i12 = i11 + 1;
            sb2.append(i12);
            mVarArr[i11] = q3.m.a(persistableBundle.getPersistableBundle(sb2.toString()));
            i11 = i12;
        }
        return mVarArr;
    }

    public String b() {
        return this.f18135b;
    }

    public int f() {
        return this.f18147n;
    }

    public boolean g(int i10) {
        return (i10 & this.f18159z) != 0;
    }

    public ShortcutInfo h() {
        j.a();
        ShortcutInfo.Builder intents = s3.b.a(this.f18134a, this.f18135b).setShortLabel(this.f18139f).setIntents(this.f18137d);
        IconCompat iconCompat = this.f18142i;
        if (iconCompat != null) {
            intents.setIcon(iconCompat.m(this.f18134a));
        }
        if (!TextUtils.isEmpty(this.f18140g)) {
            intents.setLongLabel(this.f18140g);
        }
        if (!TextUtils.isEmpty(this.f18141h)) {
            intents.setDisabledMessage(this.f18141h);
        }
        ComponentName componentName = this.f18138e;
        if (componentName != null) {
            intents.setActivity(componentName);
        }
        Set set = this.f18144k;
        if (set != null) {
            intents.setCategories(set);
        }
        intents.setRank(this.f18147n);
        PersistableBundle persistableBundle = this.f18148o;
        if (persistableBundle != null) {
            intents.setExtras(persistableBundle);
        }
        if (Build.VERSION.SDK_INT >= 29) {
            q3.m[] mVarArr = this.f18143j;
            if (mVarArr != null && mVarArr.length > 0) {
                int length = mVarArr.length;
                Person[] personArr = new Person[length];
                for (int i10 = 0; i10 < length; i10++) {
                    personArr[i10] = this.f18143j[i10].h();
                }
                intents.setPersons(personArr);
            }
            r3.b bVar = this.f18145l;
            if (bVar != null) {
                intents.setLocusId(bVar.c());
            }
            intents.setLongLived(this.f18146m);
        } else {
            intents.setExtras(a());
        }
        if (Build.VERSION.SDK_INT >= 33) {
            a.a(intents, this.f18159z);
        }
        return intents.build();
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final s f18160a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f18161b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Set f18162c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Map f18163d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Uri f18164e;

        public b(Context context, String str) {
            s sVar = new s();
            this.f18160a = sVar;
            sVar.f18134a = context;
            sVar.f18135b = str;
        }

        public s a() {
            if (TextUtils.isEmpty(this.f18160a.f18139f)) {
                throw new IllegalArgumentException("Shortcut must have a non-empty label");
            }
            s sVar = this.f18160a;
            Intent[] intentArr = sVar.f18137d;
            if (intentArr == null || intentArr.length == 0) {
                throw new IllegalArgumentException("Shortcut must have an intent");
            }
            if (this.f18161b) {
                if (sVar.f18145l == null) {
                    sVar.f18145l = new r3.b(sVar.f18135b);
                }
                this.f18160a.f18146m = true;
            }
            if (this.f18162c != null) {
                s sVar2 = this.f18160a;
                if (sVar2.f18144k == null) {
                    sVar2.f18144k = new HashSet();
                }
                this.f18160a.f18144k.addAll(this.f18162c);
            }
            if (this.f18163d != null) {
                s sVar3 = this.f18160a;
                if (sVar3.f18148o == null) {
                    sVar3.f18148o = new PersistableBundle();
                }
                for (String str : (java.util.Set<String>) this.f18163d.keySet()) {
                    Map map = (Map) this.f18163d.get(str);
                    this.f18160a.f18148o.putStringArray(str, (String[]) map.keySet().toArray(new String[0]));
                    for (String str2 : (java.util.Set<String>) map.keySet()) {
                        List list = (List) map.get(str2);
                        this.f18160a.f18148o.putStringArray(str + "/" + str2, list == null ? new String[0] : (String[]) list.toArray(new String[0]));
                    }
                }
            }
            if (this.f18164e != null) {
                s sVar4 = this.f18160a;
                if (sVar4.f18148o == null) {
                    sVar4.f18148o = new PersistableBundle();
                }
                this.f18160a.f18148o.putString("extraSliceUri", y3.b.a(this.f18164e));
            }
            return this.f18160a;
        }

        public b b(IconCompat iconCompat) {
            this.f18160a.f18142i = iconCompat;
            return this;
        }

        public b c(Intent intent) {
            return d(new Intent[]{intent});
        }

        public b d(Intent[] intentArr) {
            this.f18160a.f18137d = intentArr;
            return this;
        }

        public b e(CharSequence charSequence) {
            this.f18160a.f18140g = charSequence;
            return this;
        }

        public b f(CharSequence charSequence) {
            this.f18160a.f18139f = charSequence;
            return this;
        }

        public b(Context context, ShortcutInfo shortcutInfo) {
            s sVar = new s();
            this.f18160a = sVar;
            sVar.f18134a = context;
            sVar.f18135b = shortcutInfo.getId();
            sVar.f18136c = shortcutInfo.getPackage();
            Intent[] intents = shortcutInfo.getIntents();
            sVar.f18137d = (Intent[]) Arrays.copyOf(intents, intents.length);
            sVar.f18138e = shortcutInfo.getActivity();
            sVar.f18139f = shortcutInfo.getShortLabel();
            sVar.f18140g = shortcutInfo.getLongLabel();
            sVar.f18141h = shortcutInfo.getDisabledMessage();
            int i10 = Build.VERSION.SDK_INT;
            if (i10 >= 28) {
                sVar.f18158y = shortcutInfo.getDisabledReason();
            } else {
                sVar.f18158y = shortcutInfo.isEnabled() ? 0 : 3;
            }
            sVar.f18144k = shortcutInfo.getCategories();
            sVar.f18143j = s.e(shortcutInfo.getExtras());
            sVar.f18150q = shortcutInfo.getUserHandle();
            sVar.f18149p = shortcutInfo.getLastChangedTimestamp();
            if (i10 >= 30) {
                sVar.f18151r = shortcutInfo.isCached();
            }
            sVar.f18152s = shortcutInfo.isDynamic();
            sVar.f18153t = shortcutInfo.isPinned();
            sVar.f18154u = shortcutInfo.isDeclaredInManifest();
            sVar.f18155v = shortcutInfo.isImmutable();
            sVar.f18156w = shortcutInfo.isEnabled();
            sVar.f18157x = shortcutInfo.hasKeyFieldsOnly();
            sVar.f18145l = s.c(shortcutInfo);
            sVar.f18147n = shortcutInfo.getRank();
            sVar.f18148o = shortcutInfo.getExtras();
        }
    }
}
