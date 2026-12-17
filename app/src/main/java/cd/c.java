package cd;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class c {
    public static final Void a(String str, t9.c cVar) {
        String str2;
        m9.t.e(cVar, "baseClass");
        String str3 = "in the polymorphic scope of '" + cVar.c() + '\'';
        if (str == null) {
            str2 = "Class discriminator was missing and no default serializers were registered " + str3 + '.';
        } else {
            str2 = "Serializer for subclass '" + str + "' is not found " + str3 + ".\nCheck if class with serial name '" + str + "' exists and serializer is registered in a corresponding SerializersModule.\nTo be registered automatically, class '" + str + "' has to be '@Serializable', and the base class '" + cVar.c() + "' has to be sealed and '@Serializable'.";
        }
        throw new yc.i(str2);
    }

    public static final Void b(t9.c cVar, t9.c cVar2) {
        m9.t.e(cVar, "subClass");
        m9.t.e(cVar2, "baseClass");
        String strC = cVar.c();
        if (strC == null) {
            strC = String.valueOf(cVar);
        }
        a(strC, cVar2);
        throw new y8.k();
    }
}
