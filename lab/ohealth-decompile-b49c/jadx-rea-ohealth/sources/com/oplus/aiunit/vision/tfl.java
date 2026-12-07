package com.oplus.aiunit.vision;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.store.page.WatchFaceStoreDetailActivity;
import com.heytap.health.watch.watchface.proto.Proto;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\f\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/oplus/aiunit/vision/tfl;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;", "deviceInfo", "", "jumpUrl", "", "autoApply", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/content/Context;Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;Ljava/lang/String;Z)Z", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class tfl {

    @NotNull
    public static final tfl a = new tfl();

    public final boolean a(@NotNull Context context, @NotNull Proto.DeviceInfo deviceInfo, @Nullable String jumpUrl, boolean autoApply) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(deviceInfo, "deviceInfo");
        String string = jumpUrl != null ? StringsKt.trim((CharSequence) jumpUrl).toString() : null;
        if (string == null) {
            string = "";
        }
        if (string.length() == 0) {
            hnp.g("StoreDetailLaunchHelper", "launch jumpUrl is empty");
            return false;
        }
        Intent intent = new Intent(context, (Class<?>) WatchFaceStoreDetailActivity.class);
        intent.putExtra("store_url", string);
        intent.putExtra("auto_apply", autoApply);
        intent.putExtra("bundle_device_info", deviceInfo.toByteArray());
        if (!(context instanceof Activity)) {
            intent.addFlags(268435456);
        }
        context.startActivity(intent);
        hnp.d("StoreDetailLaunchHelper", "launch jumpUrl=" + string);
        return true;
    }
}
