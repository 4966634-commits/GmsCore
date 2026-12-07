package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\b`\u0018\u00002\u00020\u0001J\u001d\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\b\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H&¢\u0006\u0004\b\b\u0010\u0007JK\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u00052\b\b\u0002\u0010\f\u001a\u00020\u00052\b\b\u0002\u0010\r\u001a\u00020\u00052\u000e\u0010\u000f\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u000eH&¢\u0006\u0004\b\u0010\u0010\u0011JA\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u00052\b\b\u0002\u0010\r\u001a\u00020\u00052\u000e\u0010\u000f\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u000eH&¢\u0006\u0004\b\u0012\u0010\u0013J)\u0010\u0014\u001a\u00020\u00052\b\b\u0002\u0010\f\u001a\u00020\u00052\u000e\u0010\u000f\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u000eH&¢\u0006\u0004\b\u0014\u0010\u0015J?\u0010\u0017\u001a\u00020\u00052\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\t0\u00022\u0006\u0010\r\u001a\u00020\u00052\b\b\u0002\u0010\f\u001a\u00020\u00052\u000e\u0010\u000f\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u000eH&¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/oplus/aiunit/vision/mpn;", "", "", "Lcom/oplus/aiunit/vision/mx9;", "data", "", "e", "(Ljava/util/List;)I", "b", "", "startIndex", "limit", "dataType", "eventCacheStatus", "Ljava/lang/Class;", "clazz", "d", "(JIIILjava/lang/Class;)Ljava/util/List;", "c", "(JIILjava/lang/Class;)Ljava/util/List;", "f", "(ILjava/lang/Class;)I", "ids", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/util/List;IILjava/lang/Class;)I", "core-statistics_release"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes12.dex */
public interface mpn {
    int a(@NotNull List<Long> ids, int eventCacheStatus, int dataType, @NotNull Class<? extends mx9> clazz);

    int b(@NotNull List<? extends mx9> data);

    @Nullable
    List<mx9> c(long startIndex, int limit, int eventCacheStatus, @NotNull Class<? extends mx9> clazz);

    @Nullable
    List<mx9> d(long startIndex, int limit, int dataType, int eventCacheStatus, @NotNull Class<? extends mx9> clazz);

    int e(@NotNull List<? extends mx9> data);

    int f(int dataType, @NotNull Class<? extends mx9> clazz);
}
