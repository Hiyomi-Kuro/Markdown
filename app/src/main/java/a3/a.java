package a3;

import android.util.Log;
import java.util.Locale;
import m9.t;
import z8.u;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class a implements j {
    @Override // a3.j
    public i a() {
        return new i(u.e(new h(Locale.getDefault())));
    }

    @Override // a3.j
    public Locale b(String str) {
        Locale localeForLanguageTag = Locale.forLanguageTag(str);
        if (t.a(localeForLanguageTag.toLanguageTag(), "und")) {
            Log.e(f.a(), "The language tag " + str + " is not well-formed. Locale is resolved to Undetermined. Note that underscore '_' is not a valid subtags delimiter and must be replaced with '-'.");
        }
        return localeForLanguageTag;
    }
}
