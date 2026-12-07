package com.heytap.health.cervical_vertebra.sync;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.google.gson.Gson;
import com.heytap.databaseengine.api.SportHealthDataAPI;
import com.heytap.databaseengine.model.CommonBackBean;
import com.heytap.databaseengine.model.SportHealthData;
import com.heytap.databaseengine.model.cervicalspine.CervicalSpine;
import com.heytap.databaseengine.option.DataInsertOption;
import com.heytap.health.cervical_vertebra.bean.CervicalSpineHistoryReq;
import com.heytap.health.cervical_vertebra.bean.CervicalSpineHistoryRsp;
import com.heytap.health.rpc.RpcMsg;
import com.heytap.health.rpc.host.RespMsgResult;
import com.heytap.health.rpc.host.RpcMsgAPI;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.hnh;
import com.oplus.aiunit.vision.nk8;
import com.oplus.aiunit.vision.yv0;
import com.platform.account.webview.constant.Constants;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineName;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0003J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\r\u001a\u00020\u00042\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0002¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0012\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"Lcom/heytap/health/cervical_vertebra/sync/CervicalSpineSyncUtil;", "", "<init>", "()V", "", "e", "", "mStartTime", "d", "(J)V", "", "Lcom/heytap/health/cervical_vertebra/bean/CervicalSpineHistoryRsp$CervicalSpineDetail;", "rspData", "c", "(Ljava/util/List;)V", "Lkotlinx/coroutines/CoroutineScope;", "b", "Lkotlinx/coroutines/CoroutineScope;", "mCoroutineScope", "cervical_vertebra_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCervicalSpineSyncUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CervicalSpineSyncUtil.kt\ncom/heytap/health/cervical_vertebra/sync/CervicalSpineSyncUtil\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,173:1\n1869#2,2:174\n*S KotlinDebug\n*F\n+ 1 CervicalSpineSyncUtil.kt\ncom/heytap/health/cervical_vertebra/sync/CervicalSpineSyncUtil\n*L\n132#1:174,2\n*E\n"})
/* loaded from: classes8.dex */
public final class CervicalSpineSyncUtil {

    @NotNull
    public static final CervicalSpineSyncUtil a = new CervicalSpineSyncUtil();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final CoroutineScope mCoroutineScope = CoroutineScopeKt.CoroutineScope(Dispatchers.getIO().plus(new CoroutineName("CervicalSpineSyncUtil")));

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/heytap/health/cervical_vertebra/sync/CervicalSpineSyncUtil$a", "Lcom/oplus/aiunit/vision/yv0;", "Lcom/heytap/databaseengine/model/CommonBackBean;", "result", "", Constants.JS_VIP_NEXT_BTN_PRESS, "(Lcom/heytap/databaseengine/model/CommonBackBean;)V", "cervical_vertebra_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a extends yv0<CommonBackBean> {
        public final /* synthetic */ List<SportHealthData> i;

        public a(List<SportHealthData> list) {
            this.i = list;
        }

        @Override // com.oplus.aiunit.vision.yv0
        public void next(CommonBackBean result) {
            Intrinsics.checkNotNullParameter(result, "result");
            if (result.getErrorCode() == 0) {
                f2b.o("CervicalSpineSyncUtil", "insert cervical spine success detail list size = " + this.i.size());
                return;
            }
            f2b.g("CervicalSpineSyncUtil", "insert cervical spine failed detail list size = " + this.i.size() + ", error code = " + result.getErrorCode());
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/heytap/health/cervical_vertebra/sync/CervicalSpineSyncUtil$b", "Lcom/heytap/health/rpc/host/RpcMsgAPI$a;", "Lcom/heytap/health/rpc/host/b;", "result", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/health/rpc/host/b;)V", "cervical_vertebra_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nCervicalSpineSyncUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CervicalSpineSyncUtil.kt\ncom/heytap/health/cervical_vertebra/sync/CervicalSpineSyncUtil$syncCervicalSpineData$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,173:1\n1999#2,14:174\n*S KotlinDebug\n*F\n+ 1 CervicalSpineSyncUtil.kt\ncom/heytap/health/cervical_vertebra/sync/CervicalSpineSyncUtil$syncCervicalSpineData$1\n*L\n91#1:174,14\n*E\n"})
    public static final class b implements RpcMsgAPI.a {
        public final /* synthetic */ Ref.BooleanRef a;
        public final /* synthetic */ CervicalSpineHistoryReq b;

