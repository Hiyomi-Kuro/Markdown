package a3;

import android.os.LocaleList;
import android.util.Log;
import b3.s;
import java.util.ArrayList;
import java.util.Locale;
import m9.t;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class e implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private LocaleList f17a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private i f18b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final s f19c = new s();

    @Override // a3.j
    public i a() {
        LocaleList localeList = LocaleList.getDefault();
        synchronized (this.f19c) {
            i iVar = this.f18b;
            if (iVar != null && localeList == this.f17a) {
                return iVar;
            }
            int size = localeList.size();
            ArrayList arrayList = new ArrayList(size);
            for (int i10 = 0; i10 < size; i10++) {
                arrayList.add(new h(localeList.get(i10)));
            }
            i iVar2 = new i(arrayList);
            this.f17a = localeList;
            this.f18b = iVar2;
            return iVar2;
        }
    }

    @Override // a3.j
    public Locale b(String str) {
        Locale localeForLanguageTag = Locale.forLanguageTag(str);
        if (t.a(localeForLanguageTag.toLanguageTag(), "und")) {
            Log.e(f.a(), "The language tag " + str + " is not well-formed. Locale is resolved to Undetermined. Note that underscore '_' is not a valid subtag delimiter and must be replaced with '-'.");
        }
        return localeForLanguageTag;
    }
}
