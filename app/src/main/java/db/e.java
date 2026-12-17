package db;

import bb.p;
import bb.q;
import java.util.LinkedList;
import java.util.List;
import m9.t;
import y8.b0;
import z8.u;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class e implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final q f9446a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p f9447b;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f9448a;

        static {
            int[] iArr = new int[p.c.EnumC0109c.values().length];
            try {
                iArr[p.c.EnumC0109c.CLASS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[p.c.EnumC0109c.PACKAGE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[p.c.EnumC0109c.LOCAL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f9448a = iArr;
        }
    }

    public e(q qVar, p pVar) {
        t.e(qVar, "strings");
        t.e(pVar, "qualifiedNames");
        this.f9446a = qVar;
        this.f9447b = pVar;
    }

    private final b0 c(int i10) {
        LinkedList linkedList = new LinkedList();
        LinkedList linkedList2 = new LinkedList();
        boolean z10 = false;
        while (i10 != -1) {
            p.c cVarV = this.f9447b.v(i10);
            String strV = this.f9446a.v(cVarV.z());
            p.c.EnumC0109c enumC0109cX = cVarV.x();
            t.b(enumC0109cX);
            int i11 = a.f9448a[enumC0109cX.ordinal()];
            if (i11 == 1) {
                linkedList2.addFirst(strV);
            } else if (i11 == 2) {
                linkedList.addFirst(strV);
            } else {
                if (i11 != 3) {
                    throw new y8.t();
                }
                linkedList2.addFirst(strV);
                z10 = true;
            }
            i10 = cVarV.y();
        }
        return new b0(linkedList, linkedList2, Boolean.valueOf(z10));
    }

    @Override // db.d
    public String a(int i10) {
        b0 b0VarC = c(i10);
        List list = (List) b0VarC.a();
        String strK0 = u.k0((List) b0VarC.b(), ".", null, null, 0, null, null, 62, null);
        if (list.isEmpty()) {
            return strK0;
        }
        return u.k0(list, "/", null, null, 0, null, null, 62, null) + '/' + strK0;
    }

    @Override // db.d
    public boolean b(int i10) {
        return ((Boolean) c(i10).d()).booleanValue();
    }

    @Override // db.d
    public String getString(int i10) {
        String strV = this.f9446a.v(i10);
        t.d(strV, "getString(...)");
        return strV;
    }
}
