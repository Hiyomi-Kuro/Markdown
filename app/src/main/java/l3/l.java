package l3;

import java.util.HashSet;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class l extends j {
    private int N0 = 0;
    private int O0 = 0;
    private int P0 = 0;
    private int Q0 = 0;
    private int R0 = 0;
    private int S0 = 0;
    private int T0 = 0;
    private int U0 = 0;
    private boolean V0 = false;
    private int W0 = 0;
    private int X0 = 0;
    protected m3.b.a Y0 = new m3.b.a();
    m3.b.InterfaceC0265b Z0 = null;

    public int A1() {
        return this.U0;
    }

    public int B1() {
        return this.N0;
    }

    public abstract void C1(int i10, int i11, int i12, int i13);

    protected void D1(e eVar, e.b bVar, int i10, e.b bVar2, int i11) {
        while (this.Z0 == null && K() != null) {
            this.Z0 = ((f) K()).I1();
        }
        m3.b.a aVar = this.Y0;
        aVar.f14274a = bVar;
        aVar.f14275b = bVar2;
        aVar.f14276c = i10;
        aVar.f14277d = i11;
        this.Z0.b(eVar, aVar);
        eVar.k1(this.Y0.f14278e);
        eVar.L0(this.Y0.f14279f);
        eVar.K0(this.Y0.f14281h);
        eVar.A0(this.Y0.f14280g);
    }

    protected boolean E1() {
        e eVar = this.f13675a0;
        m3.b.InterfaceC0265b interfaceC0265bI1 = eVar != null ? ((f) eVar).I1() : null;
        if (interfaceC0265bI1 == null) {
            return false;
        }
        for (int i10 = 0; i10 < this.M0; i10++) {
            e eVar2 = this.L0[i10];
            if (eVar2 != null && !(eVar2 instanceof h)) {
                e.b bVarU = eVar2.u(0);
                e.b bVarU2 = eVar2.u(1);
                e.b bVar = e.b.MATCH_CONSTRAINT;
                if (bVarU != bVar || eVar2.f13718w == 1 || bVarU2 != bVar || eVar2.f13720x == 1) {
                    if (bVarU == bVar) {
                        bVarU = e.b.WRAP_CONTENT;
                    }
                    if (bVarU2 == bVar) {
                        bVarU2 = e.b.WRAP_CONTENT;
                    }
                    m3.b.a aVar = this.Y0;
                    aVar.f14274a = bVarU;
                    aVar.f14275b = bVarU2;
                    aVar.f14276c = eVar2.W();
                    this.Y0.f14277d = eVar2.x();
                    interfaceC0265bI1.b(eVar2, this.Y0);
                    eVar2.k1(this.Y0.f14278e);
                    eVar2.L0(this.Y0.f14279f);
                    eVar2.A0(this.Y0.f14280g);
                }
            }
        }
        return true;
    }

    public boolean F1() {
        return this.V0;
    }

    protected void G1(boolean z10) {
        this.V0 = z10;
    }

    public void H1(int i10, int i11) {
        this.W0 = i10;
        this.X0 = i11;
    }

    public void I1(int i10) {
        this.P0 = i10;
        this.N0 = i10;
        this.Q0 = i10;
        this.O0 = i10;
        this.R0 = i10;
        this.S0 = i10;
    }

    public void J1(int i10) {
        this.O0 = i10;
    }

    public void K1(int i10) {
        this.S0 = i10;
    }

    public void L1(int i10) {
        this.P0 = i10;
        this.T0 = i10;
    }

    public void M1(int i10) {
        this.Q0 = i10;
        this.U0 = i10;
    }

    public void N1(int i10) {
        this.R0 = i10;
        this.T0 = i10;
        this.U0 = i10;
    }

    public void O1(int i10) {
        this.N0 = i10;
    }

    @Override // l3.j, l3.i
    public void b(f fVar) {
        u1();
    }

    public void t1(boolean z10) {
        int i10 = this.R0;
        if (i10 > 0 || this.S0 > 0) {
            if (z10) {
                this.T0 = this.S0;
                this.U0 = i10;
            } else {
                this.T0 = i10;
                this.U0 = this.S0;
            }
        }
    }

    public void u1() {
        for (int i10 = 0; i10 < this.M0; i10++) {
            e eVar = this.L0[i10];
            if (eVar != null) {
                eVar.U0(true);
            }
        }
    }

    public boolean v1(HashSet hashSet) {
        for (int i10 = 0; i10 < this.M0; i10++) {
            if (hashSet.contains(this.L0[i10])) {
                return true;
            }
        }
        return false;
    }

    public int w1() {
        return this.X0;
    }

    public int x1() {
        return this.W0;
    }

    public int y1() {
        return this.O0;
    }

    public int z1() {
        return this.T0;
    }
}
