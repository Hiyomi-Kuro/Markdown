package w9;

import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
final class z3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final WeakReference f22368a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f22369b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ClassLoader f22370c;

    public z3(ClassLoader classLoader) {
        m9.t.e(classLoader, "classLoader");
        this.f22368a = new WeakReference(classLoader);
        this.f22369b = System.identityHashCode(classLoader);
        this.f22370c = classLoader;
    }

    public final void a(ClassLoader classLoader) {
        this.f22370c = classLoader;
    }

    public boolean equals(Object obj) {
        return (obj instanceof z3) && this.f22368a.get() == ((z3) obj).f22368a.get();
    }

    public int hashCode() {
        return this.f22369b;
    }

    public String toString() {
        String string;
        ClassLoader classLoader = (ClassLoader) this.f22368a.get();
        return (classLoader == null || (string = classLoader.toString()) == null) ? "<null>" : string;
    }
}
