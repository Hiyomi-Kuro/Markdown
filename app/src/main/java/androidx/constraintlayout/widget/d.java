package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.util.Xml;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import java.io.IOException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import kotlin.jvm.internal.IntCompanionObject;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

import java.io.IOException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import kotlin.jvm.internal.IntCompanionObject;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int[] f3443f = {0, 4, 8};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static SparseIntArray f3444g = new SparseIntArray();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static SparseIntArray f3445h = new SparseIntArray();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f3446a = "";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f3447b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private HashMap f3448c = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f3449d = true;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private HashMap f3450e = new HashMap();

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f3451a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        String f3452b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final C0054d f3453c = new C0054d();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final c f3454d = new c();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final b f3455e = new b();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final e f3456f = new e();

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public HashMap f3457g = new HashMap();

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        C0053a f3458h;

        /* JADX INFO: renamed from: androidx.constraintlayout.widget.d$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        static class C0053a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int[] f3459a = new int[10];

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            int[] f3460b = new int[10];

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            int f3461c = 0;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            int[] f3462d = new int[10];

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            float[] f3463e = new float[10];

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            int f3464f = 0;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            int[] f3465g = new int[5];

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            String[] f3466h = new String[5];

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            int f3467i = 0;

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            int[] f3468j = new int[4];

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            boolean[] f3469k = new boolean[4];

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            int f3470l = 0;

            C0053a() {
            }

            void a(int i10, float f10) {
                int i11 = this.f3464f;
                int[] iArr = this.f3462d;
                if (i11 >= iArr.length) {
                    this.f3462d = Arrays.copyOf(iArr, iArr.length * 2);
                    float[] fArr = this.f3463e;
                    this.f3463e = Arrays.copyOf(fArr, fArr.length * 2);
                }
                int[] iArr2 = this.f3462d;
                int i12 = this.f3464f;
                iArr2[i12] = i10;
                float[] fArr2 = this.f3463e;
                this.f3464f = i12 + 1;
                fArr2[i12] = f10;
            }

            void b(int i10, int i11) {
                int i12 = this.f3461c;
                int[] iArr = this.f3459a;
                if (i12 >= iArr.length) {
                    this.f3459a = Arrays.copyOf(iArr, iArr.length * 2);
                    int[] iArr2 = this.f3460b;
                    this.f3460b = Arrays.copyOf(iArr2, iArr2.length * 2);
                }
                int[] iArr3 = this.f3459a;
                int i13 = this.f3461c;
                iArr3[i13] = i10;
                int[] iArr4 = this.f3460b;
                this.f3461c = i13 + 1;
                iArr4[i13] = i11;
            }

            void c(int i10, String str) {
                int i11 = this.f3467i;
                int[] iArr = this.f3465g;
                if (i11 >= iArr.length) {
                    this.f3465g = Arrays.copyOf(iArr, iArr.length * 2);
                    String[] strArr = this.f3466h;
                    this.f3466h = (String[]) Arrays.copyOf(strArr, strArr.length * 2);
                }
                int[] iArr2 = this.f3465g;
                int i12 = this.f3467i;
                iArr2[i12] = i10;
                String[] strArr2 = this.f3466h;
                this.f3467i = i12 + 1;
                strArr2[i12] = str;
            }

            void d(int i10, boolean z10) {
                int i11 = this.f3470l;
                int[] iArr = this.f3468j;
                if (i11 >= iArr.length) {
                    this.f3468j = Arrays.copyOf(iArr, iArr.length * 2);
                    boolean[] zArr = this.f3469k;
                    this.f3469k = Arrays.copyOf(zArr, zArr.length * 2);
                }
                int[] iArr2 = this.f3468j;
                int i12 = this.f3470l;
                iArr2[i12] = i10;
                boolean[] zArr2 = this.f3469k;
                this.f3470l = i12 + 1;
                zArr2[i12] = z10;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void d(int i10, ConstraintLayout.b bVar) {
            this.f3451a = i10;
            b bVar2 = this.f3455e;
            bVar2.f3490j = bVar.f3351e;
            bVar2.f3492k = bVar.f3353f;
            bVar2.f3494l = bVar.f3355g;
            bVar2.f3496m = bVar.f3357h;
            bVar2.f3498n = bVar.f3359i;
            bVar2.f3500o = bVar.f3361j;
            bVar2.f3502p = bVar.f3363k;
            bVar2.f3504q = bVar.f3365l;
            bVar2.f3506r = bVar.f3367m;
            bVar2.f3507s = bVar.f3369n;
            bVar2.f3508t = bVar.f3371o;
            bVar2.f3509u = bVar.f3379s;
            bVar2.f3510v = bVar.f3381t;
            bVar2.f3511w = bVar.f3383u;
            bVar2.f3512x = bVar.f3385v;
            bVar2.f3513y = bVar.G;
            bVar2.f3514z = bVar.H;
            bVar2.A = bVar.I;
            bVar2.B = bVar.f3373p;
            bVar2.C = bVar.f3375q;
            bVar2.D = bVar.f3377r;
            bVar2.E = bVar.X;
            bVar2.F = bVar.Y;
            bVar2.G = bVar.Z;
            bVar2.f3486h = bVar.f3347c;
            bVar2.f3482f = bVar.f3343a;
            bVar2.f3484g = bVar.f3345b;
            bVar2.f3478d = ((ViewGroup.MarginLayoutParams) bVar).width;
            bVar2.f3480e = ((ViewGroup.MarginLayoutParams) bVar).height;
            bVar2.H = ((ViewGroup.MarginLayoutParams) bVar).leftMargin;
            bVar2.I = ((ViewGroup.MarginLayoutParams) bVar).rightMargin;
            bVar2.J = ((ViewGroup.MarginLayoutParams) bVar).topMargin;
            bVar2.K = ((ViewGroup.MarginLayoutParams) bVar).bottomMargin;
            bVar2.N = bVar.D;
            bVar2.V = bVar.M;
            bVar2.W = bVar.L;
            bVar2.Y = bVar.O;
            bVar2.X = bVar.N;
            bVar2.f3499n0 = bVar.f3344a0;
            bVar2.f3501o0 = bVar.f3346b0;
            bVar2.Z = bVar.P;
            bVar2.f3473a0 = bVar.Q;
            bVar2.f3475b0 = bVar.T;
            bVar2.f3477c0 = bVar.U;
            bVar2.f3479d0 = bVar.R;
            bVar2.f3481e0 = bVar.S;
            bVar2.f3483f0 = bVar.V;
            bVar2.f3485g0 = bVar.W;
            bVar2.f3497m0 = bVar.f3348c0;
            bVar2.P = bVar.f3389x;
            bVar2.R = bVar.f3391z;
            bVar2.O = bVar.f3387w;
            bVar2.Q = bVar.f3390y;
            bVar2.T = bVar.A;
            bVar2.S = bVar.B;
            bVar2.U = bVar.C;
            bVar2.f3505q0 = bVar.f3350d0;
            bVar2.L = bVar.getMarginEnd();
            this.f3455e.M = bVar.getMarginStart();
        }

        public void b(ConstraintLayout.b bVar) {
            b bVar2 = this.f3455e;
            bVar.f3351e = bVar2.f3490j;
            bVar.f3353f = bVar2.f3492k;
            bVar.f3355g = bVar2.f3494l;
            bVar.f3357h = bVar2.f3496m;
            bVar.f3359i = bVar2.f3498n;
            bVar.f3361j = bVar2.f3500o;
            bVar.f3363k = bVar2.f3502p;
            bVar.f3365l = bVar2.f3504q;
            bVar.f3367m = bVar2.f3506r;
            bVar.f3369n = bVar2.f3507s;
            bVar.f3371o = bVar2.f3508t;
            bVar.f3379s = bVar2.f3509u;
            bVar.f3381t = bVar2.f3510v;
            bVar.f3383u = bVar2.f3511w;
            bVar.f3385v = bVar2.f3512x;
            ((ViewGroup.MarginLayoutParams) bVar).leftMargin = bVar2.H;
            ((ViewGroup.MarginLayoutParams) bVar).rightMargin = bVar2.I;
            ((ViewGroup.MarginLayoutParams) bVar).topMargin = bVar2.J;
            ((ViewGroup.MarginLayoutParams) bVar).bottomMargin = bVar2.K;
            bVar.A = bVar2.T;
            bVar.B = bVar2.S;
            bVar.f3389x = bVar2.P;
            bVar.f3391z = bVar2.R;
            bVar.G = bVar2.f3513y;
            bVar.H = bVar2.f3514z;
            bVar.f3373p = bVar2.B;
            bVar.f3375q = bVar2.C;
            bVar.f3377r = bVar2.D;
            bVar.I = bVar2.A;
            bVar.X = bVar2.E;
            bVar.Y = bVar2.F;
            bVar.M = bVar2.V;
            bVar.L = bVar2.W;
            bVar.O = bVar2.Y;
            bVar.N = bVar2.X;
            bVar.f3344a0 = bVar2.f3499n0;
            bVar.f3346b0 = bVar2.f3501o0;
            bVar.P = bVar2.Z;
            bVar.Q = bVar2.f3473a0;
            bVar.T = bVar2.f3475b0;
            bVar.U = bVar2.f3477c0;
            bVar.R = bVar2.f3479d0;
            bVar.S = bVar2.f3481e0;
            bVar.V = bVar2.f3483f0;
            bVar.W = bVar2.f3485g0;
            bVar.Z = bVar2.G;
            bVar.f3347c = bVar2.f3486h;
            bVar.f3343a = bVar2.f3482f;
            bVar.f3345b = bVar2.f3484g;
            ((ViewGroup.MarginLayoutParams) bVar).width = bVar2.f3478d;
            ((ViewGroup.MarginLayoutParams) bVar).height = bVar2.f3480e;
            String str = bVar2.f3497m0;
            if (str != null) {
                bVar.f3348c0 = str;
            }
            bVar.f3350d0 = bVar2.f3505q0;
            bVar.setMarginStart(bVar2.M);
            bVar.setMarginEnd(this.f3455e.L);
            bVar.a();
        }

        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public a clone() {
            a aVar = new a();
            aVar.f3455e.a(this.f3455e);
            aVar.f3454d.a(this.f3454d);
            aVar.f3453c.a(this.f3453c);
            aVar.f3456f.a(this.f3456f);
            aVar.f3451a = this.f3451a;
            aVar.f3458h = this.f3458h;
            return aVar;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static class b {

        /* JADX INFO: renamed from: r0, reason: collision with root package name */
        private static SparseIntArray f3471r0;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f3478d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f3480e;

        /* JADX INFO: renamed from: k0, reason: collision with root package name */
        public int[] f3493k0;

        /* JADX INFO: renamed from: l0, reason: collision with root package name */
        public String f3495l0;

        /* JADX INFO: renamed from: m0, reason: collision with root package name */
        public String f3497m0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f3472a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f3474b = false;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f3476c = false;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f3482f = -1;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f3484g = -1;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public float f3486h = -1.0f;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public boolean f3488i = true;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f3490j = -1;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public int f3492k = -1;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public int f3494l = -1;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public int f3496m = -1;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public int f3498n = -1;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public int f3500o = -1;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public int f3502p = -1;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public int f3504q = -1;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public int f3506r = -1;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public int f3507s = -1;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public int f3508t = -1;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public int f3509u = -1;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public int f3510v = -1;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public int f3511w = -1;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public int f3512x = -1;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public float f3513y = 0.5f;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public float f3514z = 0.5f;
        public String A = null;
        public int B = -1;
        public int C = 0;
        public float D = 0.0f;
        public int E = -1;
        public int F = -1;
        public int G = -1;
        public int H = 0;
        public int I = 0;
        public int J = 0;
        public int K = 0;
        public int L = 0;
        public int M = 0;
        public int N = 0;
        public int O = IntCompanionObject.MIN_VALUE;
        public int P = IntCompanionObject.MIN_VALUE;
        public int Q = IntCompanionObject.MIN_VALUE;
        public int R = IntCompanionObject.MIN_VALUE;
        public int S = IntCompanionObject.MIN_VALUE;
        public int T = IntCompanionObject.MIN_VALUE;
        public int U = IntCompanionObject.MIN_VALUE;
        public float V = -1.0f;
        public float W = -1.0f;
        public int X = 0;
        public int Y = 0;
        public int Z = 0;

        /* JADX INFO: renamed from: a0, reason: collision with root package name */
        public int f3473a0 = 0;

        /* JADX INFO: renamed from: b0, reason: collision with root package name */
        public int f3475b0 = 0;

        /* JADX INFO: renamed from: c0, reason: collision with root package name */
        public int f3477c0 = 0;

        /* JADX INFO: renamed from: d0, reason: collision with root package name */
        public int f3479d0 = 0;

        /* JADX INFO: renamed from: e0, reason: collision with root package name */
        public int f3481e0 = 0;

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        public float f3483f0 = 1.0f;

        /* JADX INFO: renamed from: g0, reason: collision with root package name */
        public float f3485g0 = 1.0f;

        /* JADX INFO: renamed from: h0, reason: collision with root package name */
        public int f3487h0 = -1;

        /* JADX INFO: renamed from: i0, reason: collision with root package name */
        public int f3489i0 = 0;

        /* JADX INFO: renamed from: j0, reason: collision with root package name */
        public int f3491j0 = -1;

        /* JADX INFO: renamed from: n0, reason: collision with root package name */
        public boolean f3499n0 = false;

        /* JADX INFO: renamed from: o0, reason: collision with root package name */
        public boolean f3501o0 = false;

        /* JADX INFO: renamed from: p0, reason: collision with root package name */
        public boolean f3503p0 = true;

        /* JADX INFO: renamed from: q0, reason: collision with root package name */
        public int f3505q0 = 0;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f3471r0 = sparseIntArray;
            sparseIntArray.append(h.X5, 24);
            f3471r0.append(h.Y5, 25);
            f3471r0.append(h.f3558a6, 28);
            f3471r0.append(h.f3567b6, 29);
            f3471r0.append(h.f3612g6, 35);
            f3471r0.append(h.f3603f6, 34);
            f3471r0.append(h.H5, 4);
            f3471r0.append(h.G5, 3);
            f3471r0.append(h.E5, 1);
            f3471r0.append(h.f3666m6, 6);
            f3471r0.append(h.f3675n6, 7);
            f3471r0.append(h.O5, 17);
            f3471r0.append(h.P5, 18);
            f3471r0.append(h.Q5, 19);
            f3471r0.append(h.A5, 90);
            f3471r0.append(h.f3665m5, 26);
            f3471r0.append(h.f3576c6, 31);
            f3471r0.append(h.f3585d6, 32);
            f3471r0.append(h.N5, 10);
            f3471r0.append(h.M5, 9);
            f3471r0.append(h.f3702q6, 13);
            f3471r0.append(h.f3729t6, 16);
            f3471r0.append(h.f3711r6, 14);
            f3471r0.append(h.f3684o6, 11);
            f3471r0.append(h.f3720s6, 15);
            f3471r0.append(h.f3693p6, 12);
            f3471r0.append(h.f3639j6, 38);
            f3471r0.append(h.V5, 37);
            f3471r0.append(h.U5, 39);
            f3471r0.append(h.f3630i6, 40);
            f3471r0.append(h.T5, 20);
            f3471r0.append(h.f3621h6, 36);
            f3471r0.append(h.L5, 5);
            f3471r0.append(h.W5, 91);
            f3471r0.append(h.f3594e6, 91);
            f3471r0.append(h.Z5, 91);
            f3471r0.append(h.F5, 91);
            f3471r0.append(h.D5, 91);
            f3471r0.append(h.f3692p5, 23);
            f3471r0.append(h.f3710r5, 27);
            f3471r0.append(h.f3728t5, 30);
            f3471r0.append(h.f3737u5, 8);
            f3471r0.append(h.f3701q5, 33);
            f3471r0.append(h.f3719s5, 2);
            f3471r0.append(h.f3674n5, 22);
            f3471r0.append(h.f3683o5, 21);
            f3471r0.append(h.f3648k6, 41);
            f3471r0.append(h.R5, 42);
            f3471r0.append(h.C5, 41);
            f3471r0.append(h.B5, 42);
            f3471r0.append(h.f3738u6, 76);
            f3471r0.append(h.I5, 61);
            f3471r0.append(h.K5, 62);
            f3471r0.append(h.J5, 63);
            f3471r0.append(h.f3657l6, 69);
            f3471r0.append(h.S5, 70);
            f3471r0.append(h.f3773y5, 71);
            f3471r0.append(h.f3755w5, 72);
            f3471r0.append(h.f3764x5, 73);
            f3471r0.append(h.f3782z5, 74);
            f3471r0.append(h.f3746v5, 75);
        }

        public void a(b bVar) {
            this.f3472a = bVar.f3472a;
            this.f3478d = bVar.f3478d;
            this.f3474b = bVar.f3474b;
            this.f3480e = bVar.f3480e;
            this.f3482f = bVar.f3482f;
            this.f3484g = bVar.f3484g;
            this.f3486h = bVar.f3486h;
            this.f3488i = bVar.f3488i;
            this.f3490j = bVar.f3490j;
            this.f3492k = bVar.f3492k;
            this.f3494l = bVar.f3494l;
            this.f3496m = bVar.f3496m;
            this.f3498n = bVar.f3498n;
            this.f3500o = bVar.f3500o;
            this.f3502p = bVar.f3502p;
            this.f3504q = bVar.f3504q;
            this.f3506r = bVar.f3506r;
            this.f3507s = bVar.f3507s;
            this.f3508t = bVar.f3508t;
            this.f3509u = bVar.f3509u;
            this.f3510v = bVar.f3510v;
            this.f3511w = bVar.f3511w;
            this.f3512x = bVar.f3512x;
            this.f3513y = bVar.f3513y;
            this.f3514z = bVar.f3514z;
            this.A = bVar.A;
            this.B = bVar.B;
            this.C = bVar.C;
            this.D = bVar.D;
            this.E = bVar.E;
            this.F = bVar.F;
            this.G = bVar.G;
            this.H = bVar.H;
            this.I = bVar.I;
            this.J = bVar.J;
            this.K = bVar.K;
            this.L = bVar.L;
            this.M = bVar.M;
            this.N = bVar.N;
            this.O = bVar.O;
            this.P = bVar.P;
            this.Q = bVar.Q;
            this.R = bVar.R;
            this.S = bVar.S;
            this.T = bVar.T;
            this.U = bVar.U;
            this.V = bVar.V;
            this.W = bVar.W;
            this.X = bVar.X;
            this.Y = bVar.Y;
            this.Z = bVar.Z;
            this.f3473a0 = bVar.f3473a0;
            this.f3475b0 = bVar.f3475b0;
            this.f3477c0 = bVar.f3477c0;
            this.f3479d0 = bVar.f3479d0;
            this.f3481e0 = bVar.f3481e0;
            this.f3483f0 = bVar.f3483f0;
            this.f3485g0 = bVar.f3485g0;
            this.f3487h0 = bVar.f3487h0;
            this.f3489i0 = bVar.f3489i0;
            this.f3491j0 = bVar.f3491j0;
            this.f3497m0 = bVar.f3497m0;
            int[] iArr = bVar.f3493k0;
            if (iArr == null || bVar.f3495l0 != null) {
                this.f3493k0 = null;
            } else {
                this.f3493k0 = Arrays.copyOf(iArr, iArr.length);
            }
            this.f3495l0 = bVar.f3495l0;
            this.f3499n0 = bVar.f3499n0;
            this.f3501o0 = bVar.f3501o0;
            this.f3503p0 = bVar.f3503p0;
            this.f3505q0 = bVar.f3505q0;
        }

        void b(Context context, AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, h.f3656l5);
            this.f3474b = true;
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                int i11 = f3471r0.get(index);
                switch (i11) {
                    case 1:
                        this.f3506r = d.m(typedArrayObtainStyledAttributes, index, this.f3506r);
                        break;
                    case 2:
                        this.K = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.K);
                        break;
                    case 3:
                        this.f3504q = d.m(typedArrayObtainStyledAttributes, index, this.f3504q);
                        break;
                    case 4:
                        this.f3502p = d.m(typedArrayObtainStyledAttributes, index, this.f3502p);
                        break;
                    case 5:
                        this.A = typedArrayObtainStyledAttributes.getString(index);
                        break;
                    case 6:
                        this.E = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.E);
                        break;
                    case 7:
                        this.F = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.F);
                        break;
                    case 8:
                        this.L = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.L);
                        break;
                    case d5.g.HASACTION_FIELD_NUMBER /* 9 */:
                        this.f3512x = d.m(typedArrayObtainStyledAttributes, index, this.f3512x);
                        break;
                    case d5.g.HAS_IMAGE_DESCRIPTION_FIELD_NUMBER /* 10 */:
                        this.f3511w = d.m(typedArrayObtainStyledAttributes, index, this.f3511w);
                        break;
                    case d5.g.HAS_IMAGE_COLOR_FILTER_FIELD_NUMBER /* 11 */:
                        this.R = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.R);
                        break;
                    case 12:
                        this.S = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.S);
                        break;
                    case 13:
                        this.O = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.O);
                        break;
                    case 14:
                        this.Q = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.Q);
                        break;
                    case 15:
                        this.T = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.T);
                        break;
                    case 16:
                        this.P = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.P);
                        break;
                    case 17:
                        this.f3482f = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f3482f);
                        break;
                    case 18:
                        this.f3484g = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f3484g);
                        break;
                    case 19:
                        this.f3486h = typedArrayObtainStyledAttributes.getFloat(index, this.f3486h);
                        break;
                    case 20:
                        this.f3513y = typedArrayObtainStyledAttributes.getFloat(index, this.f3513y);
                        break;
                    case 21:
                        this.f3480e = typedArrayObtainStyledAttributes.getLayoutDimension(index, this.f3480e);
                        break;
                    case 22:
                        this.f3478d = typedArrayObtainStyledAttributes.getLayoutDimension(index, this.f3478d);
                        break;
                    case 23:
                        this.H = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.H);
                        break;
                    case 24:
                        this.f3490j = d.m(typedArrayObtainStyledAttributes, index, this.f3490j);
                        break;
                    case 25:
                        this.f3492k = d.m(typedArrayObtainStyledAttributes, index, this.f3492k);
                        break;
                    case 26:
                        this.G = typedArrayObtainStyledAttributes.getInt(index, this.G);
                        break;
                    case 27:
                        this.I = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.I);
                        break;
                    case 28:
                        this.f3494l = d.m(typedArrayObtainStyledAttributes, index, this.f3494l);
                        break;
                    case 29:
                        this.f3496m = d.m(typedArrayObtainStyledAttributes, index, this.f3496m);
                        break;
                    case 30 /* 30 */:
                        this.M = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.M);
                        break;
                    case 31:
                        this.f3509u = d.m(typedArrayObtainStyledAttributes, index, this.f3509u);
                        break;
                    case 32:
                        this.f3510v = d.m(typedArrayObtainStyledAttributes, index, this.f3510v);
                        break;
                    case 33:
                        this.J = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.J);
                        break;
                    case 34:
                        this.f3500o = d.m(typedArrayObtainStyledAttributes, index, this.f3500o);
                        break;
                    case 35:
                        this.f3498n = d.m(typedArrayObtainStyledAttributes, index, this.f3498n);
                        break;
                    case 36:
                        this.f3514z = typedArrayObtainStyledAttributes.getFloat(index, this.f3514z);
                        break;
                    case 37:
                        this.W = typedArrayObtainStyledAttributes.getFloat(index, this.W);
                        break;
                    case 38:
                        this.V = typedArrayObtainStyledAttributes.getFloat(index, this.V);
                        break;
                    case 39:
                        this.X = typedArrayObtainStyledAttributes.getInt(index, this.X);
                        break;
                    case 40:
                        this.Y = typedArrayObtainStyledAttributes.getInt(index, this.Y);
                        break;
                    case 41:
                        d.n(this, typedArrayObtainStyledAttributes, index, 0);
                        break;
                    case 42:
                        d.n(this, typedArrayObtainStyledAttributes, index, 1);
                        break;
                    default:
                        switch (i11) {
                            case 61:
                                this.B = d.m(typedArrayObtainStyledAttributes, index, this.B);
                                break;
                            case 62:
                                this.C = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.C);
                                break;
                            case 63:
                                this.D = typedArrayObtainStyledAttributes.getFloat(index, this.D);
                                break;
                            default:
                                switch (i11) {
                                    case 69:
                                        this.f3483f0 = typedArrayObtainStyledAttributes.getFloat(index, 1.0f);
                                        break;
                                    case 70:
                                        this.f3485g0 = typedArrayObtainStyledAttributes.getFloat(index, 1.0f);
                                        break;
                                    case 71:
                                        Log.e("ConstraintSet", "CURRENTLY UNSUPPORTED");
                                        break;
                                    case 72:
                                        this.f3487h0 = typedArrayObtainStyledAttributes.getInt(index, this.f3487h0);
                                        break;
                                    case 73:
                                        this.f3489i0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f3489i0);
                                        break;
                                    case 74:
                                        this.f3495l0 = typedArrayObtainStyledAttributes.getString(index);
                                        break;
                                    case 75:
                                        this.f3503p0 = typedArrayObtainStyledAttributes.getBoolean(index, this.f3503p0);
                                        break;
                                    case 76:
                                        this.f3505q0 = typedArrayObtainStyledAttributes.getInt(index, this.f3505q0);
                                        break;
                                    case 77:
                                        this.f3507s = d.m(typedArrayObtainStyledAttributes, index, this.f3507s);
                                        break;
                                    case 78:
                                        this.f3508t = d.m(typedArrayObtainStyledAttributes, index, this.f3508t);
                                        break;
                                    case 79:
                                        this.U = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.U);
                                        break;
                                    case 80:
                                        this.N = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.N);
                                        break;
                                    case 81:
                                        this.Z = typedArrayObtainStyledAttributes.getInt(index, this.Z);
                                        break;
                                    case 82:
                                        this.f3473a0 = typedArrayObtainStyledAttributes.getInt(index, this.f3473a0);
                                        break;
                                    case 83:
                                        this.f3477c0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f3477c0);
                                        break;
                                    case 84:
                                        this.f3475b0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f3475b0);
                                        break;
                                    case 85:
                                        this.f3481e0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f3481e0);
                                        break;
                                    case 86:
                                        this.f3479d0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f3479d0);
                                        break;
                                    case 87:
                                        this.f3499n0 = typedArrayObtainStyledAttributes.getBoolean(index, this.f3499n0);
                                        break;
                                    case 88:
                                        this.f3501o0 = typedArrayObtainStyledAttributes.getBoolean(index, this.f3501o0);
                                        break;
                                    case 89:
                                        this.f3497m0 = typedArrayObtainStyledAttributes.getString(index);
                                        break;
                                    case 90:
                                        this.f3488i = typedArrayObtainStyledAttributes.getBoolean(index, this.f3488i);
                                        break;
                                    case 91:
                                        Log.w("ConstraintSet", "unused attribute 0x" + Integer.toHexString(index) + "   " + f3471r0.get(index));
                                        break;
                                    default:
                                        Log.w("ConstraintSet", "Unknown attribute 0x" + Integer.toHexString(index) + "   " + f3471r0.get(index));
                                        break;
                                }
                                break;
                        }
                        break;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static class c {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private static SparseIntArray f3515o;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f3516a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f3517b = -1;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f3518c = 0;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public String f3519d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f3520e = -1;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f3521f = 0;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public float f3522g = Float.NaN;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f3523h = -1;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public float f3524i = Float.NaN;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public float f3525j = Float.NaN;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public int f3526k = -1;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public String f3527l = null;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public int f3528m = -3;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public int f3529n = -1;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f3515o = sparseIntArray;
            sparseIntArray.append(h.G6, 1);
            f3515o.append(h.I6, 2);
            f3515o.append(h.M6, 3);
            f3515o.append(h.F6, 4);
            f3515o.append(h.E6, 5);
            f3515o.append(h.D6, 6);
            f3515o.append(h.H6, 7);
            f3515o.append(h.L6, 8);
            f3515o.append(h.K6, 9);
            f3515o.append(h.J6, 10);
        }

        public void a(c cVar) {
            this.f3516a = cVar.f3516a;
            this.f3517b = cVar.f3517b;
            this.f3519d = cVar.f3519d;
            this.f3520e = cVar.f3520e;
            this.f3521f = cVar.f3521f;
            this.f3524i = cVar.f3524i;
            this.f3522g = cVar.f3522g;
            this.f3523h = cVar.f3523h;
        }

        void b(Context context, AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, h.C6);
            this.f3516a = true;
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                switch (f3515o.get(index)) {
                    case 1:
                        this.f3524i = typedArrayObtainStyledAttributes.getFloat(index, this.f3524i);
                        break;
                    case 2:
                        this.f3520e = typedArrayObtainStyledAttributes.getInt(index, this.f3520e);
                        break;
                    case 3:
                        if (typedArrayObtainStyledAttributes.peekValue(index).type == 3) {
                            this.f3519d = typedArrayObtainStyledAttributes.getString(index);
                        } else {
                            this.f3519d = j3.a.f12688c[typedArrayObtainStyledAttributes.getInteger(index, 0)];
                        }
                        break;
                    case 4:
                        this.f3521f = typedArrayObtainStyledAttributes.getInt(index, 0);
                        break;
                    case 5:
                        this.f3517b = d.m(typedArrayObtainStyledAttributes, index, this.f3517b);
                        break;
                    case 6:
                        this.f3518c = typedArrayObtainStyledAttributes.getInteger(index, this.f3518c);
                        break;
                    case 7:
                        this.f3522g = typedArrayObtainStyledAttributes.getFloat(index, this.f3522g);
                        break;
                    case 8:
                        this.f3526k = typedArrayObtainStyledAttributes.getInteger(index, this.f3526k);
                        break;
                    case d5.g.HASACTION_FIELD_NUMBER /* 9 */:
                        this.f3525j = typedArrayObtainStyledAttributes.getFloat(index, this.f3525j);
                        break;
                    case d5.g.HAS_IMAGE_DESCRIPTION_FIELD_NUMBER /* 10 */:
                        int i11 = typedArrayObtainStyledAttributes.peekValue(index).type;
                        if (i11 == 1) {
                            int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                            this.f3529n = resourceId;
                            if (resourceId != -1) {
                                this.f3528m = -2;
                            }
                        } else if (i11 == 3) {
                            String string = typedArrayObtainStyledAttributes.getString(index);
                            this.f3527l = string;
                            if (string.indexOf("/") > 0) {
                                this.f3529n = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                                this.f3528m = -2;
                            } else {
                                this.f3528m = -1;
                            }
                        } else {
                            this.f3528m = typedArrayObtainStyledAttributes.getInteger(index, this.f3529n);
                        }
                        break;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* JADX INFO: renamed from: androidx.constraintlayout.widget.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static class C0054d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f3530a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f3531b = 0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f3532c = 0;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public float f3533d = 1.0f;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public float f3534e = Float.NaN;

        public void a(C0054d c0054d) {
            this.f3530a = c0054d.f3530a;
            this.f3531b = c0054d.f3531b;
            this.f3533d = c0054d.f3533d;
            this.f3534e = c0054d.f3534e;
            this.f3532c = c0054d.f3532c;
        }

        void b(Context context, AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, h.X6);
            this.f3530a = true;
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                if (index == h.Z6) {
                    this.f3533d = typedArrayObtainStyledAttributes.getFloat(index, this.f3533d);
                } else if (index == h.Y6) {
                    this.f3531b = typedArrayObtainStyledAttributes.getInt(index, this.f3531b);
                    this.f3531b = d.f3443f[this.f3531b];
                } else if (index == h.f3568b7) {
                    this.f3532c = typedArrayObtainStyledAttributes.getInt(index, this.f3532c);
                } else if (index == h.f3559a7) {
                    this.f3534e = typedArrayObtainStyledAttributes.getFloat(index, this.f3534e);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static class e {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private static SparseIntArray f3535o;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f3536a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public float f3537b = 0.0f;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f3538c = 0.0f;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public float f3539d = 0.0f;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public float f3540e = 1.0f;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public float f3541f = 1.0f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public float f3542g = Float.NaN;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public float f3543h = Float.NaN;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f3544i = -1;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public float f3545j = 0.0f;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public float f3546k = 0.0f;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public float f3547l = 0.0f;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public boolean f3548m = false;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public float f3549n = 0.0f;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f3535o = sparseIntArray;
            sparseIntArray.append(h.f3757w7, 1);
            f3535o.append(h.f3766x7, 2);
            f3535o.append(h.f3775y7, 3);
            f3535o.append(h.f3739u7, 4);
            f3535o.append(h.f3748v7, 5);
            f3535o.append(h.f3703q7, 6);
            f3535o.append(h.f3712r7, 7);
            f3535o.append(h.f3721s7, 8);
            f3535o.append(h.f3730t7, 9);
            f3535o.append(h.f3784z7, 10);
            f3535o.append(h.A7, 11);
            f3535o.append(h.B7, 12);
        }

        public void a(e eVar) {
            this.f3536a = eVar.f3536a;
            this.f3537b = eVar.f3537b;
            this.f3538c = eVar.f3538c;
            this.f3539d = eVar.f3539d;
            this.f3540e = eVar.f3540e;
            this.f3541f = eVar.f3541f;
            this.f3542g = eVar.f3542g;
            this.f3543h = eVar.f3543h;
            this.f3544i = eVar.f3544i;
            this.f3545j = eVar.f3545j;
            this.f3546k = eVar.f3546k;
            this.f3547l = eVar.f3547l;
            this.f3548m = eVar.f3548m;
            this.f3549n = eVar.f3549n;
        }

        void b(Context context, AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, h.f3694p7);
            this.f3536a = true;
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                switch (f3535o.get(index)) {
                    case 1:
                        this.f3537b = typedArrayObtainStyledAttributes.getFloat(index, this.f3537b);
                        break;
                    case 2:
                        this.f3538c = typedArrayObtainStyledAttributes.getFloat(index, this.f3538c);
                        break;
                    case 3:
                        this.f3539d = typedArrayObtainStyledAttributes.getFloat(index, this.f3539d);
                        break;
                    case 4:
                        this.f3540e = typedArrayObtainStyledAttributes.getFloat(index, this.f3540e);
                        break;
                    case 5:
                        this.f3541f = typedArrayObtainStyledAttributes.getFloat(index, this.f3541f);
                        break;
                    case 6:
                        this.f3542g = typedArrayObtainStyledAttributes.getDimension(index, this.f3542g);
                        break;
                    case 7:
                        this.f3543h = typedArrayObtainStyledAttributes.getDimension(index, this.f3543h);
                        break;
                    case 8:
                        this.f3545j = typedArrayObtainStyledAttributes.getDimension(index, this.f3545j);
                        break;
                    case d5.g.HASACTION_FIELD_NUMBER /* 9 */:
                        this.f3546k = typedArrayObtainStyledAttributes.getDimension(index, this.f3546k);
                        break;
                    case d5.g.HAS_IMAGE_DESCRIPTION_FIELD_NUMBER /* 10 */:
                        this.f3547l = typedArrayObtainStyledAttributes.getDimension(index, this.f3547l);
                        break;
                    case d5.g.HAS_IMAGE_COLOR_FILTER_FIELD_NUMBER /* 11 */:
                        this.f3548m = true;
                        this.f3549n = typedArrayObtainStyledAttributes.getDimension(index, this.f3549n);
                        break;
                    case 12:
                        this.f3544i = d.m(typedArrayObtainStyledAttributes, index, this.f3544i);
                        break;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    static {
        f3444g.append(h.A0, 25);
        f3444g.append(h.B0, 26);
        f3444g.append(h.D0, 29);
        f3444g.append(h.E0, 30);
        f3444g.append(h.K0, 36);
        f3444g.append(h.J0, 35);
        f3444g.append(h.f3615h0, 4);
        f3444g.append(h.f3606g0, 3);
        f3444g.append(h.f3570c0, 1);
        f3444g.append(h.f3588e0, 91);
        f3444g.append(h.f3579d0, 92);
        f3444g.append(h.T0, 6);
        f3444g.append(h.U0, 7);
        f3444g.append(h.f3678o0, 17);
        f3444g.append(h.f3687p0, 18);
        f3444g.append(h.f3696q0, 19);
        f3444g.append(h.Y, 99);
        f3444g.append(h.f3731u, 27);
        f3444g.append(h.F0, 32);
        f3444g.append(h.G0, 33);
        f3444g.append(h.f3669n0, 10);
        f3444g.append(h.f3660m0, 9);
        f3444g.append(h.X0, 13);
        f3444g.append(h.f3553a1, 16);
        f3444g.append(h.Y0, 14);
        f3444g.append(h.V0, 11);
        f3444g.append(h.Z0, 15);
        f3444g.append(h.W0, 12);
        f3444g.append(h.N0, 40);
        f3444g.append(h.f3768y0, 39);
        f3444g.append(h.f3759x0, 41);
        f3444g.append(h.M0, 42);
        f3444g.append(h.f3750w0, 20);
        f3444g.append(h.L0, 37);
        f3444g.append(h.f3651l0, 5);
        f3444g.append(h.f3777z0, 87);
        f3444g.append(h.I0, 87);
        f3444g.append(h.C0, 87);
        f3444g.append(h.f3597f0, 87);
        f3444g.append(h.f3561b0, 87);
        f3444g.append(h.f3776z, 24);
        f3444g.append(h.B, 28);
        f3444g.append(h.N, 31);
        f3444g.append(h.O, 8);
        f3444g.append(h.A, 34);
        f3444g.append(h.C, 2);
        f3444g.append(h.f3758x, 23);
        f3444g.append(h.f3767y, 21);
        f3444g.append(h.O0, 95);
        f3444g.append(h.f3705r0, 96);
        f3444g.append(h.f3749w, 22);
        f3444g.append(h.D, 43);
        f3444g.append(h.Q, 44);
        f3444g.append(h.L, 45);
        f3444g.append(h.M, 46);
        f3444g.append(h.K, 60);
        f3444g.append(h.I, 47);
        f3444g.append(h.J, 48);
        f3444g.append(h.E, 49);
        f3444g.append(h.F, 50);
        f3444g.append(h.G, 51);
        f3444g.append(h.H, 52);
        f3444g.append(h.P, 53);
        f3444g.append(h.P0, 54);
        f3444g.append(h.f3714s0, 55);
        f3444g.append(h.Q0, 56);
        f3444g.append(h.f3723t0, 57);
        f3444g.append(h.R0, 58);
        f3444g.append(h.f3732u0, 59);
        f3444g.append(h.f3624i0, 61);
        f3444g.append(h.f3642k0, 62);
        f3444g.append(h.f3633j0, 63);
        f3444g.append(h.R, 64);
        f3444g.append(h.f3643k1, 65);
        f3444g.append(h.X, 66);
        f3444g.append(h.f3652l1, 67);
        f3444g.append(h.f3580d1, 79);
        f3444g.append(h.f3740v, 38);
        f3444g.append(h.f3571c1, 68);
        f3444g.append(h.S0, 69);
        f3444g.append(h.f3741v0, 70);
        f3444g.append(h.f3562b1, 97);
        f3444g.append(h.V, 71);
        f3444g.append(h.T, 72);
        f3444g.append(h.U, 73);
        f3444g.append(h.W, 74);
        f3444g.append(h.S, 75);
        f3444g.append(h.f3589e1, 76);
        f3444g.append(h.H0, 77);
        f3444g.append(h.f3661m1, 78);
        f3444g.append(h.f3552a0, 80);
        f3444g.append(h.Z, 81);
        f3444g.append(h.f3598f1, 82);
        f3444g.append(h.f3634j1, 83);
        f3444g.append(h.f3625i1, 84);
        f3444g.append(h.f3616h1, 85);
        f3444g.append(h.f3607g1, 86);
        f3445h.append(h.f3700q4, 6);
        f3445h.append(h.f3700q4, 7);
        f3445h.append(h.f3654l3, 27);
        f3445h.append(h.f3727t4, 13);
        f3445h.append(h.f3754w4, 16);
        f3445h.append(h.f3736u4, 14);
        f3445h.append(h.f3709r4, 11);
        f3445h.append(h.f3745v4, 15);
        f3445h.append(h.f3718s4, 12);
        f3445h.append(h.f3646k4, 40);
        f3445h.append(h.f3583d4, 39);
        f3445h.append(h.f3574c4, 41);
        f3445h.append(h.f3637j4, 42);
        f3445h.append(h.f3565b4, 20);
        f3445h.append(h.f3628i4, 37);
        f3445h.append(h.V3, 5);
        f3445h.append(h.f3592e4, 87);
        f3445h.append(h.f3619h4, 87);
        f3445h.append(h.f3601f4, 87);
        f3445h.append(h.S3, 87);
        f3445h.append(h.R3, 87);
        f3445h.append(h.f3699q3, 24);
        f3445h.append(h.f3717s3, 28);
        f3445h.append(h.E3, 31);
        f3445h.append(h.F3, 8);
        f3445h.append(h.f3708r3, 34);
        f3445h.append(h.f3726t3, 2);
        f3445h.append(h.f3681o3, 23);
        f3445h.append(h.f3690p3, 21);
        f3445h.append(h.f3655l4, 95);
        f3445h.append(h.W3, 96);
        f3445h.append(h.f3672n3, 22);
        f3445h.append(h.f3735u3, 43);
        f3445h.append(h.H3, 44);
        f3445h.append(h.C3, 45);
        f3445h.append(h.D3, 46);
        f3445h.append(h.B3, 60);
        f3445h.append(h.f3780z3, 47);
        f3445h.append(h.A3, 48);
        f3445h.append(h.f3744v3, 49);
        f3445h.append(h.f3753w3, 50);
        f3445h.append(h.f3762x3, 51);
        f3445h.append(h.f3771y3, 52);
        f3445h.append(h.G3, 53);
        f3445h.append(h.f3664m4, 54);
        f3445h.append(h.X3, 55);
        f3445h.append(h.f3673n4, 56);
        f3445h.append(h.Y3, 57);
        f3445h.append(h.f3682o4, 58);
        f3445h.append(h.Z3, 59);
        f3445h.append(h.U3, 62);
        f3445h.append(h.T3, 63);
        f3445h.append(h.I3, 64);
        f3445h.append(h.H4, 65);
        f3445h.append(h.O3, 66);
        f3445h.append(h.I4, 67);
        f3445h.append(h.f3781z4, 79);
        f3445h.append(h.f3663m3, 38);
        f3445h.append(h.A4, 98);
        f3445h.append(h.f3772y4, 68);
        f3445h.append(h.f3691p4, 69);
        f3445h.append(h.f3556a4, 70);
        f3445h.append(h.M3, 71);
        f3445h.append(h.K3, 72);
        f3445h.append(h.L3, 73);
        f3445h.append(h.N3, 74);
        f3445h.append(h.J3, 75);
        f3445h.append(h.B4, 76);
        f3445h.append(h.f3610g4, 77);
        f3445h.append(h.J4, 78);
        f3445h.append(h.Q3, 80);
        f3445h.append(h.P3, 81);
        f3445h.append(h.C4, 82);
        f3445h.append(h.G4, 83);
        f3445h.append(h.F4, 84);
        f3445h.append(h.E4, 85);
        f3445h.append(h.D4, 86);
        f3445h.append(h.f3763x4, 97);
    }

    private int[] h(View view, String str) {
        int iIntValue;
        Object objG;
        String[] strArrSplit = str.split(",");
        Context context = view.getContext();
        int[] iArr = new int[strArrSplit.length];
        int i10 = 0;
        int i11 = 0;
        while (i10 < strArrSplit.length) {
            String strTrim = strArrSplit[i10].trim();
            try {
                iIntValue = g.class.getField(strTrim).getInt(null);
            } catch (Exception unused) {
                iIntValue = 0;
            }
            if (iIntValue == 0) {
                iIntValue = context.getResources().getIdentifier(strTrim, "id", context.getPackageName());
            }
            if (iIntValue == 0 && view.isInEditMode() && (view.getParent() instanceof ConstraintLayout) && (objG = ((ConstraintLayout) view.getParent()).g(0, strTrim)) != null && (objG instanceof Integer)) {
                iIntValue = ((Integer) objG).intValue();
            }
            iArr[i11] = iIntValue;
            i10++;
            i11++;
        }
        return i11 != strArrSplit.length ? Arrays.copyOf(iArr, i11) : iArr;
    }

    private a i(Context context, AttributeSet attributeSet, boolean z10) {
        a aVar = new a();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, z10 ? h.f3645k3 : h.f3722t);
        q(context, aVar, typedArrayObtainStyledAttributes, z10);
        typedArrayObtainStyledAttributes.recycle();
        return aVar;
    }

    private a j(int i10) {
        if (!this.f3450e.containsKey(Integer.valueOf(i10))) {
            this.f3450e.put(Integer.valueOf(i10), new a());
        }
        return (a) this.f3450e.get(Integer.valueOf(i10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int m(TypedArray typedArray, int i10, int i11) {
        int resourceId = typedArray.getResourceId(i10, i11);
        return resourceId == -1 ? typedArray.getInt(i10, -1) : resourceId;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0032  */
    /* JADX WARN: Code duplicated, block: B:23:0x0036  */
    /* JADX WARN: Code duplicated, block: B:25:0x003b  */
    /* JADX WARN: Code duplicated, block: B:27:0x0040  */
    /* JADX WARN: Code duplicated, block: B:29:0x0044  */
    /* JADX WARN: Code duplicated, block: B:31:0x0048  */
    /* JADX WARN: Code duplicated, block: B:33:0x004d  */
    /* JADX WARN: Code duplicated, block: B:35:0x0052  */
    /* JADX WARN: Code duplicated, block: B:37:0x0056  */
    /* JADX WARN: Code duplicated, block: B:39:0x005a  */
    /* JADX WARN: Code duplicated, block: B:41:0x0065  */
    /* JADX WARN: Code duplicated, block: B:45:? A[RETURN, SYNTHETIC] */
    static void n(Object obj, TypedArray typedArray, int i10, int i11) {
        int dimensionPixelSize;
        boolean z10;
        a.C0053a c0053a;
        b bVar;
        ConstraintLayout.b bVar2;
        if (obj == null) {
            return;
        }
        int i12 = typedArray.peekValue(i10).type;
        if (i12 == 3) {
            o(obj, typedArray.getString(i10), i11);
            return;
        }
        int i13 = 0;
        if (i12 != 5) {
            dimensionPixelSize = typedArray.getInt(i10, 0);
            if (dimensionPixelSize != -4) {
                if (dimensionPixelSize != -3 && (dimensionPixelSize == -2 || dimensionPixelSize == -1)) {
                }
                z10 = false;
            } else {
                z10 = true;
                i13 = -2;
            }
            if (obj instanceof ConstraintLayout.b) {
                bVar2 = (ConstraintLayout.b) obj;
                if (i11 == 0) {
                    ((ViewGroup.MarginLayoutParams) bVar2).width = i13;
                    bVar2.f3344a0 = z10;
                    return;
                } else {
                    ((ViewGroup.MarginLayoutParams) bVar2).height = i13;
                    bVar2.f3346b0 = z10;
                    return;
                }
            }
            if (obj instanceof b) {
                bVar = (b) obj;
                if (i11 == 0) {
                    bVar.f3478d = i13;
                    bVar.f3499n0 = z10;
                    return;
                } else {
                    bVar.f3480e = i13;
                    bVar.f3501o0 = z10;
                    return;
                }
            }
            if (obj instanceof a.C0053a) {
                c0053a = (a.C0053a) obj;
                if (i11 == 0) {
                    c0053a.b(23, i13);
                    c0053a.d(80, z10);
                } else {
                    c0053a.b(21, i13);
                    c0053a.d(81, z10);
                }
            }
        }
        dimensionPixelSize = typedArray.getDimensionPixelSize(i10, 0);
        i13 = dimensionPixelSize;
        z10 = false;
        if (obj instanceof ConstraintLayout.b) {
            bVar2 = (ConstraintLayout.b) obj;
            if (i11 == 0) {
                ((ViewGroup.MarginLayoutParams) bVar2).width = i13;
                bVar2.f3344a0 = z10;
                return;
            } else {
                ((ViewGroup.MarginLayoutParams) bVar2).height = i13;
                bVar2.f3346b0 = z10;
                return;
            }
        }
        if (obj instanceof b) {
            bVar = (b) obj;
            if (i11 == 0) {
                bVar.f3478d = i13;
                bVar.f3499n0 = z10;
                return;
            } else {
                bVar.f3480e = i13;
                bVar.f3501o0 = z10;
                return;
            }
        }
        if (obj instanceof a.C0053a) {
            c0053a = (a.C0053a) obj;
            if (i11 == 0) {
                c0053a.b(23, i13);
                c0053a.d(80, z10);
            } else {
                c0053a.b(21, i13);
                c0053a.d(81, z10);
            }
        }
    }

    static void o(Object obj, String str, int i10) {
        if (str == null) {
            return;
        }
        int iIndexOf = str.indexOf(61);
        int length = str.length();
        if (iIndexOf <= 0 || iIndexOf >= length - 1) {
            return;
        }
        String strSubstring = str.substring(0, iIndexOf);
        String strSubstring2 = str.substring(iIndexOf + 1);
        if (strSubstring2.length() > 0) {
            String strTrim = strSubstring.trim();
            String strTrim2 = strSubstring2.trim();
            if ("ratio".equalsIgnoreCase(strTrim)) {
                if (obj instanceof ConstraintLayout.b) {
                    ConstraintLayout.b bVar = (ConstraintLayout.b) obj;
                    if (i10 == 0) {
                        ((ViewGroup.MarginLayoutParams) bVar).width = 0;
                    } else {
                        ((ViewGroup.MarginLayoutParams) bVar).height = 0;
                    }
                    p(bVar, strTrim2);
                    return;
                }
                if (obj instanceof b) {
                    ((b) obj).A = strTrim2;
                    return;
                } else {
                    if (obj instanceof a.C0053a) {
                        ((a.C0053a) obj).c(5, strTrim2);
                        return;
                    }
                    return;
                }
            }
            try {
                if ("weight".equalsIgnoreCase(strTrim)) {
                    float f10 = Float.parseFloat(strTrim2);
                    if (obj instanceof ConstraintLayout.b) {
                        ConstraintLayout.b bVar2 = (ConstraintLayout.b) obj;
                        if (i10 == 0) {
                            ((ViewGroup.MarginLayoutParams) bVar2).width = 0;
                            bVar2.L = f10;
                            return;
                        } else {
                            ((ViewGroup.MarginLayoutParams) bVar2).height = 0;
                            bVar2.M = f10;
                            return;
                        }
                    }
                    if (obj instanceof b) {
                        b bVar3 = (b) obj;
                        if (i10 == 0) {
                            bVar3.f3478d = 0;
                            bVar3.W = f10;
                            return;
                        } else {
                            bVar3.f3480e = 0;
                            bVar3.V = f10;
                            return;
                        }
                    }
                    if (obj instanceof a.C0053a) {
                        a.C0053a c0053a = (a.C0053a) obj;
                        if (i10 == 0) {
                            c0053a.b(23, 0);
                            c0053a.a(39, f10);
                            return;
                        } else {
                            c0053a.b(21, 0);
                            c0053a.a(40, f10);
                            return;
                        }
                    }
                    return;
                }
                if ("parent".equalsIgnoreCase(strTrim)) {
                    float fMax = Math.max(0.0f, Math.min(1.0f, Float.parseFloat(strTrim2)));
                    if (obj instanceof ConstraintLayout.b) {
                        ConstraintLayout.b bVar4 = (ConstraintLayout.b) obj;
                        if (i10 == 0) {
                            ((ViewGroup.MarginLayoutParams) bVar4).width = 0;
                            bVar4.V = fMax;
                            bVar4.P = 2;
                            return;
                        } else {
                            ((ViewGroup.MarginLayoutParams) bVar4).height = 0;
                            bVar4.W = fMax;
                            bVar4.Q = 2;
                            return;
                        }
                    }
                    if (obj instanceof b) {
                        b bVar5 = (b) obj;
                        if (i10 == 0) {
                            bVar5.f3478d = 0;
                            bVar5.f3483f0 = fMax;
                            bVar5.Z = 2;
                            return;
                        } else {
                            bVar5.f3480e = 0;
                            bVar5.f3485g0 = fMax;
                            bVar5.f3473a0 = 2;
                            return;
                        }
                    }
                    if (obj instanceof a.C0053a) {
                        a.C0053a c0053a2 = (a.C0053a) obj;
                        if (i10 == 0) {
                            c0053a2.b(23, 0);
                            c0053a2.b(54, 2);
                        } else {
                            c0053a2.b(21, 0);
                            c0053a2.b(55, 2);
                        }
                    }
                }
            } catch (NumberFormatException unused) {
            }
        }
    }

    static void p(ConstraintLayout.b bVar, String str) {
        float fAbs = Float.NaN;
        int i10 = -1;
        if (str != null) {
            int length = str.length();
            int iIndexOf = str.indexOf(44);
            int i11 = 0;
            if (iIndexOf > 0 && iIndexOf < length - 1) {
                String strSubstring = str.substring(0, iIndexOf);
                if (strSubstring.equalsIgnoreCase("W")) {
                    i10 = 0;
                } else if (strSubstring.equalsIgnoreCase("H")) {
                    i10 = 1;
                }
                i11 = iIndexOf + 1;
            }
            int iIndexOf2 = str.indexOf(58);
            try {
                if (iIndexOf2 < 0 || iIndexOf2 >= length - 1) {
                    String strSubstring2 = str.substring(i11);
                    if (strSubstring2.length() > 0) {
                        fAbs = Float.parseFloat(strSubstring2);
                    }
                } else {
                    String strSubstring3 = str.substring(i11, iIndexOf2);
                    String strSubstring4 = str.substring(iIndexOf2 + 1);
                    if (strSubstring3.length() > 0 && strSubstring4.length() > 0) {
                        float f10 = Float.parseFloat(strSubstring3);
                        float f11 = Float.parseFloat(strSubstring4);
                        if (f10 > 0.0f && f11 > 0.0f) {
                            fAbs = i10 == 1 ? Math.abs(f11 / f10) : Math.abs(f10 / f11);
                        }
                    }
                }
            } catch (NumberFormatException unused) {
            }
        }
        bVar.I = str;
        bVar.J = fAbs;
        bVar.K = i10;
    }

    private void q(Context context, a aVar, TypedArray typedArray, boolean z10) {
        if (z10) {
            r(context, aVar, typedArray);
            return;
        }
        int indexCount = typedArray.getIndexCount();
        for (int i10 = 0; i10 < indexCount; i10++) {
            int index = typedArray.getIndex(i10);
            if (index != h.f3740v && h.N != index && h.O != index) {
                aVar.f3454d.f3516a = true;
                aVar.f3455e.f3474b = true;
                aVar.f3453c.f3530a = true;
                aVar.f3456f.f3536a = true;
            }
            switch (f3444g.get(index)) {
                case 1:
                    b bVar = aVar.f3455e;
                    bVar.f3506r = m(typedArray, index, bVar.f3506r);
                    break;
                case 2:
                    b bVar2 = aVar.f3455e;
                    bVar2.K = typedArray.getDimensionPixelSize(index, bVar2.K);
                    break;
                case 3:
                    b bVar3 = aVar.f3455e;
                    bVar3.f3504q = m(typedArray, index, bVar3.f3504q);
                    break;
                case 4:
                    b bVar4 = aVar.f3455e;
                    bVar4.f3502p = m(typedArray, index, bVar4.f3502p);
                    break;
                case 5:
                    aVar.f3455e.A = typedArray.getString(index);
                    break;
                case 6:
                    b bVar5 = aVar.f3455e;
                    bVar5.E = typedArray.getDimensionPixelOffset(index, bVar5.E);
                    break;
                case 7:
                    b bVar6 = aVar.f3455e;
                    bVar6.F = typedArray.getDimensionPixelOffset(index, bVar6.F);
                    break;
                case 8:
                    b bVar7 = aVar.f3455e;
                    bVar7.L = typedArray.getDimensionPixelSize(index, bVar7.L);
                    break;
                case d5.g.HASACTION_FIELD_NUMBER /* 9 */:
                    b bVar8 = aVar.f3455e;
                    bVar8.f3512x = m(typedArray, index, bVar8.f3512x);
                    break;
                case d5.g.HAS_IMAGE_DESCRIPTION_FIELD_NUMBER /* 10 */:
                    b bVar9 = aVar.f3455e;
                    bVar9.f3511w = m(typedArray, index, bVar9.f3511w);
                    break;
                case d5.g.HAS_IMAGE_COLOR_FILTER_FIELD_NUMBER /* 11 */:
                    b bVar10 = aVar.f3455e;
                    bVar10.R = typedArray.getDimensionPixelSize(index, bVar10.R);
                    break;
                case 12:
                    b bVar11 = aVar.f3455e;
                    bVar11.S = typedArray.getDimensionPixelSize(index, bVar11.S);
                    break;
                case 13:
                    b bVar12 = aVar.f3455e;
                    bVar12.O = typedArray.getDimensionPixelSize(index, bVar12.O);
                    break;
                case 14:
                    b bVar13 = aVar.f3455e;
                    bVar13.Q = typedArray.getDimensionPixelSize(index, bVar13.Q);
                    break;
                case 15:
                    b bVar14 = aVar.f3455e;
                    bVar14.T = typedArray.getDimensionPixelSize(index, bVar14.T);
                    break;
                case 16:
                    b bVar15 = aVar.f3455e;
                    bVar15.P = typedArray.getDimensionPixelSize(index, bVar15.P);
                    break;
                case 17:
                    b bVar16 = aVar.f3455e;
                    bVar16.f3482f = typedArray.getDimensionPixelOffset(index, bVar16.f3482f);
                    break;
                case 18:
                    b bVar17 = aVar.f3455e;
                    bVar17.f3484g = typedArray.getDimensionPixelOffset(index, bVar17.f3484g);
                    break;
                case 19:
                    b bVar18 = aVar.f3455e;
                    bVar18.f3486h = typedArray.getFloat(index, bVar18.f3486h);
                    break;
                case 20:
                    b bVar19 = aVar.f3455e;
                    bVar19.f3513y = typedArray.getFloat(index, bVar19.f3513y);
                    break;
                case 21:
                    b bVar20 = aVar.f3455e;
                    bVar20.f3480e = typedArray.getLayoutDimension(index, bVar20.f3480e);
                    break;
                case 22:
                    C0054d c0054d = aVar.f3453c;
                    c0054d.f3531b = typedArray.getInt(index, c0054d.f3531b);
                    C0054d c0054d2 = aVar.f3453c;
                    c0054d2.f3531b = f3443f[c0054d2.f3531b];
                    break;
                case 23:
                    b bVar21 = aVar.f3455e;
                    bVar21.f3478d = typedArray.getLayoutDimension(index, bVar21.f3478d);
                    break;
                case 24:
                    b bVar22 = aVar.f3455e;
                    bVar22.H = typedArray.getDimensionPixelSize(index, bVar22.H);
                    break;
                case 25:
                    b bVar23 = aVar.f3455e;
                    bVar23.f3490j = m(typedArray, index, bVar23.f3490j);
                    break;
                case 26:
                    b bVar24 = aVar.f3455e;
                    bVar24.f3492k = m(typedArray, index, bVar24.f3492k);
                    break;
                case 27:
                    b bVar25 = aVar.f3455e;
                    bVar25.G = typedArray.getInt(index, bVar25.G);
                    break;
                case 28:
                    b bVar26 = aVar.f3455e;
                    bVar26.I = typedArray.getDimensionPixelSize(index, bVar26.I);
                    break;
                case 29:
                    b bVar27 = aVar.f3455e;
                    bVar27.f3494l = m(typedArray, index, bVar27.f3494l);
                    break;
                case 30 /* 30 */:
                    b bVar28 = aVar.f3455e;
                    bVar28.f3496m = m(typedArray, index, bVar28.f3496m);
                    break;
                case 31:
                    b bVar29 = aVar.f3455e;
                    bVar29.M = typedArray.getDimensionPixelSize(index, bVar29.M);
                    break;
                case 32:
                    b bVar30 = aVar.f3455e;
                    bVar30.f3509u = m(typedArray, index, bVar30.f3509u);
                    break;
                case 33:
                    b bVar31 = aVar.f3455e;
                    bVar31.f3510v = m(typedArray, index, bVar31.f3510v);
                    break;
                case 34:
                    b bVar32 = aVar.f3455e;
                    bVar32.J = typedArray.getDimensionPixelSize(index, bVar32.J);
                    break;
                case 35:
                    b bVar33 = aVar.f3455e;
                    bVar33.f3500o = m(typedArray, index, bVar33.f3500o);
                    break;
                case 36:
                    b bVar34 = aVar.f3455e;
                    bVar34.f3498n = m(typedArray, index, bVar34.f3498n);
                    break;
                case 37:
                    b bVar35 = aVar.f3455e;
                    bVar35.f3514z = typedArray.getFloat(index, bVar35.f3514z);
                    break;
                case 38:
                    aVar.f3451a = typedArray.getResourceId(index, aVar.f3451a);
                    break;
                case 39:
                    b bVar36 = aVar.f3455e;
                    bVar36.W = typedArray.getFloat(index, bVar36.W);
                    break;
                case 40:
                    b bVar37 = aVar.f3455e;
                    bVar37.V = typedArray.getFloat(index, bVar37.V);
                    break;
                case 41:
                    b bVar38 = aVar.f3455e;
                    bVar38.X = typedArray.getInt(index, bVar38.X);
                    break;
                case 42:
                    b bVar39 = aVar.f3455e;
                    bVar39.Y = typedArray.getInt(index, bVar39.Y);
                    break;
                case 43:
                    C0054d c0054d3 = aVar.f3453c;
                    c0054d3.f3533d = typedArray.getFloat(index, c0054d3.f3533d);
                    break;
                case 44:
                    e eVar = aVar.f3456f;
                    eVar.f3548m = true;
                    eVar.f3549n = typedArray.getDimension(index, eVar.f3549n);
                    break;
                case 45:
                    e eVar2 = aVar.f3456f;
                    eVar2.f3538c = typedArray.getFloat(index, eVar2.f3538c);
                    break;
                case 46:
                    e eVar3 = aVar.f3456f;
                    eVar3.f3539d = typedArray.getFloat(index, eVar3.f3539d);
                    break;
                case 47:
                    e eVar4 = aVar.f3456f;
                    eVar4.f3540e = typedArray.getFloat(index, eVar4.f3540e);
                    break;
                case 48:
                    e eVar5 = aVar.f3456f;
                    eVar5.f3541f = typedArray.getFloat(index, eVar5.f3541f);
                    break;
                case 49:
                    e eVar6 = aVar.f3456f;
                    eVar6.f3542g = typedArray.getDimension(index, eVar6.f3542g);
                    break;
                case 50:
                    e eVar7 = aVar.f3456f;
                    eVar7.f3543h = typedArray.getDimension(index, eVar7.f3543h);
                    break;
                case 51:
                    e eVar8 = aVar.f3456f;
                    eVar8.f3545j = typedArray.getDimension(index, eVar8.f3545j);
                    break;
                case 52:
                    e eVar9 = aVar.f3456f;
                    eVar9.f3546k = typedArray.getDimension(index, eVar9.f3546k);
                    break;
                case 53:
                    e eVar10 = aVar.f3456f;
                    eVar10.f3547l = typedArray.getDimension(index, eVar10.f3547l);
                    break;
                case 54:
                    b bVar40 = aVar.f3455e;
                    bVar40.Z = typedArray.getInt(index, bVar40.Z);
                    break;
                case 55:
                    b bVar41 = aVar.f3455e;
                    bVar41.f3473a0 = typedArray.getInt(index, bVar41.f3473a0);
                    break;
                case 56:
                    b bVar42 = aVar.f3455e;
                    bVar42.f3475b0 = typedArray.getDimensionPixelSize(index, bVar42.f3475b0);
                    break;
                case 57:
                    b bVar43 = aVar.f3455e;
                    bVar43.f3477c0 = typedArray.getDimensionPixelSize(index, bVar43.f3477c0);
                    break;
                case 58:
                    b bVar44 = aVar.f3455e;
                    bVar44.f3479d0 = typedArray.getDimensionPixelSize(index, bVar44.f3479d0);
                    break;
                case 59:
                    b bVar45 = aVar.f3455e;
                    bVar45.f3481e0 = typedArray.getDimensionPixelSize(index, bVar45.f3481e0);
                    break;
                case 60:
                    e eVar11 = aVar.f3456f;
                    eVar11.f3537b = typedArray.getFloat(index, eVar11.f3537b);
                    break;
                case 61:
                    b bVar46 = aVar.f3455e;
                    bVar46.B = m(typedArray, index, bVar46.B);
                    break;
                case 62:
                    b bVar47 = aVar.f3455e;
                    bVar47.C = typedArray.getDimensionPixelSize(index, bVar47.C);
                    break;
                case 63:
                    b bVar48 = aVar.f3455e;
                    bVar48.D = typedArray.getFloat(index, bVar48.D);
                    break;
                case 64:
                    c cVar = aVar.f3454d;
                    cVar.f3517b = m(typedArray, index, cVar.f3517b);
                    break;
                case 65:
                    if (typedArray.peekValue(index).type == 3) {
                        aVar.f3454d.f3519d = typedArray.getString(index);
                    } else {
                        aVar.f3454d.f3519d = j3.a.f12688c[typedArray.getInteger(index, 0)];
                    }
                    break;
                case 66:
                    aVar.f3454d.f3521f = typedArray.getInt(index, 0);
                    break;
                case 67:
                    c cVar2 = aVar.f3454d;
                    cVar2.f3524i = typedArray.getFloat(index, cVar2.f3524i);
                    break;
                case 68:
                    C0054d c0054d4 = aVar.f3453c;
                    c0054d4.f3534e = typedArray.getFloat(index, c0054d4.f3534e);
                    break;
                case 69:
                    aVar.f3455e.f3483f0 = typedArray.getFloat(index, 1.0f);
                    break;
                case 70:
                    aVar.f3455e.f3485g0 = typedArray.getFloat(index, 1.0f);
                    break;
                case 71:
                    Log.e("ConstraintSet", "CURRENTLY UNSUPPORTED");
                    break;
                case 72:
                    b bVar49 = aVar.f3455e;
                    bVar49.f3487h0 = typedArray.getInt(index, bVar49.f3487h0);
                    break;
                case 73:
                    b bVar50 = aVar.f3455e;
                    bVar50.f3489i0 = typedArray.getDimensionPixelSize(index, bVar50.f3489i0);
                    break;
                case 74:
                    aVar.f3455e.f3495l0 = typedArray.getString(index);
                    break;
                case 75:
                    b bVar51 = aVar.f3455e;
                    bVar51.f3503p0 = typedArray.getBoolean(index, bVar51.f3503p0);
                    break;
                case 76:
                    c cVar3 = aVar.f3454d;
                    cVar3.f3520e = typedArray.getInt(index, cVar3.f3520e);
                    break;
                case 77:
                    aVar.f3455e.f3497m0 = typedArray.getString(index);
                    break;
                case 78:
                    C0054d c0054d5 = aVar.f3453c;
                    c0054d5.f3532c = typedArray.getInt(index, c0054d5.f3532c);
                    break;
                case 79:
                    c cVar4 = aVar.f3454d;
                    cVar4.f3522g = typedArray.getFloat(index, cVar4.f3522g);
                    break;
                case 80:
                    b bVar52 = aVar.f3455e;
                    bVar52.f3499n0 = typedArray.getBoolean(index, bVar52.f3499n0);
                    break;
                case 81:
                    b bVar53 = aVar.f3455e;
                    bVar53.f3501o0 = typedArray.getBoolean(index, bVar53.f3501o0);
                    break;
                case 82:
                    c cVar5 = aVar.f3454d;
                    cVar5.f3518c = typedArray.getInteger(index, cVar5.f3518c);
                    break;
                case 83:
                    e eVar12 = aVar.f3456f;
                    eVar12.f3544i = m(typedArray, index, eVar12.f3544i);
                    break;
                case 84:
                    c cVar6 = aVar.f3454d;
                    cVar6.f3526k = typedArray.getInteger(index, cVar6.f3526k);
                    break;
                case 85:
                    c cVar7 = aVar.f3454d;
                    cVar7.f3525j = typedArray.getFloat(index, cVar7.f3525j);
                    break;
                case 86:
                    int i11 = typedArray.peekValue(index).type;
                    if (i11 == 1) {
                        aVar.f3454d.f3529n = typedArray.getResourceId(index, -1);
                        c cVar8 = aVar.f3454d;
                        if (cVar8.f3529n != -1) {
                            cVar8.f3528m = -2;
                        }
                    } else if (i11 == 3) {
                        aVar.f3454d.f3527l = typedArray.getString(index);
                        if (aVar.f3454d.f3527l.indexOf("/") > 0) {
                            aVar.f3454d.f3529n = typedArray.getResourceId(index, -1);
                            aVar.f3454d.f3528m = -2;
                        } else {
                            aVar.f3454d.f3528m = -1;
                        }
                    } else {
                        c cVar9 = aVar.f3454d;
                        cVar9.f3528m = typedArray.getInteger(index, cVar9.f3529n);
                    }
                    break;
                case 87:
                    Log.w("ConstraintSet", "unused attribute 0x" + Integer.toHexString(index) + "   " + f3444g.get(index));
                    break;
                case 88:
                case 89:
                case 90:
                default:
                    Log.w("ConstraintSet", "Unknown attribute 0x" + Integer.toHexString(index) + "   " + f3444g.get(index));
                    break;
                case 91:
                    b bVar54 = aVar.f3455e;
                    bVar54.f3507s = m(typedArray, index, bVar54.f3507s);
                    break;
                case 92:
                    b bVar55 = aVar.f3455e;
                    bVar55.f3508t = m(typedArray, index, bVar55.f3508t);
                    break;
                case 93:
                    b bVar56 = aVar.f3455e;
                    bVar56.N = typedArray.getDimensionPixelSize(index, bVar56.N);
                    break;
                case 94:
                    b bVar57 = aVar.f3455e;
                    bVar57.U = typedArray.getDimensionPixelSize(index, bVar57.U);
                    break;
                case 95:
                    n(aVar.f3455e, typedArray, index, 0);
                    break;
                case 96:
                    n(aVar.f3455e, typedArray, index, 1);
                    break;
                case 97:
                    b bVar58 = aVar.f3455e;
                    bVar58.f3505q0 = typedArray.getInt(index, bVar58.f3505q0);
                    break;
            }
        }
        b bVar59 = aVar.f3455e;
        if (bVar59.f3495l0 != null) {
            bVar59.f3493k0 = null;
        }
    }

    private static void r(Context context, a aVar, TypedArray typedArray) {
        int indexCount = typedArray.getIndexCount();
        a.C0053a c0053a = new a.C0053a();
        aVar.f3458h = c0053a;
        aVar.f3454d.f3516a = false;
        aVar.f3455e.f3474b = false;
        aVar.f3453c.f3530a = false;
        aVar.f3456f.f3536a = false;
        for (int i10 = 0; i10 < indexCount; i10++) {
            int index = typedArray.getIndex(i10);
            switch (f3445h.get(index)) {
                case 2:
                    c0053a.b(2, typedArray.getDimensionPixelSize(index, aVar.f3455e.K));
                    break;
                case 3:
                case 4:
                case d5.g.HASACTION_FIELD_NUMBER /* 9 */:
                case d5.g.HAS_IMAGE_DESCRIPTION_FIELD_NUMBER /* 10 */:
                case 25:
                case 26:
                case 29:
                case 30 /* 30 */:
                case 32:
                case 33:
                case 35:
                case 36:
                case 61:
                case 88:
                case 89:
                case 90:
                case 91:
                case 92:
                default:
                    Log.w("ConstraintSet", "Unknown attribute 0x" + Integer.toHexString(index) + "   " + f3444g.get(index));
                    break;
                case 5:
                    c0053a.c(5, typedArray.getString(index));
                    break;
                case 6:
                    c0053a.b(6, typedArray.getDimensionPixelOffset(index, aVar.f3455e.E));
                    break;
                case 7:
                    c0053a.b(7, typedArray.getDimensionPixelOffset(index, aVar.f3455e.F));
                    break;
                case 8:
                    c0053a.b(8, typedArray.getDimensionPixelSize(index, aVar.f3455e.L));
                    break;
                case d5.g.HAS_IMAGE_COLOR_FILTER_FIELD_NUMBER /* 11 */:
                    c0053a.b(11, typedArray.getDimensionPixelSize(index, aVar.f3455e.R));
                    break;
                case 12:
                    c0053a.b(12, typedArray.getDimensionPixelSize(index, aVar.f3455e.S));
                    break;
                case 13:
                    c0053a.b(13, typedArray.getDimensionPixelSize(index, aVar.f3455e.O));
                    break;
                case 14:
                    c0053a.b(14, typedArray.getDimensionPixelSize(index, aVar.f3455e.Q));
                    break;
                case 15:
                    c0053a.b(15, typedArray.getDimensionPixelSize(index, aVar.f3455e.T));
                    break;
                case 16:
                    c0053a.b(16, typedArray.getDimensionPixelSize(index, aVar.f3455e.P));
                    break;
                case 17:
                    c0053a.b(17, typedArray.getDimensionPixelOffset(index, aVar.f3455e.f3482f));
                    break;
                case 18:
                    c0053a.b(18, typedArray.getDimensionPixelOffset(index, aVar.f3455e.f3484g));
                    break;
                case 19:
                    c0053a.a(19, typedArray.getFloat(index, aVar.f3455e.f3486h));
                    break;
                case 20:
                    c0053a.a(20, typedArray.getFloat(index, aVar.f3455e.f3513y));
                    break;
                case 21:
                    c0053a.b(21, typedArray.getLayoutDimension(index, aVar.f3455e.f3480e));
                    break;
                case 22:
                    c0053a.b(22, f3443f[typedArray.getInt(index, aVar.f3453c.f3531b)]);
                    break;
                case 23:
                    c0053a.b(23, typedArray.getLayoutDimension(index, aVar.f3455e.f3478d));
                    break;
                case 24:
                    c0053a.b(24, typedArray.getDimensionPixelSize(index, aVar.f3455e.H));
                    break;
                case 27:
                    c0053a.b(27, typedArray.getInt(index, aVar.f3455e.G));
                    break;
                case 28:
                    c0053a.b(28, typedArray.getDimensionPixelSize(index, aVar.f3455e.I));
                    break;
                case 31:
                    c0053a.b(31, typedArray.getDimensionPixelSize(index, aVar.f3455e.M));
                    break;
                case 34:
                    c0053a.b(34, typedArray.getDimensionPixelSize(index, aVar.f3455e.J));
                    break;
                case 37:
                    c0053a.a(37, typedArray.getFloat(index, aVar.f3455e.f3514z));
                    break;
                case 38:
                    int resourceId = typedArray.getResourceId(index, aVar.f3451a);
                    aVar.f3451a = resourceId;
                    c0053a.b(38, resourceId);
                    break;
                case 39:
                    c0053a.a(39, typedArray.getFloat(index, aVar.f3455e.W));
                    break;
                case 40:
                    c0053a.a(40, typedArray.getFloat(index, aVar.f3455e.V));
                    break;
                case 41:
                    c0053a.b(41, typedArray.getInt(index, aVar.f3455e.X));
                    break;
                case 42:
                    c0053a.b(42, typedArray.getInt(index, aVar.f3455e.Y));
                    break;
                case 43:
                    c0053a.a(43, typedArray.getFloat(index, aVar.f3453c.f3533d));
                    break;
                case 44:
                    c0053a.d(44, true);
                    c0053a.a(44, typedArray.getDimension(index, aVar.f3456f.f3549n));
                    break;
                case 45:
                    c0053a.a(45, typedArray.getFloat(index, aVar.f3456f.f3538c));
                    break;
                case 46:
                    c0053a.a(46, typedArray.getFloat(index, aVar.f3456f.f3539d));
                    break;
                case 47:
                    c0053a.a(47, typedArray.getFloat(index, aVar.f3456f.f3540e));
                    break;
                case 48:
                    c0053a.a(48, typedArray.getFloat(index, aVar.f3456f.f3541f));
                    break;
                case 49:
                    c0053a.a(49, typedArray.getDimension(index, aVar.f3456f.f3542g));
                    break;
                case 50:
                    c0053a.a(50, typedArray.getDimension(index, aVar.f3456f.f3543h));
                    break;
                case 51:
                    c0053a.a(51, typedArray.getDimension(index, aVar.f3456f.f3545j));
                    break;
                case 52:
                    c0053a.a(52, typedArray.getDimension(index, aVar.f3456f.f3546k));
                    break;
                case 53:
                    c0053a.a(53, typedArray.getDimension(index, aVar.f3456f.f3547l));
                    break;
                case 54:
                    c0053a.b(54, typedArray.getInt(index, aVar.f3455e.Z));
                    break;
                case 55:
                    c0053a.b(55, typedArray.getInt(index, aVar.f3455e.f3473a0));
                    break;
                case 56:
                    c0053a.b(56, typedArray.getDimensionPixelSize(index, aVar.f3455e.f3475b0));
                    break;
                case 57:
                    c0053a.b(57, typedArray.getDimensionPixelSize(index, aVar.f3455e.f3477c0));
                    break;
                case 58:
                    c0053a.b(58, typedArray.getDimensionPixelSize(index, aVar.f3455e.f3479d0));
                    break;
                case 59:
                    c0053a.b(59, typedArray.getDimensionPixelSize(index, aVar.f3455e.f3481e0));
                    break;
                case 60:
                    c0053a.a(60, typedArray.getFloat(index, aVar.f3456f.f3537b));
                    break;
                case 62:
                    c0053a.b(62, typedArray.getDimensionPixelSize(index, aVar.f3455e.C));
                    break;
                case 63:
                    c0053a.a(63, typedArray.getFloat(index, aVar.f3455e.D));
                    break;
                case 64:
                    c0053a.b(64, m(typedArray, index, aVar.f3454d.f3517b));
                    break;
                case 65:
                    if (typedArray.peekValue(index).type == 3) {
                        c0053a.c(65, typedArray.getString(index));
                    } else {
                        c0053a.c(65, j3.a.f12688c[typedArray.getInteger(index, 0)]);
                    }
                    break;
                case 66:
                    c0053a.b(66, typedArray.getInt(index, 0));
                    break;
                case 67:
                    c0053a.a(67, typedArray.getFloat(index, aVar.f3454d.f3524i));
                    break;
                case 68:
                    c0053a.a(68, typedArray.getFloat(index, aVar.f3453c.f3534e));
                    break;
                case 69:
                    c0053a.a(69, typedArray.getFloat(index, 1.0f));
                    break;
                case 70:
                    c0053a.a(70, typedArray.getFloat(index, 1.0f));
                    break;
                case 71:
                    Log.e("ConstraintSet", "CURRENTLY UNSUPPORTED");
                    break;
                case 72:
                    c0053a.b(72, typedArray.getInt(index, aVar.f3455e.f3487h0));
                    break;
                case 73:
                    c0053a.b(73, typedArray.getDimensionPixelSize(index, aVar.f3455e.f3489i0));
                    break;
                case 74:
                    c0053a.c(74, typedArray.getString(index));
                    break;
                case 75:
                    c0053a.d(75, typedArray.getBoolean(index, aVar.f3455e.f3503p0));
                    break;
                case 76:
                    c0053a.b(76, typedArray.getInt(index, aVar.f3454d.f3520e));
                    break;
                case 77:
                    c0053a.c(77, typedArray.getString(index));
                    break;
                case 78:
                    c0053a.b(78, typedArray.getInt(index, aVar.f3453c.f3532c));
                    break;
                case 79:
                    c0053a.a(79, typedArray.getFloat(index, aVar.f3454d.f3522g));
                    break;
                case 80:
                    c0053a.d(80, typedArray.getBoolean(index, aVar.f3455e.f3499n0));
                    break;
                case 81:
                    c0053a.d(81, typedArray.getBoolean(index, aVar.f3455e.f3501o0));
                    break;
                case 82:
                    c0053a.b(82, typedArray.getInteger(index, aVar.f3454d.f3518c));
                    break;
                case 83:
                    c0053a.b(83, m(typedArray, index, aVar.f3456f.f3544i));
                    break;
                case 84:
                    c0053a.b(84, typedArray.getInteger(index, aVar.f3454d.f3526k));
                    break;
                case 85:
                    c0053a.a(85, typedArray.getFloat(index, aVar.f3454d.f3525j));
                    break;
                case 86:
                    int i11 = typedArray.peekValue(index).type;
                    if (i11 == 1) {
                        aVar.f3454d.f3529n = typedArray.getResourceId(index, -1);
                        c0053a.b(89, aVar.f3454d.f3529n);
                        c cVar = aVar.f3454d;
                        if (cVar.f3529n != -1) {
                            cVar.f3528m = -2;
                            c0053a.b(88, -2);
                        }
                    } else if (i11 == 3) {
                        aVar.f3454d.f3527l = typedArray.getString(index);
                        c0053a.c(90, aVar.f3454d.f3527l);
                        if (aVar.f3454d.f3527l.indexOf("/") > 0) {
                            aVar.f3454d.f3529n = typedArray.getResourceId(index, -1);
                            c0053a.b(89, aVar.f3454d.f3529n);
                            aVar.f3454d.f3528m = -2;
                            c0053a.b(88, -2);
                        } else {
                            aVar.f3454d.f3528m = -1;
                            c0053a.b(88, -1);
                        }
                    } else {
                        c cVar2 = aVar.f3454d;
                        cVar2.f3528m = typedArray.getInteger(index, cVar2.f3529n);
                        c0053a.b(88, aVar.f3454d.f3528m);
                    }
                    break;
                case 87:
                    Log.w("ConstraintSet", "unused attribute 0x" + Integer.toHexString(index) + "   " + f3444g.get(index));
                    break;
                case 93:
                    c0053a.b(93, typedArray.getDimensionPixelSize(index, aVar.f3455e.N));
                    break;
                case 94:
                    c0053a.b(94, typedArray.getDimensionPixelSize(index, aVar.f3455e.U));
                    break;
                case 95:
                    n(c0053a, typedArray, index, 0);
                    break;
                case 96:
                    n(c0053a, typedArray, index, 1);
                    break;
                case 97:
                    c0053a.b(97, typedArray.getInt(index, aVar.f3455e.f3505q0));
                    break;
                case 98:
                    if (n3.b.N) {
                        int resourceId2 = typedArray.getResourceId(index, aVar.f3451a);
                        aVar.f3451a = resourceId2;
                        if (resourceId2 == -1) {
                            aVar.f3452b = typedArray.getString(index);
                        }
                    } else if (typedArray.peekValue(index).type == 3) {
                        aVar.f3452b = typedArray.getString(index);
                    } else {
                        aVar.f3451a = typedArray.getResourceId(index, aVar.f3451a);
                    }
                    break;
                case 99:
                    c0053a.d(99, typedArray.getBoolean(index, aVar.f3455e.f3488i));
                    break;
            }
        }
    }

    public void c(ConstraintLayout constraintLayout) {
        d(constraintLayout, true);
        constraintLayout.setConstraintSet(null);
        constraintLayout.requestLayout();
    }

    void d(ConstraintLayout constraintLayout, boolean z10) {
        int childCount = constraintLayout.getChildCount();
        HashSet<Integer> hashSet = new HashSet(this.f3450e.keySet());
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = constraintLayout.getChildAt(i10);
            int id2 = childAt.getId();
            if (!this.f3450e.containsKey(Integer.valueOf(id2))) {
                Log.w("ConstraintSet", "id unknown " + n3.a.a(childAt));
            } else {
                if (this.f3449d && id2 == -1) {
                    throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
                }
                if (id2 != -1) {
                    if (this.f3450e.containsKey(Integer.valueOf(id2))) {
                        hashSet.remove(Integer.valueOf(id2));
                        a aVar = (a) this.f3450e.get(Integer.valueOf(id2));
                        if (aVar != null) {
                            if (childAt instanceof Barrier) {
                                aVar.f3455e.f3491j0 = 1;
                                Barrier barrier = (Barrier) childAt;
                                barrier.setId(id2);
                                barrier.setType(aVar.f3455e.f3487h0);
                                barrier.setMargin(aVar.f3455e.f3489i0);
                                barrier.setAllowsGoneWidget(aVar.f3455e.f3503p0);
                                b bVar = aVar.f3455e;
                                int[] iArr = bVar.f3493k0;
                                if (iArr != null) {
                                    barrier.setReferencedIds(iArr);
                                } else {
                                    String str = bVar.f3495l0;
                                    if (str != null) {
                                        bVar.f3493k0 = h(barrier, str);
                                        barrier.setReferencedIds(aVar.f3455e.f3493k0);
                                    }
                                }
                            }
                            ConstraintLayout.b bVar2 = (ConstraintLayout.b) childAt.getLayoutParams();
                            bVar2.a();
                            aVar.b(bVar2);
                            if (z10) {
                                androidx.constraintlayout.widget.a.c(childAt, aVar.f3457g);
                            }
                            childAt.setLayoutParams(bVar2);
                            C0054d c0054d = aVar.f3453c;
                            if (c0054d.f3532c == 0) {
                                childAt.setVisibility(c0054d.f3531b);
                            }
                            childAt.setAlpha(aVar.f3453c.f3533d);
                            childAt.setRotation(aVar.f3456f.f3537b);
                            childAt.setRotationX(aVar.f3456f.f3538c);
                            childAt.setRotationY(aVar.f3456f.f3539d);
                            childAt.setScaleX(aVar.f3456f.f3540e);
                            childAt.setScaleY(aVar.f3456f.f3541f);
                            e eVar = aVar.f3456f;
                            if (eVar.f3544i != -1) {
                                View viewFindViewById = ((View) childAt.getParent()).findViewById(aVar.f3456f.f3544i);
                                if (viewFindViewById != null) {
                                    float top = (viewFindViewById.getTop() + viewFindViewById.getBottom()) / 2.0f;
                                    float left = (viewFindViewById.getLeft() + viewFindViewById.getRight()) / 2.0f;
                                    if (childAt.getRight() - childAt.getLeft() > 0 && childAt.getBottom() - childAt.getTop() > 0) {
                                        float left2 = left - childAt.getLeft();
                                        float top2 = top - childAt.getTop();
                                        childAt.setPivotX(left2);
                                        childAt.setPivotY(top2);
                                    }
                                }
                            } else {
                                if (!Float.isNaN(eVar.f3542g)) {
                                    childAt.setPivotX(aVar.f3456f.f3542g);
                                }
                                if (!Float.isNaN(aVar.f3456f.f3543h)) {
                                    childAt.setPivotY(aVar.f3456f.f3543h);
                                }
                            }
                            childAt.setTranslationX(aVar.f3456f.f3545j);
                            childAt.setTranslationY(aVar.f3456f.f3546k);
                            childAt.setTranslationZ(aVar.f3456f.f3547l);
                            e eVar2 = aVar.f3456f;
                            if (eVar2.f3548m) {
                                childAt.setElevation(eVar2.f3549n);
                            }
                        }
                    } else {
                        Log.v("ConstraintSet", "WARNING NO CONSTRAINTS for view " + id2);
                    }
                }
            }
        }
        for (Integer num : hashSet) {
            a aVar2 = (a) this.f3450e.get(num);
            if (aVar2 != null) {
                if (aVar2.f3455e.f3491j0 == 1) {
                    Barrier barrier2 = new Barrier(constraintLayout.getContext());
                    barrier2.setId(num.intValue());
                    b bVar3 = aVar2.f3455e;
                    int[] iArr2 = bVar3.f3493k0;
                    if (iArr2 != null) {
                        barrier2.setReferencedIds(iArr2);
                    } else {
                        String str2 = bVar3.f3495l0;
                        if (str2 != null) {
                            bVar3.f3493k0 = h(barrier2, str2);
                            barrier2.setReferencedIds(aVar2.f3455e.f3493k0);
                        }
                    }
                    barrier2.setType(aVar2.f3455e.f3487h0);
                    barrier2.setMargin(aVar2.f3455e.f3489i0);
                    ConstraintLayout.b bVarE = constraintLayout.generateDefaultLayoutParams();
                    barrier2.o();
                    aVar2.b(bVarE);
                    constraintLayout.addView(barrier2, bVarE);
                }
                if (aVar2.f3455e.f3472a) {
                    View fVar = new f(constraintLayout.getContext());
                    fVar.setId(num.intValue());
                    ConstraintLayout.b bVarE2 = constraintLayout.generateDefaultLayoutParams();
                    aVar2.b(bVarE2);
                    constraintLayout.addView(fVar, bVarE2);
                }
            }
        }
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt2 = constraintLayout.getChildAt(i11);
            if (childAt2 instanceof androidx.constraintlayout.widget.b) {
                ((androidx.constraintlayout.widget.b) childAt2).f(constraintLayout);
            }
        }
    }

    public void e(Context context, int i10) {
        f((ConstraintLayout) LayoutInflater.from(context).inflate(i10, (ViewGroup) null));
    }

    public void f(ConstraintLayout constraintLayout) {
        int childCount = constraintLayout.getChildCount();
        this.f3450e.clear();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = constraintLayout.getChildAt(i10);
            ConstraintLayout.b bVar = (ConstraintLayout.b) childAt.getLayoutParams();
            int id2 = childAt.getId();
            if (this.f3449d && id2 == -1) {
                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
            }
            if (!this.f3450e.containsKey(Integer.valueOf(id2))) {
                this.f3450e.put(Integer.valueOf(id2), new a());
            }
            a aVar = (a) this.f3450e.get(Integer.valueOf(id2));
            if (aVar != null) {
                aVar.f3457g = androidx.constraintlayout.widget.a.a(this.f3448c, childAt);
                aVar.d(id2, bVar);
                aVar.f3453c.f3531b = childAt.getVisibility();
                aVar.f3453c.f3533d = childAt.getAlpha();
                aVar.f3456f.f3537b = childAt.getRotation();
                aVar.f3456f.f3538c = childAt.getRotationX();
                aVar.f3456f.f3539d = childAt.getRotationY();
                aVar.f3456f.f3540e = childAt.getScaleX();
                aVar.f3456f.f3541f = childAt.getScaleY();
                float pivotX = childAt.getPivotX();
                float pivotY = childAt.getPivotY();
                if (pivotX != 0.0d || pivotY != 0.0d) {
                    e eVar = aVar.f3456f;
                    eVar.f3542g = pivotX;
                    eVar.f3543h = pivotY;
                }
                aVar.f3456f.f3545j = childAt.getTranslationX();
                aVar.f3456f.f3546k = childAt.getTranslationY();
                aVar.f3456f.f3547l = childAt.getTranslationZ();
                e eVar2 = aVar.f3456f;
                if (eVar2.f3548m) {
                    eVar2.f3549n = childAt.getElevation();
                }
                if (childAt instanceof Barrier) {
                    Barrier barrier = (Barrier) childAt;
                    aVar.f3455e.f3503p0 = barrier.getAllowsGoneWidget();
                    aVar.f3455e.f3493k0 = barrier.getReferencedIds();
                    aVar.f3455e.f3487h0 = barrier.getType();
                    aVar.f3455e.f3489i0 = barrier.getMargin();
                }
            }
        }
    }

    public void g(int i10, int i11, int i12, float f10) {
        b bVar = j(i10).f3455e;
        bVar.B = i11;
        bVar.C = i12;
        bVar.D = f10;
    }

    public void k(Context context, int i10) {
        XmlResourceParser xml = context.getResources().getXml(i10);
        try {
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                if (eventType == 0) {
                    xml.getName();
                } else if (eventType == 2) {
                    String name = xml.getName();
                    a aVarI = i(context, Xml.asAttributeSet(xml), false);
                    if (name.equalsIgnoreCase("Guideline")) {
                        aVarI.f3455e.f3472a = true;
                    }
                    this.f3450e.put(Integer.valueOf(aVarI.f3451a), aVarI);
                }
            }
        } catch (IOException e10) {
            e10.printStackTrace();
        } catch (XmlPullParserException e11) {
            e11.printStackTrace();
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public void l(Context context, XmlPullParser xmlPullParser) {
        try {
            int eventType = xmlPullParser.getEventType();
            a aVarI = null;
            while (eventType != 1) {
                if (eventType == 0) {
                    xmlPullParser.getName();
                } else if (eventType == 2) {
                    String name = xmlPullParser.getName();
                    switch (name.hashCode()) {
                        case -2025855158:
                            if (!name.equals("Layout")) {
                                continue;
                            } else {
                                if (aVarI == null) {
                                    throw new RuntimeException("XML parser error must be within a Constraint " + xmlPullParser.getLineNumber());
                                }
                                aVarI.f3455e.b(context, Xml.asAttributeSet(xmlPullParser));
                            }
                            break;
                        case -1984451626:
                            if (!name.equals("Motion")) {
                                continue;
                            } else {
                                if (aVarI == null) {
                                    throw new RuntimeException("XML parser error must be within a Constraint " + xmlPullParser.getLineNumber());
                                }
                                aVarI.f3454d.b(context, Xml.asAttributeSet(xmlPullParser));
                            }
                            break;
                        case -1962203927:
                            if (!name.equals("ConstraintOverride")) {
                                continue;
                            } else {
                                aVarI = i(context, Xml.asAttributeSet(xmlPullParser), true);
                            }
                            break;
                        case -1269513683:
                            if (!name.equals("PropertySet")) {
                                continue;
                            } else {
                                if (aVarI == null) {
                                    throw new RuntimeException("XML parser error must be within a Constraint " + xmlPullParser.getLineNumber());
                                }
                                aVarI.f3453c.b(context, Xml.asAttributeSet(xmlPullParser));
                            }
                            break;
                        case -1238332596:
                            if (!name.equals("Transform")) {
                                continue;
                            } else {
                                if (aVarI == null) {
                                    throw new RuntimeException("XML parser error must be within a Constraint " + xmlPullParser.getLineNumber());
                                }
                                aVarI.f3456f.b(context, Xml.asAttributeSet(xmlPullParser));
                            }
                            break;
                        case -71750448:
                            if (!name.equals("Guideline")) {
                                continue;
                            } else {
                                aVarI = i(context, Xml.asAttributeSet(xmlPullParser), false);
                                b bVar = aVarI.f3455e;
                                bVar.f3472a = true;
                                bVar.f3474b = true;
                            }
                            break;
                        case 366511058:
                            if (!name.equals("CustomMethod")) {
                                continue;
                            }
                            break;
                        case 1331510167:
                            if (!name.equals("Barrier")) {
                                continue;
                            } else {
                                aVarI = i(context, Xml.asAttributeSet(xmlPullParser), false);
                                aVarI.f3455e.f3491j0 = 1;
                            }
                            break;
                        case 1791837707:
                            if (!name.equals("CustomAttribute")) {
                                continue;
                            }
                            break;
                        case 1803088381:
                            if (!name.equals("Constraint")) {
                                continue;
                            } else {
                                aVarI = i(context, Xml.asAttributeSet(xmlPullParser), false);
                            }
                            break;
                        default:
                            continue;
                    }
                    if (aVarI == null) {
                        throw new RuntimeException("XML parser error must be within a Constraint " + xmlPullParser.getLineNumber());
                    }
                    androidx.constraintlayout.widget.a.b(context, xmlPullParser, aVarI.f3457g);
                } else if (eventType == 3) {
                    String lowerCase = xmlPullParser.getName().toLowerCase(Locale.ROOT);
                    switch (lowerCase.hashCode()) {
                        case -2075718416:
                            if (!lowerCase.equals("guideline")) {
                                break;
                            }
                            break;
                        case -190376483:
                            if (!lowerCase.equals("constraint")) {
                            }
                            break;
                        case 426575017:
                            if (!lowerCase.equals("constraintoverride")) {
                            }
                            break;
                        case 2146106725:
                            if (!lowerCase.equals("constraintset")) {
                                continue;
                            } else {
                                return;
                            }
                        default:
                            continue;
                    }
                    this.f3450e.put(Integer.valueOf(aVarI.f3451a), aVarI);
                    aVarI = null;
                }
                eventType = xmlPullParser.next();
            }
        } catch (IOException e10) {
            e10.printStackTrace();
        } catch (XmlPullParserException e11) {
            e11.printStackTrace();
        }
    }
}
