package com.oplus.aiunit.vision;

import android.net.Uri;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\bf\u0018\u00002\u00020\u0001:\u0001\bJ3\u0010\b\u001a\u0004\u0018\u00010\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002H'¢\u0006\u0004\b\b\u0010\tJ?\u0010\f\u001a\u0004\u0018\u00010\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00022\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\nH&¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u0002H&¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\u0002H&¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\u0002H&¢\u0006\u0004\b\u0016\u0010\u0015J\u001f\u0010\u0019\u001a\u00020\u00132\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u0017H&¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001b\u001a\u00020\u00132\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u0017H&¢\u0006\u0004\b\u001b\u0010\u001aJ\u001f\u0010\u001d\u001a\u00020\u00132\u0006\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u0017H&¢\u0006\u0004\b\u001d\u0010\u001e¨\u0006\u001fÀ\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/ml7;", "", "", IDeviceEvent.FLAG_MAC, "type", "", "serviceId", "filePath", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Ljava/lang/String;", "Landroid/net/Uri;", "fileUri", "b", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Landroid/net/Uri;)Ljava/lang/String;", "taskId", "receivePath", "", "receiveFile", "(Ljava/lang/String;Ljava/lang/String;)Z", "", "rejectFile", "(Ljava/lang/String;)V", "cancelFile", "Lcom/oplus/aiunit/vision/ml7$a;", "listener", "d", "(Ljava/lang/String;Lcom/oplus/aiunit/vision/ml7$a;)V", "e", "serverId", "c", "(ILcom/oplus/aiunit/vision/ml7$a;)V", "lib_heytapconnect_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public interface ml7 {

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\t\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\t\u0010\bJ\u001f\u0010\n\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\n\u0010\b¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/ml7$a;", "", "", "macAddress", "Lcom/oplus/aiunit/vision/yn7;", "fileTaskInfo", "", "c", "(Ljava/lang/String;Lcom/oplus/aiunit/vision/yn7;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "b", "lib_heytapconnect_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface a {
        void a(@NotNull String macAddress, @NotNull yn7 fileTaskInfo);

        void b(@NotNull String macAddress, @NotNull yn7 fileTaskInfo);

        void c(@NotNull String macAddress, @NotNull yn7 fileTaskInfo);
    }

    @Deprecated(message = "高版本使用路径不能直接读取，需要使用uri，使用前要授权", replaceWith = @ReplaceWith(expression = "sendFileAndroidUri", imports = {}))
    @Nullable
    String a(@Nullable String mac, @NotNull String type, int serviceId, @NotNull String filePath);

    @Nullable
    String b(@Nullable String mac, @NotNull String type, int serviceId, @NotNull String filePath, @Nullable Uri fileUri);

    void c(int serverId, @NotNull a listener);

    void cancelFile(@NotNull String taskId);

    void d(@NotNull String type, @NotNull a listener);

    void e(@NotNull String type, @NotNull a listener);

    boolean receiveFile(@NotNull String taskId, @NotNull String receivePath);

    void rejectFile(@NotNull String taskId);
}
