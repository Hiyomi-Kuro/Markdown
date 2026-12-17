package ca;

import java.util.Collection;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public interface b extends ca.a, d0 {

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public enum a {
        DECLARATION,
        FAKE_OVERRIDE,
        DELEGATION,
        SYNTHESIZED;

        public boolean a() {
            return this != FAKE_OVERRIDE;
        }
    }

    b B(m mVar, e0 e0Var, u uVar, a aVar, boolean z10);

    void D0(Collection collection);

    @Override // ca.a, ca.m
    b a();

    @Override // ca.a
    Collection f();

    a k();
}
