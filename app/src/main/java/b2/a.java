package b2;

import java.util.Spliterator;
import kotlin.KotlinVersion;
import kotlin.uuid.Uuid;
import m9.k;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C0101a f6028a = new C0101a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final long f6034b = f.a(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final long f6040c = f.a(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final long f6046d = f.a(2);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final long f6052e = f.a(3);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final long f6058f = f.a(4);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final long f6064g = f.a(259);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final long f6070h = f.a(260);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final long f6076i = f.a(261);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final long f6082j = f.a(262);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final long f6088k = f.a(263);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final long f6094l = f.a(280);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final long f6100m = f.a(281);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final long f6106n = f.a(282);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final long f6112o = f.a(283);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final long f6118p = f.a(5);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final long f6124q = f.a(6);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final long f6130r = f.a(19);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final long f6136s = f.a(20);

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final long f6142t = f.a(21);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final long f6148u = f.a(22);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final long f6154v = f.a(23);

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final long f6160w = f.a(268);

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final long f6166x = f.a(269);

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final long f6172y = f.a(270);

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final long f6178z = f.a(271);
    private static final long A = f.a(24);
    private static final long B = f.a(25);
    private static final long C = f.a(26);
    private static final long D = f.a(27);
    private static final long E = f.a(28);
    private static final long F = f.a(7);
    private static final long G = f.a(8);
    private static final long H = f.a(9);
    private static final long I = f.a(10);
    private static final long J = f.a(11);
    private static final long K = f.a(12);
    private static final long L = f.a(13);
    private static final long M = f.a(14);
    private static final long N = f.a(15);
    private static final long O = f.a(16);
    private static final long P = f.a(81);
    private static final long Q = f.a(69);
    private static final long R = f.a(17);
    private static final long S = f.a(70);
    private static final long T = f.a(18);
    private static final long U = f.a(29);
    private static final long V = f.a(30);
    private static final long W = f.a(31);
    private static final long X = f.a(32);
    private static final long Y = f.a(33);
    private static final long Z = f.a(34);

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private static final long f6029a0 = f.a(35);

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private static final long f6035b0 = f.a(36);

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private static final long f6041c0 = f.a(37);

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private static final long f6047d0 = f.a(38);

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    private static final long f6053e0 = f.a(39);

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private static final long f6059f0 = f.a(40);

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private static final long f6065g0 = f.a(41);

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private static final long f6071h0 = f.a(42);

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private static final long f6077i0 = f.a(43);

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private static final long f6083j0 = f.a(44);

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private static final long f6089k0 = f.a(45);

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private static final long f6095l0 = f.a(46);

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private static final long f6101m0 = f.a(47);

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private static final long f6107n0 = f.a(48);

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private static final long f6113o0 = f.a(49);

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private static final long f6119p0 = f.a(50);

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private static final long f6125q0 = f.a(51);

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    private static final long f6131r0 = f.a(52);

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    private static final long f6137s0 = f.a(53);

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    private static final long f6143t0 = f.a(54);

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    private static final long f6149u0 = f.a(55);

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    private static final long f6155v0 = f.a(56);

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    private static final long f6161w0 = f.a(57);

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    private static final long f6167x0 = f.a(58);

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    private static final long f6173y0 = f.a(59);

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    private static final long f6179z0 = f.a(60);
    private static final long A0 = f.a(61);
    private static final long B0 = f.a(62);
    private static final long C0 = f.a(63);
    private static final long D0 = f.a(64);
    private static final long E0 = f.a(65);
    private static final long F0 = f.a(66);
    private static final long G0 = f.a(67);
    private static final long H0 = f.a(112);
    private static final long I0 = f.a(111);
    private static final long J0 = f.a(113);
    private static final long K0 = f.a(114);
    private static final long L0 = f.a(115);
    private static final long M0 = f.a(116);
    private static final long N0 = f.a(117);
    private static final long O0 = f.a(118);
    private static final long P0 = f.a(119);
    private static final long Q0 = f.a(120);
    private static final long R0 = f.a(121);
    private static final long S0 = f.a(122);
    private static final long T0 = f.a(123);
    private static final long U0 = f.a(124);
    private static final long V0 = f.a(277);
    private static final long W0 = f.a(278);
    private static final long X0 = f.a(279);
    private static final long Y0 = f.a(68);
    private static final long Z0 = f.a(71);

    /* JADX INFO: renamed from: a1, reason: collision with root package name */
    private static final long f6030a1 = f.a(72);

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    private static final long f6036b1 = f.a(76);

    /* JADX INFO: renamed from: c1, reason: collision with root package name */
    private static final long f6042c1 = f.a(73);

    /* JADX INFO: renamed from: d1, reason: collision with root package name */
    private static final long f6048d1 = f.a(74);

    /* JADX INFO: renamed from: e1, reason: collision with root package name */
    private static final long f6054e1 = f.a(75);

    /* JADX INFO: renamed from: f1, reason: collision with root package name */
    private static final long f6060f1 = f.a(77);

    /* JADX INFO: renamed from: g1, reason: collision with root package name */
    private static final long f6066g1 = f.a(78);

    /* JADX INFO: renamed from: h1, reason: collision with root package name */
    private static final long f6072h1 = f.a(79);

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    private static final long f6078i1 = f.a(80);

    /* JADX INFO: renamed from: j1, reason: collision with root package name */
    private static final long f6084j1 = f.a(82);

    /* JADX INFO: renamed from: k1, reason: collision with root package name */
    private static final long f6090k1 = f.a(83);

    /* JADX INFO: renamed from: l1, reason: collision with root package name */
    private static final long f6096l1 = f.a(84);

    /* JADX INFO: renamed from: m1, reason: collision with root package name */
    private static final long f6102m1 = f.a(92);

    /* JADX INFO: renamed from: n1, reason: collision with root package name */
    private static final long f6108n1 = f.a(93);

    /* JADX INFO: renamed from: o1, reason: collision with root package name */
    private static final long f6114o1 = f.a(94);

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    private static final long f6120p1 = f.a(95);

    /* JADX INFO: renamed from: q1, reason: collision with root package name */
    private static final long f6126q1 = f.a(96);

    /* JADX INFO: renamed from: r1, reason: collision with root package name */
    private static final long f6132r1 = f.a(97);

    /* JADX INFO: renamed from: s1, reason: collision with root package name */
    private static final long f6138s1 = f.a(98);

    /* JADX INFO: renamed from: t1, reason: collision with root package name */
    private static final long f6144t1 = f.a(99);

    /* JADX INFO: renamed from: u1, reason: collision with root package name */
    private static final long f6150u1 = f.a(100);

    /* JADX INFO: renamed from: v1, reason: collision with root package name */
    private static final long f6156v1 = f.a(101);

    /* JADX INFO: renamed from: w1, reason: collision with root package name */
    private static final long f6162w1 = f.a(102);

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    private static final long f6168x1 = f.a(103);

    /* JADX INFO: renamed from: y1, reason: collision with root package name */
    private static final long f6174y1 = f.a(104);

    /* JADX INFO: renamed from: z1, reason: collision with root package name */
    private static final long f6180z1 = f.a(105);
    private static final long A1 = f.a(106);
    private static final long B1 = f.a(107);
    private static final long C1 = f.a(108);
    private static final long D1 = f.a(109);
    private static final long E1 = f.a(110);
    private static final long F1 = f.a(188);
    private static final long G1 = f.a(189);
    private static final long H1 = f.a(190);
    private static final long I1 = f.a(191);
    private static final long J1 = f.a(192);
    private static final long K1 = f.a(193);
    private static final long L1 = f.a(194);
    private static final long M1 = f.a(195);
    private static final long N1 = f.a(196);
    private static final long O1 = f.a(197);
    private static final long P1 = f.a(198);
    private static final long Q1 = f.a(199);
    private static final long R1 = f.a(200);
    private static final long S1 = f.a(201);
    private static final long T1 = f.a(202);
    private static final long U1 = f.a(203);
    private static final long V1 = f.a(125);
    private static final long W1 = f.a(131);
    private static final long X1 = f.a(132);
    private static final long Y1 = f.a(133);
    private static final long Z1 = f.a(134);

    /* JADX INFO: renamed from: a2, reason: collision with root package name */
    private static final long f6031a2 = f.a(135);

    /* JADX INFO: renamed from: b2, reason: collision with root package name */
    private static final long f6037b2 = f.a(136);

    /* JADX INFO: renamed from: c2, reason: collision with root package name */
    private static final long f6043c2 = f.a(137);

    /* JADX INFO: renamed from: d2, reason: collision with root package name */
    private static final long f6049d2 = f.a(138);

    /* JADX INFO: renamed from: e2, reason: collision with root package name */
    private static final long f6055e2 = f.a(139);

    /* JADX INFO: renamed from: f2, reason: collision with root package name */
    private static final long f6061f2 = f.a(140);

    /* JADX INFO: renamed from: g2, reason: collision with root package name */
    private static final long f6067g2 = f.a(141);

    /* JADX INFO: renamed from: h2, reason: collision with root package name */
    private static final long f6073h2 = f.a(142);

    /* JADX INFO: renamed from: i2, reason: collision with root package name */
    private static final long f6079i2 = f.a(143);

    /* JADX INFO: renamed from: j2, reason: collision with root package name */
    private static final long f6085j2 = f.a(144);

    /* JADX INFO: renamed from: k2, reason: collision with root package name */
    private static final long f6091k2 = f.a(145);

    /* JADX INFO: renamed from: l2, reason: collision with root package name */
    private static final long f6097l2 = f.a(146);

    /* JADX INFO: renamed from: m2, reason: collision with root package name */
    private static final long f6103m2 = f.a(147);

    /* JADX INFO: renamed from: n2, reason: collision with root package name */
    private static final long f6109n2 = f.a(148);

    /* JADX INFO: renamed from: o2, reason: collision with root package name */
    private static final long f6115o2 = f.a(149);

    /* JADX INFO: renamed from: p2, reason: collision with root package name */
    private static final long f6121p2 = f.a(150);

    /* JADX INFO: renamed from: q2, reason: collision with root package name */
    private static final long f6127q2 = f.a(151);

    /* JADX INFO: renamed from: r2, reason: collision with root package name */
    private static final long f6133r2 = f.a(152);

    /* JADX INFO: renamed from: s2, reason: collision with root package name */
    private static final long f6139s2 = f.a(153);

    /* JADX INFO: renamed from: t2, reason: collision with root package name */
    private static final long f6145t2 = f.a(154);

    /* JADX INFO: renamed from: u2, reason: collision with root package name */
    private static final long f6151u2 = f.a(155);

    /* JADX INFO: renamed from: v2, reason: collision with root package name */
    private static final long f6157v2 = f.a(156);

    /* JADX INFO: renamed from: w2, reason: collision with root package name */
    private static final long f6163w2 = f.a(157);

    /* JADX INFO: renamed from: x2, reason: collision with root package name */
    private static final long f6169x2 = f.a(158);

    /* JADX INFO: renamed from: y2, reason: collision with root package name */
    private static final long f6175y2 = f.a(159);

    /* JADX INFO: renamed from: z2, reason: collision with root package name */
    private static final long f6181z2 = f.a(160);
    private static final long A2 = f.a(161);
    private static final long B2 = f.a(162);
    private static final long C2 = f.a(163);
    private static final long D2 = f.a(126);
    private static final long E2 = f.a(127);
    private static final long F2 = f.a(85);
    private static final long G2 = f.a(86);
    private static final long H2 = f.a(130);
    private static final long I2 = f.a(87);
    private static final long J2 = f.a(88);
    private static final long K2 = f.a(89);
    private static final long L2 = f.a(90);
    private static final long M2 = f.a(Uuid.SIZE_BITS);
    private static final long N2 = f.a(222);
    private static final long O2 = f.a(129);
    private static final long P2 = f.a(226);
    private static final long Q2 = f.a(272);
    private static final long R2 = f.a(273);
    private static final long S2 = f.a(274);
    private static final long T2 = f.a(275);
    private static final long U2 = f.a(91);
    private static final long V2 = f.a(164);
    private static final long W2 = f.a(165);
    private static final long X2 = f.a(166);
    private static final long Y2 = f.a(167);
    private static final long Z2 = f.a(168);

    /* JADX INFO: renamed from: a3, reason: collision with root package name */
    private static final long f6032a3 = f.a(169);

    /* JADX INFO: renamed from: b3, reason: collision with root package name */
    private static final long f6038b3 = f.a(170);

    /* JADX INFO: renamed from: c3, reason: collision with root package name */
    private static final long f6044c3 = f.a(171);

    /* JADX INFO: renamed from: d3, reason: collision with root package name */
    private static final long f6050d3 = f.a(172);

    /* JADX INFO: renamed from: e3, reason: collision with root package name */
    private static final long f6056e3 = f.a(173);

    /* JADX INFO: renamed from: f3, reason: collision with root package name */
    private static final long f6062f3 = f.a(174);

    /* JADX INFO: renamed from: g3, reason: collision with root package name */
    private static final long f6068g3 = f.a(175);

    /* JADX INFO: renamed from: h3, reason: collision with root package name */
    private static final long f6074h3 = f.a(176);

    /* JADX INFO: renamed from: i3, reason: collision with root package name */
    private static final long f6080i3 = f.a(177);

    /* JADX INFO: renamed from: j3, reason: collision with root package name */
    private static final long f6086j3 = f.a(178);

    /* JADX INFO: renamed from: k3, reason: collision with root package name */
    private static final long f6092k3 = f.a(179);

    /* JADX INFO: renamed from: l3, reason: collision with root package name */
    private static final long f6098l3 = f.a(180);

    /* JADX INFO: renamed from: m3, reason: collision with root package name */
    private static final long f6104m3 = f.a(181);

    /* JADX INFO: renamed from: n3, reason: collision with root package name */
    private static final long f6110n3 = f.a(182);

    /* JADX INFO: renamed from: o3, reason: collision with root package name */
    private static final long f6116o3 = f.a(183);

    /* JADX INFO: renamed from: p3, reason: collision with root package name */
    private static final long f6122p3 = f.a(184);

    /* JADX INFO: renamed from: q3, reason: collision with root package name */
    private static final long f6128q3 = f.a(185);

    /* JADX INFO: renamed from: r3, reason: collision with root package name */
    private static final long f6134r3 = f.a(186);

    /* JADX INFO: renamed from: s3, reason: collision with root package name */
    private static final long f6140s3 = f.a(187);

    /* JADX INFO: renamed from: t3, reason: collision with root package name */
    private static final long f6146t3 = f.a(204);

    /* JADX INFO: renamed from: u3, reason: collision with root package name */
    private static final long f6152u3 = f.a(205);

    /* JADX INFO: renamed from: v3, reason: collision with root package name */
    private static final long f6158v3 = f.a(206);

    /* JADX INFO: renamed from: w3, reason: collision with root package name */
    private static final long f6164w3 = f.a(207);

    /* JADX INFO: renamed from: x3, reason: collision with root package name */
    private static final long f6170x3 = f.a(208);

    /* JADX INFO: renamed from: y3, reason: collision with root package name */
    private static final long f6176y3 = f.a(209);

    /* JADX INFO: renamed from: z3, reason: collision with root package name */
    private static final long f6182z3 = f.a(210);
    private static final long A3 = f.a(211);
    private static final long B3 = f.a(212);
    private static final long C3 = f.a(213);
    private static final long D3 = f.a(214);
    private static final long E3 = f.a(215);
    private static final long F3 = f.a(216);
    private static final long G3 = f.a(217);
    private static final long H3 = f.a(218);
    private static final long I3 = f.a(219);
    private static final long J3 = f.a(220);
    private static final long K3 = f.a(221);
    private static final long L3 = f.a(223);
    private static final long M3 = f.a(224);
    private static final long N3 = f.a(276);
    private static final long O3 = f.a(225);
    private static final long P3 = f.a(229);
    private static final long Q3 = f.a(230);
    private static final long R3 = f.a(231);
    private static final long S3 = f.a(232);
    private static final long T3 = f.a(233);
    private static final long U3 = f.a(234);
    private static final long V3 = f.a(235);
    private static final long W3 = f.a(236);
    private static final long X3 = f.a(237);
    private static final long Y3 = f.a(238);
    private static final long Z3 = f.a(239);

    /* JADX INFO: renamed from: a4, reason: collision with root package name */
    private static final long f6033a4 = f.a(240);

    /* JADX INFO: renamed from: b4, reason: collision with root package name */
    private static final long f6039b4 = f.a(241);

    /* JADX INFO: renamed from: c4, reason: collision with root package name */
    private static final long f6045c4 = f.a(242);

    /* JADX INFO: renamed from: d4, reason: collision with root package name */
    private static final long f6051d4 = f.a(243);

    /* JADX INFO: renamed from: e4, reason: collision with root package name */
    private static final long f6057e4 = f.a(244);

    /* JADX INFO: renamed from: f4, reason: collision with root package name */
    private static final long f6063f4 = f.a(245);

    /* JADX INFO: renamed from: g4, reason: collision with root package name */
    private static final long f6069g4 = f.a(246);

    /* JADX INFO: renamed from: h4, reason: collision with root package name */
    private static final long f6075h4 = f.a(247);

    /* JADX INFO: renamed from: i4, reason: collision with root package name */
    private static final long f6081i4 = f.a(248);

    /* JADX INFO: renamed from: j4, reason: collision with root package name */
    private static final long f6087j4 = f.a(249);

    /* JADX INFO: renamed from: k4, reason: collision with root package name */
    private static final long f6093k4 = f.a(250);

    /* JADX INFO: renamed from: l4, reason: collision with root package name */
    private static final long f6099l4 = f.a(251);

    /* JADX INFO: renamed from: m4, reason: collision with root package name */
    private static final long f6105m4 = f.a(252);

    /* JADX INFO: renamed from: n4, reason: collision with root package name */
    private static final long f6111n4 = f.a(253);

    /* JADX INFO: renamed from: o4, reason: collision with root package name */
    private static final long f6117o4 = f.a(254);

    /* JADX INFO: renamed from: p4, reason: collision with root package name */
    private static final long f6123p4 = f.a(KotlinVersion.MAX_COMPONENT_VALUE);

    /* JADX INFO: renamed from: q4, reason: collision with root package name */
    private static final long f6129q4 = f.a(Spliterator.NONNULL);

    /* JADX INFO: renamed from: r4, reason: collision with root package name */
    private static final long f6135r4 = f.a(257);

    /* JADX INFO: renamed from: s4, reason: collision with root package name */
    private static final long f6141s4 = f.a(258);

    /* JADX INFO: renamed from: t4, reason: collision with root package name */
    private static final long f6147t4 = f.a(264);

    /* JADX INFO: renamed from: u4, reason: collision with root package name */
    private static final long f6153u4 = f.a(265);

    /* JADX INFO: renamed from: v4, reason: collision with root package name */
    private static final long f6159v4 = f.a(266);

    /* JADX INFO: renamed from: w4, reason: collision with root package name */
    private static final long f6165w4 = f.a(267);

    /* JADX INFO: renamed from: x4, reason: collision with root package name */
    private static final long f6171x4 = f.a(284);

    /* JADX INFO: renamed from: y4, reason: collision with root package name */
    private static final long f6177y4 = f.a(285);

    /* JADX INFO: renamed from: z4, reason: collision with root package name */
    private static final long f6183z4 = f.a(286);
    private static final long A4 = f.a(287);
    private static final long B4 = f.a(288);

    /* JADX INFO: renamed from: b2.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class C0101a {
        public /* synthetic */ C0101a(k kVar) {
            this();
        }

        public final long a() {
            return a.f6058f;
        }

        public final long b() {
            return a.f6154v;
        }

        public final long c() {
            return a.f6136s;
        }

        public final long d() {
            return a.f6142t;
        }

        public final long e() {
            return a.f6148u;
        }

        public final long f() {
            return a.f6130r;
        }

        public final long g() {
            return a.F0;
        }

        public final long h() {
            return a.I0;
        }

        public final long i() {
            return a.f6076i;
        }

        public final long j() {
            return a.f6070h;
        }

        public final long k() {
            return a.f6181z2;
        }

        public final long l() {
            return a.f6108n1;
        }

        public final long m() {
            return a.f6102m1;
        }

        public final long n() {
            return a.B0;
        }

        public final long o() {
            return a.A0;
        }

        private C0101a() {
        }
    }

    public static long p(long j10) {
        return j10;
    }

    public static final boolean q(long j10, long j11) {
        return j10 == j11;
    }
}
