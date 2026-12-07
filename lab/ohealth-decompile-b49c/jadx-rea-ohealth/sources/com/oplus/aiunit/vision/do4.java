package com.oplus.aiunit.vision;

import android.net.Uri;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.oplus.aiunit.vision.tq5;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\bf\u0018\u00002\u00020\u0001:\u0001\u0019J;\u0010\n\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0004H'¢\u0006\u0004\b\n\u0010\u000bJG\u0010\u000e\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00042\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\fH&¢\u0006\u0004\b\u000e\u0010\u000fJ'\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0010H&¢\u0006\u0004\b\u0013\u0010\u0014J'\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0010H&¢\u0006\u0004\b\u0015\u0010\u0014J'\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0010H&¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u001aÀ\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/do4;", "", "Lcom/oplus/aiunit/vision/tq5;", "role", "", IDeviceEvent.FLAG_MAC, "type", "", "serviceId", "filePath", "e", "(Lcom/oplus/aiunit/vision/tq5;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Ljava/lang/String;", "Landroid/net/Uri;", "fileUri", CmcdData.STREAMING_FORMAT_HLS, "(Lcom/oplus/aiunit/vision/tq5;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Landroid/net/Uri;)Ljava/lang/String;", "Lcom/oplus/aiunit/vision/do4$a;", "listener", "", "f", "(Lcom/oplus/aiunit/vision/tq5;Ljava/lang/String;Lcom/oplus/aiunit/vision/do4$a;)V", "k", "serverId", "g", "(Lcom/oplus/aiunit/vision/tq5;ILcom/oplus/aiunit/vision/do4$a;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "device_manager_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public interface do4 {

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J'\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\u000b\u0010\nJ'\u0010\f\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\f\u0010\n¨\u0006\rÀ\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/do4$a;", "", "Lcom/oplus/aiunit/vision/tq5$c;", "role", "", "macAddress", "Lcom/oplus/aiunit/vision/yn7;", "fileTaskInfo", "", "b", "(Lcom/oplus/aiunit/vision/tq5$c;Ljava/lang/String;Lcom/oplus/aiunit/vision/yn7;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "c", "device_manager_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface a {
        void a(@NotNull tq5.c role, @NotNull String macAddress, @NotNull yn7 fileTaskInfo);

        void b(@NotNull tq5.c role, @NotNull String macAddress, @NotNull yn7 fileTaskInfo);

        void c(@NotNull tq5.c role, @NotNull String macAddress, @NotNull yn7 fileTaskInfo);
    }

    @Deprecated(message = "高版本使用路径不能直接读取，需要使用uri，使用前要授权", replaceWith = @ReplaceWith(expression = "sendFileAndroidUri", imports = {}))
    @Nullable
    String e(@NotNull tq5 role, @Nullable String mac, @NotNull String type, int serviceId, @NotNull String filePath);

    void f(@NotNull tq5 role, @NotNull String type, @NotNull a listener);

    void g(@NotNull tq5 role, int serverId, @NotNull a listener);

    @Nullable
    String h(@NotNull tq5 role, @Nullable String mac, @NotNull String type, int serviceId, @NotNull String filePath, @Nullable Uri fileUri);

    void k(@NotNull tq5 role, @NotNull String type, @NotNull a listener);
}
