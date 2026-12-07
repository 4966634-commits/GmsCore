package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.watchface.network.bean.ShareCodeDto;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\f\u001a\b\u0012\u0004\u0012\u00020\n0\t2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\f\u0010\rJ-\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0004¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/oplus/aiunit/vision/xbi;", "", "<init>", "()V", "", "shareStatus", "", "b", "(I)Z", "", "Lcom/heytap/health/watchface/network/bean/ShareCodeDto;", "items", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/util/List;)Ljava/util/List;", "visibleEmpty", "hasMore", "autoLoadRounds", "maxRounds", "c", "(ZZII)Z", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nShareCodeListVisibilityPolicy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ShareCodeListVisibilityPolicy.kt\ncom/heytap/health/watch/watchface/business/mine/sharecode/model/ShareCodeListVisibilityPolicy\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,44:1\n774#2:45\n865#2,2:46\n*S KotlinDebug\n*F\n+ 1 ShareCodeListVisibilityPolicy.kt\ncom/heytap/health/watch/watchface/business/mine/sharecode/model/ShareCodeListVisibilityPolicy\n*L\n24#1:45\n24#1:46,2\n*E\n"})
/* loaded from: classes2.dex */
public final class xbi {

    @NotNull
    public static final xbi a = new xbi();

    @NotNull
    public final List<ShareCodeDto> a(@NotNull List<ShareCodeDto> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        ArrayList arrayList = new ArrayList();
        for (Object obj : items) {
            if (a.b(((ShareCodeDto) obj).getShareStatus())) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final boolean b(int shareStatus) {
        return shareStatus == 0 || shareStatus == 1 || shareStatus == 2 || shareStatus == 3 || shareStatus == 4 || shareStatus == 5;
    }

    public final boolean c(boolean visibleEmpty, boolean hasMore, int autoLoadRounds, int maxRounds) {
        return visibleEmpty && hasMore && autoLoadRounds < maxRounds;
    }
}