        public b(Ref.BooleanRef booleanRef, CervicalSpineHistoryReq cervicalSpineHistoryReq) {
            this.a = booleanRef;
            this.b = cervicalSpineHistoryReq;
        }

        @Override // com.heytap.health.rpc.host.RpcMsgAPI.b
        public void a(RespMsgResult result) {
            RpcMsg rspMsg;
            byte[] data;
            List<CervicalSpineHistoryRsp.CervicalSpineDetail> dataList;
            Intrinsics.checkNotNullParameter(result, "result");
            f2b.o("CervicalSpineSyncUtil", "get cervical spine data MsgResult msg=" + result);
            if (!result.c() || (rspMsg = result.getRspMsg()) == null || (data = rspMsg.getData()) == null) {
                return;
            }
            Ref.BooleanRef booleanRef = this.a;
            CervicalSpineHistoryReq cervicalSpineHistoryReq = this.b;
            Gson gson = new Gson();
            Charset charset = Charsets.UTF_8;
            CervicalSpineHistoryRsp cervicalSpineHistoryRsp = (CervicalSpineHistoryRsp) gson.fromJson(new String(data, charset), CervicalSpineHistoryRsp.class);
            f2b.c("CervicalSpineSyncUtil", "result:" + new String(data, charset) + ", rspData:" + cervicalSpineHistoryRsp);
            if (cervicalSpineHistoryRsp.getResultCode() != 1 || (dataList = cervicalSpineHistoryRsp.getDataList()) == null || !(!dataList.isEmpty())) {
                f2b.v("CervicalSpineSyncUtil", "get cervical spine data is fail or has no data");
                return;
            }
            List<CervicalSpineHistoryRsp.CervicalSpineDetail> dataList2 = cervicalSpineHistoryRsp.getDataList();
            CervicalSpineHistoryRsp.CervicalSpineDetail cervicalSpineDetail = null;
            Object next = null;
            f2b.v("CervicalSpineSyncUtil", "get cervical spine data size:" + (dataList2 != null ? Integer.valueOf(dataList2.size()) : null));
            booleanRef.element = cervicalSpineHistoryRsp.getHasMore();
            List<CervicalSpineHistoryRsp.CervicalSpineDetail> dataList3 = cervicalSpineHistoryRsp.getDataList();
            if (dataList3 != null) {
                Iterator<T> it = dataList3.iterator();
                if (it.hasNext()) {
                    next = it.next();
                    if (it.hasNext()) {
                        int startTime = ((CervicalSpineHistoryRsp.CervicalSpineDetail) next).getStartTime();
                        do {
                            Object next2 = it.next();
                            int startTime2 = ((CervicalSpineHistoryRsp.CervicalSpineDetail) next2).getStartTime();
                            if (startTime < startTime2) {
                                next = next2;
                                startTime = startTime2;
                            }
                        } while (it.hasNext());
                    }
                }
                cervicalSpineDetail = (CervicalSpineHistoryRsp.CervicalSpineDetail) next;
            }
            String strU = hnh.m("SP_NAME_CERVICAL_SPINE").u("SP_KEY_CERVICAL_SPINE_LAST_DATA", "");
            String strG = nk8.g(cervicalSpineDetail);
            if (cervicalSpineDetail == null || strU.equals(strG)) {
                f2b.v("CervicalSpineSyncUtil", "data is empty or not changed");
                return;
            }
            hnh.m("SP_NAME_CERVICAL_SPINE").B("SP_KEY_CERVICAL_SPINE_LAST_DATA", strG);
            int startTime3 = cervicalSpineDetail.getStartTime();
            cervicalSpineHistoryReq.setStartTime(startTime3);
            CervicalSpineSyncUtil cervicalSpineSyncUtil = CervicalSpineSyncUtil.a;
            List<CervicalSpineHistoryRsp.CervicalSpineDetail> dataList4 = cervicalSpineHistoryRsp.getDataList();
            Intrinsics.checkNotNull(dataList4);
            cervicalSpineSyncUtil.c(dataList4);
            hnh.m("SP_NAME_CERVICAL_SPINE").A("SP_KEY_CERVICAL_SPINE_LAST_SYNC_TIME_" + hnh.l().t("user_ssoid"), startTime3 * 1000);
        }

