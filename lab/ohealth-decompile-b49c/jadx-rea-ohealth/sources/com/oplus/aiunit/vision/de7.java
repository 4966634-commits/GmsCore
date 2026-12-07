package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/oplus/aiunit/vision/de7;", "", "<init>", "()V", "", "Lcom/oplus/aiunit/vision/y8b;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Ljava/util/List;", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class de7 {
    @NotNull
    public final List<MapStyle> a() {
        Context contextA = jf8.a();
        Integer numValueOf = Integer.valueOf(com.heytap.sports.R$drawable.ic_map_style_satellite);
        String string = contextA.getString(com.heytap.sports.R$string.sports_map_satellite);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        MapStyle mapStyle = new MapStyle(2, null, null, false, numValueOf, string, 6, null);
        Integer numValueOf2 = Integer.valueOf(com.heytap.sports.R$drawable.ic_map_style_normal);
        String string2 = contextA.getString(com.heytap.sports.R$string.sports_map_normal_v2);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        String str = null;
        MapStyle mapStyle2 = new MapStyle(1, null, str, false, numValueOf2, string2, 14, null);
        Integer numValueOf3 = Integer.valueOf(com.heytap.sports.R$drawable.ic_map_style_navi);
        String string3 = contextA.getString(com.heytap.sports.R$string.sports_map_navi);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        return CollectionsKt.listOf((Object[]) new MapStyle[]{mapStyle, mapStyle2, new MapStyle(3, str, null, false, numValueOf3, string3, 14, null)});
    }
}
