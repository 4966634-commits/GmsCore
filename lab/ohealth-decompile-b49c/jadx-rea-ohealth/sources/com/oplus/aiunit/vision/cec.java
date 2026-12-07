package com.oplus.aiunit.vision;

import android.graphics.Color;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/oplus/aiunit/vision/cec;", "", "<init>", "()V", "", "itemType", "Lcom/oplus/aiunit/vision/w26;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(I)Lcom/oplus/aiunit/vision/w26;", "settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMoreSettingCards.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MoreSettingCards.kt\ncom/heytap/health/settings/watch/moresettings/ability/MoreSettingCards\n+ 2 Color.kt\nandroidx/core/graphics/ColorKt\n*L\n1#1,217:1\n470#2:218\n*S KotlinDebug\n*F\n+ 1 MoreSettingCards.kt\ncom/heytap/health/settings/watch/moresettings/ability/MoreSettingCards\n*L\n159#1:218\n*E\n"})
/* loaded from: classes11.dex */
public final class cec {

    @NotNull
    public static final cec a = new cec();

    @JvmStatic
    @Nullable
    public static final w26 a(int itemType) {
        if (itemType == 5) {
            return new w26(itemType, com.heytap.health.settings.R$string.settings_find_device, null, null, 12, null);
        }
        if (itemType == 12) {
            return new w26(itemType, com.heytap.health.band.R$string.band_settings_protect, Integer.valueOf(com.heytap.health.base.R$string.lib_base_sport_permission_des), null, 8, null);
        }
        if (itemType == 15) {
            return new w26(itemType, com.heytap.health.settings.R$string.settings_contast_setting, null, null, 12, null);
        }
        if (itemType == 28) {
            return new w26(itemType, com.heytap.health.settings.R$string.settings_alarm_notify, null, null, 12, null);
        }
        if (itemType == 30) {
            return new w26(itemType, com.heytap.health.band.R$string.band_settings_band_preference, null, null, 12, null);
        }
        if (itemType == 8) {
            return new w26(itemType, com.heytap.health.device_settings.impl.R$string.settings_about_device, null, null, 12, null);
        }
        if (itemType == 9) {
            return new w26(itemType, com.heytap.health.device_settings.impl.R$string.settings_unbind_text_01, null, Integer.valueOf(Color.parseColor("#FF6C61")), 4, null);
        }
        if (itemType == 32) {
            return new w26(itemType, com.heytap.health.devicemanager.api.R$string.settings_weather, null, null, 12, null);
        }
        if (itemType == 33) {
            return new w26(itemType, com.heytap.health.settings.R$string.settings_bgr_title, null, null, 12, null);
        }
        switch (itemType) {
            case 35:
                return new w26(itemType, com.heytap.health.settings.R$string.settings_accessibility, null, null, 12, null);
            case 36:
                return new w26(itemType, com.heytap.health.settings.R$string.settings_calendar, null, null, 12, null);
            case 37:
                return new w26(itemType, com.heytap.health.settings.R$string.settings_watch_screen_shot_title, null, null, 12, null);
            case 38:
                return new w26(itemType, com.heytap.health.settings.R$string.settings_display_and_brightness, null, null, 12, null);
            case 39:
                return new w26(itemType, com.heytap.health.settings.R$string.settings_google, null, null, 12, null);
            case 40:
                return new w26(itemType, com.heytap.health.settings.R$string.settings_google_cloud_sync, null, null, 12, null);
            case 41:
                return new w26(itemType, com.heytap.health.settings.R$string.settings_common_setting, null, null, 12, null);
            case 42:
                return new w26(itemType, com.heytap.health.settings.R$string.settings_disturb_title, null, null, 12, null);
            case 43:
                return new w26(itemType, com.heytap.health.settings.R$string.settings_transfer_title, null, null, 12, null);
            case 44:
                return new w26(itemType, xim.o() >= 41 ? com.heytap.health.watch.notification.R$string.settings_notification_fluid : com.heytap.health.watch.notification.R$string.settings_notification_fluid_old, null, null, 12, null);
            case 45:
                return new w26(itemType, com.heytap.health.watch.contactsync.R$string.watch_contactsync_management, null, null, 12, null);
            case 46:
                return new w26(itemType, com.heytap.health.device_settings.impl.R$string.title_activity_adbproxy, null, null, 12, null);
            case 47:
                return new w26(itemType, com.heytap.health.watch.notification.R$string.settings_notification_quick_reply, null, null, 12, null);
            case 48:
                return new w26(itemType, com.heytap.health.settings.R$string.settings_world_clock, null, null, 12, null);
            case 49:
                return new w26(itemType, com.heytap.health.settings.R$string.settings_music_manage, null, null, 12, null);
            default:
                return null;
        }
    }
}
