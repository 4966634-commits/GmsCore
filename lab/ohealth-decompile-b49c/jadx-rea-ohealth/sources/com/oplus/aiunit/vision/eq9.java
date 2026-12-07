package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u0003\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u001d\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\t\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\b0\u0002H&¢\u0006\u0004\b\t\u0010\u0007J\u001d\u0010\n\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\b0\u0002H&¢\u0006\u0004\b\n\u0010\u0007J\u0017\u0010\f\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u0003H&¢\u0006\u0004\b\f\u0010\rJ'\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u000eH&¢\u0006\u0004\b\u0011\u0010\u0012J'\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u000eH&¢\u0006\u0004\b\u0014\u0010\u0012J/\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u0003H&¢\u0006\u0004\b\u0016\u0010\u0017J3\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u000e2\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0019H&¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u001d\u001a\u00020\u0003H&¢\u0006\u0004\b\u001a\u0010\r¨\u0006\u001e"}, d2 = {"Lcom/oplus/aiunit/vision/eq9;", "", "", "", "configIdList", "", "g", "(Ljava/util/List;)V", "Lcom/oplus/aiunit/vision/hr3;", "d", "c", "configId", "f", "(Ljava/lang/String;)V", "", "configType", "version", "b", "(ILjava/lang/String;I)V", "status", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "path", CmcdData.STREAMING_FORMAT_HLS, "(ILjava/lang/String;ILjava/lang/String;)V", "errorCode", "", "e", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(ILjava/lang/String;ILjava/lang/Throwable;)V", "networkType", "com.heytap.nearx.cloudconfig"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes8.dex */
public interface eq9 {
    void a(int configType, @NotNull String configId, int status);

    void b(int configType, @NotNull String configId, int version);

    void c(@NotNull List<ConfigData> configIdList);

    void d(@NotNull List<ConfigData> configIdList);

    void e(@NotNull String networkType);

    void f(@NotNull String configId);

    void g(@NotNull List<String> configIdList);

    void h(int configType, @NotNull String configId, int version, @NotNull String path);

    void i(int configType, @NotNull String configId, int errorCode, @Nullable Throwable e);
}
