package com.oplus.aiunit.vision;

import android.text.TextUtils;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.base.text.GsonUtil;
import com.heytap.health.watch.watchface.datamanager.base.BaseWatchFaceBean;
import com.heytap.health.watch.watchface.proto.Proto;
import com.heytap.health.watchface.business.creation.category.template.install.TemplateInstallConfig;
import com.heytap.theme.watch.domain.dto.response.ProductItemListDto;
import com.heytap.theme.watch.domain.dto.response.ThemewPicDto;
import com.heytap.theme.watch.domain.dto.response.ThemewProductItemDto;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\b\u0007\u0018\u0000 )2\u00020\u0001:\u0001*B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ%\u0010\u0011\u001a\u0006\u0012\u0002\b\u00030\u00102\u0010\u0010\u000f\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0018\u00010\rH\u0014¢\u0006\u0004\b\u0011\u0010\u0012J%\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u00132\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0019\u0010\u0018\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u0018\u0010\u0019J!\u0010\u001a\u001a\u00020\n2\u0010\u0010\u000f\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0018\u00010\rH\u0014¢\u0006\u0004\b\u001a\u0010\u001bJ7\u0010#\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\u001e2\u0006\u0010!\u001a\u00020\u001e2\u0006\u0010\"\u001a\u00020\u0013H\u0016¢\u0006\u0004\b#\u0010$J1\u0010'\u001a\u00020\u001e2\u0006\u0010%\u001a\u00020\u001e2\u0006\u0010&\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u001e2\b\u0010 \u001a\u0004\u0018\u00010\u001eH\u0002¢\u0006\u0004\b'\u0010(¨\u0006+"}, d2 = {"Lcom/oplus/aiunit/vision/av7;", "Lcom/oplus/aiunit/vision/ubd;", "Lcom/oplus/aiunit/vision/u51;", "baseDataManager", "<init>", "(Lcom/oplus/aiunit/vision/u51;)V", "", "isNormalWfMsg", "Lcom/heytap/health/watch/watchface/proto/Proto$WatchFaceMessage;", "message", "", "D", "(ZLcom/heytap/health/watch/watchface/proto/Proto$WatchFaceMessage;)V", "", "Lcom/heytap/health/watch/watchface/datamanager/base/BaseWatchFaceBean;", "favorites", "Lcom/oplus/aiunit/vision/ocd;", ExifInterface.LONGITUDE_WEST, "(Ljava/util/List;)Lcom/oplus/aiunit/vision/ocd;", "Lcom/heytap/theme/watch/domain/dto/response/ProductItemListDto;", "watchFaceInfoResp", "faceList", "n", "(Lcom/heytap/theme/watch/domain/dto/response/ProductItemListDto;Ljava/util/List;)V", "x", "(Lcom/heytap/health/watch/watchface/proto/Proto$WatchFaceMessage;)V", "X", "(Ljava/util/List;)V", "", "eventType", "", "wfUnique", "wfPkgName", "wfVersion", "info", "o", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/heytap/theme/watch/domain/dto/response/ProductItemListDto;)V", "defaultTemplateId", "creationWfType", "a0", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "f", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class av7 extends ubd {
    public static final int g = 8;

    public av7(@Nullable u51 u51Var) {
        super(u51Var);
    }

    public static final Boolean b0(Object[] objArr) {
        return Boolean.TRUE;
    }

    @Override // com.oplus.aiunit.vision.ubd, com.oplus.aiunit.vision.m91
    public void D(boolean isNormalWfMsg, @NotNull Proto.WatchFaceMessage message) {
        Intrinsics.checkNotNullParameter(message, "message");
        hnp.a("FitSyncEventHelper", "wfEntityToWfBean " + isNormalWfMsg);
        List<Proto.WfEntity> listF = f(message);
        Proto.SyncEventMessage syncEventMsg = message.getEnhanceBody().getSyncEventMsg();
        Y(syncEventMsg, this.d);
        this.d.setMaxCount(syncEventMsg.getMaxCount());
        z(isNormalWfMsg, listF);
        A(this.c);
    }

    @Override // com.oplus.aiunit.vision.ubd, com.oplus.aiunit.vision.z91
    @NotNull
    public ocd<?> W(@Nullable List<BaseWatchFaceBean> favorites) {
        b0n b0nVar = b0n.a;
        Proto.DeviceInfo mDeviceInfo = this.b;
        Intrinsics.checkNotNullExpressionValue(mDeviceInfo, "mDeviceInfo");
        ocd<Boolean> ocdVarB = b0nVar.b(mDeviceInfo);
        qkp qkpVarB = tkp.b(this.b.getModel());
        String deviceMac = this.b.getDeviceMac();
        Intrinsics.checkNotNullExpressionValue(deviceMac, "getDeviceMac(...)");
        if (!qkpVarB.k0(deviceMac)) {
            return ocdVarB;
        }
        hnp.a("FitSyncEventHelper", "getPreloadObservables add video res download");
        ArrayList arrayList = new ArrayList();
        nio nioVar = nio.a;
        Proto.DeviceInfo mDeviceInfo2 = this.b;
        Intrinsics.checkNotNullExpressionValue(mDeviceInfo2, "mDeviceInfo");
        arrayList.add(nioVar.b(mDeviceInfo2, false).o0(Boolean.FALSE));
        arrayList.add(ocdVarB);
        ocd<?> ocdVarC1 = ocd.c1(arrayList, new g98() { // from class: com.oplus.aiunit.vision.zu7
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return av7.b0((Object[]) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(ocdVarC1, "zip(...)");
        return ocdVarC1;
    }

    @Override // com.oplus.aiunit.vision.z91
    public void X(@Nullable List<BaseWatchFaceBean> favorites) {
    }

    public final String a0(String defaultTemplateId, int creationWfType, String wfUnique, String wfPkgName) {
        hnp.a("FitSyncEventHelper", "generateDefaultPreview creationWfType " + creationWfType + " wfUnique " + wfUnique + " wfPkgName " + wfPkgName);
        String strH = this.a.n().H();
        StringBuilder sb = new StringBuilder();
        sb.append(strH);
        sb.append("/");
        sb.append(defaultTemplateId);
        sb.append("/images/preview.png");
        String string = sb.toString();
        if (!new File(string).exists()) {
            hnp.b("FitSyncEventHelper", "generateAndGetDefaultPreview not exist preview path " + string);
        }
        dc4 dc4Var = new dc4();
        dc4Var.a = this.e;
        dc4Var.d = string;
        dc4Var.h = creationWfType;
        dc4Var.b = wfUnique;
        dc4Var.k = wfPkgName;
        dc4Var.i = GsonUtil.e(new TemplateInstallConfig(defaultTemplateId, null, null, null, null, null, null, null, null, null, null, false, null, null, 16382, null));
        dc4Var.g = eb4.a().k() - 1;
        eb4.a().o(dc4Var);
        hnp.a("FitSyncEventHelper", "insert record " + dc4Var);
        return string;
    }

    @Override // com.oplus.aiunit.vision.z91, com.oplus.aiunit.vision.m91
    public void n(@NotNull ProductItemListDto watchFaceInfoResp, @NotNull List<BaseWatchFaceBean> faceList) {
        String strE;
        Intrinsics.checkNotNullParameter(watchFaceInfoResp, "watchFaceInfoResp");
        Intrinsics.checkNotNullParameter(faceList, "faceList");
        hnp.a("FitSyncEventHelper", "[handleNetResSuccess] watchFaceInfoResp = " + watchFaceInfoResp);
        Map<String, ThemewProductItemDto> mapJ = j(watchFaceInfoResp.getItems());
        hnp.a("FitSyncEventHelper", "[handleNetResSuccess] faceList = " + faceList.size());
        for (BaseWatchFaceBean baseWatchFaceBean : faceList) {
            Intrinsics.checkNotNullExpressionValue(baseWatchFaceBean, "next(...)");
            BaseWatchFaceBean baseWatchFaceBean2 = baseWatchFaceBean;
            String wfUnique = baseWatchFaceBean2.getWfUnique();
            String wfPkgName = baseWatchFaceBean2.getWfPkgName();
            ThemewProductItemDto themewProductItemDto = mapJ.get(wfUnique);
            if (themewProductItemDto != null) {
                baseWatchFaceBean2.setWfName(themewProductItemDto.getAppName());
                baseWatchFaceBean2.setWfNameEn(themewProductItemDto.getAppName());
                baseWatchFaceBean2.setMasterId(themewProductItemDto.getMasterId());
                baseWatchFaceBean2.setVersionId(themewProductItemDto.getVersionId());
                baseWatchFaceBean2.setSize(themewProductItemDto.getFileSize());
                baseWatchFaceBean2.setJumpUrl(themewProductItemDto.getJumpUrl());
            }
            ArrayList arrayList = new ArrayList();
            if (bc4.f(this.a, wfUnique, wfPkgName)) {
                baseWatchFaceBean2.setCreationWf(true);
                int iA = bc4.a(this.a, wfUnique, wfPkgName);
                List<dc4> listW = eb4.a().w(iA, this.e);
                hnp.a("FitSyncEventHelper", "[handleResSuccess] creationWfType:" + iA + ",records " + listW);
                if (listW != null) {
                    if (iA != 3) {
                        sz3 sz3Var = sz3.a;
                        if (!sz3Var.q(wfPkgName)) {
                            Iterator<dc4> it = listW.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    break;
                                }
                                dc4 next = it.next();
                                if (TextUtils.equals(next.b, baseWatchFaceBean2.getStyleUnique())) {
                                    String preview = next.d;
                                    Intrinsics.checkNotNullExpressionValue(preview, "preview");
                                    arrayList.add(preview);
                                    break;
                                }
                            }
                        } else {
                            if (sz3Var.s(wfPkgName)) {
                                String strE2 = this.a.n().E();
                                v4n v4nVar = v4n.a;
                                strE = v4nVar.g(wfPkgName, v4nVar.c(strE2, wfPkgName));
                            } else {
                                Intrinsics.checkNotNull(wfPkgName);
                                strE = sz3Var.e(wfPkgName);
                            }
                            baseWatchFaceBean2.setWfName(strE);
                            Iterator<dc4> it2 = listW.iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    dc4 next2 = it2.next();
                                    if (TextUtils.equals(next2.b, wfUnique)) {
                                        String preview2 = next2.d;
                                        Intrinsics.checkNotNullExpressionValue(preview2, "preview");
                                        arrayList.add(preview2);
                                        break;
                                    }
                                } else if (TextUtils.equals(wfPkgName, "com.heytap.wearable.enginewf.creation.template_1")) {
                                    Intrinsics.checkNotNull(wfUnique);
                                    String strA0 = a0("creation_album_001", iA, wfUnique, wfPkgName);
                                    String strH = this.a.n().H();
                                    v4n v4nVar2 = v4n.a;
                                    baseWatchFaceBean2.setWfName(v4nVar2.g("creation_album_001", v4nVar2.k(strH, "creation_album_001")));
                                    hnp.a("FitSyncEventHelper", "[handleResSuccess] default wfName:" + baseWatchFaceBean2.getWfName());
                                    arrayList.add(strA0);
                                }
                            }
                        }
                    } else {
                        Iterator<dc4> it3 = listW.iterator();
                        while (it3.hasNext()) {
                            String preview3 = it3.next().d;
                            Intrinsics.checkNotNullExpressionValue(preview3, "preview");
                            arrayList.add(preview3);
                        }
                    }
                }
            } else {
                hnp.a("FitSyncEventHelper", "[handleResSuccess] onlineBean:" + themewProductItemDto);
                if (themewProductItemDto != null) {
                    String thumbnailPic = themewProductItemDto.getThumbnailPic();
                    List<ThemewPicDto> previewPic = themewProductItemDto.getPreviewPic();
                    if (previewPic != null) {
                        Iterator<ThemewPicDto> it4 = previewPic.iterator();
                        while (it4.hasNext()) {
                            String url = it4.next().getUrl();
                            Intrinsics.checkNotNullExpressionValue(url, "getUrl(...)");
                            arrayList.add(url);
                        }
                    }
                    if (arrayList.isEmpty()) {
                        Intrinsics.checkNotNull(thumbnailPic);
                        arrayList.add(thumbnailPic);
                    }
                }
            }
            if (!arrayList.isEmpty() && (baseWatchFaceBean2.getPreviewUrls() == null || baseWatchFaceBean2.getPreviewUrls().isEmpty())) {
                baseWatchFaceBean2.setPreviewUrls(arrayList);
            }
        }
        v(3);
    }

    @Override // com.oplus.aiunit.vision.z91, com.oplus.aiunit.vision.m91
    /* renamed from: o */
    public void q(int eventType, @NotNull String wfUnique, @NotNull String wfPkgName, @NotNull String wfVersion, @NotNull ProductItemListDto info) {
        Intrinsics.checkNotNullParameter(wfUnique, "wfUnique");
        Intrinsics.checkNotNullParameter(wfPkgName, "wfPkgName");
        Intrinsics.checkNotNullParameter(wfVersion, "wfVersion");
        Intrinsics.checkNotNullParameter(info, "info");
        sz3 sz3Var = sz3.a;
        if (!sz3Var.q(wfPkgName) || !sz3Var.s(wfPkgName)) {
            super.q(eventType, wfUnique, wfPkgName, wfVersion, info);
            return;
        }
        BaseWatchFaceBean baseWatchFaceBeanA = nto.a(this.a, wfUnique);
        hnp.g("FitSyncEventHelper", "installOrUpdateWatchFace template update info " + baseWatchFaceBeanA);
        if (baseWatchFaceBeanA != null) {
            baseWatchFaceBeanA.setWfPkgName(wfPkgName);
            baseWatchFaceBeanA.setWfVersion(wfVersion);
            baseWatchFaceBeanA.setWfCategory(1);
            baseWatchFaceBeanA.setCreationWf(true);
            String strE = this.a.n().E();
            v4n v4nVar = v4n.a;
            baseWatchFaceBeanA.setWfName(v4nVar.g(wfPkgName, v4nVar.c(strE, wfPkgName)));
        }
        v(4);
    }

    @Override // com.oplus.aiunit.vision.z91, com.oplus.aiunit.vision.m91
    public void x(@Nullable Proto.WatchFaceMessage message) {
    }
}
