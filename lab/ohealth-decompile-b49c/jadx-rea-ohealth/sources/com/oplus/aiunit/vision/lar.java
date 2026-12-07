package com.oplus.aiunit.vision;

import androidx.annotation.Nullable;
import com.cloud.sdk.cloudstorage.http.FileSyncModel;
import com.google.android.gms.common.api.Status;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;

/* loaded from: classes3.dex */
public final class lar implements Runnable {
    public static final l2b k = new l2b("RevokeAccessOperation", new String[0]);
    public final String i;
    public final j7l j = new j7l(null);

    public lar(String str) {
        this.i = ise.f(str);
    }

    public static hbe<Status> a(@Nullable String str) {
        if (str == null) {
            return lbe.a(new Status(4), null);
        }
        lar larVar = new lar(str);
        new Thread(larVar).start();
        return larVar.j;
    }

    @Override // java.lang.Runnable
    public final void run() throws IOException {
        Status status = Status.RESULT_INTERNAL_ERROR;
        try {
            String strValueOf = String.valueOf(this.i);
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(strValueOf.length() != 0 ? "https://accounts.google.com/o/oauth2/revoke?token=".concat(strValueOf) : new String("https://accounts.google.com/o/oauth2/revoke?token=")).openConnection();
            httpURLConnection.setRequestProperty(FileSyncModel.ContentTypeHeader, "application/x-www-form-urlencoded");
            int responseCode = httpURLConnection.getResponseCode();
            if (responseCode == 200) {
                status = Status.RESULT_SUCCESS;
            } else {
                k.b("Unable to revoke access!", new Object[0]);
            }
            l2b l2bVar = k;
            StringBuilder sb = new StringBuilder(26);
            sb.append("Response Code: ");
            sb.append(responseCode);
            l2bVar.a(sb.toString(), new Object[0]);
        } catch (IOException e) {
            l2b l2bVar2 = k;
            String strValueOf2 = String.valueOf(e.toString());
            l2bVar2.b(strValueOf2.length() != 0 ? "IOException when revoking access: ".concat(strValueOf2) : new String("IOException when revoking access: "), new Object[0]);
        } catch (Exception e2) {
            l2b l2bVar3 = k;
            String strValueOf3 = String.valueOf(e2.toString());
            l2bVar3.b(strValueOf3.length() != 0 ? "Exception when revoking access: ".concat(strValueOf3) : new String("Exception when revoking access: "), new Object[0]);
        }
        this.j.setResult(status);
    }
}
