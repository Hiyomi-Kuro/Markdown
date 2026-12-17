package ib;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
abstract class x {
    private static int a(int i10) {
        if (i10 > -12) {
            return -1;
        }
        return i10;
    }

    private static int b(int i10, int i11) {
        if (i10 > -12 || i11 > -65) {
            return -1;
        }
        return i10 ^ (i11 << 8);
    }

    private static int c(int i10, int i11, int i12) {
        if (i10 > -12 || i11 > -65 || i12 > -65) {
            return -1;
        }
        return (i10 ^ (i11 << 8)) ^ (i12 << 16);
    }

    private static int d(byte[] bArr, int i10, int i11) {
        byte b10 = bArr[i10 - 1];
        int i12 = i11 - i10;
        if (i12 == 0) {
            return a(b10);
        }
        if (i12 == 1) {
            return b(b10, bArr[i10]);
        }
        if (i12 == 2) {
            return c(b10, bArr[i10], bArr[i10 + 1]);
        }
        throw new AssertionError();
    }

    public static boolean e(byte[] bArr) {
        return f(bArr, 0, bArr.length);
    }

    public static boolean f(byte[] bArr, int i10, int i11) {
        return h(bArr, i10, i11) == 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0015, code lost:
    
        if (r7[r8] > (-65)) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0046, code lost:
    
        if (r7[r8] > (-65)) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0083, code lost:
    
        if (r7[r6] > (-65)) goto L53;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int g(int state, byte[] bytes, int pos, int end) {
        if (state != 0) {
            if (pos >= end) return state;
            byte first = (byte) state;
            if (first < -32) {
                if (first < -62 || bytes[pos++] > -65) return -1;
            } else if (first < -16) {
                byte second = (byte) ~(state >> 8);
                if (second == 0) {
                    second = bytes[pos++];
                    if (pos >= end) return b(first, second);
                }
                if (second > -65 || (first == -32 && second < -96)
                        || (first == -19 && second >= -96) || bytes[pos++] > -65) return -1;
            } else {
                byte second = (byte) ~(state >> 8);
                byte third;
                if (second == 0) {
                    second = bytes[pos++];
                    if (pos >= end) return b(first, second);
                    third = 0;
                } else third = (byte) (state >> 16);
                if (third == 0) {
                    third = bytes[pos++];
                    if (pos >= end) return c(first, second, third);
                }
                if (second > -65 || (((first << 28) + second + 112) >> 30) != 0
                        || third > -65 || bytes[pos++] > -65) return -1;
            }
        }
        return h(bytes, pos, end);
    }

    public static int h(byte[] bArr, int i10, int i11) {
        while (i10 < i11 && bArr[i10] >= 0) {
            i10++;
        }
        if (i10 >= i11) {
            return 0;
        }
        return i(bArr, i10, i11);
    }

    private static int i(byte[] bytes, int pos, int end) {
        while (pos < end) {
            byte first = bytes[pos++];
            if (first >= 0) continue;
            if (first < -32) {
                if (pos >= end) return first;
                if (first < -62 || bytes[pos++] > -65) return -1;
            } else if (first < -16) {
                if (pos >= end - 1) return d(bytes, pos, end);
                byte second = bytes[pos++];
                if (second > -65 || (first == -32 && second < -96)
                        || (first == -19 && second >= -96) || bytes[pos++] > -65) return -1;
            } else {
                if (pos >= end - 2) return d(bytes, pos, end);
                byte second = bytes[pos++];
                if (second > -65 || (((first << 28) + second + 112) >> 30) != 0
                        || bytes[pos++] > -65 || bytes[pos++] > -65) return -1;
            }
        }
        return 0;
    }
}
