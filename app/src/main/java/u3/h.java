package u3;

import android.graphics.Path;
import android.util.Log;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class h {

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f20225a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        boolean f20226b;

        a() {
        }
    }

    private static void a(ArrayList arrayList, char c10, float[] fArr) {
        arrayList.add(new b(c10, fArr));
    }

    public static boolean b(b[] bVarArr, b[] bVarArr2) {
        if (bVarArr == null || bVarArr2 == null || bVarArr.length != bVarArr2.length) {
            return false;
        }
        for (int i10 = 0; i10 < bVarArr.length; i10++) {
            if (bVarArr[i10].f20227a != bVarArr2[i10].f20227a || bVarArr[i10].f20228b.length != bVarArr2[i10].f20228b.length) {
                return false;
            }
        }
        return true;
    }

    static float[] c(float[] fArr, int i10, int i11) {
        if (i10 > i11) {
            throw new IllegalArgumentException();
        }
        int length = fArr.length;
        if (i10 < 0 || i10 > length) {
            throw new ArrayIndexOutOfBoundsException();
        }
        int i12 = i11 - i10;
        int iMin = Math.min(i12, length - i10);
        float[] fArr2 = new float[i12];
        System.arraycopy(fArr, i10, fArr2, 0, iMin);
        return fArr2;
    }

    public static b[] d(String str) {
        ArrayList arrayList = new ArrayList();
        int i10 = 1;
        int i11 = 0;
        while (i10 < str.length()) {
            int i12 = i(str, i10);
            String strTrim = str.substring(i11, i12).trim();
            if (!strTrim.isEmpty()) {
                a(arrayList, strTrim.charAt(0), h(strTrim));
            }
            i11 = i12;
            i10 = i12 + 1;
        }
        if (i10 - i11 == 1 && i11 < str.length()) {
            a(arrayList, str.charAt(i11), new float[0]);
        }
        return (b[]) arrayList.toArray(new b[0]);
    }

    public static Path e(String str) {
        Path path = new Path();
        try {
            b.i(d(str), path);
            return path;
        } catch (RuntimeException e10) {
            throw new RuntimeException("Error in parsing " + str, e10);
        }
    }

    public static b[] f(b[] bVarArr) {
        b[] bVarArr2 = new b[bVarArr.length];
        for (int i10 = 0; i10 < bVarArr.length; i10++) {
            bVarArr2[i10] = new b(bVarArr[i10]);
        }
        return bVarArr2;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:16:0x0029  */
    /* JADX WARN: Code duplicated, block: B:20:0x0033  */
    private static void g(String str, int i10, a aVar) {
        aVar.f20226b = false;
        boolean z10 = false;
        boolean z11 = false;
        boolean z12 = false;
        for (int i11 = i10; i11 < str.length(); i11++) {
            char cCharAt = str.charAt(i11);
            if (cCharAt == ' ') {
                z10 = false;
                z12 = true;
            } else if (cCharAt != 'E' && cCharAt != 'e') {
                switch (cCharAt) {
                    case ',':
                        z10 = false;
                        z12 = true;
                        break;
                    case '-':
                        if (i11 == i10 || z10) {
                            z10 = false;
                        } else {
                            aVar.f20226b = true;
                            z10 = false;
                            z12 = true;
                        }
                        break;
                    case '.':
                        if (z11) {
                            aVar.f20226b = true;
                            z10 = false;
                            z12 = true;
                        } else {
                            z10 = false;
                            z11 = true;
                        }
                        break;
                    default:
                        z10 = false;
                        break;
                }
            } else {
                z10 = true;
            }
            if (z12) {
                aVar.f20225a = i11;
                return;
            }
        }
        aVar.f20225a = str.length();
    }

    private static float[] h(String str) {
        if (str.charAt(0) == 'z' || str.charAt(0) == 'Z') {
            return new float[0];
        }
        try {
            float[] fArr = new float[str.length()];
            a aVar = new a();
            int length = str.length();
            int i10 = 1;
            int i11 = 0;
            while (i10 < length) {
                g(str, i10, aVar);
                int i12 = aVar.f20225a;
                if (i10 < i12) {
                    fArr[i11] = Float.parseFloat(str.substring(i10, i12));
                    i11++;
                }
                i10 = aVar.f20226b ? i12 : i12 + 1;
            }
            return c(fArr, 0, i11);
        } catch (NumberFormatException e10) {
            throw new RuntimeException("error in parsing \"" + str + "\"", e10);
        }
    }

    private static int i(String str, int i10) {
        while (i10 < str.length()) {
            char cCharAt = str.charAt(i10);
            if (((cCharAt - 'A') * (cCharAt - 'Z') <= 0 || (cCharAt - 'a') * (cCharAt - 'z') <= 0) && cCharAt != 'e' && cCharAt != 'E') {
                break;
            }
            i10++;
        }
        return i10;
    }

    public static void j(b[] bVarArr, Path path) {
        float[] fArr = new float[6];
        char c10 = 'm';
        for (b bVar : bVarArr) {
            b.e(path, fArr, c10, bVar.f20227a, bVar.f20228b);
            c10 = bVar.f20227a;
        }
    }

    public static void k(b[] bVarArr, b[] bVarArr2) {
        for (int i10 = 0; i10 < bVarArr2.length; i10++) {
            bVarArr[i10].f20227a = bVarArr2[i10].f20227a;
            for (int i11 = 0; i11 < bVarArr2[i10].f20228b.length; i11++) {
                bVarArr[i10].f20228b[i11] = bVarArr2[i10].f20228b[i11];
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private char f20227a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final float[] f20228b;

        b(char c10, float[] fArr) {
            this.f20227a = c10;
            this.f20228b = fArr;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        public static void e(Path var0, float[] var1, char var2, char var3, float[] var4) {
           float var5;
           float var6;
           float var7;
           float var8;
           float var9;
           float var10;
           byte var15;
           label195: {
              float var13 = var1[0];
              float var12 = var1[1];
              float var14 = var1[2];
              float var11 = var1[3];
              var10 = var1[4];
              var9 = var1[5];
              var5 = var13;
              var6 = var12;
              var7 = var14;
              var8 = var11;
              switch (var3) {
                 case 'A':
                 case 'a':
                    var15 = 7;
                    var8 = var11;
                    var7 = var14;
                    var6 = var12;
                    var5 = var13;
                    break label195;
                 case 'C':
                 case 'c':
                    var15 = 6;
                    var5 = var13;
                    var6 = var12;
                    var7 = var14;
                    var8 = var11;
                    break label195;
                 case 'H':
                 case 'V':
                 case 'h':
                 case 'v':
                    var15 = 1;
                    var5 = var13;
                    var6 = var12;
                    var7 = var14;
                    var8 = var11;
                    break label195;
                 case 'L':
                 case 'M':
                 case 'T':
                 case 'l':
                 case 'm':
                 case 't':
                    break;
                 case 'Q':
                 case 'S':
                 case 'q':
                 case 's':
                    var15 = 4;
                    var5 = var13;
                    var6 = var12;
                    var7 = var14;
                    var8 = var11;
                    break label195;
                 case 'Z':
                 case 'z':
                    var0.close();
                    var0.moveTo(var10, var9);
                    var5 = var10;
                    var7 = var5;
                    var6 = var9;
                    var8 = var6;
                    break;
                 default:
                    var8 = var11;
                    var7 = var14;
                    var6 = var12;
                    var5 = var13;
              }

              var15 = 2;
           }

           int var17 = 0;
           int var16 = var2;

           for (byte var22 = (byte)var17; var22 < var4.length; var16 = var3) {
              if (var3 != 'A') {
                 if (var3 != 'C') {
                    label185:
                    if (var3 != 'H') {
                       float var65;
                       label183: {
                          label182: {
                             label208: {
                                label179:
                                if (var3 != 'Q') {
                                   if (var3 != 'V') {
                                      if (var3 == 'a') {
                                         var16 = var22 + 5;
                                         float var82 = var4[var16];
                                         var17 = var22 + 6;
                                         var65 = var4[var17];
                                         float var86 = var4[var22];
                                         var7 = var4[var22 + 1];
                                         var8 = var4[var22 + 2];
                                         boolean var20;
                                         if (var4[var22 + 3] != 0.0F) {
                                            var20 = true;
                                         } else {
                                            var20 = false;
                                         }

                                         boolean var21;
                                         if (var4[var22 + 4] != 0.0F) {
                                            var21 = true;
                                         } else {
                                            var21 = false;
                                         }

                                         g(var0, var5, var6, var82 + var5, var65 + var6, var86, var7, var8, var20, var21);
                                         var5 += var4[var16];
                                         var6 += var4[var17];
                                         var7 = var5;
                                         var8 = var6;
                                         break label185;
                                      }

                                      if (var3 != 'c') {
                                         if (var3 == 'h') {
                                            var0.rLineTo(var4[var22], 0.0F);
                                            var5 += var4[var22];
                                            break label185;
                                         }

                                         if (var3 == 'q') {
                                            var65 = var4[var22];
                                            var17 = var22 + 1;
                                            var8 = var4[var17];
                                            var16 = var22 + 2;
                                            var7 = var4[var16];
                                            int var111 = var22 + 3;
                                            var0.rQuadTo(var65, var8, var7, var4[var111]);
                                            var8 = var4[var22] + var5;
                                            var7 = var4[var17] + var6;
                                            var5 += var4[var16];
                                            var65 = var4[var111];
                                            break label183;
                                         }

                                         if (var3 == 'v') {
                                            var0.rLineTo(0.0F, var4[var22]);
                                            var65 = var4[var22];
                                            break label208;
                                         }

                                         if (var3 != 'L') {
                                            if (var3 != 'M') {
                                               if (var3 != 'S') {
                                                  if (var3 == 'T') {
                                                     float var81;
                                                     label120: {
                                                        if (var16 != 113 && var16 != 116 && var16 != 81) {
                                                           var81 = var5;
                                                           var65 = var6;
                                                           if (var16 != 84) {
                                                              break label120;
                                                           }
                                                        }

                                                        var81 = var5 * 2.0F - var7;
                                                        var65 = var6 * 2.0F - var8;
                                                     }

                                                     var5 = var4[var22];
                                                     var16 = var22 + 1;
                                                     var0.quadTo(var81, var65, var5, var4[var16]);
                                                     var5 = var4[var22];
                                                     var6 = var4[var16];
                                                     var7 = var81;
                                                     var8 = var65;
                                                     break label185;
                                                  }

                                                  if (var3 != 'l') {
                                                     if (var3 != 'm') {
                                                        if (var3 != 's') {
                                                           if (var3 == 't') {
                                                              if (var16 != 113 && var16 != 116 && var16 != 81 && var16 != 84) {
                                                                 var8 = 0.0F;
                                                                 var7 = 0.0F;
                                                              } else {
                                                                 var7 = var5 - var7;
                                                                 var8 = var6 - var8;
                                                              }

                                                              var65 = var4[var22];
                                                              var16 = var22 + 1;
                                                              var0.rQuadTo(var7, var8, var65, var4[var16]);
                                                              float var80 = var5 + var4[var22];
                                                              var65 = var6 + var4[var16];
                                                              var8 += var6;
                                                              var7 += var5;
                                                              var5 = var80;
                                                              var6 = var65;
                                                           }
                                                           break label185;
                                                        }

                                                        if (var16 != 99 && var16 != 115 && var16 != 67 && var16 != 83) {
                                                           var7 = 0.0F;
                                                           var8 = 0.0F;
                                                        } else {
                                                           var8 = var6 - var8;
                                                           var7 = var5 - var7;
                                                        }

                                                        var65 = var4[var22];
                                                        var17 = var22 + 1;
                                                        float var85 = var4[var17];
                                                        int var110 = var22 + 2;
                                                        float var79 = var4[var110];
                                                        var16 = var22 + 3;
                                                        var0.rCubicTo(var7, var8, var65, var85, var79, var4[var16]);
                                                        var8 = var4[var22] + var5;
                                                        var7 = var4[var17] + var6;
                                                        var5 += var4[var110];
                                                        var65 = var4[var16];
                                                        break label183;
                                                     }

                                                     var65 = var4[var22];
                                                     var5 += var65;
                                                     float var78 = var4[var22 + 1];
                                                     var6 += var78;
                                                     if (var22 > 0) {
                                                        var0.rLineTo(var65, var78);
                                                        break label185;
                                                     }

                                                     var0.rMoveTo(var65, var78);
                                                     var10 = var5;
                                                     break label182;
                                                  }

                                                  var65 = var4[var22];
                                                  var16 = var22 + 1;
                                                  var0.rLineTo(var65, var4[var16]);
                                                  var5 += var4[var22];
                                                  var65 = var4[var16];
                                                  break label208;
                                               }

                                               float var77;
                                               label150: {
                                                  if (var16 != 99 && var16 != 115 && var16 != 67) {
                                                     var65 = var5;
                                                     var77 = var6;
                                                     if (var16 != 83) {
                                                        break label150;
                                                     }
                                                  }

                                                  var65 = var5 * 2.0F - var7;
                                                  var77 = var6 * 2.0F - var8;
                                               }

                                               var6 = var4[var22];
                                               var16 = var22 + 1;
                                               var5 = var4[var16];
                                               var17 = var22 + 2;
                                               var7 = var4[var17];
                                               int var109 = var22 + 3;
                                               var0.cubicTo(var65, var77, var6, var5, var7, var4[var109]);
                                               var8 = var4[var22];
                                               var7 = var4[var16];
                                               var5 = var4[var17];
                                               var6 = var4[var109];
                                               break label179;
                                            }

                                            var65 = var4[var22];
                                            var6 = var4[var22 + 1];
                                            if (var22 <= 0) {
                                               var0.moveTo(var65, var6);
                                               var5 = var65;
                                               var10 = var5;
                                               break label182;
                                            }

                                            var0.lineTo(var65, var6);
                                            var5 = var6;
                                            var6 = var65;
                                         } else {
                                            var5 = var4[var22];
                                            var16 = var22 + 1;
                                            var0.lineTo(var5, var4[var16]);
                                            var6 = var4[var22];
                                            var5 = var4[var16];
                                         }

                                         var65 = var5;
                                         var5 = var6;
                                         var6 = var65;
                                         break label185;
                                      }

                                      float var75 = var4[var22];
                                      var8 = var4[var22 + 1];
                                      int var19 = var22 + 2;
                                      var7 = var4[var19];
                                      var17 = var22 + 3;
                                      float var84 = var4[var17];
                                      var16 = var22 + 4;
                                      var65 = var4[var16];
                                      int var108 = var22 + 5;
                                      var0.rCubicTo(var75, var8, var7, var84, var65, var4[var108]);
                                      var7 = var4[var19];
                                      var8 = var4[var17];
                                      var75 = var5 + var4[var16];
                                      var65 = var6 + var4[var108];
                                      var7 += var5;
                                      var8 += var6;
                                      var5 = var75;
                                      var6 = var65;
                                      break label185;
                                   }

                                   var0.lineTo(var5, var4[var22]);
                                   var6 = var4[var22];
                                   break label185;
                                } else {
                                   var6 = var4[var22];
                                   var16 = var22 + 1;
                                   var7 = var4[var16];
                                   int var18 = var22 + 2;
                                   var5 = var4[var18];
                                   var17 = var22 + 3;
                                   var0.quadTo(var6, var7, var5, var4[var17]);
                                   var8 = var4[var22];
                                   var7 = var4[var16];
                                   var5 = var4[var18];
                                   var6 = var4[var17];
                                }

                                var65 = var7;
                                var7 = var8;
                                var8 = var65;
                                break label185;
                             }

                             var6 += var65;
                             break label185;
                          }

                          var9 = var6;
                          break label185;
                       }

                       var65 = var6 + var65;
                       var6 = var8;
                       var8 = var7;
                       var7 = var6;
                       var6 = var65;
                    } else {
                       var0.lineTo(var4[var22], var6);
                       var5 = var4[var22];
                    }
                 } else {
                    var7 = var4[var22];
                    float var73 = var4[var22 + 1];
                    var16 = var22 + 2;
                    var6 = var4[var16];
                    int var113 = var22 + 3;
                    var8 = var4[var113];
                    var17 = var22 + 4;
                    var5 = var4[var17];
                    int var112 = var22 + 5;
                    var0.cubicTo(var7, var73, var6, var8, var5, var4[var112]);
                    var5 = var4[var17];
                    var6 = var4[var112];
                    var7 = var4[var16];
                    var8 = var4[var113];
                 }
              } else {
                 var16 = var22 + 5;
                 float var87 = var4[var16];
                 var17 = var22 + 6;
                 float var74 = var4[var17];
                 var7 = var4[var22];
                 float var83 = var4[var22 + 1];
                 var8 = var4[var22 + 2];
                 boolean var114;
                 if (var4[var22 + 3] != 0.0F) {
                    var114 = true;
                 } else {
                    var114 = false;
                 }

                 boolean var115;
                 if (var4[var22 + 4] != 0.0F) {
                    var115 = true;
                 } else {
                    var115 = false;
                 }

                 g(var0, var5, var6, var87, var74, var7, var83, var8, var114, var115);
                 var7 = var4[var16];
                 var8 = var4[var17];
                 var5 = var7;
                 var6 = var8;
              }

              var22 += var15;
           }

           var1[0] = var5;
           var1[1] = var6;
           var1[2] = var7;
           var1[3] = var8;
           var1[4] = var10;
           var1[5] = var9;
        }

        private static void f(Path path, double d10, double d11, double d12, double d13, double d14, double d15, double d16, double d17, double d18) {
            double d19 = d12;
            int iCeil = (int) Math.ceil(Math.abs((d18 * 4.0d) / 3.141592653589793d));
            double dCos = Math.cos(d16);
            double dSin = Math.sin(d16);
            double dCos2 = Math.cos(d17);
            double dSin2 = Math.sin(d17);
            double d20 = -d19;
            double d21 = d20 * dCos;
            double d22 = d13 * dSin;
            double d23 = (d21 * dSin2) - (d22 * dCos2);
            double d24 = d20 * dSin;
            double d25 = d13 * dCos;
            double d26 = (dSin2 * d24) + (dCos2 * d25);
            double d27 = d18 / ((double) iCeil);
            double d28 = d17;
            double d29 = d26;
            double d30 = d23;
            int i10 = 0;
            double d31 = d14;
            double d32 = d15;
            while (i10 < iCeil) {
                double d33 = d28 + d27;
                double dSin3 = Math.sin(d33);
                double dCos3 = Math.cos(d33);
                double d34 = (d10 + ((d19 * dCos) * dCos3)) - (d22 * dSin3);
                int i11 = i10;
                double d35 = d11 + (d12 * dSin * dCos3) + (d25 * dSin3);
                double d36 = (d21 * dSin3) - (d22 * dCos3);
                double d37 = (dSin3 * d24) + (dCos3 * d25);
                double d38 = d33 - d28;
                double dTan = Math.tan(d38 / 2.0d);
                double dSin4 = (Math.sin(d38) * (Math.sqrt(((dTan * 3.0d) * dTan) + 4.0d) - 1.0d)) / 3.0d;
                double d39 = d31 + (d30 * dSin4);
                int i12 = iCeil;
                path.rLineTo(0.0f, 0.0f);
                path.cubicTo((float) d39, (float) (d32 + (d29 * dSin4)), (float) (d34 - (dSin4 * d36)), (float) (d35 - (dSin4 * d37)), (float) d34, (float) d35);
                dSin = dSin;
                d27 = d27;
                d31 = d34;
                d24 = d24;
                d28 = d33;
                d29 = d37;
                dCos = dCos;
                d19 = d12;
                d32 = d35;
                i10 = i11 + 1;
                iCeil = i12;
                d30 = d36;
            }
        }

        private static void g(Path path, float f10, float f11, float f12, float f13, float f14, float f15, float f16, boolean z10, boolean z11) {
            double d10;
            double d11;
            double radians = Math.toRadians(f16);
            double dCos = Math.cos(radians);
            double dSin = Math.sin(radians);
            double d12 = f10;
            double d13 = f11;
            double d14 = f14;
            double d15 = ((d12 * dCos) + (d13 * dSin)) / d14;
            double d16 = f15;
            double d17 = ((((double) (-f10)) * dSin) + (d13 * dCos)) / d16;
            double d18 = f13;
            double d19 = ((((double) f12) * dCos) + (d18 * dSin)) / d14;
            double d20 = ((((double) (-f12)) * dSin) + (d18 * dCos)) / d16;
            double d21 = d15 - d19;
            double d22 = d17 - d20;
            double d23 = (d15 + d19) / 2.0d;
            double d24 = (d17 + d20) / 2.0d;
            double d25 = (d21 * d21) + (d22 * d22);
            if (d25 == 0.0d) {
                Log.w("PathParser", " Points are coincident");
                return;
            }
            double d26 = (1.0d / d25) - 0.25d;
            if (d26 < 0.0d) {
                Log.w("PathParser", "Points are too far apart " + d25);
                float fSqrt = (float) (Math.sqrt(d25) / 1.99999d);
                g(path, f10, f11, f12, f13, f14 * fSqrt, fSqrt * f15, f16, z10, z11);
                return;
            }
            double dSqrt = Math.sqrt(d26);
            double d27 = d21 * dSqrt;
            double d28 = dSqrt * d22;
            if (z10 == z11) {
                d10 = d23 - d28;
                d11 = d24 + d27;
            } else {
                d10 = d23 + d28;
                d11 = d24 - d27;
            }
            double dAtan2 = Math.atan2(d17 - d11, d15 - d10);
            double dAtan3 = Math.atan2(d20 - d11, d19 - d10) - dAtan2;
            if (z11 != (dAtan3 >= 0.0d)) {
                dAtan3 = dAtan3 > 0.0d ? dAtan3 - 6.283185307179586d : dAtan3 + 6.283185307179586d;
            }
            double d29 = d10 * d14;
            double d30 = d11 * d16;
            f(path, (d29 * dCos) - (d30 * dSin), (d29 * dSin) + (d30 * dCos), d14, d16, d12, d13, radians, dAtan2, dAtan3);
        }

        public static void i(b[] bVarArr, Path path) {
            h.j(bVarArr, path);
        }

        public void h(b bVar, b bVar2, float f10) {
            this.f20227a = bVar.f20227a;
            int i10 = 0;
            while (true) {
                float[] fArr = bVar.f20228b;
                if (i10 >= fArr.length) {
                    return;
                }
                this.f20228b[i10] = (fArr[i10] * (1.0f - f10)) + (bVar2.f20228b[i10] * f10);
                i10++;
            }
        }

        b(b bVar) {
            this.f20227a = bVar.f20227a;
            float[] fArr = bVar.f20228b;
            this.f20228b = h.c(fArr, 0, fArr.length);
        }
    }
}
