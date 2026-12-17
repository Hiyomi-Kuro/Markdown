package androidx.recyclerview.widget;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final a f5498a;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    interface a {
        void a(androidx.recyclerview.widget.a.b bVar);

        androidx.recyclerview.widget.a.b b(int i10, int i11, int i12, Object obj);
    }

    h(a aVar) {
        this.f5498a = aVar;
    }

    private int a(List list) {
        boolean z10 = false;
        for (int size = list.size() - 1; size >= 0; size--) {
            if (((androidx.recyclerview.widget.a.b) list.get(size)).f5375a != 8) {
                z10 = true;
            } else if (z10) {
                return size;
            }
        }
        return -1;
    }

    private void c(List list, int i10, androidx.recyclerview.widget.a.b bVar, int i11, androidx.recyclerview.widget.a.b bVar2) {
        int i12 = bVar.f5378d;
        int i13 = bVar2.f5376b;
        int i14 = i12 < i13 ? -1 : 0;
        int i15 = bVar.f5376b;
        if (i15 < i13) {
            i14++;
        }
        if (i13 <= i15) {
            bVar.f5376b = i15 + bVar2.f5378d;
        }
        int i16 = bVar2.f5376b;
        if (i16 <= i12) {
            bVar.f5378d = i12 + bVar2.f5378d;
        }
        bVar2.f5376b = i16 + i14;
        list.set(i10, bVar2);
        list.set(i11, bVar);
    }

    private void d(List list, int i10, int i11) {
        androidx.recyclerview.widget.a.b bVar = (androidx.recyclerview.widget.a.b) list.get(i10);
        androidx.recyclerview.widget.a.b bVar2 = (androidx.recyclerview.widget.a.b) list.get(i11);
        int i12 = bVar2.f5375a;
        if (i12 == 1) {
            c(list, i10, bVar, i11, bVar2);
        } else if (i12 == 2) {
            e(list, i10, bVar, i11, bVar2);
        } else {
            if (i12 != 4) {
                return;
            }
            f(list, i10, bVar, i11, bVar2);
        }
    }

    void b(List list) {
        while (true) {
            int iA = a(list);
            if (iA == -1) {
                return;
            } else {
                d(list, iA, iA + 1);
            }
        }
    }

    void e(List list, int i10, androidx.recyclerview.widget.a.b bVar, int i11, androidx.recyclerview.widget.a.b bVar2) {
        boolean z10;
        int i12 = bVar.f5376b;
        int i13 = bVar.f5378d;
        boolean z11 = false;
        if (i12 < i13) {
            if (bVar2.f5376b == i12 && bVar2.f5378d == i13 - i12) {
                z10 = false;
                z11 = true;
            } else {
                z10 = false;
            }
        } else if (bVar2.f5376b == i13 + 1 && bVar2.f5378d == i12 - i13) {
            z10 = true;
            z11 = true;
        } else {
            z10 = true;
        }
        int i14 = bVar2.f5376b;
        if (i13 < i14) {
            bVar2.f5376b = i14 - 1;
        } else {
            int i15 = bVar2.f5378d;
            if (i13 < i14 + i15) {
                bVar2.f5378d = i15 - 1;
                bVar.f5375a = 2;
                bVar.f5378d = 1;
                if (bVar2.f5378d == 0) {
                    list.remove(i11);
                    this.f5498a.a(bVar2);
                    return;
                }
                return;
            }
        }
        int i16 = bVar.f5376b;
        int i17 = bVar2.f5376b;
        androidx.recyclerview.widget.a.b bVarB = null;
        if (i16 <= i17) {
            bVar2.f5376b = i17 + 1;
        } else {
            int i18 = bVar2.f5378d;
            if (i16 < i17 + i18) {
                bVarB = this.f5498a.b(2, i16 + 1, (i17 + i18) - i16, null);
                bVar2.f5378d = bVar.f5376b - bVar2.f5376b;
            }
        }
        if (z11) {
            list.set(i10, bVar2);
            list.remove(i11);
            this.f5498a.a(bVar);
            return;
        }
        if (z10) {
            if (bVarB != null) {
                int i19 = bVar.f5376b;
                if (i19 > bVarB.f5376b) {
                    bVar.f5376b = i19 - bVarB.f5378d;
                }
                int i20 = bVar.f5378d;
                if (i20 > bVarB.f5376b) {
                    bVar.f5378d = i20 - bVarB.f5378d;
                }
            }
            int i21 = bVar.f5376b;
            if (i21 > bVar2.f5376b) {
                bVar.f5376b = i21 - bVar2.f5378d;
            }
            int i22 = bVar.f5378d;
            if (i22 > bVar2.f5376b) {
                bVar.f5378d = i22 - bVar2.f5378d;
            }
        } else {
            if (bVarB != null) {
                int i23 = bVar.f5376b;
                if (i23 >= bVarB.f5376b) {
                    bVar.f5376b = i23 - bVarB.f5378d;
                }
                int i24 = bVar.f5378d;
                if (i24 >= bVarB.f5376b) {
                    bVar.f5378d = i24 - bVarB.f5378d;
                }
            }
            int i25 = bVar.f5376b;
            if (i25 >= bVar2.f5376b) {
                bVar.f5376b = i25 - bVar2.f5378d;
            }
            int i26 = bVar.f5378d;
            if (i26 >= bVar2.f5376b) {
                bVar.f5378d = i26 - bVar2.f5378d;
            }
        }
        list.set(i10, bVar2);
        if (bVar.f5376b != bVar.f5378d) {
            list.set(i11, bVar);
        } else {
            list.remove(i11);
        }
        if (bVarB != null) {
            list.add(i10, bVarB);
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0027  */
    /* JADX WARN: Code duplicated, block: B:12:0x002b  */
    /* JADX WARN: Code duplicated, block: B:14:0x0031  */
    /* JADX WARN: Code duplicated, block: B:17:0x0048  */
    /* JADX WARN: Code duplicated, block: B:18:0x004c  */
    /* JADX WARN: Code duplicated, block: B:20:0x0056  */
    /* JADX WARN: Code duplicated, block: B:22:0x005b  */
    /* JADX WARN: Code duplicated, block: B:24:? A[RETURN, SYNTHETIC] */
    void f(List list, int firstIndex, androidx.recyclerview.widget.a.b first,
            int secondIndex, androidx.recyclerview.widget.a.b second) {
        androidx.recyclerview.widget.a.b before = null;
        androidx.recyclerview.widget.a.b after = null;
        int position = first.f5378d;
        int start = second.f5376b;
        if (position < start) {
            second.f5376b = start - 1;
        } else {
            int count = second.f5378d;
            if (position < start + count) {
                second.f5378d = count - 1;
                before = this.f5498a.b(4, first.f5376b, 1, second.f5377c);
            }
        }
        position = first.f5376b;
        start = second.f5376b;
        if (position <= start) {
            second.f5376b = start + 1;
        } else {
            int count = second.f5378d;
            if (position < start + count) {
                int remaining = start + count - position;
                after = this.f5498a.b(4, position + 1, remaining, second.f5377c);
                second.f5378d -= remaining;
            }
        }
        list.set(secondIndex, first);
        if (second.f5378d > 0) {
            list.set(firstIndex, second);
        } else {
            list.remove(firstIndex);
            this.f5498a.a(second);
        }
        if (before != null) list.add(firstIndex, before);
        if (after != null) list.add(firstIndex, after);
    }

}
