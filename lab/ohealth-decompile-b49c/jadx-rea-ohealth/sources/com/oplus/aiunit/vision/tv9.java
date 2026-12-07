package com.oplus.aiunit.vision;

import android.os.RemoteException;
import com.heytap.health.adaptersdk.IResult;

/* loaded from: classes8.dex */
public class tv9 {
    public static void a(IResult iResult, boolean z, int i, String str) {
        if (iResult != null) {
            try {
                iResult.onResult(z, i, str);
            } catch (RemoteException e) {
                r6p.b("IResultCall", "callIResult: ex " + e);
            }
        }
    }
}
