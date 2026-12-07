package com.oplus.aiunit.vision;

import android.content.Context;
import android.text.format.DateFormat;
import com.op.proto.TimeFormat;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;

/* loaded from: classes2.dex */
public class qdn {
    public final Context a;

    public qdn(Context context) {
        this.a = context;
    }

    public void a() {
        TimeFormat.date_time_display_t date_time_display_tVarBuild = TimeFormat.date_time_display_t.newBuilder().setTimeDisplayType(DateFormat.is24HourFormat(this.a.getApplicationContext()) ? 2 : 1).setDateDisplayType(4).build();
        MessageEvent messageEvent = new MessageEvent(1, 4, date_time_display_tVarBuild.toByteArray());
        d26 d26Var = lo4.devicePrimary;
        d26Var.messageApi.b(messageEvent);
        if (ir5.b()) {
            d26Var.messageApi.b(new MessageEvent(1, 127, date_time_display_tVarBuild.toByteArray()));
        }
    }
}
