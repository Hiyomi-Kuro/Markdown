package x6;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.util.Base64;
import androidx.core.content.FileProvider;
import com.getcapacitor.l0;
import java.io.File;
import java.io.FileOutputStream;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f23118a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ClipboardManager f23119b;

    public a(Context context) {
        this.f23118a = context;
        this.f23119b = (ClipboardManager) context.getSystemService("clipboard");
    }

    public b a() {
        ClipboardManager clipboardManager = this.f23119b;
        CharSequence string = null;
        if (clipboardManager == null) {
            return null;
        }
        String str = "text/plain";
        if (clipboardManager.hasPrimaryClip()) {
            if (this.f23119b.getPrimaryClipDescription().hasMimeType("text/plain")) {
                l0.b("Clipboard", "Got plaintxt");
                string = this.f23119b.getPrimaryClip().getItemAt(0).getText();
            } else {
                l0.b("Clipboard", "Not plaintext!");
                string = this.f23119b.getPrimaryClip().getItemAt(0).coerceToText(this.f23118a).toString();
            }
        }
        b bVar = new b();
        if (string != null) {
            bVar.d(string.toString());
        }
        if (string != null && string.toString().startsWith("data:")) {
            str = string.toString().split(";")[0].split(":")[1];
        }
        bVar.c(str);
        return bVar;
    }

    public c b(String str, String str2, boolean z10) {
        ClipData clipDataNewUri;
        ClipboardManager clipboardManager;
        if (z10) {
            try {
                String strSubstring = str2.substring(str2.indexOf(":") + 1, str2.indexOf(";"));
                String strSubstring2 = strSubstring.substring(strSubstring.indexOf("/") + 1);
                byte[] bArrDecode = Base64.decode(str2.substring(str2.indexOf(",") + 1), 0);
                File fileCreateTempFile = File.createTempFile("temp", "." + strSubstring2, this.f23118a.getCacheDir());
                FileOutputStream fileOutputStream = new FileOutputStream(fileCreateTempFile);
                fileOutputStream.write(bArrDecode);
                fileOutputStream.close();
                clipDataNewUri = ClipData.newUri(this.f23118a.getContentResolver(), str, FileProvider.h(this.f23118a, this.f23118a.getPackageName() + ".fileprovider", fileCreateTempFile));
            } catch (Exception unused) {
                return new c(false, "Writing to the clipboard failed");
            }
        } else {
            clipDataNewUri = ClipData.newPlainText(str, str2);
        }
        if (clipDataNewUri == null || (clipboardManager = this.f23119b) == null) {
            return this.f23119b == null ? new c(false, "Problem getting a reference to the system clipboard") : new c(false, "Problem formatting data");
        }
        try {
            clipboardManager.setPrimaryClip(clipDataNewUri);
            return new c(true);
        } catch (Exception e10) {
            l0.e("Clipboard", e10);
            return new c(false, "Writing to the clipboard failed");
        }
    }
}
