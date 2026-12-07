package com.customer.feedback.sdk;

import com.customer.feedback.sdk.util.LogUtil;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes9.dex */
public class FeedbackThirdWebManager {
    private static final String TAG = "FeedbackThirdWebManager";
    private static volatile FeedbackThirdWebManager sInstance;
    private Class mTargetClass;

    public static FeedbackThirdWebManager getInstance() {
        if (sInstance == null) {
            synchronized (FeedbackThirdWebManager.class) {
                try {
                    if (sInstance == null) {
                        sInstance = new FeedbackThirdWebManager();
                    }
                } finally {
                }
            }
        }
        return sInstance;
    }

    public String getThirdWebInterfaceName() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        Class cls = this.mTargetClass;
        if (cls == null) {
            return "feedbackInterface";
        }
        try {
            Object objInvoke = cls.getMethod("getInterfaceName", null).invoke(null, null);
            return objInvoke != null ? objInvoke.toString() : "feedbackInterface";
        } catch (IllegalAccessException e) {
            LogUtil.e(TAG, "IllegalAccessException in getThirdWebInterfaceName:" + e.getMessage());
            return "feedbackInterface";
        } catch (NoSuchMethodException e2) {
            LogUtil.e(TAG, "NoSuchMethodException in getThirdWebInterfaceName:" + e2.getMessage());
            return "feedbackInterface";
        } catch (InvocationTargetException e3) {
            LogUtil.e(TAG, "InvocationTargetException in getThirdWebInterfaceName:" + e3.getMessage());
            return "feedbackInterface";
        }
    }

    public String invoke(String str) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        Class cls = this.mTargetClass;
        if (cls == null) {
            return "";
        }
        try {
            Object objInvoke = cls.getMethod(str, null).invoke(null, null);
            return objInvoke != null ? objInvoke.toString() : "";
        } catch (IllegalAccessException e) {
            LogUtil.e(TAG, "IllegalAccessException in invoke:" + e.getMessage());
            return "";
        } catch (NoSuchMethodException e2) {
            LogUtil.e(TAG, "NoSuchMethodException in invoke:" + e2.getMessage());
            return "";
        } catch (InvocationTargetException e3) {
            LogUtil.e(TAG, "InvocationTargetException in invoke:" + e3.getMessage());
            return "";
        }
    }

    public String invokeWithParams(String str, String str2) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        Class cls = this.mTargetClass;
        if (cls == null) {
            return "";
        }
        try {
            Object objInvoke = cls.getMethod(str, String.class).invoke(null, str2);
            return objInvoke != null ? objInvoke.toString() : "";
        } catch (IllegalAccessException e) {
            LogUtil.e(TAG, "IllegalAccessException in invokeWithParams:" + e.getMessage());
            return "";
        } catch (NoSuchMethodException e2) {
            LogUtil.e(TAG, "NoSuchMethodException in invokeWithParams:" + e2.getMessage());
            return "";
        } catch (InvocationTargetException e3) {
            LogUtil.e(TAG, "InvocationTargetException in invokeWithParams:" + e3.getMessage());
            return "";
        }
    }

    public <T> void setTargetClass(Class<T> cls) {
        this.mTargetClass = cls;
    }
}
