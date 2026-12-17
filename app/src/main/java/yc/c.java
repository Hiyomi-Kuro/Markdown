package yc;

import java.util.List;
import m9.t;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class c extends i {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final List f24046p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(List list, String str, Throwable th) {
        super(str, th);
        t.e(list, "missingFields");
        this.f24046p = list;
    }

    public final List a() {
        return this.f24046p;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    private static String __r808MissingFieldsMessage(List fields, String serialName) {
        t.e(fields, "missingFields");
        t.e(serialName, "serialName");
        if (fields.size() == 1) {
            return "Field '" + ((String) fields.get(0)) + "' is required for type with serial name '" + serialName + "', but it was missing";
        }
        return "Fields " + fields + " are required for type with serial name '" + serialName + "', but they were missing";
    }

    public c(List list, String str) {
        this(list, __r808MissingFieldsMessage(list, str), null);
    }
}
