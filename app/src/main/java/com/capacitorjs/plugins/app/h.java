package com.capacitorjs.plugins.app;

import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.charset.StandardCharsets;
import kotlin.KotlinVersion;
import kotlin.UByte;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private RandomAccessFile f7417a = null;

    h() {
    }

    private int b(byte[] bArr, int i10) {
        return (bArr[i10 + 1] & UByte.MAX_VALUE) | ((bArr[i10] & UByte.MAX_VALUE) << 8);
    }

    private void c(byte[] bArr) throws IOException {
        if (this.f7417a.read(bArr) != bArr.length) {
            throw new IOException();
        }
    }

    private int d() throws IOException {
        return this.f7417a.read() & KotlinVersion.MAX_COMPONENT_VALUE;
    }

    private int e() throws IOException {
        return (d() << 24) | (d() << 16) | (d() << 8) | d();
    }

    private int f() throws IOException {
        return (d() << 8) | d();
    }

    public String a(File file) {
        try {
            this.f7417a = new RandomAccessFile(file.getAbsoluteFile(), "r");
            e();
            int iF = f();
            f();
            f();
            f();
            for (int i10 = 0; i10 < iF; i10++) {
                int iE = e();
                e();
                int iE2 = e();
                int iE3 = e();
                if (iE == 1851878757) {
                    byte[] bArr = new byte[iE3];
                    this.f7417a.seek(iE2);
                    c(bArr);
                    int iB = b(bArr, 2);
                    int iB2 = b(bArr, 4);
                    for (int i11 = 0; i11 < iB; i11++) {
                        int i12 = i11 * 12;
                        int iB3 = b(bArr, i12 + 6);
                        if (b(bArr, i12 + 12) == 1) {
                            int iB4 = b(bArr, i12 + 14);
                            int iB5 = b(bArr, i12 + 16) + iB2;
                            if (iB5 >= 0 && iB5 + iB4 < iE3) {
                                if (iB3 == 1) {
                                    return new String(bArr, iB5, iB4);
                                }
                                if (iB3 == 3) {
                                    return new String(bArr, iB5, iB4, StandardCharsets.UTF_16);
                                }
                            }
                        }
                    }
                }
            }
        } catch (IOException unused) {
        }
        return null;
    }
}
