package com.oplus.aiunit.vision;

import android.telecom.PhoneAccountHandle;
import com.color.inner.telecom.PhoneAccountHandleWrapper;

/* loaded from: classes7.dex */
public class uee {
    public static Object a(PhoneAccountHandle phoneAccountHandle) {
        return Integer.valueOf(PhoneAccountHandleWrapper.getSubId(phoneAccountHandle));
    }
}
