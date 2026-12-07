package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.Intent;
import android.telephony.SmsMessage;
import com.lifesense.plugin.ble.data.LSAppCategory;

/* loaded from: classes7.dex */
public class raq implements Runnable {
    public final /* synthetic */ Intent i;
    public final /* synthetic */ Context j;
    public final /* synthetic */ com.lifesense.plugin.ble.device.ancs.p k;

    public raq(com.lifesense.plugin.ble.device.ancs.p pVar, Intent intent, Context context) {
        this.k = pVar;
        this.i = intent;
        this.j = context;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            Object[] objArr = (Object[]) this.i.getExtras().get("pdus");
            String messageBody = "";
            int length = objArr.length;
            long j = 0;
            String str = null;
            int i = 0;
            while (i < length) {
                SmsMessage smsMessageCreateFromPdu = SmsMessage.createFromPdu((byte[]) objArr[i]);
                String originatingAddress = smsMessageCreateFromPdu.getOriginatingAddress();
                long timestampMillis = smsMessageCreateFromPdu.getTimestampMillis();
                if (str == null) {
                    messageBody = smsMessageCreateFromPdu.getMessageBody();
                    str = originatingAddress;
                } else if (str.equals(originatingAddress)) {
                    messageBody = messageBody + smsMessageCreateFromPdu.getMessageBody();
                }
                i++;
                j = timestampMillis;
            }
            if (this.k.a != null && this.k.a.equals(messageBody) && this.k.b != null && this.k.b.equals(str) && this.k.c == j) {
                x5q.a().d(null, com.lifesense.plugin.ble.b.a.a.Message_Remind, true, "filter the same sms from >>" + str, "Sms");
                return;
            }
            this.k.a = messageBody;
            this.k.b = str;
            this.k.c = j;
            int iB = ic0.c.b(this.j);
            x5q.a().d(null, com.lifesense.plugin.ble.b.a.a.Message_Remind, false, "SBR<< smsCount=" + iB + " ; sender=" + str, "Sms");
            if (faq.a) {
                return;
            }
            com.lifesense.plugin.ble.device.ancs.p.g = true;
            s3q s3qVar = new s3q(str, messageBody, LSAppCategory.Sms.getValue());
            s3qVar.B(iB);
            s3qVar.y(ic0.c.f(str, this.j));
            com.lifesense.plugin.ble.device.ancs.p.e.a(this, s3qVar);
        } catch (Exception e) {
            x5q.a().d(null, com.lifesense.plugin.ble.b.a.a.Message_Remind, false, "failed to handle sms message,has exception...." + e.getClass().getName(), null);
        }
    }
}
