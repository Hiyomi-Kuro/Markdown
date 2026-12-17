package com.getcapacitor.community.keepawake;

import com.getcapacitor.a1;
import com.getcapacitor.j0;
import com.getcapacitor.u0;
import com.getcapacitor.v0;
import d7.b;
import kotlin.uuid.Uuid;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
@b(name = "KeepAwake")
public class KeepAwakePlugin extends u0 {
    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$allowSleep$1(v0 v0Var) {
        getActivity().getWindow().clearFlags(Uuid.SIZE_BITS);
        v0Var.w();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$isKeptAwake$2(v0 v0Var) {
        boolean z10 = (getActivity().getWindow().getAttributes().flags & Uuid.SIZE_BITS) != 0;
        j0 j0Var = new j0();
        j0Var.put("isKeptAwake", z10);
        v0Var.x(j0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$keepAwake$0(v0 v0Var) {
        getActivity().getWindow().addFlags(Uuid.SIZE_BITS);
        v0Var.w();
    }

    @a1
    public void allowSleep(final v0 v0Var) {
        getBridge().j(new Runnable() { // from class: e7.b
            @Override // java.lang.Runnable
            public final void run() {
                KeepAwakePlugin.this.lambda$allowSleep$1(v0Var);
            }
        });
    }

    @a1
    public void isKeptAwake(final v0 v0Var) {
        getBridge().j(new Runnable() { // from class: e7.c
            @Override // java.lang.Runnable
            public final void run() {
                KeepAwakePlugin.this.lambda$isKeptAwake$2(v0Var);
            }
        });
    }

    @a1
    public void isSupported(v0 v0Var) {
        j0 j0Var = new j0();
        j0Var.put("isSupported", true);
        v0Var.x(j0Var);
    }

    @a1
    public void keepAwake(final v0 v0Var) {
        getBridge().j(new Runnable() { // from class: e7.a
            @Override // java.lang.Runnable
            public final void run() {
                KeepAwakePlugin.this.lambda$keepAwake$0(v0Var);
            }
        });
    }
}
