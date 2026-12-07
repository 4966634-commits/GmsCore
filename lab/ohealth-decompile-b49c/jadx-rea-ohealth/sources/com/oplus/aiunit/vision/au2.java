package com.oplus.aiunit.vision;

import android.content.Context;
import android.text.TextUtils;
import com.heytap.health.wallet.model.response.PayCardInfo;
import java.lang.ref.WeakReference;
import java.util.List;

/* loaded from: classes10.dex */
public class au2 {
    public static du2 a(Context context, String str, PayCardInfo payCardInfo, List<PayCardInfo> list) {
        if (TextUtils.equals(String.valueOf(3), str)) {
            return new gh6(new WeakReference(context), payCardInfo);
        }
        return null;
    }

    public static ou2 b(Context context, String str, List<PayCardInfo> list) {
        if (TextUtils.equals(String.valueOf(3), str)) {
            return new jh6(new WeakReference(context));
        }
        return null;
    }
}
