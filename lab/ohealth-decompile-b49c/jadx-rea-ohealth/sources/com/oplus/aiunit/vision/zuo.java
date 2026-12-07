package com.oplus.aiunit.vision;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.devicemanager.deviceability.DeviceModel;
import com.heytap.health.watch.watchface.proto.Proto;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ!\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/oplus/aiunit/vision/zuo;", "", "<init>", "()V", "Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;", "deviceInfo", "", "c", "(Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;)Z", "Landroid/content/Context;", "context", "", "b", "(Landroid/content/Context;)I", "Landroid/view/View;", "view", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/view/View;Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;)V", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nWatchFaceIdContainerHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WatchFaceIdContainerHelper.kt\ncom/heytap/health/watch/common/WatchFaceIdContainerHelper\n+ 2 DeviceUtils.kt\ncom/heytap/health/devicemanager/util/DeviceUtilsKt\n*L\n1#1,60:1\n31#2,5:61\n*S KotlinDebug\n*F\n+ 1 WatchFaceIdContainerHelper.kt\ncom/heytap/health/watch/common/WatchFaceIdContainerHelper\n*L\n20#1:61,5\n*E\n"})
/* loaded from: classes2.dex */
public final class zuo {

    @NotNull
    public static final zuo a = new zuo();

    public final void a(@Nullable View view, @Nullable Proto.DeviceInfo deviceInfo) {
        if (view == null || !c(deviceInfo)) {
            return;
        }
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        int iB = b(context);
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            return;
        }
        if (layoutParams.width == iB && layoutParams.height == iB) {
            return;
        }
        layoutParams.width = iB;
        layoutParams.height = iB;
        view.setLayoutParams(layoutParams);
        if (view instanceof ImageView) {
            ((ImageView) view).setScaleType(ImageView.ScaleType.FIT_CENTER);
        }
        view.requestLayout();
    }

    public final int b(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return context.getResources().getDimensionPixelSize(com.heytap.health.watch.watchface.R$dimen.watch_face_flyer_id_container_size);
    }

    public final boolean c(@Nullable Proto.DeviceInfo deviceInfo) {
        if (deviceInfo == null) {
            return false;
        }
        Object objB = tkp.b(deviceInfo.getModel());
        if (objB instanceof DeviceModel) {
            return ((DeviceModel) objB).i8();
        }
        throw new RuntimeException(objB + " not is " + DeviceModel.class.getCanonicalName());
    }
}
