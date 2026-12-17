package androidx.fragment.app;

import android.util.Log;
import java.io.PrintWriter;
import java.util.ArrayList;
import kotlin.uuid.Uuid;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class a extends x implements androidx.fragment.app.q.l {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    final androidx.fragment.app.q f4314t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    boolean f4315u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    int f4316v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    boolean f4317w;

    a(androidx.fragment.app.q qVar) {
        super(qVar.q0(), qVar.s0() != null ? qVar.s0().j().getClassLoader() : null);
        this.f4316v = -1;
        this.f4317w = false;
        this.f4314t = qVar;
    }

    @Override // androidx.fragment.app.q.l
    public boolean a(ArrayList arrayList, ArrayList arrayList2) {
        if (androidx.fragment.app.q.F0(2)) {
            Log.v("FragmentManager", "Run: " + this);
        }
        arrayList.add(this);
        arrayList2.add(Boolean.FALSE);
        if (!this.f4591i) {
            return true;
        }
        this.f4314t.g(this);
        return true;
    }

    @Override // androidx.fragment.app.x
    public int e() {
        return p(false);
    }

    @Override // androidx.fragment.app.x
    public int f() {
        return p(true);
    }

    @Override // androidx.fragment.app.x
    public void g() {
        i();
        this.f4314t.Z(this, false);
    }

    @Override // androidx.fragment.app.x
    public void h() {
        i();
        this.f4314t.Z(this, true);
    }

    @Override // androidx.fragment.app.x
    void j(int i10, androidx.fragment.app.i iVar, String str, int i11) {
        super.j(i10, iVar, str, i11);
        iVar.I = this.f4314t;
    }

    @Override // androidx.fragment.app.x
    public x k(androidx.fragment.app.i iVar) {
        androidx.fragment.app.q qVar = iVar.I;
        if (qVar == null || qVar == this.f4314t) {
            return super.k(iVar);
        }
        throw new IllegalStateException("Cannot remove Fragment attached to a different FragmentManager. Fragment " + iVar.toString() + " is already attached to a FragmentManager.");
    }

    void o(int i10) {
        if (this.f4591i) {
            if (androidx.fragment.app.q.F0(2)) {
                Log.v("FragmentManager", "Bump nesting in " + this + " by " + i10);
            }
            int size = this.f4585c.size();
            for (int i11 = 0; i11 < size; i11++) {
                x.a aVar = (x.a) this.f4585c.get(i11);
                androidx.fragment.app.i iVar = aVar.f4603b;
                if (iVar != null) {
                    iVar.H += i10;
                    if (androidx.fragment.app.q.F0(2)) {
                        Log.v("FragmentManager", "Bump nesting of " + aVar.f4603b + " to " + aVar.f4603b.H);
                    }
                }
            }
        }
    }

    int p(boolean z10) {
        if (this.f4315u) {
            throw new IllegalStateException("commit already called");
        }
        if (androidx.fragment.app.q.F0(2)) {
            Log.v("FragmentManager", "Commit: " + this);
            PrintWriter printWriter = new PrintWriter(new c0("FragmentManager"));
            q("  ", printWriter);
            printWriter.close();
        }
        this.f4315u = true;
        if (this.f4591i) {
            this.f4316v = this.f4314t.j();
        } else {
            this.f4316v = -1;
        }
        this.f4314t.W(this, z10);
        return this.f4316v;
    }

    public void q(String str, PrintWriter printWriter) {
        r(str, printWriter, true);
    }

    public void r(String str, PrintWriter printWriter, boolean z10) {
        String str2;
        if (z10) {
            printWriter.print(str);
            printWriter.print("mName=");
            printWriter.print(this.f4593k);
            printWriter.print(" mIndex=");
            printWriter.print(this.f4316v);
            printWriter.print(" mCommitted=");
            printWriter.println(this.f4315u);
            if (this.f4590h != 0) {
                printWriter.print(str);
                printWriter.print("mTransition=#");
                printWriter.print(Integer.toHexString(this.f4590h));
            }
            if (this.f4586d != 0 || this.f4587e != 0) {
                printWriter.print(str);
                printWriter.print("mEnterAnim=#");
                printWriter.print(Integer.toHexString(this.f4586d));
                printWriter.print(" mExitAnim=#");
                printWriter.println(Integer.toHexString(this.f4587e));
            }
            if (this.f4588f != 0 || this.f4589g != 0) {
                printWriter.print(str);
                printWriter.print("mPopEnterAnim=#");
                printWriter.print(Integer.toHexString(this.f4588f));
                printWriter.print(" mPopExitAnim=#");
                printWriter.println(Integer.toHexString(this.f4589g));
            }
            if (this.f4594l != 0 || this.f4595m != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbTitleRes=#");
                printWriter.print(Integer.toHexString(this.f4594l));
                printWriter.print(" mBreadCrumbTitleText=");
                printWriter.println(this.f4595m);
            }
            if (this.f4596n != 0 || this.f4597o != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbShortTitleRes=#");
                printWriter.print(Integer.toHexString(this.f4596n));
                printWriter.print(" mBreadCrumbShortTitleText=");
                printWriter.println(this.f4597o);
            }
        }
        if (this.f4585c.isEmpty()) {
            return;
        }
        printWriter.print(str);
        printWriter.println("Operations:");
        int size = this.f4585c.size();
        for (int i10 = 0; i10 < size; i10++) {
            x.a aVar = (x.a) this.f4585c.get(i10);
            switch (aVar.f4602a) {
                case 0:
                    str2 = "NULL";
                    break;
                case 1:
                    str2 = "ADD";
                    break;
                case 2:
                    str2 = "REPLACE";
                    break;
                case 3:
                    str2 = "REMOVE";
                    break;
                case 4:
                    str2 = "HIDE";
                    break;
                case 5:
                    str2 = "SHOW";
                    break;
                case 6:
                    str2 = "DETACH";
                    break;
                case 7:
                    str2 = "ATTACH";
                    break;
                case 8:
                    str2 = "SET_PRIMARY_NAV";
                    break;
                case d5.g.HASACTION_FIELD_NUMBER /* 9 */:
                    str2 = "UNSET_PRIMARY_NAV";
                    break;
                case d5.g.HAS_IMAGE_DESCRIPTION_FIELD_NUMBER /* 10 */:
                    str2 = "OP_SET_MAX_LIFECYCLE";
                    break;
                default:
                    str2 = "cmd=" + aVar.f4602a;
                    break;
            }
            printWriter.print(str);
            printWriter.print("  Op #");
            printWriter.print(i10);
            printWriter.print(": ");
            printWriter.print(str2);
            printWriter.print(" ");
            printWriter.println(aVar.f4603b);
            if (z10) {
                if (aVar.f4605d != 0 || aVar.f4606e != 0) {
                    printWriter.print(str);
                    printWriter.print("enterAnim=#");
                    printWriter.print(Integer.toHexString(aVar.f4605d));
                    printWriter.print(" exitAnim=#");
                    printWriter.println(Integer.toHexString(aVar.f4606e));
                }
                if (aVar.f4607f != 0 || aVar.f4608g != 0) {
                    printWriter.print(str);
                    printWriter.print("popEnterAnim=#");
                    printWriter.print(Integer.toHexString(aVar.f4607f));
                    printWriter.print(" popExitAnim=#");
                    printWriter.println(Integer.toHexString(aVar.f4608g));
                }
            }
        }
    }

    void s() {
        int size = this.f4585c.size();
        for (int i10 = 0; i10 < size; i10++) {
            x.a aVar = (x.a) this.f4585c.get(i10);
            androidx.fragment.app.i iVar = aVar.f4603b;
            if (iVar != null) {
                iVar.C = this.f4317w;
                iVar.y1(false);
                iVar.x1(this.f4590h);
                iVar.A1(this.f4598p, this.f4599q);
            }
            switch (aVar.f4602a) {
                case 1:
                    iVar.u1(aVar.f4605d, aVar.f4606e, aVar.f4607f, aVar.f4608g);
                    this.f4314t.d1(iVar, false);
                    this.f4314t.h(iVar);
                    break;
                case 2:
                default:
                    throw new IllegalArgumentException("Unknown cmd: " + aVar.f4602a);
                case 3:
                    iVar.u1(aVar.f4605d, aVar.f4606e, aVar.f4607f, aVar.f4608g);
                    this.f4314t.W0(iVar);
                    break;
                case 4:
                    iVar.u1(aVar.f4605d, aVar.f4606e, aVar.f4607f, aVar.f4608g);
                    this.f4314t.C0(iVar);
                    break;
                case 5:
                    iVar.u1(aVar.f4605d, aVar.f4606e, aVar.f4607f, aVar.f4608g);
                    this.f4314t.d1(iVar, false);
                    this.f4314t.h1(iVar);
                    break;
                case 6:
                    iVar.u1(aVar.f4605d, aVar.f4606e, aVar.f4607f, aVar.f4608g);
                    this.f4314t.u(iVar);
                    break;
                case 7:
                    iVar.u1(aVar.f4605d, aVar.f4606e, aVar.f4607f, aVar.f4608g);
                    this.f4314t.d1(iVar, false);
                    this.f4314t.l(iVar);
                    break;
                case 8:
                    this.f4314t.f1(iVar);
                    break;
                case d5.g.HASACTION_FIELD_NUMBER /* 9 */:
                    this.f4314t.f1(null);
                    break;
                case d5.g.HAS_IMAGE_DESCRIPTION_FIELD_NUMBER /* 10 */:
                    this.f4314t.e1(iVar, aVar.f4610i);
                    break;
            }
        }
    }

    void t() {
        for (int size = this.f4585c.size() - 1; size >= 0; size--) {
            x.a aVar = (x.a) this.f4585c.get(size);
            androidx.fragment.app.i iVar = aVar.f4603b;
            if (iVar != null) {
                iVar.C = this.f4317w;
                iVar.y1(true);
                iVar.x1(androidx.fragment.app.q.a1(this.f4590h));
                iVar.A1(this.f4599q, this.f4598p);
            }
            switch (aVar.f4602a) {
                case 1:
                    iVar.u1(aVar.f4605d, aVar.f4606e, aVar.f4607f, aVar.f4608g);
                    this.f4314t.d1(iVar, true);
                    this.f4314t.W0(iVar);
                    break;
                case 2:
                default:
                    throw new IllegalArgumentException("Unknown cmd: " + aVar.f4602a);
                case 3:
                    iVar.u1(aVar.f4605d, aVar.f4606e, aVar.f4607f, aVar.f4608g);
                    this.f4314t.h(iVar);
                    break;
                case 4:
                    iVar.u1(aVar.f4605d, aVar.f4606e, aVar.f4607f, aVar.f4608g);
                    this.f4314t.h1(iVar);
                    break;
                case 5:
                    iVar.u1(aVar.f4605d, aVar.f4606e, aVar.f4607f, aVar.f4608g);
                    this.f4314t.d1(iVar, true);
                    this.f4314t.C0(iVar);
                    break;
                case 6:
                    iVar.u1(aVar.f4605d, aVar.f4606e, aVar.f4607f, aVar.f4608g);
                    this.f4314t.l(iVar);
                    break;
                case 7:
                    iVar.u1(aVar.f4605d, aVar.f4606e, aVar.f4607f, aVar.f4608g);
                    this.f4314t.d1(iVar, true);
                    this.f4314t.u(iVar);
                    break;
                case 8:
                    this.f4314t.f1(null);
                    break;
                case d5.g.HASACTION_FIELD_NUMBER /* 9 */:
                    this.f4314t.f1(iVar);
                    break;
                case d5.g.HAS_IMAGE_DESCRIPTION_FIELD_NUMBER /* 10 */:
                    this.f4314t.e1(iVar, aVar.f4609h);
                    break;
            }
        }
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(Uuid.SIZE_BITS);
        sb2.append("BackStackEntry{");
        sb2.append(Integer.toHexString(System.identityHashCode(this)));
        if (this.f4316v >= 0) {
            sb2.append(" #");
            sb2.append(this.f4316v);
        }
        if (this.f4593k != null) {
            sb2.append(" ");
            sb2.append(this.f4593k);
        }
        sb2.append("}");
        return sb2.toString();
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00b6  */
    androidx.fragment.app.i u(ArrayList arrayList, androidx.fragment.app.i iVar) {
        androidx.fragment.app.i iVar2 = iVar;
        int i10 = 0;
        while (i10 < this.f4585c.size()) {
            x.a aVar = (x.a) this.f4585c.get(i10);
            int i11 = aVar.f4602a;
            if (i11 == 1) {
                arrayList.add(aVar.f4603b);
            } else if (i11 == 2) {
                androidx.fragment.app.i iVar3 = aVar.f4603b;
                int i12 = iVar3.N;
                boolean z10 = false;
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    androidx.fragment.app.i iVar4 = (androidx.fragment.app.i) arrayList.get(size);
                    if (iVar4.N == i12) {
                        if (iVar4 == iVar3) {
                            z10 = true;
                        } else {
                            if (iVar4 == iVar2) {
                                this.f4585c.add(i10, new x.a(9, iVar4, true));
                                i10++;
                                iVar2 = null;
                            }
                            x.a aVar2 = new x.a(3, iVar4, true);
                            aVar2.f4605d = aVar.f4605d;
                            aVar2.f4607f = aVar.f4607f;
                            aVar2.f4606e = aVar.f4606e;
                            aVar2.f4608g = aVar.f4608g;
                            this.f4585c.add(i10, aVar2);
                            arrayList.remove(iVar4);
                            i10++;
                        }
                    }
                }
                if (z10) {
                    this.f4585c.remove(i10);
                    i10--;
                } else {
                    aVar.f4602a = 1;
                    aVar.f4604c = true;
                    arrayList.add(iVar3);
                }
            } else if (i11 == 3 || i11 == 6) {
                arrayList.remove(aVar.f4603b);
                androidx.fragment.app.i iVar5 = aVar.f4603b;
                if (iVar5 == iVar2) {
                    this.f4585c.add(i10, new x.a(9, iVar5));
                    i10++;
                    iVar2 = null;
                }
            } else if (i11 == 7) {
                arrayList.add(aVar.f4603b);
            } else if (i11 == 8) {
                this.f4585c.add(i10, new x.a(9, iVar2, true));
                aVar.f4604c = true;
                i10++;
                iVar2 = aVar.f4603b;
            }
            i10++;
        }
        return iVar2;
    }

    public String v() {
        return this.f4593k;
    }

    public void w() {
        if (this.f4601s != null) {
            for (int i10 = 0; i10 < this.f4601s.size(); i10++) {
                ((Runnable) this.f4601s.get(i10)).run();
            }
            this.f4601s = null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0027  */
    /* JADX WARN: Code duplicated, block: B:14:0x002d  */
    androidx.fragment.app.i x(ArrayList arrayList, androidx.fragment.app.i iVar) {
        for (int size = this.f4585c.size() - 1; size >= 0; size--) {
            x.a aVar = (x.a) this.f4585c.get(size);
            int i10 = aVar.f4602a;
            if (i10 == 1) {
                arrayList.remove(aVar.f4603b);
            } else if (i10 != 3) {
                switch (i10) {
                    case 6:
                        arrayList.add(aVar.f4603b);
                        break;
                    case 7:
                        arrayList.remove(aVar.f4603b);
                        break;
                    case 8:
                        iVar = null;
                        break;
                    case d5.g.HASACTION_FIELD_NUMBER /* 9 */:
                        iVar = aVar.f4603b;
                        break;
                    case d5.g.HAS_IMAGE_DESCRIPTION_FIELD_NUMBER /* 10 */:
                        aVar.f4610i = aVar.f4609h;
                        break;
                }
            } else {
                arrayList.add(aVar.f4603b);
            }
        }
        return iVar;
    }
}
