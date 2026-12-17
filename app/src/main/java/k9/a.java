package k9;

import java.lang.annotation.Annotation;
import m9.h;
import m9.p0;
import m9.t;
import t9.c;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    public static final c a(Annotation annotation) {
        t.e(annotation, "<this>");
        Class<? extends Annotation> clsAnnotationType = annotation.annotationType();
        t.d(clsAnnotationType, "annotationType(...)");
        c cVarE = e(clsAnnotationType);
        t.c(cVarE, "null cannot be cast to non-null type kotlin.reflect.KClass<out T of kotlin.jvm.JvmClassMappingKt.<get-annotationClass>>");
        return cVarE;
    }

    public static final Class b(c cVar) {
        t.e(cVar, "<this>");
        Class clsE = ((h) cVar).e();
        t.c(clsE, "null cannot be cast to non-null type java.lang.Class<T of kotlin.jvm.JvmClassMappingKt.<get-java>>");
        return clsE;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final Class c(c cVar) {
        t.e(cVar, "<this>");
        Class clsE = ((h) cVar).e();
        if (!clsE.isPrimitive()) {
            t.c(clsE, "null cannot be cast to non-null type java.lang.Class<T of kotlin.jvm.JvmClassMappingKt.<get-javaObjectType>>");
            return clsE;
        }
        String name = clsE.getName();
        switch (name.hashCode()) {
            case -1325958191:
                if (name.equals("double")) {
                    clsE = Double.class;
                }
                break;
            case 104431:
                if (name.equals("int")) {
                    clsE = Integer.class;
                }
                break;
            case 3039496:
                if (name.equals("byte")) {
                    clsE = Byte.class;
                }
                break;
            case 3052374:
                if (name.equals("char")) {
                    clsE = Character.class;
                }
                break;
            case 3327612:
                if (name.equals("long")) {
                    clsE = Long.class;
                }
                break;
            case 3625364:
                if (name.equals("void")) {
                    clsE = Void.class;
                }
                break;
            case 64711720:
                if (name.equals("boolean")) {
                    clsE = Boolean.class;
                }
                break;
            case 97526364:
                if (name.equals("float")) {
                    clsE = Float.class;
                }
                break;
            case 109413500:
                if (name.equals("short")) {
                    clsE = Short.class;
                }
                break;
        }
        t.c(clsE, "null cannot be cast to non-null type java.lang.Class<T of kotlin.jvm.JvmClassMappingKt.<get-javaObjectType>>");
        return clsE;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final Class d(c cVar) {
        t.e(cVar, "<this>");
        Class clsE = ((h) cVar).e();
        if (clsE.isPrimitive()) {
            t.c(clsE, "null cannot be cast to non-null type java.lang.Class<T of kotlin.jvm.JvmClassMappingKt.<get-javaPrimitiveType>>");
            return clsE;
        }
        String name = clsE.getName();
        switch (name.hashCode()) {
            case -2056817302:
                if (name.equals("java.lang.Integer")) {
                    return Integer.TYPE;
                }
                return null;
            case -527879800:
                if (name.equals("java.lang.Float")) {
                    return Float.TYPE;
                }
                return null;
            case -515992664:
                if (name.equals("java.lang.Short")) {
                    return Short.TYPE;
                }
                return null;
            case 155276373:
                if (name.equals("java.lang.Character")) {
                    return Character.TYPE;
                }
                return null;
            case 344809556:
                if (name.equals("java.lang.Boolean")) {
                    return Boolean.TYPE;
                }
                return null;
            case 398507100:
                if (name.equals("java.lang.Byte")) {
                    return Byte.TYPE;
                }
                return null;
            case 398795216:
                if (name.equals("java.lang.Long")) {
                    return Long.TYPE;
                }
                return null;
            case 399092968:
                if (name.equals("java.lang.Void")) {
                    return Void.TYPE;
                }
                return null;
            case 761287205:
                if (name.equals("java.lang.Double")) {
                    return Double.TYPE;
                }
                return null;
            default:
                return null;
        }
    }

    public static final c e(Class cls) {
        t.e(cls, "<this>");
        return p0.b(cls);
    }
}
