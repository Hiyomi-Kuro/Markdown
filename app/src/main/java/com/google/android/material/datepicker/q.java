package com.google.android.material.datepicker;

import java.util.LinkedHashSet;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
abstract class q extends androidx.fragment.app.i {

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    protected final LinkedHashSet f8133s0 = new LinkedHashSet();

    q() {
    }

    boolean C1(p pVar) {
        return this.f8133s0.add(pVar);
    }

    void D1() {
        this.f8133s0.clear();
    }
}
