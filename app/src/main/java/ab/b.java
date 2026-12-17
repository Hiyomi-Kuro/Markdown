package ab;

import ca.g1;
import java.security.AccessControlException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import mb.f;
import qa.j0;
import za.x;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public class b implements x.c {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static boolean f884j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final Map f885k;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int[] f886a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f887b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f888c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f889d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String[] f890e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String[] f891f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String[] f892g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private ab.a.EnumC0013a f893h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String[] f894i = null;

    /* JADX INFO: renamed from: ab.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static abstract class AbstractC0015b implements x.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List f895a = new ArrayList();

        private static /* synthetic */ void f(int i10) {
            Object[] objArr = new Object[3];
            if (i10 == 1) {
                objArr[0] = "enumEntryName";
            } else if (i10 == 2) {
                objArr[0] = "classLiteralValue";
            } else if (i10 != 3) {
                objArr[0] = "enumClassId";
            } else {
                objArr[0] = "classId";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$CollectStringArrayAnnotationVisitor";
            if (i10 == 2) {
                objArr[2] = "visitClassLiteral";
            } else if (i10 != 3) {
                objArr[2] = "visitEnum";
            } else {
                objArr[2] = "visitAnnotation";
            }
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        @Override // za.x.b
        public void a() {
            g((String[]) this.f895a.toArray(new String[0]));
        }

        @Override // za.x.b
        public void b(f fVar) {
            if (fVar == null) {
                f(2);
            }
        }

        @Override // za.x.b
        public void c(Object obj) {
            if (obj instanceof String) {
                this.f895a.add((String) obj);
            }
        }

        @Override // za.x.b
        public void d(gb.b bVar, gb.f fVar) {
            if (bVar == null) {
                f(0);
            }
            if (fVar == null) {
                f(1);
            }
        }

        @Override // za.x.b
        public x.a e(gb.b bVar) {
            if (bVar != null) {
                return null;
            }
            f(3);
            return null;
        }

        protected abstract void g(String[] strArr);
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private class c implements x.a {

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        class a extends AbstractC0015b {
            a() {
            }

            private static /* synthetic */ void f(int i10) {
                throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "result", "kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$KotlinMetadataArgumentVisitor$1", "visitEnd"));
            }

            @Override // ab.b.AbstractC0015b
            protected void g(String[] strArr) {
                if (strArr == null) {
                    f(0);
                }
                b.this.f890e = strArr;
            }
        }

        /* JADX INFO: renamed from: ab.b$c$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        class C0016b extends AbstractC0015b {
            C0016b() {
            }

            private static /* synthetic */ void f(int i10) {
                throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "result", "kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$KotlinMetadataArgumentVisitor$2", "visitEnd"));
            }

            @Override // ab.b.AbstractC0015b
            protected void g(String[] strArr) {
                if (strArr == null) {
                    f(0);
                }
                b.this.f891f = strArr;
            }
        }

        private c() {
        }

        private static /* synthetic */ void g(int i10) {
            Object[] objArr = new Object[3];
            if (i10 == 1) {
                objArr[0] = "enumClassId";
            } else if (i10 == 2) {
                objArr[0] = "enumEntryName";
            } else if (i10 != 3) {
                objArr[0] = "classLiteralValue";
            } else {
                objArr[0] = "classId";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$KotlinMetadataArgumentVisitor";
            if (i10 == 1 || i10 == 2) {
                objArr[2] = "visitEnum";
            } else if (i10 != 3) {
                objArr[2] = "visitClassLiteral";
            } else {
                objArr[2] = "visitAnnotation";
            }
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        private x.b h() {
            return new a();
        }

        private x.b i() {
            return new C0016b();
        }

        @Override // za.x.a
        public void a() {
        }

        @Override // za.x.a
        public x.a b(gb.f fVar, gb.b bVar) {
            if (bVar != null) {
                return null;
            }
            g(3);
            return null;
        }

        @Override // za.x.a
        public void c(gb.f fVar, gb.b bVar, gb.f fVar2) {
            if (bVar == null) {
                g(1);
            }
            if (fVar2 == null) {
                g(2);
            }
        }

        @Override // za.x.a
        public void d(gb.f fVar, f fVar2) {
            if (fVar2 == null) {
                g(0);
            }
        }

        @Override // za.x.a
        public x.b e(gb.f fVar) {
            String strF = fVar != null ? fVar.f() : null;
            if ("d1".equals(strF)) {
                return h();
            }
            if ("d2".equals(strF)) {
                return i();
            }
            return null;
        }

        @Override // za.x.a
        public void f(gb.f fVar, Object obj) {
            if (fVar == null) {
                return;
            }
            String strF = fVar.f();
            if ("k".equals(strF)) {
                if (obj instanceof Integer) {
                    b.this.f893h = ab.a.EnumC0013a.g(((Integer) obj).intValue());
                    return;
                }
                return;
            }
            if ("mv".equals(strF)) {
                if (obj instanceof int[]) {
                    b.this.f886a = (int[]) obj;
                    return;
                }
                return;
            }
            if ("xs".equals(strF)) {
                if (obj instanceof String) {
                    String str = (String) obj;
                    if (str.isEmpty()) {
                        return;
                    }
                    b.this.f887b = str;
                    return;
                }
                return;
            }
            if ("xi".equals(strF)) {
                if (obj instanceof Integer) {
                    b.this.f888c = ((Integer) obj).intValue();
                    return;
                }
                return;
            }
            if ("pn".equals(strF) && (obj instanceof String)) {
                String str2 = (String) obj;
                if (str2.isEmpty()) {
                    return;
                }
                b.this.f889d = str2;
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private class d implements x.a {

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        class a extends AbstractC0015b {
            a() {
            }

            private static /* synthetic */ void f(int i10) {
                throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "result", "kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$KotlinSerializedIrArgumentVisitor$1", "visitEnd"));
            }

            @Override // ab.b.AbstractC0015b
            protected void g(String[] strArr) {
                if (strArr == null) {
                    f(0);
                }
                b.this.f894i = strArr;
            }
        }

        private d() {
        }

        private static /* synthetic */ void g(int i10) {
            Object[] objArr = new Object[3];
            if (i10 == 1) {
                objArr[0] = "enumClassId";
            } else if (i10 == 2) {
                objArr[0] = "enumEntryName";
            } else if (i10 != 3) {
                objArr[0] = "classLiteralValue";
            } else {
                objArr[0] = "classId";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$KotlinSerializedIrArgumentVisitor";
            if (i10 == 1 || i10 == 2) {
                objArr[2] = "visitEnum";
            } else if (i10 != 3) {
                objArr[2] = "visitClassLiteral";
            } else {
                objArr[2] = "visitAnnotation";
            }
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        private x.b h() {
            return new a();
        }

        @Override // za.x.a
        public void a() {
        }

        @Override // za.x.a
        public x.a b(gb.f fVar, gb.b bVar) {
            if (bVar != null) {
                return null;
            }
            g(3);
            return null;
        }

        @Override // za.x.a
        public void c(gb.f fVar, gb.b bVar, gb.f fVar2) {
            if (bVar == null) {
                g(1);
            }
            if (fVar2 == null) {
                g(2);
            }
        }

        @Override // za.x.a
        public void d(gb.f fVar, f fVar2) {
            if (fVar2 == null) {
                g(0);
            }
        }

        @Override // za.x.a
        public x.b e(gb.f fVar) {
            if ("b".equals(fVar != null ? fVar.f() : null)) {
                return h();
            }
            return null;
        }

        @Override // za.x.a
        public void f(gb.f fVar, Object obj) {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private class e implements x.a {

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        class a extends AbstractC0015b {
            a() {
            }

            private static /* synthetic */ void f(int i10) {
                throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "data", "kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$OldDeprecatedAnnotationArgumentVisitor$1", "visitEnd"));
            }

            @Override // ab.b.AbstractC0015b
            protected void g(String[] strArr) {
                if (strArr == null) {
                    f(0);
                }
                b.this.f890e = strArr;
            }
        }

        /* JADX INFO: renamed from: ab.b$e$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        class C0017b extends AbstractC0015b {
            C0017b() {
            }

            private static /* synthetic */ void f(int i10) {
                throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "data", "kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$OldDeprecatedAnnotationArgumentVisitor$2", "visitEnd"));
            }

            @Override // ab.b.AbstractC0015b
            protected void g(String[] strArr) {
                if (strArr == null) {
                    f(0);
                }
                b.this.f891f = strArr;
            }
        }

        private e() {
        }

        private static /* synthetic */ void g(int i10) {
            Object[] objArr = new Object[3];
            if (i10 == 1) {
                objArr[0] = "enumClassId";
            } else if (i10 == 2) {
                objArr[0] = "enumEntryName";
            } else if (i10 != 3) {
                objArr[0] = "classLiteralValue";
            } else {
                objArr[0] = "classId";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$OldDeprecatedAnnotationArgumentVisitor";
            if (i10 == 1 || i10 == 2) {
                objArr[2] = "visitEnum";
            } else if (i10 != 3) {
                objArr[2] = "visitClassLiteral";
            } else {
                objArr[2] = "visitAnnotation";
            }
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        private x.b h() {
            return new a();
        }

        private x.b i() {
            return new C0017b();
        }

        @Override // za.x.a
        public void a() {
        }

        @Override // za.x.a
        public x.a b(gb.f fVar, gb.b bVar) {
            if (bVar != null) {
                return null;
            }
            g(3);
            return null;
        }

        @Override // za.x.a
        public void c(gb.f fVar, gb.b bVar, gb.f fVar2) {
            if (bVar == null) {
                g(1);
            }
            if (fVar2 == null) {
                g(2);
            }
        }

        @Override // za.x.a
        public void d(gb.f fVar, f fVar2) {
            if (fVar2 == null) {
                g(0);
            }
        }

        @Override // za.x.a
        public x.b e(gb.f fVar) {
            String strF = fVar != null ? fVar.f() : null;
            if ("data".equals(strF) || "filePartClassNames".equals(strF)) {
                return h();
            }
            if ("strings".equals(strF)) {
                return i();
            }
            return null;
        }

        @Override // za.x.a
        public void f(gb.f fVar, Object obj) {
            if (fVar == null) {
                return;
            }
            String strF = fVar.f();
            if ("version".equals(strF)) {
                if (obj instanceof int[]) {
                    b.this.f886a = (int[]) obj;
                }
            } else if ("multifileClassName".equals(strF)) {
                b.this.f887b = obj instanceof String ? (String) obj : null;
            }
        }
    }

    static {
        try {
            f884j = "true".equals(System.getProperty("kotlin.ignore.old.metadata"));
        } catch (AccessControlException unused) {
            f884j = false;
        }
        HashMap map = new HashMap();
        f885k = map;
        map.put(gb.b.k(new gb.c("kotlin.jvm.internal.KotlinClass")), ab.a.EnumC0013a.CLASS);
        map.put(gb.b.k(new gb.c("kotlin.jvm.internal.KotlinFileFacade")), ab.a.EnumC0013a.FILE_FACADE);
        map.put(gb.b.k(new gb.c("kotlin.jvm.internal.KotlinMultifileClass")), ab.a.EnumC0013a.MULTIFILE_CLASS);
        map.put(gb.b.k(new gb.c("kotlin.jvm.internal.KotlinMultifileClassPart")), ab.a.EnumC0013a.MULTIFILE_CLASS_PART);
        map.put(gb.b.k(new gb.c("kotlin.jvm.internal.KotlinSyntheticClass")), ab.a.EnumC0013a.SYNTHETIC_CLASS);
    }

    private static /* synthetic */ void d(int i10) {
        Object[] objArr = new Object[3];
        if (i10 != 1) {
            objArr[0] = "classId";
        } else {
            objArr[0] = "source";
        }
        objArr[1] = "kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor";
        objArr[2] = "visitAnnotation";
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
    }

    private boolean o() {
        ab.a.EnumC0013a enumC0013a = this.f893h;
        return enumC0013a == ab.a.EnumC0013a.CLASS || enumC0013a == ab.a.EnumC0013a.FILE_FACADE || enumC0013a == ab.a.EnumC0013a.MULTIFILE_CLASS_PART;
    }

    @Override // za.x.c
    public void a() {
    }

    @Override // za.x.c
    public x.a b(gb.b bVar, g1 g1Var) {
        ab.a.EnumC0013a enumC0013a;
        if (bVar == null) {
            d(0);
        }
        if (g1Var == null) {
            d(1);
        }
        gb.c cVarA = bVar.a();
        if (cVarA.equals(j0.f16919a)) {
            return new c();
        }
        if (cVarA.equals(j0.f16938t)) {
            return new d();
        }
        if (f884j || this.f893h != null || (enumC0013a = (ab.a.EnumC0013a) f885k.get(bVar)) == null) {
            return null;
        }
        this.f893h = enumC0013a;
        return new e();
    }

    public ab.a m(db.c cVar) {
        if (this.f893h == null || this.f886a == null) {
            return null;
        }
        db.c cVar2 = new db.c(this.f886a, (this.f888c & 8) != 0);
        if (!cVar2.h(cVar)) {
            this.f892g = this.f890e;
            this.f890e = null;
        } else if (o() && this.f890e == null) {
            return null;
        }
        String[] strArr = this.f894i;
        return new ab.a(this.f893h, cVar2, this.f890e, this.f892g, this.f891f, this.f887b, this.f888c, this.f889d, strArr != null ? fb.a.e(strArr) : null);
    }

    public ab.a n() {
        return m(db.c.f9442i);
    }
}
