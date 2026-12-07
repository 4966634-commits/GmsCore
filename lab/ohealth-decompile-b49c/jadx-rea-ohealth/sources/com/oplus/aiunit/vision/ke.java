package com.oplus.aiunit.vision;

import android.accessibilityservice.AccessibilityServiceInfo;
import android.content.Context;
import android.content.res.Resources;
import android.provider.Settings;
import android.view.accessibility.AccessibilityManager;
import androidx.annotation.Nullable;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.oplus.accountsdk.base.common.util.AcLogUtil;
import java.util.List;
import java.util.Locale;

/* loaded from: classes11.dex */
public class ke {
    public static String a() {
        return Locale.getDefault().getLanguage();
    }

    public static String b(Context context) throws Resources.NotFoundException {
        String string = qc.h() ? "en-US" : "zh-CN";
        if (ag.a() < 24) {
            String languageTag = Locale.getDefault().toLanguageTag();
            if ("id-ID".equalsIgnoreCase(languageTag)) {
                string = "in-ID";
            } else {
                Locale localeForLanguageTag = Locale.forLanguageTag(languageTag);
                string = localeForLanguageTag.getLanguage() + "-" + localeForLanguageTag.getCountry();
            }
        } else {
            if (context == null) {
                throw new NullPointerException("context is null.");
            }
            try {
                int identifier = context.getResources().getIdentifier("language_values_exam", TypedValues.Custom.S_STRING, "oplus");
                if (identifier != -1) {
                    string = context.getResources().getString(identifier);
                }
            } catch (Exception e) {
                AcLogUtil.e("AcOpenDeviceInfoUtil", "getLanguageTag " + e.getMessage());
            }
        }
        AcLogUtil.e("AcOpenDeviceInfoUtil", "languageTag:" + string);
        return string;
    }

    public static boolean c(@Nullable Context context) {
        if (context == null) {
            AcLogUtil.i("AcOpenDeviceInfoUtil", "getTalkBackState getTalkBackState context == null");
            return false;
        }
        if (Settings.Secure.getInt(context.getContentResolver(), "accessibility_enabled", 0) == 1) {
            List<AccessibilityServiceInfo> enabledAccessibilityServiceList = ((AccessibilityManager) context.getSystemService("accessibility")).getEnabledAccessibilityServiceList(1);
            if (enabledAccessibilityServiceList.isEmpty()) {
                AcLogUtil.i("AcOpenDeviceInfoUtil", "getTalkBackState getTalkBackState accessibilityServices isEmpty");
                return false;
            }
            for (AccessibilityServiceInfo accessibilityServiceInfo : enabledAccessibilityServiceList) {
                if ("com.google.android.marvin.talkback".equals(accessibilityServiceInfo.getResolveInfo().serviceInfo.packageName) && "com.google.android.marvin.talkback.TalkBackService".equals(accessibilityServiceInfo.getResolveInfo().serviceInfo.name)) {
                    return true;
                }
            }
        }
        return false;
    }
}
