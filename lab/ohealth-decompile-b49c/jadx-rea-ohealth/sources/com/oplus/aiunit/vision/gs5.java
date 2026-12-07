package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.health.devicemanager.processor.bean.UserDeviceInfo;
import java.util.BitSet;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0015\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u0011\u0010\u0006\u001a\u0004\u0018\u00010\u0005H&¢\u0006\u0004\b\u0006\u0010\u0007J\u0011\u0010\t\u001a\u0004\u0018\u00010\bH&¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u000bH&¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH&¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH&¢\u0006\u0004\b\u0011\u0010\u0010J\u0019\u0010\u0013\u001a\u00020\u000e2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0005H&¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0016\u001a\u00020\u00152\b\u0010\u0012\u001a\u0004\u0018\u00010\u0005H&¢\u0006\u0004\b\u0016\u0010\u0017J\u0019\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H&¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u000eH&¢\u0006\u0004\b\u001d\u0010\u0010¨\u0006\u001eÀ\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/gs5;", "Lcom/oplus/aiunit/vision/lw7;", "Lcom/oplus/aiunit/vision/d61;", "g", "()Lcom/oplus/aiunit/vision/d61;", "Lcom/heytap/health/devicemanager/processor/bean/UserDeviceInfo;", "d", "()Lcom/heytap/health/devicemanager/processor/bean/UserDeviceInfo;", "Lcom/oplus/aiunit/vision/xq5;", "t", "()Lcom/oplus/aiunit/vision/xq5;", "", "n", "()Ljava/util/List;", "", CmcdData.STREAM_TYPE_LIVE, "()Z", "r", "data", "e", "(Lcom/heytap/health/devicemanager/processor/bean/UserDeviceInfo;)Z", "Ljava/util/BitSet;", TtmlNode.TAG_P, "(Lcom/heytap/health/devicemanager/processor/bean/UserDeviceInfo;)Ljava/util/BitSet;", "Landroid/content/Context;", "context", "", CmcdData.STREAMING_FORMAT_HLS, "(Landroid/content/Context;)V", "c", "device_settings_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public interface gs5 extends lw7 {
    boolean c();

    @Nullable
    UserDeviceInfo d();

    boolean e(@Nullable UserDeviceInfo data);

    @Nullable
    d61<?> g();

    void h(@Nullable Context context);

    boolean l();

    @NotNull
    List<UserDeviceInfo> n();

    @NotNull
    BitSet p(@Nullable UserDeviceInfo data);

    boolean r();

    @Nullable
    xq5 t();
}
