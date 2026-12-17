package za;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class w {
    public static final x a(v vVar, gb.b bVar, db.c cVar) {
        m9.t.e(vVar, "<this>");
        m9.t.e(bVar, "classId");
        m9.t.e(cVar, "metadataVersion");
        v.a aVarA = vVar.a(bVar, cVar);
        if (aVarA != null) {
            return aVarA.a();
        }
        return null;
    }

    public static final x b(v vVar, xa.g gVar, db.c cVar) {
        m9.t.e(vVar, "<this>");
        m9.t.e(gVar, "javaClass");
        m9.t.e(cVar, "metadataVersion");
        v.a aVarC = vVar.c(gVar, cVar);
        if (aVarC != null) {
            return aVarC.a();
        }
        return null;
    }
}
