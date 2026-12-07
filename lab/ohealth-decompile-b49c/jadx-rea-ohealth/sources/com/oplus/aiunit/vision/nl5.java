package com.oplus.aiunit.vision;

import android.net.Uri;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.accessory.constant.Constants;
import com.heytap.health.video.depth.SingleVideoDepthCompositeView;
import com.heytap.health.video.model.DepthCompositionMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b`\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\n\u001a\u00020\u00052\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\bH&¢\u0006\u0004\b\n\u0010\u000bJ\u0011\u0010\r\u001a\u0004\u0018\u00010\fH&¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH&¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0005H&¢\u0006\u0004\b\u0012\u0010\u0007R\u0014\u0010\u0016\u001a\u00020\u00138&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u001a\u001a\u00020\u00178&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001bÀ\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/nl5;", "", "Lcom/heytap/health/video/model/DepthCompositionMode;", "f", "()Lcom/heytap/health/video/model/DepthCompositionMode;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()V", "Lkotlin/Function0;", Constants.EXTRA_INTENT_ACTION, CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Lkotlin/jvm/functions/Function0;)V", "Landroid/net/Uri;", "r", "()Landroid/net/Uri;", "", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "()Z", "z", "Lcom/heytap/health/video/depth/SingleVideoDepthCompositeView;", "b", "()Lcom/heytap/health/video/depth/SingleVideoDepthCompositeView;", "glView", "Lcom/oplus/aiunit/vision/mn5;", "g", "()Lcom/oplus/aiunit/vision/mn5;", "stageSession", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public interface nl5 {
    boolean A();

    void a();

    @NotNull
    SingleVideoDepthCompositeView b();

    @NotNull
    DepthCompositionMode f();

    @NotNull
    mn5 g();

    void i(@NotNull Function0<Unit> action);

    @Nullable
    Uri r();

    void z();
}
