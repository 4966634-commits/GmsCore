package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.CommonBackBean;
import java.time.ZoneId;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\u001a\u001d\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00022\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0015\u0010\b\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/heytap/databaseengine/model/CommonBackBean;", "result", "", "", "b", "(Lcom/heytap/databaseengine/model/CommonBackBean;)Ljava/util/List;", "", "time", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(J)J", "home_impl_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class xhn {
    public static final long a(long j) {
        return w45.g(j).minusDays(1L).atStartOfDay().atZone(ZoneId.systemDefault()).toInstant().toEpochMilli();
    }

    @NotNull
    public static final List<Object> b(@NotNull CommonBackBean result) {
        Intrinsics.checkNotNullParameter(result, "result");
        if (result.getErrorCode() != 0 || !(result.getObj() instanceof List)) {
            return CollectionsKt.emptyList();
        }
        Object obj = result.getObj();
        List<Object> list = obj instanceof List ? (List) obj : null;
        return list == null ? CollectionsKt.emptyList() : list;
    }
}
