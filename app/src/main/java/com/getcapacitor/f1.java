package com.getcapacitor;

import android.net.Uri;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class f1 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final Pattern f7612e = Pattern.compile("/");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Object f7613a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f7614b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f7615c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ArrayList f7616d;

    public f1(Object obj) {
        this.f7613a = obj;
        this.f7614b = -1;
        this.f7616d = new ArrayList();
        this.f7615c = null;
    }

    public void a(String str, String str2, String str3, Object obj) {
        String[] strArrSplit;
        String str4;
        String strSubstring = str3;
        if (obj == null) {
            throw new IllegalArgumentException("Code can't be null");
        }
        if (strSubstring != null) {
            if (!strSubstring.isEmpty() && strSubstring.charAt(0) == '/') {
                strSubstring = strSubstring.substring(1);
            }
            strArrSplit = f7612e.split(strSubstring);
        } else {
            strArrSplit = null;
        }
        int length = strArrSplit != null ? strArrSplit.length : 0;
        f1 f1Var = this;
        int i10 = -2;
        while (i10 < length) {
            if (i10 == -2) {
                str4 = str;
            } else {
                str4 = i10 == -1 ? str2 : strArrSplit[i10];
            }
            ArrayList arrayList = f1Var.f7616d;
            int size = arrayList.size();
            int i11 = 0;
            while (i11 < size) {
                f1 f1Var2 = (f1) arrayList.get(i11);
                if (str4.equals(f1Var2.f7615c)) {
                    f1Var = f1Var2;
                    break;
                }
                i11++;
            }
            if (i11 == size) {
                f1 f1Var3 = new f1();
                if (i10 == -1 && str4.contains("*")) {
                    f1Var3.f7614b = 3;
                } else if (str4.equals("**")) {
                    f1Var3.f7614b = 2;
                } else if (str4.equals("*")) {
                    f1Var3.f7614b = 1;
                } else {
                    f1Var3.f7614b = 0;
                }
                f1Var3.f7615c = str4;
                f1Var.f7616d.add(f1Var3);
                f1Var = f1Var3;
            }
            i10++;
        }
        f1Var.f7613a = obj;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0067  */
    public Object b(Uri uri) {
        List<String> pathSegments = uri.getPathSegments();
        int size = pathSegments.size();
        if (size == 0 && uri.getAuthority() == null) {
            return this.f7613a;
        }
        f1 f1Var = this;
        int i10 = -2;
        while (i10 < size) {
            String scheme = i10 == -2 ? uri.getScheme() : i10 == -1 ? uri.getAuthority() : pathSegments.get(i10);
            ArrayList arrayList = f1Var.f7616d;
            if (arrayList == null) {
                break;
            }
            int size2 = arrayList.size();
            f1 f1Var2 = null;
            for (int i11 = 0; i11 < size2; i11++) {
                f1 f1Var3 = (f1) arrayList.get(i11);
                int i12 = f1Var3.f7614b;
                if (i12 != 0) {
                    if (i12 == 1) {
                        f1Var2 = f1Var3;
                    } else {
                        if (i12 == 2) {
                            return f1Var3.f7613a;
                        }
                        if (i12 == 3 && h7.a.c.a(f1Var3.f7615c).a(scheme)) {
                            f1Var2 = f1Var3;
                        }
                    }
                } else if (f1Var3.f7615c.equals(scheme)) {
                    f1Var2 = f1Var3;
                }
                if (f1Var2 != null) {
                    break;
                }
            }
            f1Var = f1Var2;
            if (f1Var == null) {
                return null;
            }
            i10++;
        }
        return f1Var.f7613a;
    }

    private f1() {
        this.f7613a = null;
        this.f7614b = -1;
        this.f7616d = new ArrayList();
        this.f7615c = null;
    }
}
