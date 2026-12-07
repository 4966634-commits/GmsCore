package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.telephony.SmsManager;
import android.text.TextUtils;
import androidx.core.os.BuildCompat;
import androidx.media3.common.C;
import com.heytap.health.telecom.PhoneSmsSendCallBackReceiver;
import java.util.ArrayList;

/* loaded from: classes11.dex */
public class vfe {
    @SuppressLint({"NewApi"})
    public static boolean a(Context context, int i, String str, String str2, String str3) {
        f2b.o("TelHealth.PhoneSmsSendUtils", "sendSms subId = " + i);
        if (mxl.e() && i > 0) {
            SmsManager smsManagerForSubscriptionId = SmsManager.getSmsManagerForSubscriptionId(i);
            ArrayList<String> arrayListDivideMessage = smsManagerForSubscriptionId.divideMessage(str2);
            int size = arrayListDivideMessage.size();
            ArrayList<PendingIntent> arrayList = new ArrayList<>(size);
            int i2 = 0;
            while (true) {
                int i3 = 1;
                if (i2 < size) {
                    Intent intent = new Intent("com.heytap.health.telecom.MESSAGE_SENT", null, context, PhoneSmsSendCallBackReceiver.class);
                    if (i2 == size - 1) {
                        intent.putExtra("SendNextMsg", true);
                    } else {
                        i3 = 0;
                    }
                    arrayList.add(PendingIntent.getBroadcast(context, i3, intent, BuildCompat.isAtLeastS() ? 167772160 : C.BUFFER_FLAG_FIRST_SAMPLE));
                    i2++;
                } else {
                    try {
                        break;
                    } catch (Exception e) {
                        f2b.w("TelHealth.PhoneSmsSendUtils", "sendSms Exception", e);
                    }
                }
            }
            f2b.o("TelHealth.PhoneSmsSendUtils", "sendSms 2");
            smsManagerForSubscriptionId.sendMultipartTextMessage(str, TextUtils.isEmpty(str3) ? null : str3, arrayListDivideMessage, arrayList, null);
            f2b.o("TelHealth.PhoneSmsSendUtils", "sendSms 3");
            return true;
        }
        return false;
    }
}
