package com.capacitorjs.plugins.filesystem;

import android.content.ContentUris;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.media.MediaScannerConnection;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.storage.StorageManager;
import android.provider.DocumentsContract;
import android.provider.MediaStore;
import android.util.Log;
import android.webkit.MimeTypeMap;
import androidx.core.content.FileProvider;
import com.android.markdown.browser.BrowserActivity;
import com.getcapacitor.a1;
import com.getcapacitor.g0;
import com.getcapacitor.j0;
import com.getcapacitor.l0;
import com.getcapacitor.r0;
import com.getcapacitor.u0;
import com.getcapacitor.v0;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.attribute.BasicFileAttributes;
import java.nio.file.attribute.FileTime;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
@d7.b(name = "Filesystem", permissions = {@d7.c(alias = FilesystemPlugin.PUBLIC_STORAGE, strings = {"android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE"})})
public class FilesystemPlugin extends u0 {
    private static final String DOCUMENTS_AUTHORITY = "com.android.externalstorage.documents";
    private static final String DOWNLOADS_AUTHORITY = "com.android.providers.downloads.documents";
    private static final String MEDIA_AUTHORITY = "com.android.providers.media.documents";
    private static final String PERMISSION_DENIED_ERROR = "Unable to do file operation, user denied permission request";
    static final String PUBLIC_STORAGE = "publicStorage";
    private static final String SD_CARD_PATH;
    public static boolean nativeSupported;
    private a implementation;
    s observer = null;

    static {
        try {
            System.loadLibrary("fs");
            nativeSupported = true;
            l0.a("Native FS loaded.");
        } catch (Exception e10) {
            l0.a("Native FS failed to load.");
            l0.e(FilesystemPlugin.class.getSimpleName(), e10);
        }
        SD_CARD_PATH = guessSdCardPath();
    }

    private void _copy(v0 v0Var, Boolean bool) {
        String strN = v0Var.n("from");
        String strN2 = v0Var.n("to");
        String strN3 = v0Var.n("directory");
        String strN4 = v0Var.n("toDirectory");
        if (strN == null || strN.isEmpty() || strN2 == null || strN2.isEmpty()) {
            v0Var.q("Both to and from must be provided");
            return;
        }
        if ((isPublicDirectory(strN3) || isPublicDirectory(strN4)) && !isStoragePermissionGranted()) {
            requestAllPermissions(v0Var, "permissionCallback");
            return;
        }
        try {
            File fileA = this.implementation.a(strN, strN3, strN2, strN4, bool.booleanValue());
            if (bool.booleanValue()) {
                v0Var.w();
                return;
            }
            j0 j0Var = new j0();
            j0Var.j("uri", Uri.fromFile(fileA).toString());
            v0Var.x(j0Var);
        } catch (IOException e10) {
            v0Var.q("Unable to perform action: " + e10.getLocalizedMessage());
        } catch (y6.a e11) {
            v0Var.q(e11.getMessage());
        }
    }

