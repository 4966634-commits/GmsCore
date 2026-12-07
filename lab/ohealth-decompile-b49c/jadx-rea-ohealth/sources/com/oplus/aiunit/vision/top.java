package com.oplus.aiunit.vision;

import com.heytap.health.network.core.BaseResponse;
import com.heytap.health.watch.watchface.business.mine.sharecode.redeem.model.RedeemResourceResp;
import com.heytap.health.watch.watchface.business.watchfacecenter.net.bean.WatchFaceHomeInfoResp;
import com.heytap.health.watch.watchface.datamanager.base.WatchDetailInfo;
import com.heytap.health.watch.watchface.network.bean.share.PreSignUploadReq;
import com.heytap.health.watch.watchface.network.bean.share.PreSignUploadResp;
import com.heytap.health.watch.watchface.network.bean.share.QueryMyShareCodesReq;
import com.heytap.health.watch.watchface.network.bean.share.QueryResourceByCodeReq;
import com.heytap.health.watch.watchface.network.bean.share.ReportDownloadReq;
import com.heytap.health.watch.watchface.network.bean.share.ReportDownloadResp;
import com.heytap.health.watch.watchface.network.bean.share.ShareCreateReq;
import com.heytap.health.watch.watchface.network.bean.share.ShareCreateResp;
import com.heytap.health.watch.watchface.network.bean.share.ShareStatusReq;
import com.heytap.health.watch.watchface.network.bean.share.ShareStatusResp;
import com.heytap.health.watch.watchface.network.bean.share.UserUpdateShareStatusReq;
import com.heytap.health.watch.watchface.network.bean.share.UserUpdateShareStatusResp;
import com.heytap.health.watchface.network.bean.ShareCodeDto;
import com.heytap.theme.watch.domain.dto.response.BulletinDto;
import com.heytap.theme.watch.domain.dto.response.DownloadDto;
import com.heytap.theme.watch.domain.dto.response.ProductItemListDto;
import com.heytap.theme.watch.domain.dto.response.common.ResponsesBody;
import java.util.List;
import java.util.Map;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;

/* loaded from: classes2.dex */
public interface top {
    @y1e
    ocd<ResponseBody> a(@h4o String str, @uq8("x-amz-server-side-encryption") String str2, @uq8("content-md5") String str3, @gy1 RequestBody requestBody);

    @x1e("share/queryStatus")
    ocd<ResponsesBody<ShareStatusResp>> b(@gy1 ShareStatusReq shareStatusReq);

    @x1e("share/create")
    ocd<ResponsesBody<ShareCreateResp>> c(@gy1 ShareCreateReq shareCreateReq);

    @x1e("share/reportDownload")
    ocd<ResponsesBody<ReportDownloadResp>> d(@gy1 ReportDownloadReq reportDownloadReq);

    @x1e("share/getPreSignUpload")
    ocd<ResponsesBody<List<PreSignUploadResp>>> e(@gy1 List<PreSignUploadReq> list);

    @x1e("local/res")
    ocd<ProductItemListDto> f(@gy1 Object obj);

    @x1e("share/queryMyShareCodes")
    ocd<ResponsesBody<List<ShareCodeDto>>> g(@gy1 QueryMyShareCodesReq queryMyShareCodesReq);

    @x1e("new/home")
    ocd<WatchFaceHomeInfoResp> h(@gy1 Object obj);

    @x1e("res")
    ocd<WatchFaceHomeInfoResp> i(@gy1 Object obj);

    @x1e("bulletin")
    ocd<BulletinDto> j(@gy1 Object obj);

    @x1e("v1/c2s/device/new/queryDeviceModelDetail")
    ocd<BaseResponse<WatchDetailInfo>> k(@gy1 Map<String, String> map);

    @x1e("share/queryResourceByCode")
    ocd<ResponsesBody<RedeemResourceResp>> l(@gy1 QueryResourceByCodeReq queryResourceByCodeReq);

    @x1e("download")
    ocd<ResponsesBody<DownloadDto>> m(@gy1 Object obj);

    @x1e("share/userUpdateStatus")
    ocd<ResponsesBody<UserUpdateShareStatusResp>> n(@gy1 UserUpdateShareStatusReq userUpdateShareStatusReq);
}
