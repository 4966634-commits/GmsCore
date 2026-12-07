package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.sports.recommend.bean.Data2;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\t\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00040\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\t¢\u0006\u0004\b\u000b\u0010\fJ-\u0010\u0011\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u0006¢\u0006\u0004\b\u0011\u0010\u0012J\u001d\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/oplus/aiunit/vision/btf;", "", "<init>", "()V", "Lcom/heytap/sports/recommend/bean/Data2;", "data", "", "d", "(Lcom/heytap/sports/recommend/bean/Data2;)Z", "", "recommendations", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/util/List;)Ljava/util/List;", "isFlyer", "isPrimary", "isFamilyDevice", "isSportAppInstalled", "c", "(ZZZZ)Z", "", "updateTimeSeconds", "", "startOfTodayMillis", "b", "(IJ)Z", "recommend_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRecommendPolicy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RecommendPolicy.kt\ncom/heytap/sports/recommend/util/RecommendPolicy\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,30:1\n827#2:31\n855#2,2:32\n*S KotlinDebug\n*F\n+ 1 RecommendPolicy.kt\ncom/heytap/sports/recommend/util/RecommendPolicy\n*L\n14#1:31\n14#1:32,2\n*E\n"})
/* loaded from: classes7.dex */
public final class btf {

    @NotNull
    public static final btf a = new btf();

    @NotNull
    public final List<Data2> a(@NotNull List<Data2> recommendations) {
        Intrinsics.checkNotNullParameter(recommendations, "recommendations");
        ArrayList arrayList = new ArrayList();
        for (Object obj : recommendations) {
            if (!d((Data2) obj)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final boolean b(int updateTimeSeconds, long startOfTodayMillis) {
        return ((long) updateTimeSeconds) * 1000 <= startOfTodayMillis;
    }

    public final boolean c(boolean isFlyer, boolean isPrimary, boolean isFamilyDevice, boolean isSportAppInstalled) {
        return isFlyer && isPrimary && !isFamilyDevice && isSportAppInstalled;
    }

    public final boolean d(@NotNull Data2 data) {
        Intrinsics.checkNotNullParameter(data, "data");
        if (data.getSportModeType() == 209) {
            return true;
        }
        String courseJsonData = data.getCourseJsonData();
        return (courseJsonData == null || StringsKt.isBlank(courseJsonData)) ? false : true;
    }
}
