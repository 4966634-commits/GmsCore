package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.companion.odsa.log.OdsaLog;
import com.google.android.libraries.wear.companion.odsa.rest.ericsson.model.ResponseBase;
import com.oplus.aiunit.vision.bl8;
import com.oplus.aiunit.vision.l22;
import com.oplus.aiunit.vision.y22;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.List;
import okhttp3.Headers;
import okhttp3.Interceptor;
import okhttp3.Response;

/* loaded from: classes3.dex */
public class zzfjk implements Interceptor {
    private static final Charset zza = Charset.forName("UTF-8");
    private zzfjj zzb;

    public zzfjk(zzfjj zzfjjVar) {
        this.zzb = zzfjjVar;
    }

    private List<ResponseBase> zza(Response response, l22 l22Var) {
        Headers headers = response.headers();
        if (l22Var.getSize() > 0) {
            try {
                return "gzip".equalsIgnoreCase(headers.get("Content-Encoding")) ? zzb(l22Var) : zzc(l22Var);
            } catch (Exception unused) {
                OdsaLog.d("The Exception occurred in the process of checking the response");
            }
        }
        return new ArrayList();
    }

    private List<ResponseBase> zzb(l22 l22Var) throws Throwable {
        bl8 bl8Var;
        try {
            bl8Var = new bl8(l22Var.clone());
            try {
                l22 l22Var2 = new l22();
                l22Var2.R(bl8Var);
                List<ResponseBase> list = (List) new zzjal().zzi(l22Var2.x(zza), zzjgu.zzc(new zzjgu<List<ResponseBase>>() { // from class: com.google.android.gms.internal.wear_companion.zzfjk.1
                }.zzb()));
                bl8Var.close();
                return list;
            } catch (Throwable th) {
                th = th;
                if (bl8Var != null) {
                    bl8Var.close();
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            bl8Var = null;
        }
    }

    private List<ResponseBase> zzc(l22 l22Var) {
        return (List) new zzjal().zzi(l22Var.clone().x(zza), zzjgu.zzc(new zzjgu<List<ResponseBase>>() { // from class: com.google.android.gms.internal.wear_companion.zzfjk.2
        }.zzb()));
    }

    @Override // okhttp3.Interceptor
    public Response intercept(Interceptor.Chain chain) throws IOException {
        Response responseProceed = chain.proceed(chain.request());
        y22 bodySource = responseProceed.body().getBodySource();
        bodySource.request(Long.MAX_VALUE);
        l22 bufferField = bodySource.getBufferField();
        if (this.zzb instanceof zzfjp) {
            List<ResponseBase> listZza = zza(responseProceed, bufferField);
            if (listZza.size() != 0) {
                int i = 0;
                for (int i2 = 0; i2 < listZza.size(); i2++) {
                    if (listZza.get(i2).getResponseCode() == 1000) {
                        i++;
                    }
                }
                if (i == listZza.size()) {
                    this.zzb.zzb();
                    return responseProceed;
                }
            }
        } else if (responseProceed.isSuccessful() && bufferField.getSize() > 0) {
            this.zzb.zzb();
        }
        return responseProceed;
    }
}
