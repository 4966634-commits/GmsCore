package com.oplus.aiunit.vision;

import android.text.TextUtils;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.watch.watchface.datamanager.base.BaseWatchFaceBean;
import com.heytap.theme.watch.domain.dto.response.ProductItemListDto;
import com.heytap.theme.watch.domain.dto.response.ThemewPicDto;
import com.heytap.theme.watch.domain.dto.response.ThemewProductItemDto;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001cB\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J/\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJC\u0010\u0017\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\b0\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J;\u0010\u0019\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\b0\u0013H\u0002¢\u0006\u0004\b\u0019\u0010\u001a¨\u0006\u001d"}, d2 = {"Lcom/oplus/aiunit/vision/z4p;", "Lcom/oplus/aiunit/vision/pbd;", "Lcom/oplus/aiunit/vision/u51;", "baseDataManager", "<init>", "(Lcom/oplus/aiunit/vision/u51;)V", "", "eventType", "", "wfUnique", "wfVersion", "Lcom/heytap/theme/watch/domain/dto/response/ProductItemListDto;", "info", "", "R", "(ILjava/lang/String;Ljava/lang/String;Lcom/heytap/theme/watch/domain/dto/response/ProductItemListDto;)V", "", "Lcom/heytap/theme/watch/domain/dto/response/ThemewPicDto;", "previewPic", "", "previewUrls", "Lcom/heytap/theme/watch/domain/dto/response/ThemewProductItemDto;", "themewProductItemDto", "U", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lcom/heytap/theme/watch/domain/dto/response/ThemewProductItemDto;)V", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", "j", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class z4p extends pbd {
    public static final int k = 8;

    public z4p(@Nullable u51 u51Var) {
        super(u51Var);
    }

    @Override // com.oplus.aiunit.vision.pbd
    /* renamed from: R */
    public void T(int eventType, @NotNull String wfUnique, @NotNull String wfVersion, @NotNull ProductItemListDto info) {
        Intrinsics.checkNotNullParameter(wfUnique, "wfUnique");
        Intrinsics.checkNotNullParameter(wfVersion, "wfVersion");
        Intrinsics.checkNotNullParameter(info, "info");
        hnp.a("WearOs4SyncEventHelper", "[installOrUpdateWatchFace] eventType " + eventType + " wfUnique " + wfUnique + " wfVersion " + wfVersion);
        ThemewProductItemDto themewProductItemDto = n(info.getItems()).get(wfUnique);
        if (themewProductItemDto == null) {
            hnp.a("WearOs4SyncEventHelper", "[installOrUpdateWatchFace] request watchface resource error.");
            return;
        }
        ArrayList arrayList = new ArrayList();
        List<ThemewPicDto> previewPic = themewProductItemDto.getPreviewPic();
        if (eventType == 2) {
            Intrinsics.checkNotNull(previewPic);
            U(wfUnique, wfVersion, previewPic, arrayList, themewProductItemDto);
        } else {
            u51 u51Var = this.f;
            Intrinsics.checkNotNull(u51Var, "null cannot be cast to non-null type com.heytap.health.watch.watchface.datamanager.wearos4.WearOs4DataManager");
            ((t4p) u51Var).m0(wfUnique, String.valueOf(themewProductItemDto.getVersionCode()));
            Intrinsics.checkNotNull(previewPic);
            V(wfUnique, wfVersion, previewPic, arrayList);
        }
        h7l.a(-1, 4);
        cxe.e().h();
    }

    public final void U(String wfUnique, String wfVersion, List<? extends ThemewPicDto> previewPic, List<String> previewUrls, ThemewProductItemDto themewProductItemDto) {
        hnp.a("WearOs4SyncEventHelper", "[installWatchFace] wfUnique " + wfUnique + " ,device wfVersion " + wfVersion + " net wfVersion " + themewProductItemDto.getVersionCode());
        u51 u51Var = this.f;
        Intrinsics.checkNotNull(u51Var, "null cannot be cast to non-null type com.heytap.health.watch.watchface.datamanager.wearos4.WearOs4DataManager");
        ((t4p) u51Var).m0(wfUnique, String.valueOf(themewProductItemDto.getVersionCode()));
    }

    public final void V(String wfUnique, String wfVersion, List<? extends ThemewPicDto> previewPic, List<String> previewUrls) {
        hnp.a("WearOs4SyncEventHelper", "[updateWatchFace] wfUnique " + wfUnique + " ,wfVersion " + wfVersion);
        BaseWatchFaceBean baseWatchFaceBeanB = nto.b(wfUnique);
        baseWatchFaceBeanB.setWfVersion(wfVersion);
        Iterator<? extends ThemewPicDto> it = previewPic.iterator();
        while (it.hasNext()) {
            String url = it.next().getUrl();
            Intrinsics.checkNotNullExpressionValue(url, "getUrl(...)");
            previewUrls.add(url);
        }
        baseWatchFaceBeanB.setLowPower(true);
        baseWatchFaceBeanB.setPreviewUrls(previewUrls);
        for (BaseWatchFaceBean baseWatchFaceBean : this.h) {
            baseWatchFaceBean.setCurrent(TextUtils.equals(baseWatchFaceBean.getWfUnique(), wfUnique));
        }
    }
}
