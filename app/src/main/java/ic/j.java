package ic;

import java.lang.reflect.Array;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public class j extends AbstractList implements RandomAccess {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f12166p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private Object f12167q;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static class b implements Iterator {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private static final b f12168p = new b();

        private b() {
        }

        public static b b() {
            return f12168p;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return false;
        }

        @Override // java.util.Iterator
        public Object next() {
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new IllegalStateException();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private class c extends d {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final int f12169q;

        public c() {
            super();
            this.f12169q = j.this.modCount;
        }

        @Override // ic.j.d
        protected void b() {
            if (j.this.modCount == this.f12169q) {
                return;
            }
            throw new ConcurrentModificationException("ModCount: " + j.this.modCount + "; expected: " + this.f12169q);
        }

        @Override // ic.j.d
        protected Object c() {
            return j.this.f12167q;
        }

        @Override // java.util.Iterator
        public void remove() {
            b();
            j.this.clear();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static abstract class d implements Iterator {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private boolean f12171p;

        private d() {
        }

        protected abstract void b();

        protected abstract Object c();

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return !this.f12171p;
        }

        @Override // java.util.Iterator
        public final Object next() {
            if (this.f12171p) {
                throw new NoSuchElementException();
            }
            this.f12171p = true;
            b();
            return c();
        }
    }

    private static /* synthetic */ void e(int i10) {
        String str = (i10 == 2 || i10 == 3 || i10 == 5 || i10 == 6 || i10 == 7) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i10 == 2 || i10 == 3 || i10 == 5 || i10 == 6 || i10 == 7) ? 2 : 3];
        switch (i10) {
            case 2:
            case 3:
            case 5:
            case 6:
            case 7:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/utils/SmartList";
                break;
            case 4:
                objArr[0] = "a";
                break;
            default:
                objArr[0] = "elements";
                break;
        }
        if (i10 == 2 || i10 == 3) {
            objArr[1] = "iterator";
        } else if (i10 == 5 || i10 == 6 || i10 == 7) {
            objArr[1] = "toArray";
        } else {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/utils/SmartList";
        }
        switch (i10) {
            case 2:
            case 3:
            case 5:
            case 6:
            case 7:
                break;
            case 4:
                objArr[2] = "toArray";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i10 != 2 && i10 != 3 && i10 != 5 && i10 != 6 && i10 != 7) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(Object obj) {
        int i10 = this.f12166p;
        if (i10 == 0) {
            this.f12167q = obj;
        } else if (i10 == 1) {
            this.f12167q = new Object[]{this.f12167q, obj};
        } else {
            Object[] objArr = (Object[]) this.f12167q;
            int length = objArr.length;
            if (i10 >= length) {
                int i11 = ((length * 3) / 2) + 1;
                int i12 = i10 + 1;
                if (i11 < i12) {
                    i11 = i12;
                }
                Object[] objArr2 = new Object[i11];
                this.f12167q = objArr2;
                System.arraycopy(objArr, 0, objArr2, 0, length);
                objArr = objArr2;
            }
            objArr[this.f12166p] = obj;
        }
        this.f12166p++;
        this.modCount++;
        return true;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        this.f12167q = null;
        this.f12166p = 0;
        this.modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public Object get(int i10) {
        int i11;
        if (i10 >= 0 && i10 < (i11 = this.f12166p)) {
            return i11 == 1 ? this.f12167q : ((Object[]) this.f12167q)[i10];
        }
        throw new IndexOutOfBoundsException("Index: " + i10 + ", Size: " + this.f12166p);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public Iterator iterator() {
        int i10 = this.f12166p;
        if (i10 == 0) {
            b bVarB = b.b();
            if (bVarB == null) {
                e(2);
            }
            return bVarB;
        }
        if (i10 == 1) {
            return new c();
        }
        Iterator it = super.iterator();
        if (it == null) {
            e(3);
        }
        return it;
    }

    @Override // java.util.AbstractList, java.util.List
    public Object remove(int i10) {
        int i11;
        Object obj;
        if (i10 < 0 || i10 >= (i11 = this.f12166p)) {
            throw new IndexOutOfBoundsException("Index: " + i10 + ", Size: " + this.f12166p);
        }
        if (i11 == 1) {
            obj = this.f12167q;
            this.f12167q = null;
        } else {
            Object[] objArr = (Object[]) this.f12167q;
            Object obj2 = objArr[i10];
            if (i11 == 2) {
                this.f12167q = objArr[1 - i10];
            } else {
                int i12 = (i11 - i10) - 1;
                if (i12 > 0) {
                    System.arraycopy(objArr, i10 + 1, objArr, i10, i12);
                }
                objArr[this.f12166p - 1] = null;
            }
            obj = obj2;
        }
        this.f12166p--;
        this.modCount++;
        return obj;
    }

    @Override // java.util.AbstractList, java.util.List
    public Object set(int i10, Object obj) {
        int i11;
        if (i10 < 0 || i10 >= (i11 = this.f12166p)) {
            throw new IndexOutOfBoundsException("Index: " + i10 + ", Size: " + this.f12166p);
        }
        if (i11 == 1) {
            Object obj2 = this.f12167q;
            this.f12167q = obj;
            return obj2;
        }
        Object[] objArr = (Object[]) this.f12167q;
        Object obj3 = objArr[i10];
        objArr[i10] = obj;
        return obj3;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f12166p;
    }

    @Override // java.util.List
    public void sort(Comparator comparator) {
        int i10 = this.f12166p;
        if (i10 >= 2) {
            Arrays.sort((Object[]) this.f12167q, 0, i10, comparator);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public Object[] toArray(Object[] objArr) {
        if (objArr == null) {
            e(4);
        }
        int length = objArr.length;
        int i10 = this.f12166p;
        if (i10 == 1) {
            if (length == 0) {
                Object[] objArr2 = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), 1);
                objArr2[0] = this.f12167q;
                return objArr2;
            }
            objArr[0] = this.f12167q;
        } else {
            if (length < i10) {
                Object[] objArrCopyOf = Arrays.copyOf((Object[]) this.f12167q, i10, objArr.getClass());
                if (objArrCopyOf == null) {
                    e(6);
                }
                return objArrCopyOf;
            }
            if (i10 != 0) {
                System.arraycopy(this.f12167q, 0, objArr, 0, i10);
            }
        }
        int i11 = this.f12166p;
        if (length > i11) {
            objArr[i11] = null;
        }
        return objArr;
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int i10, Object obj) {
        int i11;
        if (i10 >= 0 && i10 <= (i11 = this.f12166p)) {
            if (i11 == 0) {
                this.f12167q = obj;
            } else if (i11 == 1 && i10 == 0) {
                this.f12167q = new Object[]{obj, this.f12167q};
            } else {
                Object[] objArr = new Object[i11 + 1];
                if (i11 == 1) {
                    objArr[0] = this.f12167q;
                } else {
                    Object[] objArr2 = (Object[]) this.f12167q;
                    System.arraycopy(objArr2, 0, objArr, 0, i10);
                    System.arraycopy(objArr2, i10, objArr, i10 + 1, this.f12166p - i10);
                }
                objArr[i10] = obj;
                this.f12167q = objArr;
            }
            this.f12166p++;
            this.modCount++;
            return;
        }
        throw new IndexOutOfBoundsException("Index: " + i10 + ", Size: " + this.f12166p);
    }
}
