package com.google.android.clockwork.api.common.settings;

import androidx.annotation.Keep;
import com.google.android.libraries.wear.protogen.App;
import com.google.android.libraries.wear.protogen.SharedSetting;
import com.oplus.aiunit.vision.eos;
import com.oplus.aiunit.vision.qts;
import com.oplus.aiunit.vision.vqs;
import com.oplus.aiunit.vision.yws;
import com.oplus.aiunit.vision.zbs;

/* loaded from: classes5.dex */
public final class NotificationSettingsApi {

    @Keep
    public static final SharedSetting<Boolean> SETTING_ALLOW_CONSISTENT_BLOCKING;

    @Keep
    public static final SharedSetting<Boolean> SETTING_ALLOW_NOTIFICATIONS_FROM_NEW_APPS;

    @Keep
    public static final SharedSetting<Boolean> SETTING_BLOCK_SILENT_NOTIFICATIONS;

    @Keep
    public static final SharedSetting<Boolean> SETTING_SILENCE_PHONE_NOTIFICATIONS_WHILE_WEARING_WATCH;

    @Keep
    public static final SharedSetting<Boolean> SETTING_SILENCE_WATCH_NOTIFICATION_WHILE_USING_PHONE;

    @Keep
    public static final SharedSetting<Boolean> SETTING_VIBRATE_ON_ACTION;
    public static final SharedSetting zza;
    public static final SharedSetting zzb;
    private static final qts zzc;

    static {
        SharedSetting.Builder featureName = SharedSetting.builder(Boolean.class).setName("silence_phone_notifications_while_wearing_watch").setFeatureName("notification_settings");
        App app = App.APP_ANDROID_COMPANION;
        SharedSetting.Builder writers = featureName.setReaders(app).setWriters(app);
        Boolean bool = Boolean.FALSE;
        SETTING_SILENCE_PHONE_NOTIFICATIONS_WHILE_WEARING_WATCH = writers.setFallbackValue(bool).build();
        SETTING_SILENCE_WATCH_NOTIFICATION_WHILE_USING_PHONE = SharedSetting.builder(Boolean.class).setName("silence_watch_notification_while_using_phone").setFeatureName("notification_settings").setReaders(app).setWriters(app).setFallbackValue(bool).build();
        SharedSetting.Builder writers2 = SharedSetting.builder(Boolean.class).setName("allow_notifications_from_new_apps").setFeatureName("notification_settings").setReaders(app).setWriters(app);
        Boolean bool2 = Boolean.TRUE;
        SETTING_ALLOW_NOTIFICATIONS_FROM_NEW_APPS = writers2.setFallbackValue(bool2).build();
        SETTING_BLOCK_SILENT_NOTIFICATIONS = SharedSetting.builder(Boolean.class).setName("block_silent_notifications").setFeatureName("notification_settings").setReaders(app).setWriters(app).setFallbackValue(bool).build();
        SETTING_VIBRATE_ON_ACTION = SharedSetting.builder(Boolean.class).setName("vibrate_on_action").setFeatureName("notification_settings").setReaders(app).setWriters(app).setFallbackValue(bool2).build();
        SETTING_ALLOW_CONSISTENT_BLOCKING = SharedSetting.builder(Boolean.class).setName("allow_consistent_blocking").setFeatureName("notification_settings").setReaders(app).setWriters(app).setFallbackValue(bool).build();
        SharedSetting.Builder featureName2 = SharedSetting.builder(Boolean.class).setName("notification_cooldown_enabled").setFeatureName("notification_settings");
        App app2 = App.APP_HOME;
        zza = featureName2.setReaders(app, app2).setWriters(app).setFallbackValue(bool).build();
        SharedSetting.Builder featureName3 = SharedSetting.builder(Integer.class).setName("smart_replies_enabled").setFeatureName("notification_settings");
        App app3 = App.APP_PDMS;
        zzb = featureName3.setReaders(app, app2, app3).setWriters(app, app3).setFallbackValue(0).build();
        vqs vqsVarF = qts.f();
        vqsVarF.a("notification_settings");
        vqsVarF.b(false);
        vqsVarF.e(new zbs[0]);
        vqsVarF.d(new eos[0]);
        vqsVarF.c(new yws[0]);
        zzc = vqsVarF.f();
    }

    private NotificationSettingsApi() {
    }
}
