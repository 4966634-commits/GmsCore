package com.oplus.aiunit.vision;

import android.app.Application;
import androidx.media3.common.MimeTypes;
import androidx.media3.exoplayer.analytics.AnalyticsListener;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.google.android.libraries.wear.companion.init.configuration.ConnectConfiguration;
import com.google.android.libraries.wear.companion.init.configuration.ContactSyncConfiguration;
import com.google.android.libraries.wear.companion.init.configuration.MemoryOptimizationConfiguration;
import com.google.android.libraries.wear.companion.init.configuration.NotificationConfiguration;
import com.google.android.libraries.wear.companion.init.configuration.ProxyConfiguration;
import com.google.android.libraries.wear.companion.init.configuration.SdkConfiguration;
import com.google.android.libraries.wear.companion.init.configuration.ThemeConfiguration;
import com.google.android.libraries.wear.companion.notification.handler.NotificationHandler;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/oplus/aiunit/vision/xj3;", "", "<init>", "()V", "Landroid/app/Application;", MimeTypes.BASE_TYPE_APPLICATION, "Lcom/google/android/libraries/wear/companion/notification/handler/NotificationHandler;", "notificationHandler", "Lcom/google/android/libraries/wear/companion/init/configuration/SdkConfiguration;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/app/Application;Lcom/google/android/libraries/wear/companion/notification/handler/NotificationHandler;)Lcom/google/android/libraries/wear/companion/init/configuration/SdkConfiguration;", "lib_wearos_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class xj3 {

    @NotNull
    public static final xj3 a = new xj3();

    @NotNull
    public final SdkConfiguration a(@NotNull Application application, @NotNull NotificationHandler notificationHandler) {
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(notificationHandler, "notificationHandler");
        ConnectConfiguration connectConfiguration = new ConnectConfiguration(false, true, false, true, 1, null);
        UUID uuidFromString = UUID.fromString("5e8945b0-9525-11e3-a5e2-0800200c9a66");
        Intrinsics.checkNotNullExpressionValue(uuidFromString, "fromString(...)");
        return new SdkConfiguration(application, new ProxyConfiguration(uuidFromString, false, 2, null), new NotificationConfiguration(notificationHandler, false, null, false, false, false, null, 126, null), new ContactSyncConfiguration(false, false, false, false, 0L, false, 0L, false, false, false, AnalyticsListener.EVENT_DRM_KEYS_LOADED, null), ThemeConfiguration.SYSTEM, null, connectConfiguration, null, null, null, new MemoryOptimizationConfiguration(true, false, false, 6, null), null, null, null, null, null, null, null, 261024, null);
    }
}
