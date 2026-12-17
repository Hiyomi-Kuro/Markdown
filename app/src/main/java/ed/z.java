package ed;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class z {
    public static final v a(Number number, String str, String str2) {
        m9.t.e(number, "value");
        m9.t.e(str, "key");
        m9.t.e(str2, "output");
        return d(-1, k(number, str, str2));
    }

    public static final x b(Number number, String str) {
        m9.t.e(number, "value");
        m9.t.e(str, "output");
        return new x("Unexpected special floating-point value " + number + ". By default, non-finite floating point values are prohibited because they do not conform JSON specification. It is possible to deserialize them using 'JsonBuilder.allowSpecialFloatingPointValues = true'\nCurrent output: " + ((Object) i(str, 0, 1, null)));
    }

    public static final x c(ad.f fVar) {
        m9.t.e(fVar, "keyDescriptor");
        return new x("Value of type '" + fVar.n() + "' can't be used in JSON as a key in the map. It should have either primitive or enum kind, but its kind is '" + fVar.k() + "'.\nUse 'allowStructuredMapKeys = true' in 'Json {}' builder to convert such maps to [key1, value1, key2, value2,...] arrays.");
    }

    public static final v d(int i10, String str) {
        m9.t.e(str, "message");
        if (i10 >= 0) {
            str = "Unexpected JSON token at offset " + i10 + ": " + str;
        }
        return new v(str);
    }

    public static final v e(int i10, String str, CharSequence charSequence) {
        m9.t.e(str, "message");
        m9.t.e(charSequence, "input");
        return d(i10, str + "\nJSON input: " + ((Object) h(charSequence, i10)));
    }

    public static final Void f(a aVar, String str) {
        m9.t.e(aVar, "<this>");
        m9.t.e(str, "entity");
        aVar.y("Trailing comma before the end of JSON " + str, aVar.f9800a - 1, "Trailing commas are non-complaint JSON and not allowed by default. Use 'allowTrailingComma = true' in 'Json {}' builder to support them.");
        throw new y8.k();
    }

    public static /* synthetic */ Void g(a aVar, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = "object";
        }
        return f(aVar, str);
    }

    public static final CharSequence h(CharSequence charSequence, int i10) {
        m9.t.e(charSequence, "<this>");
        if (charSequence.length() >= 200) {
            if (i10 != -1) {
                int i11 = i10 - 30;
                int i12 = i10 + 30;
                return (i11 <= 0 ? "" : ".....") + charSequence.subSequence(s9.g.e(i11, 0), s9.g.h(i12, charSequence.length())).toString() + (i12 >= charSequence.length() ? "" : ".....");
            }
            int length = charSequence.length() - 60;
            if (length > 0) {
                return "....." + charSequence.subSequence(length, charSequence.length()).toString();
            }
        }
        return charSequence;
    }

    public static /* synthetic */ CharSequence i(CharSequence charSequence, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = -1;
        }
        return h(charSequence, i10);
    }

    public static final Void j(a aVar, Number number) {
        m9.t.e(aVar, "<this>");
        m9.t.e(number, "result");
        a.z(aVar, "Unexpected special floating-point value " + number + ". By default, non-finite floating point values are prohibited because they do not conform JSON specification", 0, "It is possible to deserialize them using 'JsonBuilder.allowSpecialFloatingPointValues = true'", 2, null);
        throw new y8.k();
    }

    private static final String k(Number number, String str, String str2) {
        return "Unexpected special floating-point value " + number + " with key " + str + ". By default, non-finite floating point values are prohibited because they do not conform JSON specification. It is possible to deserialize them using 'JsonBuilder.allowSpecialFloatingPointValues = true'\nCurrent output: " + ((Object) i(str2, 0, 1, null));
    }
}
