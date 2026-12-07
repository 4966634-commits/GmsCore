package com.oplus.aiunit.vision;

import android.text.TextUtils;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.callback.ICommonListener;
import com.heytap.databaseengine.callback.IDataOperateListener;
import com.heytap.databaseengine.model.SpaceCardMetaData;
import com.heytap.databaseengine.model.SpaceInfo;
import com.heytap.databaseengineservice.db.table.space.DBSpaceInfo;
import com.heytap.sportwatch.proto.ScreenMirrorSportProto;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\f\u001a\u00020\u000b2\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u000e\u001a\u00020\u000b2\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000e\u0010\u000fJ3\u0010\u0014\u001a\u00020\u000b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u0012\u001a\u0004\u0018\u00010\u00102\b\u0010\b\u001a\u0004\u0018\u00010\u00132\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0014\u0010\u0015JA\u0010\u0016\u001a\u00020\u000b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u0012\u001a\u0004\u0018\u00010\u00102\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0018¨\u0006\u001a"}, d2 = {"Lcom/oplus/aiunit/vision/nuj;", "", "<init>", "()V", "", "Lcom/heytap/databaseengine/model/SpaceInfo;", "spaceInfoList", "Lcom/heytap/databaseengine/callback/IDataOperateListener;", "listener", "Lcom/oplus/aiunit/vision/guj;", "spaceDao", "", "c", "(Ljava/util/List;Lcom/heytap/databaseengine/callback/IDataOperateListener;Lcom/oplus/aiunit/vision/guj;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/databaseengine/callback/IDataOperateListener;Lcom/oplus/aiunit/vision/guj;)V", "", "pageCode", "cardCode", "Lcom/heytap/databaseengine/callback/ICommonListener;", "d", "(Ljava/lang/String;Ljava/lang/String;Lcom/heytap/databaseengine/callback/ICommonListener;Lcom/oplus/aiunit/vision/guj;)V", "b", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/heytap/databaseengine/callback/IDataOperateListener;Lcom/oplus/aiunit/vision/guj;)V", "Ljava/util/List;", "mBlanketDataReturn", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSpaceInfoHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SpaceInfoHelper.kt\ncom/heytap/databaseengineservice/servicehelper/SpaceInfoHelper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,223:1\n1869#2,2:224\n1869#2,2:226\n*S KotlinDebug\n*F\n+ 1 SpaceInfoHelper.kt\ncom/heytap/databaseengineservice/servicehelper/SpaceInfoHelper\n*L\n114#1:224,2\n190#1:226,2\n*E\n"})
/* loaded from: classes8.dex */
public final class nuj {

    @NotNull
    public static final nuj a = new nuj();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<Object> mBlanketDataReturn = new ArrayList();

    public final void a(@Nullable IDataOperateListener listener, @NotNull guj spaceDao) {
        Intrinsics.checkNotNullParameter(spaceDao, "spaceDao");
        wm4.c("SpaceInfoHelper", "deleteSpaceInfo");
        if (listener == null) {
            wm4.d("SpaceInfoHelper", "insertSpaceInfo listener is null");
            return;
        }
        try {
            int iC = spaceDao.c();
            wm4.c("SpaceInfoHelper", "deleteSpaceInfo end, delete count: " + iC);
            xwa.b(listener, iC > 0 ? 0 : 101003, mBlanketDataReturn);
        } catch (Exception e) {
            wm4.b("SpaceInfoHelper", "deleteSpaceInfo exception, message:" + e.getMessage());
            xwa.b(listener, 101003, mBlanketDataReturn);
        }
    }

    public final void b(@Nullable String pageCode, @Nullable String cardCode, @NotNull List<? extends SpaceInfo> spaceInfoList, @Nullable IDataOperateListener listener, @NotNull guj spaceDao) {
        Intrinsics.checkNotNullParameter(spaceInfoList, "spaceInfoList");
        Intrinsics.checkNotNullParameter(spaceDao, "spaceDao");
        wm4.c("SpaceInfoHelper", "insertOrUpdateSpaceInfo");
        if (listener == null) {
            wm4.d("SpaceInfoHelper", "insertOrUpdateSpaceInfo, listener is null");
            return;
        }
        if (pageCode != null) {
            try {
                if (pageCode.length() != 0) {
                    List<DBSpaceInfo> listQuery = TextUtils.isEmpty(cardCode) ? spaceDao.query(pageCode) : spaceDao.e(pageCode, cardCode);
                    if (listQuery != null && (!listQuery.isEmpty())) {
                        wm4.c("SpaceInfoHelper", "insertOrUpdateSpaceInfo deleteList, delete count: " + spaceDao.a(listQuery));
                    }
                    if (spaceInfoList.isEmpty()) {
                        wm4.c("SpaceInfoHelper", "spaceInfoList is null or empty");
                        xwa.b(listener, 0, new ArrayList());
                        return;
                    }
                    ArrayList arrayList = new ArrayList();
                    for (SpaceInfo spaceInfo : spaceInfoList) {
                        DBSpaceInfo dBSpaceInfo = new DBSpaceInfo();
                        dBSpaceInfo.setStrategyCode(spaceInfo.getStrategyCode());
                        dBSpaceInfo.setCardCode(spaceInfo.getCardCode());
                        dBSpaceInfo.setContainerCode(spaceInfo.getContainerCode());
                        dBSpaceInfo.setContainerTitle(spaceInfo.getContainerTitle());
                        dBSpaceInfo.setContainerType(spaceInfo.getContainerType());
                        dBSpaceInfo.setDisplayEndTime(spaceInfo.getDisplayEndTime());
                        dBSpaceInfo.setDisplayStatTime(spaceInfo.getDisplayStatTime());
                        List<SpaceCardMetaData> materielList = spaceInfo.getMaterielList();
                        dBSpaceInfo.setMaterielList((materielList == null || materielList.isEmpty()) ? "" : nk8.g(spaceInfo.getMaterielList()));
                        dBSpaceInfo.setMoreTitle(spaceInfo.getMoreTitle());
                        dBSpaceInfo.setMoreJumplUrl(spaceInfo.getMoreJumpUrl());
                        dBSpaceInfo.setPageCode(spaceInfo.getPageCode());
                        dBSpaceInfo.setPriority(spaceInfo.getPriority());
                        arrayList.add(dBSpaceInfo);
                    }
                    List<Long> listB = spaceDao.b(arrayList);
                    wm4.c("SpaceInfoHelper", "insertOrUpdateSpaceInfo insertList, insert count:" + (listB != null ? Integer.valueOf(listB.size()) : null));
                    List<Long> list = listB;
                    if (list != null && !list.isEmpty()) {
                        xwa.b(listener, 0, listB);
                        return;
                    }
                    return;
                }
            } catch (Exception e) {
                wm4.b("SpaceInfoHelper", "insertOrUpdateSpaceInfo exception, message:" + e.getMessage());
                xwa.b(listener, 101001, mBlanketDataReturn);
                return;
            }
        }
        wm4.d("SpaceInfoHelper", "insertOrUpdateSpaceInfo, pageCode is null or empty!");
        xwa.b(listener, ScreenMirrorSportProto.ScreenMirrorResultCode.SCREEN_MIRROR_RESULT_FAILED_VALUE, mBlanketDataReturn);
    }