    private String _getMimeType(Uri uri) {
        String mimeTypeFromExtension;
        String fileExtensionFromUrl = MimeTypeMap.getFileExtensionFromUrl(uri.toString());
        return (fileExtensionFromUrl.isEmpty() || (mimeTypeFromExtension = MimeTypeMap.getSingleton().getMimeTypeFromExtension(fileExtensionFromUrl)) == null) ? "*/*" : mimeTypeFromExtension;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void _startWatch(File file, File file2, List<String> list) {
        s sVar = this.observer;
        if (sVar != null) {
            sVar.stopWatching();
        }
        final String absolutePath = file2.getAbsolutePath();
        l0.b(getLogTag(), "Start watching " + file.getAbsolutePath());
        this.observer = new s(file.getAbsolutePath(), 1996, new s.a() { // from class: com.capacitorjs.plugins.filesystem.r
            @Override // com.capacitorjs.plugins.filesystem.s.a
            public final void a(int i10, File file3) {
                FilesystemPlugin.this.lambda$_startWatch$1(absolutePath, i10, file3);
            }
        });
        if (list == null && nativeSupported) {
            try {
                list = new g0(nativeListFoldersRecursive(file.getAbsolutePath())).a();
            } catch (Exception unused) {
            }
        }
        if (list != null) {
            this.observer.g(list);
        } else {
            this.observer.startWatching();
        }
    }

    public static String getDataColumn(Context context, Uri uri, String str, String[] strArr) {
        Cursor cursor = context.getContentResolver().query(uri, new String[]{"_data"}, str, strArr, null);
        if (cursor == null) return null;
        try {
            if (cursor.moveToFirst()) {
                return cursor.getString(cursor.getColumnIndexOrThrow("_data"));
            }
            return null;
        } finally {
            cursor.close();
        }
    }

    private String getDirectoryParameter(v0 v0Var) {
        return v0Var.n("directory");
    }

    private j0 getFileStat(File file) {
        if (nativeSupported) {
            try {
                return new j0(nativeStat(file.getAbsolutePath()));
            } catch (Exception unused) {
            }
        }
        long jLastModified = file.lastModified();
        if (Build.VERSION.SDK_INT >= 26) {
            try {
                BasicFileAttributes attributes = Files.readAttributes(file.toPath(), (Class<BasicFileAttributes>) n.a(), new LinkOption[0]);
                jLastModified = Math.min(attributes.creationTime().toMillis(), attributes.lastAccessTime().toMillis());
            } catch (IOException unused2) {
            }
        }
        j0 j0Var = new j0();
        j0Var.j("type", file.isDirectory() ? "directory" : "file");
        j0Var.put("size", file.length());
        j0Var.put("ctime", jLastModified);
        j0Var.put("mtime", file.lastModified());
        return j0Var;
    }

    private j0 getFolderStatRecursive(File file) {
        j0 fileStat = getFileStat(file);
        fileStat.j("name", file.getName());
        if (file.isDirectory()) {
            File[] fileArrListFiles = file.listFiles();
            g0 g0Var = new g0();
            if (fileArrListFiles != null) {
                for (File file2 : fileArrListFiles) {
                    if (!file2.getName().startsWith(".")) {
                        g0Var.put(getFolderStatRecursive(file2));
                    }
                }
            }
            fileStat.put("children", g0Var);
        }
        return fileStat;
    }

    private Long getLong(JSONObject jSONObject, String str, Long l10) {
        Object objOpt = jSONObject.opt(str);
        if (objOpt != null) {
            if (objOpt instanceof Long) {
                return (Long) objOpt;
            }
            if (objOpt instanceof Double) {
                return (Long) objOpt;
            }
            if (objOpt instanceof Float) {
                return Long.valueOf(((Float) objOpt).longValue());
            }
            if (objOpt instanceof Integer) {
                return Long.valueOf(((Integer) objOpt).longValue());
            }
        }
        return l10;
    }

    public static String getPath(Context context, Uri uri, AtomicBoolean atomicBoolean) {
        Uri uri2 = null;
        if (DocumentsContract.isDocumentUri(context, uri)) {
            if (DOCUMENTS_AUTHORITY.equals(uri.getAuthority())) {
                String[] strArrSplit = DocumentsContract.getDocumentId(uri).split(":");
                String str = strArrSplit[0];
                String str2 = strArrSplit.length == 2 ? strArrSplit[1] : "";
                if (str2.isEmpty()) {
                    atomicBoolean.set(true);
                }
                if ("primary".equalsIgnoreCase(str)) {
                    return new File(Environment.getExternalStorageDirectory(), str2).getAbsolutePath();
                }
                if ("home".equalsIgnoreCase(str)) {
                    return new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOCUMENTS), str2).getAbsolutePath();
                }
                if (Build.VERSION.SDK_INT >= 30) {
                    Iterator it = ((StorageManager) context.getSystemService(StorageManager.class)).getStorageVolumes().iterator();
                    while (it.hasNext()) {
                        File directory = __NativeAlias_f_2dd7b5.a(it.next()).getDirectory();
                        if (directory.getName().equalsIgnoreCase(str)) {
                            File file = new File(directory, str2);
                            if (file.canRead() && file.exists()) {
                                return file.getAbsolutePath();
                            }
                        }
                    }
                }
                File file2 = new File("/storage/" + str);
                if (file2.canRead() && file2.exists()) {
                    return new File(file2, str2).getAbsolutePath();
                }
                for (File externalStorageDirectory = Environment.getExternalStorageDirectory(); externalStorageDirectory.getParent() != null; externalStorageDirectory = externalStorageDirectory.getParentFile()) {
                    File file3 = new File(externalStorageDirectory.getParent(), str);
                    if (file3.canRead() && file3.exists()) {
                        return new File(file3, str2).getAbsolutePath();
                    }
                }
                String str3 = SD_CARD_PATH;
                if (str3 != null && str.matches("^\\w{4}-\\w{4}$")) {
                    File file4 = new File(str3, str2);
                    if (file4.canRead() && file4.exists()) {
                        return file4.getAbsolutePath();
                    }
                }
                return null;
            }
            if (DOWNLOADS_AUTHORITY.equals(uri.getAuthority())) {
                String documentId = DocumentsContract.getDocumentId(uri);
                return documentId.contains("raw:") ? documentId.substring(documentId.indexOf(File.separator)) : getDataColumn(context, ContentUris.withAppendedId(Uri.parse("content://downloads/public_downloads"), Long.parseLong(documentId)), null, null);
            }
            if (MEDIA_AUTHORITY.equals(uri.getAuthority())) {
                String[] strArrSplit2 = DocumentsContract.getDocumentId(uri).split(":");
                String str4 = strArrSplit2[0];
                if ("image".equals(str4)) {
                    uri2 = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
                } else if ("video".equals(str4)) {
                    uri2 = MediaStore.Video.Media.EXTERNAL_CONTENT_URI;
                } else if ("audio".equals(str4)) {
                    uri2 = MediaStore.Audio.Media.EXTERNAL_CONTENT_URI;
                }
                return getDataColumn(context, uri2, "_id=?", new String[]{strArrSplit2[1]});
            }
        } else {
            if ("content".equalsIgnoreCase(uri.getScheme())) {
                return "com.google.android.apps.photos.content".equals(uri.getAuthority()) ? uri.getLastPathSegment() : getDataColumn(context, uri, null, null);
            }
            if ("file".equalsIgnoreCase(uri.getScheme())) {
                return uri.getPath();
            }
        }
        return null;
    }

    private static String guessSdCardPath() {
        if (new File("/storage/sdcard/").exists()) {
            return "/storage/sdcard/";
        }
        if (new File("/sdcard/").exists()) {
            return "/sdcard/";
        }
        if (new File("/mnt/sdcard/").exists()) {
            return "/mnt/sdcard/";
        }
        if (new File("/storage/sdcard0/").exists()) {
            return "/storage/sdcard0/";
        }
        if (new File("/storage/sdcard1/").exists()) {
            return "/storage/sdcard1/";
        }
        if (new File("/storage/extSdCard/").exists()) {
            return "/storage/extSdCard/";
        }
        return null;
    }

    private boolean hasPerms() {
        if (Build.VERSION.SDK_INT >= 30) {
            return Environment.isExternalStorageManager();
        }
        return isStoragePermissionGranted();
    }

    private boolean isPublicDirectory(String str) {
        return "DOCUMENTS".equals(str) || "EXTERNAL_STORAGE".equals(str) || str == null;
    }

    private boolean isStoragePermissionGranted() {
        return Build.VERSION.SDK_INT >= 30 || getPermissionState(PUBLIC_STORAGE) == r0.GRANTED;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:26:0x0031  */
    public /* synthetic */ void lambda$_startWatch$1(String str, int i10, File file) {
        String str2;
        int i11 = i10 & 4095;
        if (i11 == 1 || i11 == 2) {
            return;
        }
        if (i11 == 4 || i11 == 8) {
            str2 = "modified";
        } else {
            if (i11 == 16 || i11 == 32) {
                return;
            }
            if (i11 == 64) {
                str2 = "deleted";
            } else if (i11 == 128 || i11 == 256) {
                str2 = "created";
            } else if (i11 == 512 || i11 == 1024) {
                str2 = "deleted";
            } else {
                str2 = "";
            }
        }
        String strSubstring = file.getAbsolutePath().substring(str.length());
        l0.b(getLogTag(), str2 + ": " + i10 + " " + strSubstring);
        j0 j0Var = new j0();
        j0Var.j("path", strSubstring);
        notifyListeners("change", j0Var, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$downloadFile$0(v0 v0Var, Integer num, Integer num2) {
        j0 j0Var = new j0();
        j0Var.j(BrowserActivity.EXTRA_URL, v0Var.n(BrowserActivity.EXTRA_URL));
        j0Var.put("bytes", num);
        j0Var.put("contentLength", num2);
        notifyListeners("progress", j0Var);
    }

    private native String nativeListFoldersRecursive(String str);

    private native String nativeStat(String str);

    private native String nativeStatRecursive(String str);

    private native void nativeUtimes(String str, long j10, long j11);

    @d7.d
    private void permissionCallback(v0 v0Var) {
        if (!isStoragePermissionGranted()) {
            l0.b(getLogTag(), "User denied storage permission");
            v0Var.q(PERMISSION_DENIED_ERROR);
        }
        String strJ = v0Var.j();
        strJ.getClass();
        switch (strJ) {
            case "appendFile":
            case "writeFile":
                writeFile(v0Var);
                break;
            case "getUri":
                getUri(v0Var);
                break;
            case "rename":
                rename(v0Var);
                break;
            case "readFile":
                readFile(v0Var);
                break;
            case "copy":
                copy(v0Var);
                break;
            case "stat":
                stat(v0Var);
                break;
            case "mkdir":
                mkdir(v0Var);
                break;
            case "rmdir":
                rmdir(v0Var);
                break;
            case "readdir":
                readdir(v0Var);
                break;
            case "downloadFile":
                downloadFile(v0Var);
                break;
            case "deleteFile":
                deleteFile(v0Var);
                break;
        }
    }

    private void saveFile(v0 v0Var, File file, String str) {
        String strN = v0Var.n("encoding");
        Boolean boolE = v0Var.e("append", Boolean.FALSE);
        boolE.booleanValue();
        Charset charsetG = this.implementation.g(strN);
        if (strN != null && charsetG == null) {
            v0Var.q("Unsupported encoding provided: " + strN);
            return;
        }
        try {
            this.implementation.o(file, str, charsetG, boolE);
            if (isPublicDirectory(getDirectoryParameter(v0Var))) {
                MediaScannerConnection.scanFile(getContext(), new String[]{file.getAbsolutePath()}, null, null);
            }
            l0.b(getLogTag(), "File '" + file.getAbsolutePath() + "' saved!");
            j0 j0Var = new j0();
            j0Var.j("uri", Uri.fromFile(file).toString());
            v0Var.x(j0Var);
        } catch (IOException e10) {
            l0.d(getLogTag(), "Creating file '" + file.getPath() + "' with charset '" + charsetG + "' failed. Error: " + e10.getMessage(), e10);
            v0Var.q("FILE_NOTCREATED");
        }
    }

    @a1
    public void appendFile(v0 v0Var) {
        try {
            v0Var.g().putOpt("append", Boolean.TRUE);
        } catch (JSONException unused) {
        }
        writeFile(v0Var);
    }

    @Override // com.getcapacitor.u0
    @a1
    public void checkPermissions(v0 v0Var) {
        if (!isStoragePermissionGranted()) {
            super.checkPermissions(v0Var);
            return;
        }
        j0 j0Var = new j0();
        j0Var.j(PUBLIC_STORAGE, "granted");
        v0Var.x(j0Var);
    }

    @a1
    public void checkPerms(v0 v0Var) {
        if (hasPerms()) {
            v0Var.w();
        } else {
            v0Var.q("No Permission");
        }
    }

    @a1
    public void choose(v0 v0Var) {
        try {
            Intent intent = new Intent("android.intent.action.OPEN_DOCUMENT_TREE");
            if (Build.VERSION.SDK_INT >= 26) {
                try {
                    Uri uri = Uri.parse("content://com.android.externalstorage.documents/tree/primary%3ADocuments");
                    intent.putExtra("android.provider.extra.INITIAL_URI", DocumentsContract.buildDocumentUriUsingTree(uri, DocumentsContract.getTreeDocumentId(uri)));
                } catch (Exception unused) {
                }
            }
            if (Build.VERSION.SDK_INT >= 23) {
                intent.putExtra("android.provider.extra.PROMPT", "Allow Write Permission");
            }
            intent.putExtra("android.content.extra.SHOW_ADVANCED", true);
            intent.putExtra("android.intent.extra.LOCAL_ONLY", true);
            intent.addFlags(195);
            startActivityForResult(v0Var, intent, "onOpenDocumentTree");
        } catch (Exception e10) {
            v0Var.q("Failed to choose folder: " + e10.getLocalizedMessage());
        }
    }

    @a1
    public void copy(v0 v0Var) {
        _copy(v0Var, Boolean.FALSE);
    }

    @a1
    public void deleteFile(v0 v0Var) {
        String strN = v0Var.n("path");
        String directoryParameter = getDirectoryParameter(v0Var);
        if (isPublicDirectory(directoryParameter) && !isStoragePermissionGranted()) {
            requestAllPermissions(v0Var, "permissionCallback");
            return;
        }
        try {
            if (this.implementation.c(strN, directoryParameter)) {
                v0Var.w();
            } else {
                v0Var.q("Unable to delete file");
            }
        } catch (FileNotFoundException e10) {
            v0Var.q(e10.getMessage());
        }
    }

    @a1
    public void downloadFile(final v0 v0Var) {
        try {
            String strO = v0Var.o("directory", Environment.DIRECTORY_DOWNLOADS);
            if (isPublicDirectory(strO) && !isStoragePermissionGranted()) {
                requestAllPermissions(v0Var, "permissionCallback");
                return;
            }
            j0 j0VarE = this.implementation.e(v0Var, this.bridge, new g7.d.b() { // from class: com.capacitorjs.plugins.filesystem.q
                @Override // g7.d.b
                public final void a(Integer num, Integer num2) {
                    FilesystemPlugin.this.lambda$downloadFile$0(v0Var, num, num2);
                }
            });
            if (isPublicDirectory(strO)) {
                MediaScannerConnection.scanFile(getContext(), new String[]{j0VarE.getString("path")}, null, null);
            }
            v0Var.x(j0VarE);
        } catch (Exception e10) {
            v0Var.r("Error downloading file: " + e10.getLocalizedMessage(), e10);
        }
    }

    @a1
    public void getUri(v0 v0Var) {
        String strN = v0Var.n("path");
        File fileH = this.implementation.h(strN, getDirectoryParameter(v0Var));
        if (fileH != null) {
            j0 j0Var = new j0();
            j0Var.j("uri", Uri.fromFile(fileH).toString());
            v0Var.x(j0Var);
        } else {
            v0Var.q("Unable to access path " + strN);
        }
    }

    @Override // com.getcapacitor.u0
    public void load() {
        this.implementation = new a(getContext());
    }

    @a1
    public void mkdir(v0 v0Var) {
        String strN = v0Var.n("path");
        String directoryParameter = getDirectoryParameter(v0Var);
        Boolean boolE = v0Var.e("recursive", Boolean.FALSE);
        boolE.booleanValue();
        if (isPublicDirectory(directoryParameter) && !isStoragePermissionGranted()) {
            requestAllPermissions(v0Var, "permissionCallback");
            return;
        }
        try {
            if (this.implementation.j(strN, directoryParameter, boolE)) {
                v0Var.w();
            } else {
                v0Var.q("Unable to create directory, unknown reason");
            }
        } catch (y6.b e10) {
            v0Var.q(e10.getMessage());
        }
    }

    @d7.a
    public void onOpenDocumentTree(v0 v0Var, f.a aVar) {
        if (aVar == null) {
            v0Var.q("Failed to choose folder");
            return;
        }
        if (aVar.b() == 0) {
            v0Var.q("canceled");
            return;
        }
        if (aVar.a() == null) {
            v0Var.q("Failed to choose folder");
            return;
        }
        Uri data = aVar.a().getData();
        if (data == null) {
            v0Var.q("Failed to choose folder");
            return;
        }
        Context context = getContext();
        context.getContentResolver().takePersistableUriPermission(data, 3);
        Uri uriBuildDocumentUriUsingTree = DocumentsContract.buildDocumentUriUsingTree(data, DocumentsContract.getTreeDocumentId(data));
        try {
            AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            String path = getPath(context, uriBuildDocumentUriUsingTree, atomicBoolean);
            if (path == null) {
                v0Var.q("This path cannot be resolved: " + uriBuildDocumentUriUsingTree.toString());
                return;
            }
            j0 j0Var = new j0();
            j0Var.put("uri", uriBuildDocumentUriUsingTree);
            j0Var.j("path", path);
            j0Var.put("isRoot", atomicBoolean.get());
            v0Var.x(j0Var);
        } catch (Exception e10) {
            v0Var.q("Failed to convert path: " + uriBuildDocumentUriUsingTree.toString());
            e10.printStackTrace();
        }
    }

    @a1
    public void open(v0 v0Var) {
        String strN = v0Var.n("path");
        String directoryParameter = getDirectoryParameter(v0Var);
        File fileH = this.implementation.h(strN, directoryParameter);
        if (isPublicDirectory(directoryParameter) && !isStoragePermissionGranted()) {
            requestAllPermissions(v0Var, "permissionCallback");
            return;
        }
        try {
            Context context = getContext();
            Uri uriH = FileProvider.h(context, context.getApplicationContext().getPackageName() + ".fileprovider", fileH);
            String str_getMimeType = _getMimeType(Uri.fromFile(fileH));
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setDataAndType(uriH, str_getMimeType);
            intent.addFlags(3);
            Intent intent2 = new Intent("android.intent.action.EDIT");
            intent2.setDataAndType(uriH, str_getMimeType);
            intent2.addFlags(3);
            Intent intent3 = new Intent("android.intent.action.SEND");
            intent3.setDataAndType(uriH, str_getMimeType);
            intent3.putExtra("android.intent.extra.STREAM", uriH);
            Intent intentCreateChooser = Intent.createChooser(intent, "");
            intentCreateChooser.putExtra("android.intent.extra.INITIAL_INTENTS", new Intent[]{intent2, intent3});
            getActivity().startActivity(intentCreateChooser);
            v0Var.w();
        } catch (Exception e10) {
            v0Var.q("Failed to open file: " + e10.getLocalizedMessage());
        }
    }

    @a1
    public void readFile(v0 v0Var) {
        String strN = v0Var.n("path");
        String directoryParameter = getDirectoryParameter(v0Var);
        String strN2 = v0Var.n("encoding");
        Charset charsetG = this.implementation.g(strN2);
        if (strN2 != null && charsetG == null) {
            v0Var.q("Unsupported encoding provided: " + strN2);
            return;
        }
        if (isPublicDirectory(directoryParameter) && !isStoragePermissionGranted()) {
            requestAllPermissions(v0Var, "permissionCallback");
            return;
        }
        try {
            String strK = this.implementation.k(strN, directoryParameter, charsetG);
            j0 j0Var = new j0();
            j0Var.putOpt("data", strK);
            v0Var.x(j0Var);
        } catch (FileNotFoundException e10) {
            v0Var.r("File does not exist", e10);
        } catch (IOException e11) {
            v0Var.r("Unable to read file", e11);
        } catch (JSONException e12) {
            v0Var.r("Unable to return value for reading file", e12);
        }
    }

    @a1
    public void readdir(v0 v0Var) {
        String strN = v0Var.n("path");
        String directoryParameter = getDirectoryParameter(v0Var);
        if (isPublicDirectory(directoryParameter) && !isStoragePermissionGranted()) {
            requestAllPermissions(v0Var, "permissionCallback");
            return;
        }
        try {
            File[] fileArrN = this.implementation.n(strN, directoryParameter);
            g0 g0Var = new g0();
            if (fileArrN == null) {
                v0Var.q("Unable to read directory");
                return;
            }
            for (File file : fileArrN) {
                j0 fileStat = getFileStat(file);
                fileStat.j("name", file.getName());
                fileStat.j("uri", Uri.fromFile(file).toString());
                g0Var.put(fileStat);
            }
            j0 j0Var = new j0();
            j0Var.put("files", g0Var);
            v0Var.x(j0Var);
        } catch (y6.c e10) {
            v0Var.q(e10.getMessage());
        }
    }

    @a1
    public void rename(v0 v0Var) {
        _copy(v0Var, Boolean.TRUE);
    }

    @Override // com.getcapacitor.u0
    @a1
    public void requestPermissions(v0 v0Var) {
        if (!isStoragePermissionGranted()) {
            requestPermissionForAlias(PUBLIC_STORAGE, v0Var, "permissionCallback");
            return;
        }
        j0 j0Var = new j0();
        j0Var.j(PUBLIC_STORAGE, "granted");
        v0Var.x(j0Var);
    }

    @a1
    public void requestPerms(v0 v0Var) {
        if (hasPerms()) {
            v0Var.w();
        } else {
            requestAllPermissions(v0Var, "requestPerms2");
        }
    }

    @d7.d
    public void requestPerms2(v0 v0Var) {
        if (Build.VERSION.SDK_INT < 30 || Environment.isExternalStorageManager()) {
            v0Var.w();
            return;
        }
        try {
            startActivityForResult(v0Var, new Intent("android.settings.MANAGE_APP_ALL_FILES_ACCESS_PERMISSION", Uri.parse("package:" + getContext().getPackageName())), "requestPerms3");
        } catch (Exception unused) {
            Intent intent = new Intent();
            intent.setAction("android.settings.MANAGE_ALL_FILES_ACCESS_PERMISSION");
            startActivityForResult(v0Var, intent, "requestPerms3");
        }
    }

    @d7.a
    public void requestPerms3(v0 v0Var, f.a aVar) {
        if (Build.VERSION.SDK_INT < 30) {
            v0Var.w();
        } else if (Environment.isExternalStorageManager()) {
            v0Var.w();
        } else {
            v0Var.q("Permission Denied.");
        }
    }

    @a1
    public void rmdir(v0 v0Var) {
        String strN = v0Var.n("path");
        String directoryParameter = getDirectoryParameter(v0Var);
        Boolean boolE = v0Var.e("recursive", Boolean.FALSE);
        File fileH = this.implementation.h(strN, directoryParameter);
        if (isPublicDirectory(directoryParameter) && !isStoragePermissionGranted()) {
            requestAllPermissions(v0Var, "permissionCallback");
            return;
        }
        if (!fileH.exists()) {
            v0Var.q("Directory does not exist");
            return;
        }
        if (fileH.isDirectory() && fileH.listFiles().length != 0 && !boolE.booleanValue()) {
            v0Var.q("Directory is not empty");
            return;
        }
        try {
            this.implementation.d(fileH);
            v0Var.w();
        } catch (IOException unused) {
            v0Var.q("Unable to delete directory, unknown reason");
        }
    }

    @a1
    public void setTimes(v0 v0Var) {
        String strN = v0Var.n("path");
        String directoryParameter = getDirectoryParameter(v0Var);
        Long l10 = getLong(v0Var.g(), "ctime", null);
        Long l11 = getLong(v0Var.g(), "mtime", null);
        File fileH = this.implementation.h(strN, directoryParameter);
        if (isPublicDirectory(directoryParameter) && !isStoragePermissionGranted()) {
            requestAllPermissions(v0Var, "permissionCallback");
            return;
        }
        if (!fileH.exists()) {
            v0Var.q("File does not exist");
            return;
        }
        if (nativeSupported) {
            try {
                nativeUtimes(fileH.getAbsolutePath(), l10 == null ? 0L : l10.longValue(), l11 != null ? l11.longValue() : 0L);
                v0Var.w();
                return;
            } catch (Exception unused) {
            }
        }
        if (Build.VERSION.SDK_INT >= 26) {
            try {
                j.a(Files.getFileAttributeView(fileH.toPath(), h.a(), new LinkOption[0])).setTimes(l11 == null ? null : FileTime.from(l11.longValue(), TimeUnit.MILLISECONDS), null, l10 == null ? null : FileTime.from(l10.longValue(), TimeUnit.MILLISECONDS));
            } catch (IOException e10) {
                Log.d("TAG", "ERROR", e10);
            }
        } else if (l11 != null) {
            fileH.setLastModified(l11.longValue());
        }
        v0Var.w();
    }

    @a1
    public void startWatch(v0 v0Var) {
        s sVar = this.observer;
        if (sVar != null) {
            sVar.stopWatching();
        }
        String strN = v0Var.n("path");
        String directoryParameter = getDirectoryParameter(v0Var);
        File fileH = this.implementation.h("", directoryParameter);
        File fileH2 = this.implementation.h(strN, directoryParameter);
        if (isPublicDirectory(directoryParameter) && !isStoragePermissionGranted()) {
            requestAllPermissions(v0Var, "startWatch");
        } else if (!fileH2.exists()) {
            v0Var.q("File does not exist");
        } else {
            _startWatch(fileH2, fileH, null);
            v0Var.w();
        }
    }

    @a1
    public void stat(v0 v0Var) {
        String strN = v0Var.n("path");
        String directoryParameter = getDirectoryParameter(v0Var);
        File fileH = this.implementation.h(strN, directoryParameter);
        if (isPublicDirectory(directoryParameter) && !isStoragePermissionGranted()) {
            requestAllPermissions(v0Var, "permissionCallback");
        } else if (fileH.exists()) {
            v0Var.x(getFileStat(fileH));
        } else {
            v0Var.q("File does not exist");
        }
    }

    @a1
    public void stopWatch(v0 v0Var) {
        s sVar = this.observer;
        if (sVar != null) {
            sVar.stopWatching();
        }
        removeAllListeners(v0Var);
        v0Var.w();
    }

    @a1
    public void watchAndStatAll(v0 v0Var) {
        String strN = v0Var.n("path");
        String directoryParameter = getDirectoryParameter(v0Var);
        File fileH = this.implementation.h(strN, directoryParameter);
        File fileH2 = this.implementation.h("", directoryParameter);
        if (fileH == null || !fileH.exists()) {
            v0Var.q("Directory does not exist");
            return;
        }
        if (nativeSupported) {
            try {
                String absolutePath = fileH.getAbsolutePath();
                g0 g0Var = new g0(nativeStatRecursive(absolutePath));
                ArrayList arrayList = new ArrayList();
                arrayList.add(absolutePath);
                for (Object obj : g0Var.a()) {
                    if (obj instanceof JSONObject) {
                        JSONObject jSONObject = (JSONObject) obj;
                        String string = jSONObject.getString("name");
                        jSONObject.put("name", string.substring(absolutePath.length() + 1));
                        if (jSONObject.getString("type").equals("directory")) {
                            arrayList.add(string);
                        }
                    }
                }
                j0 j0Var = new j0();
                j0Var.put("children", g0Var);
                l0.a("Discovered " + g0Var.length() + " items from the file system.");
                l0.a("Watching " + arrayList.size() + " directories.");
                _startWatch(fileH, fileH2, arrayList);
                v0Var.x(j0Var);
                return;
            } catch (Exception unused) {
            }
        }
        _startWatch(fileH, fileH2, null);
        v0Var.x(getFolderStatRecursive(fileH));
    }

    @a1
    public void writeFile(v0 v0Var) {
        String strN = v0Var.n("path");
        String strN2 = v0Var.n("data");
        Boolean boolE = v0Var.e("recursive", Boolean.FALSE);
        if (strN == null) {
            l0.d(getLogTag(), "No path or filename retrieved from call", null);
            v0Var.q("NO_PATH");
            return;
        }
        if (strN2 == null) {
            l0.d(getLogTag(), "No data retrieved from call", null);
            v0Var.q("NO_DATA");
            return;
        }
        String directoryParameter = getDirectoryParameter(v0Var);
        if (directoryParameter == null) {
            File fileH = this.implementation.h(strN, null);
            if (fileH == null) {
                v0Var.q("File scheme not supported");
                return;
            }
            if (fileH.getParentFile() == null || fileH.getParentFile().exists() || (boolE.booleanValue() && fileH.getParentFile().mkdirs())) {
                saveFile(v0Var, fileH, strN2);
                return;
            } else {
                v0Var.q("Parent folder doesn't exist");
                return;
            }
        }
        if (isPublicDirectory(directoryParameter) && !isStoragePermissionGranted()) {
            requestAllPermissions(v0Var, "permissionCallback");
            return;
        }
        File fileF = this.implementation.f(directoryParameter);
        if (fileF == null) {
            l0.d(getLogTag(), "Directory ID '" + directoryParameter + "' is not supported by plugin", null);
            v0Var.q("INVALID_DIR");
            return;
        }
        if (fileF.exists() || fileF.mkdirs()) {
            File file = new File(fileF, strN);
            if (file.getParentFile().exists() || (boolE.booleanValue() && file.getParentFile().mkdirs())) {
                saveFile(v0Var, file, strN2);
                return;
            } else {
                v0Var.q("Parent folder doesn't exist");
                return;
            }
        }
        l0.d(getLogTag(), "Not able to create '" + directoryParameter + "'!", null);
        v0Var.q("NOT_CREATED_DIR");
    }
}