        @Override // com.oplus.aiunit.vision.qjc
        public void b(int i, boolean z) {
            super.b(i, z);
        }
    }

    public final void c(List<CervicalSpineHistoryRsp.CervicalSpineDetail> rspData) {
        ArrayList arrayList = new ArrayList();
        for (CervicalSpineHistoryRsp.CervicalSpineDetail cervicalSpineDetail : rspData) {
            if (cervicalSpineDetail.getGoodDuration() + cervicalSpineDetail.getMildDuration() + cervicalSpineDetail.getBadDuration() > 0) {
                arrayList.add(new CervicalSpine(hnh.l().t("user_ssoid"), cervicalSpineDetail.getStartTime() * 1000, 1000 * cervicalSpineDetail.getEndTime(), cervicalSpineDetail.getUid(), cervicalSpineDetail.getModel(), cervicalSpineDetail.getBadDuration() + cervicalSpineDetail.getMildDuration(), cervicalSpineDetail.getBadDuration() + cervicalSpineDetail.getGoodDuration() + cervicalSpineDetail.getMildDuration(), cervicalSpineDetail.getGoodDuration(), cervicalSpineDetail.getMildDuration(), cervicalSpineDetail.getBadDuration(), ((cervicalSpineDetail.getMildDuration() + cervicalSpineDetail.getBadDuration()) * 100) / ((cervicalSpineDetail.getGoodDuration() + cervicalSpineDetail.getMildDuration()) + cervicalSpineDetail.getBadDuration())));
            }
        }
        DataInsertOption dataInsertOption = new DataInsertOption();
        dataInsertOption.setDataTable(1057);
        dataInsertOption.setDatas(arrayList);
        SportHealthDataAPI.getInstance().insertSportHealthData(dataInsertOption).subscribe(new a(arrayList));
    }

    public final void d(long mStartTime) {
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        CervicalSpineHistoryReq cervicalSpineHistoryReq = new CervicalSpineHistoryReq();
        long j = 1000;
        cervicalSpineHistoryReq.setStartTime((int) (mStartTime / j));
        cervicalSpineHistoryReq.setEndTime((int) (System.currentTimeMillis() / j));
        do {
            RpcMsg.Companion companion = RpcMsg.INSTANCE;
            String strG = nk8.g(cervicalSpineHistoryReq);
            Intrinsics.checkNotNullExpressionValue(strG, "toJson(...)");
            Charset UTF_8 = StandardCharsets.UTF_8;
            Intrinsics.checkNotNullExpressionValue(UTF_8, "UTF_8");
            byte[] bytes = strG.getBytes(UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            RpcMsg rpcMsgB = companion.b(1, 4, bytes);
            f2b.o("CervicalSpineSyncUtil", "syncCervicalSpineData rpcMsg:" + rpcMsgB);
            RpcMsgAPI.z(RpcMsgAPI.a, 1, rpcMsgB, new b(booleanRef, cervicalSpineHistoryReq), 0, 8, null);
        } while (booleanRef.element);
    }

    public final void e() {
        BuildersKt__Builders_commonKt.launch$default(mCoroutineScope, null, null, new CervicalSpineSyncUtil$syncData$1(null), 3, null);
    }
}
