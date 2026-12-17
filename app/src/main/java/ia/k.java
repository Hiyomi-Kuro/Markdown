package ia;

import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class k {
    /* JADX WARN: Code duplicated, block: B:11:0x002e  */
    /* JADX WARN: Code duplicated, block: B:13:0x0034 A[RETURN] */
    public static final g a(Annotation[] annotationArr, gb.c cVar) {
        m9.t.e(annotationArr, "<this>");
        m9.t.e(cVar, "fqName");
        Annotation annotation = null;
        for (Annotation annotation2 : annotationArr) {
            if (m9.t.a(f.e(k9.a.b(k9.a.a(annotation2))).a(), cVar)) {
                annotation = annotation2;
                break;
            }
        }
        if (annotation != null) {
            return new g(annotation);
        }
        return null;
    }

    public static final List b(Annotation[] annotationArr) {
        m9.t.e(annotationArr, "<this>");
        ArrayList arrayList = new ArrayList(annotationArr.length);
        for (Annotation annotation : annotationArr) {
            arrayList.add(new g(annotation));
        }
        return arrayList;
    }
}
