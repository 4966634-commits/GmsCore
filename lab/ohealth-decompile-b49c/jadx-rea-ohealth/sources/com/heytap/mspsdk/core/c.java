package com.heytap.mspsdk.core;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import com.heytap.msp.ipc.annotation.IPCType;
import com.heytap.mspsdk.constants.MspSdkCode;
import com.heytap.mspsdk.exception.MspSdkException;
import com.heytap.mspsdk.log.MspLog;
import com.oplus.aiunit.vision.hk3;
import com.oplus.aiunit.vision.iu9;
import com.oplus.aiunit.vision.ju9;
import com.oplus.aiunit.vision.nk3;
import com.oplus.aiunit.vision.ok3;
import java.lang.annotation.Annotation;

/* loaded from: classes9.dex */
public class c {

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[IPCType.values().length];
            a = iArr;
            try {
                iArr[IPCType.ACTIVITY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[IPCType.SERVICE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[IPCType.PROVIDER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[IPCType.UNKNOWN.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public static <T> iu9 a(Context context, Class<T> cls, Parcelable parcelable, Bundle bundle) {
        ju9 ju9Var;
        Annotation[] annotations = cls.getAnnotations();
        int length = annotations.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                ju9Var = null;
                break;
            }
            Annotation annotation = annotations[i];
            MspLog.iIgnore("ProxyCompat", "annotation name is " + annotation.annotationType().getSimpleName());
            if (annotation instanceof ju9) {
                ju9Var = (ju9) annotation;
                MspLog.iIgnore("ProxyCompat", "ipcModule is " + ju9Var);
                break;
            }
            i++;
        }
        if (ju9Var == null) {
            throw new MspSdkException(2007, MspSdkCode.EXCEPTION_MSG_2007_NO_VALID_ANNOTATION);
        }
        int i2 = a.a[ju9Var.ipcType().ordinal()];
        if (i2 == 1) {
            return new hk3(context, ju9Var, bundle);
        }
        if (i2 == 2) {
            return new ok3(context, ju9Var, parcelable, bundle);
        }
        if (i2 == 3) {
            return new nk3(context, ju9Var, parcelable, bundle);
        }
        throw new MspSdkException(2007, MspSdkCode.EXCEPTION_MSG_2007_ANNOTATION_ERROR);
    }
}
