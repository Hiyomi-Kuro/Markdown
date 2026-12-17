package androidx.datastore.preferences.protobuf;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class w0 extends c implements RandomAccess {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final w0 f4197s = new w0(new Object[0], 0, false);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private Object[] f4198q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f4199r;

    private w0(Object[] objArr, int i10, boolean z10) {
        super(z10);
        this.f4198q = objArr;
        this.f4199r = i10;
    }

    private static Object[] h(int i10) {
        return new Object[i10];
    }

    public static w0 j() {
        return f4197s;
    }

    private void l(int i10) {
        if (i10 < 0 || i10 >= this.f4199r) {
            throw new IndexOutOfBoundsException(m(i10));
        }
    }

    private String m(int i10) {
        return "Index:" + i10 + ", Size:" + this.f4199r;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(Object obj) {
        e();
        int i10 = this.f4199r;
        Object[] objArr = this.f4198q;
        if (i10 == objArr.length) {
            this.f4198q = Arrays.copyOf(objArr, ((i10 * 3) / 2) + 1);
        }
        Object[] objArr2 = this.f4198q;
        int i11 = this.f4199r;
        this.f4199r = i11 + 1;
        objArr2[i11] = obj;
        this.modCount++;
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public Object get(int i10) {
        l(i10);
        return this.f4198q[i10];
    }

    @Override // androidx.datastore.preferences.protobuf.u.b
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public w0 d(int i10) {
        if (i10 >= this.f4199r) {
            return new w0(Arrays.copyOf(this.f4198q, i10), this.f4199r, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // androidx.datastore.preferences.protobuf.c, java.util.AbstractList, java.util.List
    public Object remove(int i10) {
        e();
        l(i10);
        Object[] objArr = this.f4198q;
        Object obj = objArr[i10];
        int i11 = this.f4199r;
        if (i10 < i11 - 1) {
            System.arraycopy(objArr, i10 + 1, objArr, i10, (i11 - i10) - 1);
        }
        this.f4199r--;
        this.modCount++;
        return obj;
    }

    @Override // java.util.AbstractList, java.util.List
    public Object set(int i10, Object obj) {
        e();
        l(i10);
        Object[] objArr = this.f4198q;
        Object obj2 = objArr[i10];
        objArr[i10] = obj;
        this.modCount++;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f4199r;
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int i10, Object obj) {
        int i11;
        e();
        if (i10 >= 0 && i10 <= (i11 = this.f4199r)) {
            Object[] objArr = this.f4198q;
            if (i11 < objArr.length) {
                System.arraycopy(objArr, i10, objArr, i10 + 1, i11 - i10);
            } else {
                Object[] objArrH = h(((i11 * 3) / 2) + 1);
                System.arraycopy(this.f4198q, 0, objArrH, 0, i10);
                System.arraycopy(this.f4198q, i10, objArrH, i10 + 1, this.f4199r - i10);
                this.f4198q = objArrH;
            }
            this.f4198q[i10] = obj;
            this.f4199r++;
            this.modCount++;
            return;
        }
        throw new IndexOutOfBoundsException(m(i10));
    }
}
