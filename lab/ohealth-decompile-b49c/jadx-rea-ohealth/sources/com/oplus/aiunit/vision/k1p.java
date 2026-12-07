package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.heytap.health.base.view.RoundedImageView;
import com.heytap.health.watch.watchface.proto.Proto;

/* loaded from: classes2.dex */
public class k1p {
    public static void a(Context context, RoundedImageView roundedImageView, View view, Proto.DeviceInfo deviceInfo, boolean z) {
        if (roundedImageView != null) {
            b(context, roundedImageView, deviceInfo, z);
        }
        if (view != null) {
            c(context, view, deviceInfo, z);
        }
    }

    public static void b(Context context, RoundedImageView roundedImageView, Proto.DeviceInfo deviceInfo, boolean z) {
        if (deviceInfo == null || TextUtils.isEmpty(deviceInfo.getDeviceCategory())) {
            hnp.g("WatchIdAdjustHelper", "[adjustPreviewImageView] deviceInfo == null or deviceCategory is empty.");
            return;
        }
        Proto.ScreenType screenType = deviceInfo.getScreenType();
        if (screenType == Proto.ScreenType.SCREEN_TYPE_OVAL) {
            roundedImageView.setOval(true);
            o(context, deviceInfo, roundedImageView, z);
        } else if (screenType == Proto.ScreenType.SCREEN_TYPE_SQUARE) {
            roundedImageView.setOval(false);
            r(context, deviceInfo, roundedImageView, z);
        }
    }

    public static void c(Context context, View view, Proto.DeviceInfo deviceInfo, boolean z) {
        if (deviceInfo == null || TextUtils.isEmpty(deviceInfo.getDeviceCategory())) {
            hnp.g("WatchIdAdjustHelper", "[adjustPreviewImageView] deviceInfo == null or deviceCategory is empty.");
            return;
        }
        Proto.ScreenType screenType = deviceInfo.getScreenType();
        if (screenType == Proto.ScreenType.SCREEN_TYPE_OVAL) {
            view.setBackground((GradientDrawable) context.getDrawable(com.heytap.health.watch0.watchface.R$drawable.watch_face_album_circle_item_select_bg));
            m(context, view, z);
        } else if (screenType == Proto.ScreenType.SCREEN_TYPE_SQUARE) {
            view.setBackground((GradientDrawable) context.getDrawable(z ? com.heytap.health.watch0.watchface.R$drawable.watch_face_album_item_select_bg : com.heytap.health.watch0.watchface.R$drawable.watch_face_album_small_item_select_bg));
            q(context, deviceInfo, view, z);
        }
    }

    public static int d(Context context, boolean z) {
        return (int) ((z ? 100.0f : 63.33f) * f(context));
    }

    public static int e(Context context, boolean z) {
        return (int) ((z ? 104.0f : 54.87f) * f(context));
    }

    public static float f(Context context) {
        return context.getResources().getDisplayMetrics().density;
    }

    public static GradientDrawable g(Context context, Proto.DeviceInfo deviceInfo, boolean z) {
        if (deviceInfo == null || TextUtils.isEmpty(deviceInfo.getDeviceCategory())) {
            hnp.g("WatchIdAdjustHelper", "[adjustPreviewImageView] deviceInfo == null or deviceCategory is empty.");
            return (GradientDrawable) context.getDrawable(com.heytap.health.watch0.watchface.R$drawable.watch_face_album_item_select_bg);
        }
        int i = com.heytap.health.watch0.watchface.R$drawable.watch_face_album_item_select_bg;
        GradientDrawable gradientDrawable = (GradientDrawable) context.getDrawable(i);
        Proto.ScreenType screenType = deviceInfo.getScreenType();
        if (screenType == Proto.ScreenType.SCREEN_TYPE_OVAL) {
            return (GradientDrawable) context.getDrawable(com.heytap.health.watch0.watchface.R$drawable.watch_face_album_circle_item_select_bg);
        }
        if (screenType != Proto.ScreenType.SCREEN_TYPE_SQUARE) {
            return gradientDrawable;
        }
        if (!z) {
            i = com.heytap.health.watch0.watchface.R$drawable.watch_face_album_small_item_select_bg;
        }
        GradientDrawable gradientDrawable2 = (GradientDrawable) context.getDrawable(i);
        gradientDrawable2.setCornerRadius(j(context, deviceInfo, z));
        return gradientDrawable2;
    }

    public static float h(Proto.DeviceInfo deviceInfo) {
        return deviceInfo.getScreenHeight() / deviceInfo.getScreenWidth();
    }

    public static int i(Proto.DeviceInfo deviceInfo, int i) {
        return (int) (h(deviceInfo) * i);
    }

    public static int j(Context context, Proto.DeviceInfo deviceInfo, boolean z) {
        return l(context, deviceInfo, z) + ((int) (f(context) * 4.0f));
    }

    public static float k(Context context, Proto.DeviceInfo deviceInfo, int i) {
        int screenRadius = deviceInfo.getScreenRadius();
        float screenWidth = (i / deviceInfo.getScreenWidth()) * screenRadius;
        hnp.a("WatchIdAdjustHelper", "[getSquareRoundRadius] radius " + screenWidth + " Density " + f(context) + " radiusAngle " + screenRadius);
        return (screenWidth / 3.0f) * f(context);
    }

    public static int l(Context context, Proto.DeviceInfo deviceInfo, boolean z) {
        return (int) ((((e(context, z) / deviceInfo.getScreenWidth()) * deviceInfo.getScreenRadius()) / 3.0f) * f(context));
    }

    public static void m(Context context, View view, boolean z) {
        float f = f(context);
        int i = ((int) ((z ? 100.0f : 63.33f) * f)) + ((int) ((z ? 4.0f : 3.67f) * f * 2.0f));
        hnp.a("WatchIdAdjustHelper", " -->[setCircleImageOutSize] roundWidth " + i);
        n(view, i, i);
    }

    public static void n(View view, int i, int i2) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.width = i;
        layoutParams.height = i2;
        view.setLayoutParams(layoutParams);
    }

    public static void o(Context context, Proto.DeviceInfo deviceInfo, RoundedImageView roundedImageView, boolean z) {
        int iD = d(context, z);
        hnp.a("WatchIdAdjustHelper", " -->[setRoundImageSize] roundSize " + iD);
        n(roundedImageView, iD, iD);
    }

    public static void p(RoundedImageView roundedImageView, int i, int i2, int i3) {
        n(roundedImageView, i, i2);
        roundedImageView.setCornerRadius(i3);
    }

    public static void q(Context context, Proto.DeviceInfo deviceInfo, View view, boolean z) {
        int iF = (int) (f(context) * 3.67f * 2.0f);
        int iE = e(context, z);
        int i = iE + iF;
        int i2 = i(deviceInfo, iE) + iF;
        hnp.a("WatchIdAdjustHelper", " -->[setBigRoundImageOutSize] roundWidth " + i + " roundHeight " + i2);
        n(view, i, i2);
    }

    public static void r(Context context, Proto.DeviceInfo deviceInfo, RoundedImageView roundedImageView, boolean z) {
        int iE = e(context, z);
        int i = i(deviceInfo, iE);
        int iL = l(context, deviceInfo, z);
        hnp.a("WatchIdAdjustHelper", " -->[setBigRoundImageSize] roundWidth " + iE + " roundHeight " + i + " bigRoundRadius " + iL);
        p(roundedImageView, iE, i, iL);
    }
}
