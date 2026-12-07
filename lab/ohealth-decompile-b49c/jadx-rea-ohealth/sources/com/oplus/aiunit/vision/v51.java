package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.accessory.constant.Constants;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.newhome.page.base.LoadCallback;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 2)
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b'\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J%\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007H&¢\u0006\u0004\b\n\u0010\u000bJ%\u0010\f\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007H&¢\u0006\u0004\b\f\u0010\u000b¨\u0006\r"}, d2 = {"Lcom/oplus/aiunit/vision/v51;", ExifInterface.GPS_DIRECTION_TRUE, "", "<init>", "()V", "Lcom/oplus/aiunit/vision/sxa;", Constants.EXTRA_PARAMS, "Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/newhome/page/base/LoadCallback;", "callback", "", "b", "(Lcom/oplus/aiunit/vision/sxa;Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/newhome/page/base/LoadCallback;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public abstract class v51<T> {
    public abstract void a(@NotNull sxa params, @NotNull LoadCallback<T> callback);

    public abstract void b(@NotNull sxa params, @NotNull LoadCallback<T> callback);
}
