package com.oplus.aiunit.vision;

import com.heytap.health.watch.watchface.business.watchfacecenter.net.bean.WatchFaceHomeInfoResp;
import com.heytap.health.watch.watchface.proto.Proto;
import com.heytap.theme.watch.domain.dto.request.AppImpInfo;
import com.heytap.theme.watch.domain.dto.response.BulletinDto;
import com.heytap.theme.watch.domain.dto.response.DownloadDto;
import com.heytap.theme.watch.domain.dto.response.ProductItemListDto;
import com.heytap.theme.watch.domain.dto.response.common.ResponsesBody;
import java.util.List;

/* loaded from: classes2.dex */
public interface sq9 {
    ocd<az> a(Proto.DeviceInfo deviceInfo);

    ocd<Boolean> b();

    ocd<ResponsesBody<DownloadDto>> c(long j, String str);

    ocd<WatchFaceHomeInfoResp> d(int i, int i2);

    ocd<WatchFaceHomeInfoResp> e(int i, int i2);

    ocd<BulletinDto> f();

    ocd<y0p> g(String str, String str2);

    ocd<ProductItemListDto> h(List<AppImpInfo> list);
}
