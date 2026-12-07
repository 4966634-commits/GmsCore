package com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.store.installer.exception;

import android.content.Context;
import com.heytap.health.watch.watchface.R$string;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.jf8;

/* loaded from: classes2.dex */
public enum WfInstallExceptionType {
    NORMAL(0),
    EXCEPTION_UNKNOWN(-1),
    EXCEPTION_LOW_POWER(-2),
    EXCEPTION_LOW_MEMORY(-3),
    EXCEPTION_CHECK_FAILED(-4),
    EXCEPTION_INSTALL_FAILED(-5),
    EXCEPTION_SEND_FILE_FAILED(-6),
    EXCEPTION_SEND_MSG_FAILED(-7),
    EXCEPTION_NET_FAILED(-8),
    EXCEPTION_INSTALL_STACK_MAX_LIMIT(-9),
    EXCEPTION_PACKAGE_PARSE_ERROR(-10),
    EXCEPTION_WATCH_NO_CONNECT(-11),
    EXCEPTION_WATCH_SUB_MODE(-12),
    EXCEPTION_SEND_FAILED_FBE(-13);

    private static final String TAG = "WfInstallExceptionType";
    private final int mValue;

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[WfInstallExceptionType.values().length];
            a = iArr;
            try {
                iArr[WfInstallExceptionType.EXCEPTION_INSTALL_STACK_MAX_LIMIT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[WfInstallExceptionType.EXCEPTION_LOW_POWER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[WfInstallExceptionType.EXCEPTION_LOW_MEMORY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[WfInstallExceptionType.EXCEPTION_NET_FAILED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[WfInstallExceptionType.EXCEPTION_PACKAGE_PARSE_ERROR.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[WfInstallExceptionType.EXCEPTION_SEND_FAILED_FBE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    WfInstallExceptionType(int i) {
        this.mValue = i;
    }

    public static WfInstallExceptionType forNumber(int i) {
        WfInstallExceptionType wfInstallExceptionType = NORMAL;
        for (WfInstallExceptionType wfInstallExceptionType2 : values()) {
            if (wfInstallExceptionType2.mValue == i) {
                return wfInstallExceptionType2;
            }
        }
        return wfInstallExceptionType;
    }

    public static String getTips(WfInstallExceptionType wfInstallExceptionType, String str) {
        Context contextA = jf8.a();
        if (contextA != null) {
            return a.a[wfInstallExceptionType.ordinal()] != 1 ? contextA.getString(R$string.watch_face_store_install_install_failed_error_tips) : String.format(contextA.getString(R$string.watch_face_store_install_max_limit_tips), str);
        }
        hnp.g(TAG, "[getTips] appContext = null,and return");
        return "";
    }

    public int getValue() {
        return this.mValue;
    }

    public static String getTips(WfInstallExceptionType wfInstallExceptionType) {
        Context contextA = jf8.a();
        if (contextA == null) {
            hnp.g(TAG, "[getTips] appContext = null,and return");
            return "";
        }
        int i = a.a[wfInstallExceptionType.ordinal()];
        if (i == 2) {
            return contextA.getString(R$string.watch_face_store_install_low_power_error_tips);
        }
        if (i == 3) {
            return contextA.getString(R$string.watch_face_store_install_low_memory_error_tips);
        }
        if (i == 4) {
            return contextA.getString(R$string.watch_face_store_install_network_error_tips);
        }
        if (i == 5) {
            return contextA.getString(R$string.watch_face_store_pkg_parse_error_tips);
        }
        if (i != 6) {
            return contextA.getString(R$string.watch_face_store_install_install_failed_error_tips);
        }
        return contextA.getString(R$string.watch_face_disconnect_error_fbe);
    }

    public static String getTips(int i) {
        return getTips(forNumber(i));
    }
}
