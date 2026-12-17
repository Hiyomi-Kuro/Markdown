package com.capacitorjs.plugins.splashscreen;

import android.R;
import android.widget.ImageView;
import com.getcapacitor.a1;
import com.getcapacitor.l0;
import com.getcapacitor.u0;
import com.getcapacitor.v0;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
@d7.b(name = "SplashScreen")
public class SplashScreenPlugin extends u0 {
    private q config;
    private n splashScreen;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class a implements b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ v0 f7480a;

        a(v0 v0Var) {
            this.f7480a = v0Var;
        }

        @Override // com.capacitorjs.plugins.splashscreen.b
        public void a() {
            this.f7480a.w();
        }
    }

    private r getSettings(v0 v0Var) {
        r rVar = new r();
        if (v0Var.h("showDuration") != null) {
            rVar.h(v0Var.h("showDuration"));
        }
        if (v0Var.h("fadeInDuration") != null) {
            rVar.f(v0Var.h("fadeInDuration"));
        }
        if (v0Var.h("fadeOutDuration") != null) {
            rVar.g(v0Var.h("fadeOutDuration"));
        }
        if (v0Var.d("autoHide") != null) {
            rVar.e(v0Var.d("autoHide").booleanValue());
        }
        return rVar;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private q getSplashScreenConfig() {
        ImageView.ScaleType scaleTypeValueOf;
        q qVar = new q();
        String strD = getConfig().d("backgroundColor");
        if (strD != null) {
            try {
                qVar.o(Integer.valueOf(h7.g.a(strD)));
            } catch (IllegalArgumentException unused) {
                l0.a("Background color not applied");
            }
        }
        qVar.t(Integer.valueOf(getConfig().c("launchShowDuration", qVar.d().intValue())));
        qVar.s(Integer.valueOf(getConfig().c("launchFadeOutDuration", qVar.c().intValue())));
        qVar.r(getConfig().a("launchAutoHide", qVar.l()));
        if (getConfig().d("androidSplashResourceName") != null) {
            qVar.v(getConfig().d("androidSplashResourceName"));
        }
        qVar.q(getConfig().a("splashImmersive", qVar.k()));
        qVar.p(getConfig().a("splashFullScreen", qVar.j()));
        String strD2 = getConfig().d("androidSpinnerStyle");
        if (strD2 != null) {
            String lowerCase = strD2.toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            byte b10 = -1;
            switch (lowerCase.hashCode()) {
                case -1971382379:
                    if (lowerCase.equals("largeinverse")) {
                        b10 = 0;
                    }
                    break;
                case 102742843:
                    if (lowerCase.equals("large")) {
                        b10 = 1;
                    }
                    break;
                case 109548807:
                    if (lowerCase.equals("small")) {
                        b10 = 2;
                    }
                    break;
                case 1051779145:
                    if (lowerCase.equals("smallinverse")) {
                        b10 = 3;
                    }
                    break;
                case 1387629604:
                    if (lowerCase.equals("horizontal")) {
                        b10 = 4;
                    }
                    break;
                case 1959910192:
                    if (lowerCase.equals("inverse")) {
                        b10 = 5;
                    }
                    break;
            }
            int i10 = R.attr.progressBarStyleLarge;
            switch (b10) {
                case 0:
                    i10 = R.attr.progressBarStyleLargeInverse;
                    break;
                case 2:
                    i10 = R.attr.progressBarStyleSmall;
                    break;
                case 3:
                    i10 = R.attr.progressBarStyleSmallInverse;
                    break;
                case 4:
                    i10 = R.attr.progressBarStyleHorizontal;
                    break;
                case 5:
                    i10 = R.attr.progressBarStyleInverse;
                    break;
            }
            qVar.z(Integer.valueOf(i10));
        }
        String strD3 = getConfig().d("spinnerColor");
        if (strD3 != null) {
            try {
                qVar.y(Integer.valueOf(h7.g.a(strD3)));
            } catch (IllegalArgumentException unused2) {
                l0.a("Spinner color not applied");
            }
        }
        String strD4 = getConfig().d("androidScaleType");
        if (strD4 != null) {
            try {
                scaleTypeValueOf = ImageView.ScaleType.valueOf(strD4);
            } catch (IllegalArgumentException unused3) {
                scaleTypeValueOf = ImageView.ScaleType.FIT_XY;
            }
            qVar.w(scaleTypeValueOf);
        }
        qVar.x(getConfig().a("showSpinner", qVar.m()));
        qVar.A(getConfig().a("useDialog", qVar.n()));
        if (getConfig().d("layoutName") != null) {
            qVar.u(getConfig().d("layoutName"));
        }
        return qVar;
    }

    @Override // com.getcapacitor.u0
    protected void handleOnDestroy() {
        this.splashScreen.M();
    }

    @Override // com.getcapacitor.u0
    protected void handleOnPause() {
        this.splashScreen.N();
    }

    @a1
    public void hide(v0 v0Var) {
        if (this.config.n()) {
            this.splashScreen.x(getActivity());
        } else {
            this.splashScreen.w(getSettings(v0Var));
        }
        v0Var.w();
    }

    @Override // com.getcapacitor.u0
    public void load() {
        this.config = getSplashScreenConfig();
        this.splashScreen = new n(getContext(), this.config);
        if (this.bridge.O() || this.bridge.p().g() == null || this.config.l()) {
            this.splashScreen.R(getActivity());
        }
    }

    @a1
    public void show(v0 v0Var) {
        this.splashScreen.O(getActivity(), getSettings(v0Var), new a(v0Var));
    }
}
