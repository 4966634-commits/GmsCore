package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.telecom.PhoneAccountHandle;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import com.oplus.compat.utils.util.UnSupportedApiVersionException;
import com.oplus.inner.telecom.PhoneAccountHandleWrapper;
import com.oplus.utils.reflect.RefClass;
import com.oplus.utils.reflect.RefInt;

/* loaded from: classes7.dex */
public class tee {

    @SuppressLint({"NewApi"})
    public static class a {
        private static RefInt mSlotId;
        private static RefInt mSubId;

        static {
            RefClass.load((Class<?>) a.class, (Class<?>) PhoneAccountHandle.class);
        }
    }

    @RequiresApi(api = 29)
    public static int a(@NonNull PhoneAccountHandle phoneAccountHandle) throws UnSupportedApiVersionException {
        if (vbo.h()) {
            return a.mSubId.get(phoneAccountHandle);
        }
        if (vbo.e()) {
            return PhoneAccountHandleWrapper.getSubId(phoneAccountHandle);
        }
        if (vbo.f()) {
            return ((Integer) b(phoneAccountHandle)).intValue();
        }
        throw new UnSupportedApiVersionException();
    }

    public static Object b(PhoneAccountHandle phoneAccountHandle) {
        return uee.a(phoneAccountHandle);
    }
}
