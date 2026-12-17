package xd;

import android.R;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.view.KeyEvent;
import android.widget.EditText;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f23278a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private AlertDialog f23279b;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class a implements DialogInterface.OnClickListener {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ j f23280p;

        a(j jVar) {
            this.f23280p = jVar;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i10) {
            this.f23280p.a(true, null);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class b implements DialogInterface.OnCancelListener {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ j f23282p;

        b(j jVar) {
            this.f23282p = jVar;
        }

        @Override // android.content.DialogInterface.OnCancelListener
        public void onCancel(DialogInterface dialogInterface) {
            this.f23282p.a(false, null);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class c implements DialogInterface.OnKeyListener {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ j f23284p;

        c(j jVar) {
            this.f23284p = jVar;
        }

        @Override // android.content.DialogInterface.OnKeyListener
        public boolean onKey(DialogInterface dialogInterface, int i10, KeyEvent keyEvent) {
            if (i10 != 4) {
                return true;
            }
            this.f23284p.a(true, null);
            return false;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class d implements DialogInterface.OnClickListener {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ j f23286p;

        d(j jVar) {
            this.f23286p = jVar;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i10) {
            this.f23286p.a(true, null);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class e implements DialogInterface.OnClickListener {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ j f23288p;

        e(j jVar) {
            this.f23288p = jVar;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i10) {
            this.f23288p.a(false, null);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class f implements DialogInterface.OnCancelListener {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ j f23290p;

        f(j jVar) {
            this.f23290p = jVar;
        }

        @Override // android.content.DialogInterface.OnCancelListener
        public void onCancel(DialogInterface dialogInterface) {
            this.f23290p.a(false, null);
        }
    }

    /* JADX INFO: renamed from: xd.g$g, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class DialogInterfaceOnKeyListenerC0401g implements DialogInterface.OnKeyListener {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ j f23292p;

        DialogInterfaceOnKeyListenerC0401g(j jVar) {
            this.f23292p = jVar;
        }

        @Override // android.content.DialogInterface.OnKeyListener
        public boolean onKey(DialogInterface dialogInterface, int i10, KeyEvent keyEvent) {
            if (i10 != 4) {
                return true;
            }
            this.f23292p.a(false, null);
            return false;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class h implements DialogInterface.OnClickListener {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ EditText f23294p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ j f23295q;

        h(EditText editText, j jVar) {
            this.f23294p = editText;
            this.f23295q = jVar;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i10) {
            this.f23295q.a(true, this.f23294p.getText().toString());
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class i implements DialogInterface.OnClickListener {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ j f23297p;

        i(j jVar) {
            this.f23297p = jVar;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i10) {
            this.f23297p.a(false, null);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public interface j {
        void a(boolean z10, String str);
    }

    public g(Context context) {
        this.f23278a = context;
    }

    public void a() {
        AlertDialog alertDialog = this.f23279b;
        if (alertDialog != null) {
            alertDialog.cancel();
        }
    }

    public void b(String str, j jVar) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this.f23278a);
        builder.setMessage(str);
        builder.setTitle("Alert");
        builder.setCancelable(true);
        builder.setPositiveButton(R.string.ok, new a(jVar));
        builder.setOnCancelListener(new b(jVar));
        builder.setOnKeyListener(new c(jVar));
        this.f23279b = builder.show();
    }

    public void c(String str, j jVar) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this.f23278a);
        builder.setMessage(str);
        builder.setTitle("Confirm");
        builder.setCancelable(true);
        builder.setPositiveButton(R.string.ok, new d(jVar));
        builder.setNegativeButton(R.string.cancel, new e(jVar));
        builder.setOnCancelListener(new f(jVar));
        builder.setOnKeyListener(new DialogInterfaceOnKeyListenerC0401g(jVar));
        this.f23279b = builder.show();
    }

    public void d(String str, String str2, j jVar) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this.f23278a);
        builder.setMessage(str);
        EditText editText = new EditText(this.f23278a);
        if (str2 != null) {
            editText.setText(str2);
        }
        builder.setView(editText);
        builder.setCancelable(false);
        builder.setPositiveButton(R.string.ok, new h(editText, jVar));
        builder.setNegativeButton(R.string.cancel, new i(jVar));
        this.f23279b = builder.show();
    }
}
