package a4;

import android.content.ContentProviderClient;
import android.content.ContentUris;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.Signature;
import android.content.res.Resources;
import android.database.Cursor;
import android.net.Uri;
import android.os.CancellationSignal;
import android.os.RemoteException;
import android.util.Log;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import p.z;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
abstract class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final z f36a = new z(2);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Comparator f37b = new Comparator() { // from class: a4.c
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return e.a((byte[]) obj, (byte[]) obj2);
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    interface a {
        Cursor a(Uri uri, String[] strArr, String str, String[] strArr2, String str2, CancellationSignal cancellationSignal);

        void close();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static class b implements a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ContentProviderClient f38a;

        b(Context context, Uri uri) {
            this.f38a = context.getContentResolver().acquireUnstableContentProviderClient(uri);
        }

        @Override // a4.e.a
        public Cursor a(Uri uri, String[] strArr, String str, String[] strArr2, String str2, CancellationSignal cancellationSignal) {
            ContentProviderClient contentProviderClient = this.f38a;
            if (contentProviderClient == null) {
                return null;
            }
            try {
                return contentProviderClient.query(uri, strArr, str, strArr2, str2, cancellationSignal);
            } catch (RemoteException e10) {
                Log.w("FontsProvider", "Unable to query the content provider", e10);
                return null;
            }
        }

        @Override // a4.e.a
        public void close() {
            ContentProviderClient contentProviderClient = this.f38a;
            if (contentProviderClient != null) {
                contentProviderClient.release();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static class c implements a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ContentProviderClient f39a;

        c(Context context, Uri uri) {
            this.f39a = context.getContentResolver().acquireUnstableContentProviderClient(uri);
        }

        @Override // a4.e.a
        public Cursor a(Uri uri, String[] strArr, String str, String[] strArr2, String str2, CancellationSignal cancellationSignal) {
            ContentProviderClient contentProviderClient = this.f39a;
            if (contentProviderClient == null) {
                return null;
            }
            try {
                return contentProviderClient.query(uri, strArr, str, strArr2, str2, cancellationSignal);
            } catch (RemoteException e10) {
                Log.w("FontsProvider", "Unable to query the content provider", e10);
                return null;
            }
        }

        @Override // a4.e.a
        public void close() {
            ContentProviderClient contentProviderClient = this.f39a;
            if (contentProviderClient != null) {
                f.a(contentProviderClient);
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        String f40a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        String f41b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        List f42c;

        d(String str, String str2, List list) {
            this.f40a = str;
            this.f41b = str2;
            this.f42c = list;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof d)) {
                return false;
            }
            d dVar = (d) obj;
            return Objects.equals(this.f40a, dVar.f40a) && Objects.equals(this.f41b, dVar.f41b) && Objects.equals(this.f42c, dVar.f42c);
        }

        public int hashCode() {
            return Objects.hash(this.f40a, this.f41b, this.f42c);
        }
    }

    public static /* synthetic */ int a(byte[] bArr, byte[] bArr2) {
        if (bArr.length != bArr2.length) {
            return bArr.length - bArr2.length;
        }
        for (int i10 = 0; i10 < bArr.length; i10++) {
            byte b10 = bArr[i10];
            byte b11 = bArr2[i10];
            if (b10 != b11) {
                return b10 - b11;
            }
        }
        return 0;
    }

    private static List b(Signature[] signatureArr) {
        ArrayList arrayList = new ArrayList();
        for (Signature signature : signatureArr) {
            arrayList.add(signature.toByteArray());
        }
        return arrayList;
    }

    private static boolean c(List list, List list2) {
        if (list.size() != list2.size()) {
            return false;
        }
        for (int i10 = 0; i10 < list.size(); i10++) {
            if (!Arrays.equals((byte[]) list.get(i10), (byte[]) list2.get(i10))) {
                return false;
            }
        }
        return true;
    }

    private static List d(i iVar, Resources resources) {
        return iVar.b() != null ? iVar.b() : t3.e.c(resources, iVar.c());
    }

    static k.a e(Context context, List list, CancellationSignal cancellationSignal) throws PackageManager.NameNotFoundException {
        f6.a.a("FontProvider.getFontFamilyResult");
        try {
            ArrayList arrayList = new ArrayList();
            for (int i10 = 0; i10 < list.size(); i10++) {
                i iVar = (i) list.get(i10);
                ProviderInfo providerInfoF = f(context.getPackageManager(), iVar, context.getResources());
                if (providerInfoF == null) {
                    return k.a.b(1, null);
                }
                arrayList.add(g(context, iVar, providerInfoF.authority, cancellationSignal));
            }
            return k.a.a(0, arrayList);
        } finally {
            f6.a.b();
        }
    }

    static ProviderInfo f(PackageManager packageManager, i iVar, Resources resources) throws PackageManager.NameNotFoundException {
        f6.a.a("FontProvider.getProvider");
        try {
            List listD = d(iVar, resources);
            d dVar = new d(iVar.e(), iVar.f(), listD);
            ProviderInfo providerInfo = (ProviderInfo) f36a.c(dVar);
            if (providerInfo != null) {
                f6.a.b();
                return providerInfo;
            }
            String strE = iVar.e();
            ProviderInfo providerInfoResolveContentProvider = packageManager.resolveContentProvider(strE, 0);
            if (providerInfoResolveContentProvider == null) {
                throw new PackageManager.NameNotFoundException("No package found for authority: " + strE);
            }
            if (!providerInfoResolveContentProvider.packageName.equals(iVar.f())) {
                throw new PackageManager.NameNotFoundException("Found content provider " + strE + ", but package was not " + iVar.f());
            }
            List listB = b(packageManager.getPackageInfo(providerInfoResolveContentProvider.packageName, 64).signatures);
            Collections.sort(listB, f37b);
            for (int i10 = 0; i10 < listD.size(); i10++) {
                ArrayList arrayList = new ArrayList((Collection) listD.get(i10));
                Collections.sort(arrayList, f37b);
                if (c(listB, arrayList)) {
                    f36a.d(dVar, providerInfoResolveContentProvider);
                    f6.a.b();
                    return providerInfoResolveContentProvider;
                }
            }
            f6.a.b();
            return null;
        } catch (Throwable th) {
            f6.a.b();
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00e1  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v2, types: [a4.e$a] */
    /* JADX WARN: Type inference failed for: r16v7 */
    static k.b[] g(Context context, i iVar, String str, CancellationSignal cancellationSignal) {
        f6.a.a("FontProvider.query");
        try {
            ArrayList arrayList = new ArrayList();
            Uri uriBuild = new Uri.Builder().scheme("content").authority(str).build();
            Uri uriBuild2 = new Uri.Builder().scheme("content").authority(str).appendPath("file").build();
            a aVarA = a4.d.a(context, uriBuild);
            Cursor cursorA = null;
            try {
                String[] strArr = {"_id", "file_id", "font_ttc_index", "font_variation_settings", "font_weight", "font_italic", "result_code"};
                f6.a.a("ContentQueryWrapper.query");
                try {
                    cursorA = aVarA.a(uriBuild, strArr, "query = ?", new String[]{iVar.g()}, null, cancellationSignal);
                } catch (Throwable th) {
                    f6.a.b();
                    throw th;
                }
                f6.a.b();
                if (cursorA != null && cursorA.getCount() > 0) {
                    int columnIndex = cursorA.getColumnIndex("result_code");
                    int columnIndex2 = cursorA.getColumnIndex("_id");
                    int columnIndex3 = cursorA.getColumnIndex("file_id");
                    int columnIndex4 = cursorA.getColumnIndex("font_ttc_index");
                    int columnIndex5 = cursorA.getColumnIndex("font_weight");
                    int columnIndex6 = cursorA.getColumnIndex("font_italic");
                    ArrayList arrayList2 = new ArrayList();
                    while (cursorA.moveToNext()) {
                        int i10 = columnIndex != -1 ? cursorA.getInt(columnIndex) : 0;
                        int i11 = columnIndex4 != -1 ? cursorA.getInt(columnIndex4) : 0;
                        Uri uriWithAppendedId = columnIndex3 == -1
                                ? ContentUris.withAppendedId(uriBuild, cursorA.getLong(columnIndex2))
                                : ContentUris.withAppendedId(uriBuild2, cursorA.getLong(columnIndex3));
                        int i12 = columnIndex5 != -1 ? cursorA.getInt(columnIndex5) : 400;
                        boolean z10 = columnIndex6 != -1 && cursorA.getInt(columnIndex6) == 1;
                        arrayList2.add(k.b.a(uriWithAppendedId, i11, i12, z10, i10));
                    }
                    arrayList = arrayList2;
                }
            } catch (Throwable th) {
                if (cursorA != null) {
                    cursorA.close();
                }
                aVarA.close();
                throw th;
            }
            if (cursorA != null) {
                cursorA.close();
            }
            aVarA.close();
            return (k.b[]) arrayList.toArray(new k.b[0]);
        } catch (Throwable th) {
            f6.a.b();
            throw th;
        }
    }
}