    public final void c(@Nullable List<? extends SpaceInfo> spaceInfoList, @Nullable IDataOperateListener listener, @NotNull guj spaceDao) {
        Intrinsics.checkNotNullParameter(spaceDao, "spaceDao");
        wm4.c("SpaceInfoHelper", "insertSpaceInfo");
        if (listener == null) {
            wm4.d("SpaceInfoHelper", "insertSpaceInfo listener is null");
            return;
        }
        try {
            List<Long> listB = spaceDao.b(rw4.a.f(spaceInfoList));
            Intrinsics.checkNotNullExpressionValue(listB, "insertList(...)");
            wm4.c("SpaceInfoHelper", "insertSpaceInfo end, insert count:" + listB.size());
            if (listB.isEmpty()) {
                return;
            }
            xwa.b(listener, 0, listB);
        } catch (Exception e) {
            wm4.b("SpaceInfoHelper", "insertSpaceInfo exception, message:" + e.getMessage());
            xwa.b(listener, 101001, mBlanketDataReturn);
        }
    }

    public final void d(@Nullable String pageCode, @Nullable String cardCode, @Nullable ICommonListener listener, @NotNull guj spaceDao) {
        Intrinsics.checkNotNullParameter(spaceDao, "spaceDao");
        wm4.c("SpaceInfoHelper", "querySpaceByPageCode");
        if (listener == null) {
            wm4.d("SpaceInfoHelper", "querySpaceByPageCode, listener is null");
            return;
        }
        if (pageCode != null) {
            try {
                if (pageCode.length() != 0) {
                    List<DBSpaceInfo> listQuery = TextUtils.isEmpty(cardCode) ? spaceDao.query(pageCode) : spaceDao.e(pageCode, cardCode);
                    ArrayList arrayList = new ArrayList();
                    if (listQuery != null) {
                        for (DBSpaceInfo dBSpaceInfo : listQuery) {
                            SpaceInfo spaceInfo = new SpaceInfo();
                            spaceInfo.setStrategyCode(dBSpaceInfo.getStrategyCode());
                            spaceInfo.setCardCode(dBSpaceInfo.getCardCode());
                            spaceInfo.setContainerCode(dBSpaceInfo.getContainerCode());
                            spaceInfo.setContainerTitle(dBSpaceInfo.getContainerTitle());
                            spaceInfo.setContainerType(dBSpaceInfo.getContainerType());
                            spaceInfo.setDisplayEndTime(dBSpaceInfo.getDisplayEndTime());
                            spaceInfo.setDisplayStatTime(dBSpaceInfo.getDisplayStatTime());
                            spaceInfo.setMaterielList(nk8.d(dBSpaceInfo.getMaterielList(), SpaceCardMetaData.class));
                            spaceInfo.setMoreTitle(dBSpaceInfo.getMoreTitle());
                            spaceInfo.setMoreJumpUrl(dBSpaceInfo.getMoreJumplUrl());
                            spaceInfo.setPageCode(dBSpaceInfo.getPageCode());
                            spaceInfo.setPriority(dBSpaceInfo.getPriority());
                            arrayList.add(spaceInfo);
                        }
                    }
                    xwa.d(listener, 0, arrayList);
                    wm4.c("SpaceInfoHelper", "querySpaceByPageCode end");
                    return;
                }
            } catch (Exception e) {
                wm4.b("SpaceInfoHelper", "querySpaceByPageCode exception, message:" + e.getMessage());
                xwa.a(listener, 101002, mBlanketDataReturn);
                return;
            }
        }
        wm4.d("SpaceInfoHelper", "querySpaceByPageCode, spaceId is null or empty!");
        xwa.a(listener, ScreenMirrorSportProto.ScreenMirrorResultCode.SCREEN_MIRROR_RESULT_FAILED_VALUE, mBlanketDataReturn);
    }
}
