package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import com.heytap.health.watch.watchface.base.BaseFlexiblePresenter;
import com.heytap.health.watch.watchface.business.album.bean.AlbumItem;
import com.oplus.aiunit.vision.dx7;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b'\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00020\u00010\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH&¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/oplus/aiunit/vision/cx7;", "Lcom/oplus/aiunit/vision/dx7;", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "Lcom/heytap/health/watch/watchface/base/BaseFlexiblePresenter;", "<init>", "()V", "", "source", "", "Z0", "(I)V", "Lcom/heytap/health/watch/watchface/business/album/bean/AlbumItem;", "albumItem", "a1", "(Lcom/heytap/health/watch/watchface/business/album/bean/AlbumItem;)V", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public abstract class cx7<V extends dx7> extends BaseFlexiblePresenter<dx7> {
    public abstract void Z0(int source);

    public abstract void a1(@NotNull AlbumItem albumItem);
}
