package j6;

import java.lang.reflect.InvocationHandler;
import org.chromium.support_lib_boundary.WebMessageBoundaryInterface;
import org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class t implements WebMessageBoundaryInterface {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String[] f12863a = {"WEB_MESSAGE_GET_MESSAGE_PAYLOAD"};

    private static i6.d[] a(InvocationHandler[] invocationHandlerArr) {
        i6.d[] dVarArr = new i6.d[invocationHandlerArr.length];
        for (int i10 = 0; i10 < invocationHandlerArr.length; i10++) {
            dVarArr[i10] = new v(invocationHandlerArr[i10]);
        }
        return dVarArr;
    }

    public static i6.c b(WebMessageBoundaryInterface webMessageBoundaryInterface) {
        i6.d[] dVarArrA = a(webMessageBoundaryInterface.getPorts());
        if (!w.C.d()) {
            return new i6.c(webMessageBoundaryInterface.getData(), dVarArrA);
        }
        WebMessagePayloadBoundaryInterface webMessagePayloadBoundaryInterface = (WebMessagePayloadBoundaryInterface) zd.a.a(WebMessagePayloadBoundaryInterface.class, webMessageBoundaryInterface.getMessagePayload());
        int type = webMessagePayloadBoundaryInterface.getType();
        if (type == 0) {
            return new i6.c(webMessagePayloadBoundaryInterface.getAsString(), dVarArrA);
        }
        if (type != 1) {
            return null;
        }
        return new i6.c(webMessagePayloadBoundaryInterface.getAsArrayBuffer(), dVarArrA);
    }
}
