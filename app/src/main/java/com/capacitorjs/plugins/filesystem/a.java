package com.capacitorjs.plugins.filesystem;

import android.content.Context;
import android.net.Uri;
import android.os.Environment;
import android.util.Base64;
import com.android.markdown.browser.BrowserActivity;
import com.getcapacitor.j0;
import com.getcapacitor.v0;
import java.util.Spliterator;
import java.io.BufferedWriter;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStreamWriter;
import java.net.URL;
import java.nio.channels.FileChannel;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f7438a;

    /* JADX INFO: renamed from: com.capacitorjs.plugins.filesystem.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class C0124a extends j0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ File f7439a;

        C0124a(File file) {
            this.f7439a = file;
            j("path", file.getAbsolutePath());
        }
    }

    a(Context context) {
        this.f7438a = context;
    }

    public File a(String str, String str2, String str3, String str4, boolean z10) throws y6.a, IOException {
        if (str4 == null) {
            str4 = str2;
        }
        File fileH = h(str, str2);
        File fileH2 = h(str3, str4);
        if (fileH == null) {
            throw new y6.a("from file is null");
        }
        if (fileH2 == null) {
            throw new y6.a("to file is null");
        }
        if (!fileH2.equals(fileH)) {
            if (!fileH.exists()) {
                throw new y6.a("The source object does not exist");
            }
            if (fileH2.getParentFile().isFile()) {
                throw new y6.a("The parent object of the destination is a file");
            }
            if (!fileH2.getParentFile().exists()) {
                throw new y6.a("The parent object of the destination does not exist");
            }
            if (fileH2.isDirectory()) {
                throw new y6.a("Cannot overwrite a directory");
            }
            fileH2.delete();
            if (!z10) {
                b(fileH, fileH2);
                return fileH2;
            }
            if (!fileH.renameTo(fileH2)) {
                throw new y6.a("Unable to rename, unknown reason");
            }
        }
        return fileH2;
    }

    public void b(File file, File file2) throws IOException {
        if (file.isDirectory()) {
            file2.mkdir();
            for (String str : file.list()) {
                b(new File(file, str), new File(file2, str));
            }
            return;
        }
        if (!file2.getParentFile().exists()) {
            file2.getParentFile().mkdirs();
        }
        if (!file2.exists()) {
            file2.createNewFile();
        }
        FileChannel channel = new FileInputStream(file).getChannel();
        try {
            FileChannel channel2 = new FileOutputStream(file2).getChannel();
            try {
                channel2.transferFrom(channel, 0L, channel.size());
                channel2.close();
                channel.close();
            } catch (Throwable th) {
                if (channel2 == null) {
                    throw th;
                }
                try {
                    channel2.close();
                    throw th;
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                    throw th;
                }
            }
        } catch (Throwable th3) {
            if (channel == null) {
                throw th3;
            }
            try {
                channel.close();
                throw th3;
            } catch (Throwable th4) {
                th3.addSuppressed(th4);
                throw th3;
            }
        }
    }

    public boolean c(String str, String str2) throws FileNotFoundException {
        File fileH = h(str, str2);
        if (fileH.exists()) {
            return fileH.delete();
        }
        throw new FileNotFoundException("File does not exist");
    }

    public void d(File file) throws IOException {
        if (file.isFile()) {
            file.delete();
            return;
        }
        for (File file2 : file.listFiles()) {
            d(file2);
        }
        file.delete();
    }

    public j0 e(v0 v0Var, com.getcapacitor.h hVar, g7.d.b bVar) throws IOException, java.net.URISyntaxException {
        int i10;
        String strO = v0Var.o(BrowserActivity.EXTRA_URL, "");
        j0 j0VarL = v0Var.l("headers", new j0());
        j0 j0VarL2 = v0Var.l("params", new j0());
        Integer numH = v0Var.h("connectTimeout");
        Integer numH2 = v0Var.h("readTimeout");
        Boolean boolD = v0Var.d("disableRedirects");
        Boolean boolE = v0Var.e("shouldEncodeUrlParams", Boolean.TRUE);
        Boolean boolE2 = v0Var.e("progress", Boolean.FALSE);
        String upperCase = v0Var.o("method", "GET").toUpperCase(Locale.ROOT);
        String strN = v0Var.n("path");
        String strO2 = v0Var.o("directory", Environment.DIRECTORY_DOWNLOADS);
        URL url = new URL(strO);
        File fileH = h(strN, strO2);
        g7.c cVarA = new g7.d.a().h(url).f(upperCase).e(j0VarL).i(j0VarL2, boolE.booleanValue()).c(numH).g(numH2).d(boolD).b().a();
        cVarA.s(hVar);
        InputStream inputStreamC = cVarA.c();
        FileOutputStream fileOutputStream = new FileOutputStream(fileH, false);
        String strB = cVarA.b("content-length");
        if (strB != null) {
            try {
                i10 = Integer.parseInt(strB);
            } catch (NumberFormatException unused) {
                i10 = 0;
            }
        } else {
            i10 = 0;
        }
        byte[] bArr = new byte[Spliterator.IMMUTABLE];
        long jCurrentTimeMillis = System.currentTimeMillis();
        int i11 = 0;
        while (true) {
            int i12 = inputStreamC.read(bArr);
            if (i12 <= 0) {
                break;
            }
            fileOutputStream.write(bArr, 0, i12);
            i11 += i12;
            if (boolE2.booleanValue() && bVar != null) {
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                if (jCurrentTimeMillis2 - jCurrentTimeMillis > 100) {
                    bVar.a(Integer.valueOf(i11), Integer.valueOf(i10));
                    jCurrentTimeMillis = jCurrentTimeMillis2;
                }
            }
        }
        if (boolE2.booleanValue() && bVar != null) {
            bVar.a(Integer.valueOf(i11), Integer.valueOf(i10));
        }
        inputStreamC.close();
        fileOutputStream.close();
        return new C0124a(fileH);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0034, code lost:
    
        if (r4.equals("DATA") != false) goto L19;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public File f(String str) {
        Context context = this.f7438a;
        try {
            switch (str.hashCode()) {
                case -1038134325:
                    if (str.equals("EXTERNAL")) {
                        return context.getExternalFilesDir(null);
                    }
                    return null;
                case -564829544:
                    if (str.equals("DOCUMENTS")) {
                        return Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOCUMENTS);
                    }
                    return null;
                case 2090922:
                    return "DATA".equals(str) ? context.getFilesDir() : null;
                case 63879010:
                    if (str.equals("CACHE")) {
                        return context.getCacheDir();
                    }
                    return null;
                case 884191387:
                    if (str.equals("LIBRARY")) {
                        return context.getFilesDir();
                    }
                    return null;
                case 1013698023:
                    if (str.equals("EXTERNAL_STORAGE")) {
                        return Environment.getExternalStorageDirectory();
                    }
                    return null;
                default:
                    return null;
            }
        } catch (Exception unused) {
            return null;
        }
    }

    public Charset g(String str) {
        if (str == null) {
            return null;
        }
        switch (str) {
            case "utf8":
                return StandardCharsets.UTF_8;
            case "ascii":
                return StandardCharsets.US_ASCII;
            case "utf16":
                return StandardCharsets.UTF_16;
            default:
                return null;
        }
    }

    public File h(String str, String str2) {
        if (str2 == null) {
            Uri uri = Uri.parse(str);
            String scheme = uri.getScheme();
            return (scheme == null || !scheme.equals("file")) ? new File(str) : new File(uri.getPath());
        }
        File fileF = f(str2);
        if (fileF == null) {
            return null;
        }
        if (!fileF.exists()) {
            fileF.mkdir();
        }
        return new File(fileF, str);
    }

    public InputStream i(String str, String str2) throws IOException {
        if (str2 != null) {
            File fileF = f(str2);
            if (fileF != null) {
                return new FileInputStream(new File(fileF, str));
            }
            throw new IOException("Directory not found");
        }
        Uri uri = Uri.parse(str);
        String scheme = uri.getScheme();
        if (scheme != null) {
            if (scheme.equals("content")) {
                return this.f7438a.getContentResolver().openInputStream(uri);
            }
            if (scheme.equals("file")) {
                return new FileInputStream(new File(uri.getPath()));
            }
        }
        return new FileInputStream(new File(str));
    }

    public boolean j(String str, String str2, Boolean bool) throws y6.b {
        File fileH = h(str, str2);
        if (fileH.exists()) {
            throw new y6.b("Directory exists");
        }
        return bool.booleanValue() ? fileH.mkdirs() : fileH.mkdir();
    }

    public String k(String str, String str2, Charset charset) throws IOException {
        InputStream inputStreamI = i(str, str2);
        return charset != null ? m(inputStreamI, charset.name()) : l(inputStreamI);
    }

    public String l(InputStream inputStream) throws IOException {
        FileInputStream fileInputStream = (FileInputStream) inputStream;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[Spliterator.IMMUTABLE];
        while (true) {
            int i10 = fileInputStream.read(bArr);
            if (i10 == -1) {
                fileInputStream.close();
                return Base64.encodeToString(byteArrayOutputStream.toByteArray(), 2);
            }
            byteArrayOutputStream.write(bArr, 0, i10);
        }
    }

    public String m(InputStream inputStream, String str) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[Spliterator.IMMUTABLE];
        while (true) {
            int i10 = inputStream.read(bArr);
            if (i10 == -1) {
                return byteArrayOutputStream.toString(str);
            }
            byteArrayOutputStream.write(bArr, 0, i10);
        }
    }

    public File[] n(String str, String str2) throws y6.c {
        File fileH = h(str, str2);
        if (fileH == null || !fileH.exists()) {
            throw new y6.c("Directory does not exist");
        }
        return fileH.listFiles();
    }

    public void o(File file, String str, Charset charset, Boolean bool) throws IOException {
        if (charset != null) {
            BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(file, bool.booleanValue()), charset));
            bufferedWriter.write(str);
            bufferedWriter.close();
        } else {
            if (str.contains(",")) {
                str = str.split(",")[1];
            }
            FileOutputStream fileOutputStream = new FileOutputStream(file, bool.booleanValue());
            fileOutputStream.write(Base64.decode(str, 2));
            fileOutputStream.close();
        }
    }
}
