package com.heytap.health.wallet.repository;

import android.annotation.SuppressLint;
import android.net.Uri;
import androidx.lifecycle.MutableLiveData;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.health.devicemanager.client.call.DMCallException;
import com.heytap.health.wallet.healthcloud.response.RfFileDownloadRsp;
import com.heytap.health.wallet.model.response.ErrorResponse;
import com.heytap.health.wallet.model.response.PayCardInfo;
import com.oplus.aiunit.vision.a04;
import com.oplus.aiunit.vision.bpc;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.k3h;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.nn4;
import com.oplus.aiunit.vision.oc0;
import com.oplus.aiunit.vision.pz8;
import com.oplus.aiunit.vision.ui6;
import com.oplus.aiunit.vision.y1b;
import com.oplus.aiunit.vision.yb1;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import com.oppo.wear.wallet.proto.EditCard;
import com.oppo.wear.wallet.proto.GetCardInfo;
import com.oppo.wear.wallet.proto.NfcStatusManager;
import com.oppo.wear.wallet.proto.OperateCard;
import com.oppo.wear.wallet.proto.OverSeasCardConstant;
import com.oppo.wear.wallet.proto.SwipeIndexConfigProto;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0010\u001a\u0012\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\u0086@¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u0010\u0010\u0004\u001a\u00020\u0003H\u0086@¢\u0006\u0004\b\u0004\u0010\u0002\u001a'\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00052\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\t\u0010\n\u001a&\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u000bH\u0086@¢\u0006\u0004\b\u000f\u0010\u0010\u001a&\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\u0010\r\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u000bH\u0086@¢\u0006\u0004\b\u0013\u0010\u0010\u001a\u0018\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u000bH\u0086@¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u001c\u0010\u001a\u001a\u0004\u0018\u00010\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0086@¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u001a\u0010\u001c\u001a\u00020\u00152\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0086@¢\u0006\u0004\b\u001c\u0010\u001b\u001a\u001c\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\b\u0010\u001d\u001a\u0004\u0018\u00010\u000bH\u0086@¢\u0006\u0004\b\u001f\u0010\u0017\u001a\u001a\u0010\"\u001a\u0004\u0018\u00010!2\u0006\u0010 \u001a\u00020\u000bH\u0087@¢\u0006\u0004\b\"\u0010\u0017\"\u001c\u0010%\u001a\b\u0012\u0004\u0012\u00020\u000b0#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0004\u0010$\"$\u0010,\u001a\u0004\u0018\u00010&8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+\"\"\u00103\u001a\u00020-8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102\"\u0017\u00107\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\u0013\u00104\u001a\u0004\b5\u00106\"\u001c\u0010:\u001a\b\u0012\u0004\u0012\u00020\b0\u00058\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b8\u00109\"\u0017\u0010<\u001a\b\u0012\u0004\u0012\u00020\b0\u00058F¢\u0006\u0006\u001a\u0004\b8\u0010;¨\u0006="}, d2 = {"Lcom/oppo/wear/wallet/proto/GetCardInfo$GetCardInfoResponse;", "f", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "", "Lcom/oppo/wear/wallet/proto/OverSeasCardConstant$PayCardInfo;", "deviceList", "Lcom/heytap/health/wallet/model/response/PayCardInfo;", "b", "(Ljava/util/List;)Ljava/util/List;", "", "cardType", "cardUid", "Lcom/oppo/wear/wallet/proto/OperateCard$OperateCardResponse;", "j", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "cardName", "Lcom/oppo/wear/wallet/proto/EditCard$EditCardResponse;", "d", IDeviceEvent.FLAG_MAC, "", CmcdData.STREAMING_FORMAT_HLS, "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/oppo/wear/wallet/proto/SwipeIndexConfigProto$SwipeIndexConfig;", DBTableConstants.BreathRateTable.CONFIG, "g", "(Lcom/oppo/wear/wallet/proto/SwipeIndexConfigProto$SwipeIndexConfig;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", CmcdData.OBJECT_TYPE_MANIFEST, "model", "Lcom/heytap/health/wallet/healthcloud/response/RfFileDownloadRsp;", "k", "fileUrl", "", "c", "Landroidx/lifecycle/MutableLiveData;", "Landroidx/lifecycle/MutableLiveData;", "_errorMsg", "Lcom/heytap/health/wallet/model/response/ErrorResponse;", "Lcom/heytap/health/wallet/model/response/ErrorResponse;", "getErrorResponse", "()Lcom/heytap/health/wallet/model/response/ErrorResponse;", CmcdData.STREAM_TYPE_LIVE, "(Lcom/heytap/health/wallet/model/response/ErrorResponse;)V", "errorResponse", "", "I", "getTotleIndex", "()I", "setTotleIndex", "(I)V", "totleIndex", "Ljava/lang/String;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "()Ljava/lang/String;", "WALLET_MANAGER_DIR", "e", "Ljava/util/List;", "innerAccessCardList", "()Ljava/util/List;", "accessCardList", "commonlib_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOperateCardRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OperateCardRepository.kt\ncom/heytap/health/wallet/repository/OperateCardRepositoryKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,317:1\n1563#2:318\n1634#2,3:319\n351#3,11:322\n351#3,11:333\n*S KotlinDebug\n*F\n+ 1 OperateCardRepository.kt\ncom/heytap/health/wallet/repository/OperateCardRepositoryKt\n*L\n98#1:318\n98#1:319,3\n270#1:322,11\n302#1:333,11\n*E\n"})
/* loaded from: classes10.dex */
public final class OperateCardRepositoryKt {

    @Nullable
    public static ErrorResponse b;
    public static List<PayCardInfo> e;

    @NotNull
    public static MutableLiveData<String> a = new MutableLiveData<>();
    public static int c = 4;

    @NotNull
    public static final String d = jf8.a().getFilesDir() + "/wallet/rfFile/";

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class a<T> implements a04 {
        public final /* synthetic */ CancellableContinuation<Float> i;

        /* JADX WARN: Multi-variable type inference failed */
        public a(CancellableContinuation<? super Float> cancellableContinuation) {
            this.i = cancellableContinuation;
        }

        public final void a(float f) {
            y1b.b("OperateCardRepo", "downloadFile process: " + f);
            if (f == 100.0f) {
                CancellableContinuation<Float> cancellableContinuation = this.i;
                Result.Companion companion = Result.INSTANCE;
                cancellableContinuation.resumeWith(Result.m4889constructorimpl(Float.valueOf(f)));
            }
        }

        @Override // com.oplus.aiunit.vision.a04
        public /* bridge */ /* synthetic */ void accept(Object obj) {
            a(((Number) obj).floatValue());
        }
    }

    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J#\u0010\n\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00072\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"com/heytap/health/wallet/repository/OperateCardRepositoryKt$b", "Lcom/oplus/aiunit/vision/yb1;", "Lcom/heytap/health/wallet/healthcloud/response/RfFileDownloadRsp;", "result", "", "e", "(Lcom/heytap/health/wallet/healthcloud/response/RfFileDownloadRsp;)V", "", "", "errMsg", "b", "(Ljava/lang/Throwable;Ljava/lang/String;)V", "commonlib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b extends yb1<RfFileDownloadRsp> {
        public final /* synthetic */ Ref.ObjectRef<RfFileDownloadRsp> i;
        public final /* synthetic */ CancellableContinuation<RfFileDownloadRsp> j;

        /* JADX WARN: Multi-variable type inference failed */
        public b(Ref.ObjectRef<RfFileDownloadRsp> objectRef, CancellableContinuation<? super RfFileDownloadRsp> cancellableContinuation) {
            this.i = objectRef;
            this.j = cancellableContinuation;
        }

        @Override // com.oplus.aiunit.vision.yb1
        public void b(Throwable e, String errMsg) {
            y1b.c("OperateCardRepo", "queryNfcFile errMsg = " + errMsg);
            ErrorResponse errorResponse = new ErrorResponse();
            errorResponse.setMessage(errMsg);
            OperateCardRepositoryKt.l(errorResponse);
            CancellableContinuation<RfFileDownloadRsp> cancellableContinuation = this.j;
            Result.Companion companion = Result.INSTANCE;
            cancellableContinuation.resumeWith(Result.m4889constructorimpl(this.i.element));
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.oplus.aiunit.vision.yb1
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public void d(RfFileDownloadRsp result) {
            this.i.element = result;
            y1b.b("OperateCardRepo", "queryNfcFile rfFileDownloadRsp = " + result);
            CancellableContinuation<RfFileDownloadRsp> cancellableContinuation = this.j;
            Result.Companion companion = Result.INSTANCE;
            cancellableContinuation.resumeWith(Result.m4889constructorimpl(this.i.element));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(@NotNull Continuation<? super Unit> continuation) {
        OperateCardRepositoryKt$cancelDectect$1 operateCardRepositoryKt$cancelDectect$1;
        Exception exc;
        long j;
        if (continuation instanceof OperateCardRepositoryKt$cancelDectect$1) {
            operateCardRepositoryKt$cancelDectect$1 = (OperateCardRepositoryKt$cancelDectect$1) continuation;
            int i = operateCardRepositoryKt$cancelDectect$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                operateCardRepositoryKt$cancelDectect$1.label = i - Integer.MIN_VALUE;
            } else {
                operateCardRepositoryKt$cancelDectect$1 = new OperateCardRepositoryKt$cancelDectect$1(continuation);
            }
        }
        OperateCardRepositoryKt$cancelDectect$1 operateCardRepositoryKt$cancelDectect$12 = operateCardRepositoryKt$cancelDectect$1;
        Object objF = operateCardRepositoryKt$cancelDectect$12.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = operateCardRepositoryKt$cancelDectect$12.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objF);
            long jCurrentTimeMillis = System.currentTimeMillis();
            MessageEvent messageEvent = new MessageEvent(12, 18, null);
            try {
                nn4 nn4Var = lo4.devicePrimary.callApi;
                operateCardRepositoryKt$cancelDectect$12.L$0 = SpillingKt.nullOutSpilledVariable(messageEvent);
                operateCardRepositoryKt$cancelDectect$12.J$0 = jCurrentTimeMillis;
                operateCardRepositoryKt$cancelDectect$12.label = 1;
                objF = nn4.f(nn4Var, messageEvent, null, 5000L, 0, operateCardRepositoryKt$cancelDectect$12, 10, null);
                if (objF == coroutine_suspended) {
                    return coroutine_suspended;
                }
                j = jCurrentTimeMillis;
            } catch (Exception e2) {
                exc = e2;
                j = jCurrentTimeMillis;
                y1b.c("OperateCardRepo", "cancelDectect went wrong: " + exc.getMessage() + " ");
                y1b.b("OperateCardRepo", "cancelDectect time cost: " + (System.currentTimeMillis() - j));
                return Unit.INSTANCE;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j = operateCardRepositoryKt$cancelDectect$12.J$0;
            try {
                ResultKt.throwOnFailure(objF);
            } catch (Exception e3) {
                exc = e3;
                y1b.c("OperateCardRepo", "cancelDectect went wrong: " + exc.getMessage() + " ");
                y1b.b("OperateCardRepo", "cancelDectect time cost: " + (System.currentTimeMillis() - j));
                return Unit.INSTANCE;
            }
        }
        y1b.c("OperateCardRepo", "cancelDectect  rspEvent: " + ((MessageEvent) objF) + " ");
        y1b.b("OperateCardRepo", "cancelDectect time cost: " + (System.currentTimeMillis() - j));
        return Unit.INSTANCE;
    }

    public static final List<PayCardInfo> b(List<OverSeasCardConstant.PayCardInfo> list) {
        if (list == null) {
            return null;
        }
        List<OverSeasCardConstant.PayCardInfo> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        for (OverSeasCardConstant.PayCardInfo payCardInfo : list2) {
            String uid = payCardInfo.getUid();
            Intrinsics.checkNotNullExpressionValue(uid, "getUid(...)");
            String sak = payCardInfo.getSak();
            Intrinsics.checkNotNullExpressionValue(sak, "getSak(...)");
            String atqa = payCardInfo.getAtqa();
            Intrinsics.checkNotNullExpressionValue(atqa, "getAtqa(...)");
            String cardName = payCardInfo.getCardName();
            Intrinsics.checkNotNullExpressionValue(cardName, "getCardName(...)");
            String cardStatus = payCardInfo.getCardStatus();
            Intrinsics.checkNotNullExpressionValue(cardStatus, "getCardStatus(...)");
            String cardImg = payCardInfo.getCardImg();
            Intrinsics.checkNotNullExpressionValue(cardImg, "getCardImg(...)");
            arrayList.add(new PayCardInfo(uid, sak, atqa, cardName, cardStatus, cardImg));
        }
        return arrayList;
    }

    @SuppressLint({"CheckResult"})
    @Nullable
    public static final Object c(@NotNull String str, @NotNull Continuation<? super Float> continuation) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        ui6.g().e(str, i(), Uri.parse(str).getLastPathSegment(), false).D0(pz8.a()).h0(pz8.a()).h0(oc0.b()).d(new a(cancellableContinuationImpl));
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object d(@Nullable String str, @Nullable String str2, @NotNull Continuation<? super EditCard.EditCardResponse> continuation) {
        OperateCardRepositoryKt$editDoorCard$1 operateCardRepositoryKt$editDoorCard$1;
        long j;
        long j2;
        nn4 nn4Var;
        if (continuation instanceof OperateCardRepositoryKt$editDoorCard$1) {
            operateCardRepositoryKt$editDoorCard$1 = (OperateCardRepositoryKt$editDoorCard$1) continuation;
            int i = operateCardRepositoryKt$editDoorCard$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                operateCardRepositoryKt$editDoorCard$1.label = i - Integer.MIN_VALUE;
            } else {
                operateCardRepositoryKt$editDoorCard$1 = new OperateCardRepositoryKt$editDoorCard$1(continuation);
            }
        }
        OperateCardRepositoryKt$editDoorCard$1 operateCardRepositoryKt$editDoorCard$12 = operateCardRepositoryKt$editDoorCard$1;
        Object obj = operateCardRepositoryKt$editDoorCard$12.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = operateCardRepositoryKt$editDoorCard$12.label;
        EditCard.EditCardResponse from = null;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            long jCurrentTimeMillis = System.currentTimeMillis();
            OverSeasCardConstant.PayCardInfo.Builder builderNewBuilder = OverSeasCardConstant.PayCardInfo.newBuilder();
            if (str != null) {
                builderNewBuilder.setUid(str);
            }
            if (str2 != null) {
                builderNewBuilder.setCardName(str2);
            }
            OverSeasCardConstant.PayCardInfo payCardInfoBuild = builderNewBuilder.build();
            Intrinsics.checkNotNullExpressionValue(payCardInfoBuild, "build(...)");
            OverSeasCardConstant.PayCardInfo payCardInfo = payCardInfoBuild;
            MessageEvent messageEvent = new MessageEvent(12, 47, payCardInfo.toByteArray());
            y1b.b("OperateCardRepo", "editDoorCard, config to send -> " + payCardInfo);
            try {
                nn4Var = lo4.devicePrimary.callApi;
                operateCardRepositoryKt$editDoorCard$12.L$0 = SpillingKt.nullOutSpilledVariable(str);
                operateCardRepositoryKt$editDoorCard$12.L$1 = SpillingKt.nullOutSpilledVariable(str2);
                operateCardRepositoryKt$editDoorCard$12.L$2 = SpillingKt.nullOutSpilledVariable(builderNewBuilder);
                operateCardRepositoryKt$editDoorCard$12.L$3 = SpillingKt.nullOutSpilledVariable(payCardInfo);
                operateCardRepositoryKt$editDoorCard$12.L$4 = SpillingKt.nullOutSpilledVariable(messageEvent);
                operateCardRepositoryKt$editDoorCard$12.J$0 = jCurrentTimeMillis;
                operateCardRepositoryKt$editDoorCard$12.label = 1;
                j = jCurrentTimeMillis;
            } catch (Exception e2) {
                e = e2;
                j = jCurrentTimeMillis;
            }
            try {
                Object objF = nn4.f(nn4Var, messageEvent, null, 5000L, 0, operateCardRepositoryKt$editDoorCard$12, 10, null);
                if (objF == coroutine_suspended) {
                    return coroutine_suspended;
                }
                j2 = j;
                obj = objF;
            } catch (Exception e3) {
                e = e3;
                j2 = j;
                y1b.c("OperateCardRepo", "editDoorCard,sth went wrong: " + e.getMessage() + " ");
                y1b.b("OperateCardRepo", "editDoorCard: " + from + ", time cost: " + (System.currentTimeMillis() - j2));
                return from;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j2 = operateCardRepositoryKt$editDoorCard$12.J$0;
            try {
                ResultKt.throwOnFailure(obj);
            } catch (Exception e4) {
                e = e4;
                y1b.c("OperateCardRepo", "editDoorCard,sth went wrong: " + e.getMessage() + " ");
                y1b.b("OperateCardRepo", "editDoorCard: " + from + ", time cost: " + (System.currentTimeMillis() - j2));
                return from;
            }
        }
        MessageEvent messageEvent2 = (MessageEvent) obj;
        from = EditCard.EditCardResponse.parseFrom(messageEvent2 != null ? messageEvent2.getData() : null);
        y1b.b("OperateCardRepo", "editDoorCard: " + from + ", time cost: " + (System.currentTimeMillis() - j2));
        return from;
    }

    @NotNull
    public static final List<PayCardInfo> e() {
        List<PayCardInfo> list = e;
        if (list != null) {
            return list;
        }
        Intrinsics.throwUninitializedPropertyAccessException("innerAccessCardList");
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object f(@NotNull Continuation<? super GetCardInfo.GetCardInfoResponse> continuation) {
        OperateCardRepositoryKt$getEntranceCardList$1 operateCardRepositoryKt$getEntranceCardList$1;
        Exception exc;
        long j;
        GetCardInfo.GetCardInfoResponse from;
        if (continuation instanceof OperateCardRepositoryKt$getEntranceCardList$1) {
            operateCardRepositoryKt$getEntranceCardList$1 = (OperateCardRepositoryKt$getEntranceCardList$1) continuation;
            int i = operateCardRepositoryKt$getEntranceCardList$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                operateCardRepositoryKt$getEntranceCardList$1.label = i - Integer.MIN_VALUE;
            } else {
                operateCardRepositoryKt$getEntranceCardList$1 = new OperateCardRepositoryKt$getEntranceCardList$1(continuation);
            }
        }
        OperateCardRepositoryKt$getEntranceCardList$1 operateCardRepositoryKt$getEntranceCardList$12 = operateCardRepositoryKt$getEntranceCardList$1;
        Object objF = operateCardRepositoryKt$getEntranceCardList$12.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = operateCardRepositoryKt$getEntranceCardList$12.label;
        GetCardInfo.GetCardInfoResponse getCardInfoResponse = null;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objF);
            long jCurrentTimeMillis = System.currentTimeMillis();
            MessageEvent messageEvent = new MessageEvent(12, 45, null);
            try {
                nn4 nn4Var = lo4.devicePrimary.callApi;
                operateCardRepositoryKt$getEntranceCardList$12.L$0 = SpillingKt.nullOutSpilledVariable(messageEvent);
                operateCardRepositoryKt$getEntranceCardList$12.J$0 = jCurrentTimeMillis;
                operateCardRepositoryKt$getEntranceCardList$12.label = 1;
                objF = nn4.f(nn4Var, messageEvent, null, 5000L, 0, operateCardRepositoryKt$getEntranceCardList$12, 10, null);
                if (objF == coroutine_suspended) {
                    return coroutine_suspended;
                }
                j = jCurrentTimeMillis;
            } catch (Exception e2) {
                exc = e2;
                j = jCurrentTimeMillis;
                y1b.c("OperateCardRepo", "getEntranceCardList went wrong: " + exc.getMessage() + " ");
                from = getCardInfoResponse;
                y1b.b("OperateCardRepo", "getEntranceCardList: " + from + ", time cost: " + (System.currentTimeMillis() - j));
                return from;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j = operateCardRepositoryKt$getEntranceCardList$12.J$0;
            try {
                ResultKt.throwOnFailure(objF);
            } catch (Exception e3) {
                e = e3;
                exc = e;
                y1b.c("OperateCardRepo", "getEntranceCardList went wrong: " + exc.getMessage() + " ");
                from = getCardInfoResponse;
                y1b.b("OperateCardRepo", "getEntranceCardList: " + from + ", time cost: " + (System.currentTimeMillis() - j));
                return from;
            }
        }
        MessageEvent messageEvent2 = (MessageEvent) objF;
        from = GetCardInfo.GetCardInfoResponse.parseFrom(messageEvent2 != null ? messageEvent2.getData() : null);
        if (from != null) {
            try {
                List<OverSeasCardConstant.PayCardInfo> cardInfoList = from.getCardInfoList();
                List list = cardInfoList != null ? CollectionsKt.toList(cardInfoList) : null;
                List<PayCardInfo> listB = b(list);
                Intrinsics.checkNotNull(listB);
                e = listB;
                if (listB == 0) {
                    Intrinsics.throwUninitializedPropertyAccessException("innerAccessCardList");
                } else {
                    getCardInfoResponse = listB;
                }
                y1b.c("OperateCardRepo", "getEntranceCardList  innerAccessCardList: " + getCardInfoResponse + " ");
            } catch (Exception e4) {
                e = e4;
                getCardInfoResponse = from;
                exc = e;
                y1b.c("OperateCardRepo", "getEntranceCardList went wrong: " + exc.getMessage() + " ");
                from = getCardInfoResponse;
                y1b.b("OperateCardRepo", "getEntranceCardList: " + from + ", time cost: " + (System.currentTimeMillis() - j));
                return from;
            }
        }
        y1b.b("OperateCardRepo", "getEntranceCardList: " + from + ", time cost: " + (System.currentTimeMillis() - j));
        return from;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object g(@Nullable SwipeIndexConfigProto.SwipeIndexConfig swipeIndexConfig, @NotNull Continuation<? super SwipeIndexConfigProto.SwipeIndexConfig> continuation) {
        OperateCardRepositoryKt$getIndexParamsCfg$1 operateCardRepositoryKt$getIndexParamsCfg$1;
        Exception exc;
        long j;
        if (continuation instanceof OperateCardRepositoryKt$getIndexParamsCfg$1) {
            operateCardRepositoryKt$getIndexParamsCfg$1 = (OperateCardRepositoryKt$getIndexParamsCfg$1) continuation;
            int i = operateCardRepositoryKt$getIndexParamsCfg$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                operateCardRepositoryKt$getIndexParamsCfg$1.label = i - Integer.MIN_VALUE;
            } else {
                operateCardRepositoryKt$getIndexParamsCfg$1 = new OperateCardRepositoryKt$getIndexParamsCfg$1(continuation);
            }
        }
        OperateCardRepositoryKt$getIndexParamsCfg$1 operateCardRepositoryKt$getIndexParamsCfg$12 = operateCardRepositoryKt$getIndexParamsCfg$1;
        Object objF = operateCardRepositoryKt$getIndexParamsCfg$12.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = operateCardRepositoryKt$getIndexParamsCfg$12.label;
        SwipeIndexConfigProto.SwipeIndexConfig from = null;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objF);
            long jCurrentTimeMillis = System.currentTimeMillis();
            MessageEvent messageEvent = new MessageEvent(12, 38, swipeIndexConfig != null ? swipeIndexConfig.toByteArray() : null);
            y1b.b("OperateCardRepo", "getIndexParamsCfg, config to send -> " + swipeIndexConfig);
            try {
                nn4 nn4Var = lo4.devicePrimary.callApi;
                operateCardRepositoryKt$getIndexParamsCfg$12.L$0 = SpillingKt.nullOutSpilledVariable(swipeIndexConfig);
                operateCardRepositoryKt$getIndexParamsCfg$12.L$1 = SpillingKt.nullOutSpilledVariable(messageEvent);
                operateCardRepositoryKt$getIndexParamsCfg$12.J$0 = jCurrentTimeMillis;
                operateCardRepositoryKt$getIndexParamsCfg$12.label = 1;
                objF = nn4.f(nn4Var, messageEvent, null, 5000L, 0, operateCardRepositoryKt$getIndexParamsCfg$12, 10, null);
                if (objF == coroutine_suspended) {
                    return coroutine_suspended;
                }
                j = jCurrentTimeMillis;
            } catch (Exception e2) {
                exc = e2;
                j = jCurrentTimeMillis;
                y1b.c("OperateCardRepo", "getIndexParamsCfg went wrong: " + exc.getMessage() + " ");
                y1b.b("OperateCardRepo", "getIndexParamsCfg: " + from + ", time cost: " + (System.currentTimeMillis() - j));
                if (from != null) {
                }
                return from;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j = operateCardRepositoryKt$getIndexParamsCfg$12.J$0;
            try {
                ResultKt.throwOnFailure(objF);
            } catch (Exception e3) {
                exc = e3;
                y1b.c("OperateCardRepo", "getIndexParamsCfg went wrong: " + exc.getMessage() + " ");
                y1b.b("OperateCardRepo", "getIndexParamsCfg: " + from + ", time cost: " + (System.currentTimeMillis() - j));
                if (from != null) {
                }
                return from;
            }
        }
        MessageEvent messageEvent2 = (MessageEvent) objF;
        from = SwipeIndexConfigProto.SwipeIndexConfig.parseFrom(messageEvent2 != null ? messageEvent2.getData() : null);
        y1b.b("OperateCardRepo", "getIndexParamsCfg: " + from + ", time cost: " + (System.currentTimeMillis() - j));
        if (from != null) {
            c = from.getSumIndex();
        }
        return from;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0016  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object h(@NotNull String str, @NotNull Continuation<? super Boolean> continuation) throws DMCallException {
        OperateCardRepositoryKt$getNfcEnabled$1 operateCardRepositoryKt$getNfcEnabled$1;
        Ref.BooleanRef booleanRef;
        long j;
        Object objM4889constructorimpl;
        if (continuation instanceof OperateCardRepositoryKt$getNfcEnabled$1) {
            operateCardRepositoryKt$getNfcEnabled$1 = (OperateCardRepositoryKt$getNfcEnabled$1) continuation;
            int i = operateCardRepositoryKt$getNfcEnabled$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                operateCardRepositoryKt$getNfcEnabled$1.label = i - Integer.MIN_VALUE;
            } else {
                operateCardRepositoryKt$getNfcEnabled$1 = new OperateCardRepositoryKt$getNfcEnabled$1(continuation);
            }
        }
        OperateCardRepositoryKt$getNfcEnabled$1 operateCardRepositoryKt$getNfcEnabled$12 = operateCardRepositoryKt$getNfcEnabled$1;
        Object obj = operateCardRepositoryKt$getNfcEnabled$12.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = operateCardRepositoryKt$getNfcEnabled$12.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            long jCurrentTimeMillis = System.currentTimeMillis();
            y1b.a("getNfcEnabled");
            Ref.BooleanRef booleanRef2 = new Ref.BooleanRef();
            MessageEvent messageEvent = new MessageEvent(12, 14, null);
            nn4 nn4Var = lo4.devicePrimary.callApi;
            operateCardRepositoryKt$getNfcEnabled$12.L$0 = SpillingKt.nullOutSpilledVariable(str);
            operateCardRepositoryKt$getNfcEnabled$12.L$1 = booleanRef2;
            operateCardRepositoryKt$getNfcEnabled$12.L$2 = SpillingKt.nullOutSpilledVariable(messageEvent);
            operateCardRepositoryKt$getNfcEnabled$12.J$0 = jCurrentTimeMillis;
            operateCardRepositoryKt$getNfcEnabled$12.label = 1;
            Object objB = nn4.b(nn4Var, str, messageEvent, null, 10000L, 0, operateCardRepositoryKt$getNfcEnabled$12, 20, null);
            if (objB == coroutine_suspended) {
                return coroutine_suspended;
            }
            obj = objB;
            booleanRef = booleanRef2;
            j = jCurrentTimeMillis;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j = operateCardRepositoryKt$getNfcEnabled$12.J$0;
            booleanRef = (Ref.BooleanRef) operateCardRepositoryKt$getNfcEnabled$12.L$1;
            ResultKt.throwOnFailure(obj);
        }
        MessageEvent messageEvent2 = (MessageEvent) obj;
        try {
            Result.Companion companion = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(NfcStatusManager.NfcStatusMessage.parseFrom(messageEvent2 != null ? messageEvent2.getData() : null));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m4896isSuccessimpl(objM4889constructorimpl)) {
            booleanRef.element = ((NfcStatusManager.NfcStatusMessage) objM4889constructorimpl).getIsNfcOpen();
            objM4889constructorimpl = Unit.INSTANCE;
        }
        Result.m4889constructorimpl(objM4889constructorimpl);
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        y1b.a("getNfcEnabled: " + booleanRef.element + ", time cost: " + (jCurrentTimeMillis2 - j));
        return Boxing.boxBoolean(booleanRef.element);
    }

    @NotNull
    public static final String i() {
        return d;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object j(@Nullable String str, @Nullable String str2, @NotNull Continuation<? super OperateCard.OperateCardResponse> continuation) {
        OperateCardRepositoryKt$operateDoorCard$1 operateCardRepositoryKt$operateDoorCard$1;
        long j;
        if (continuation instanceof OperateCardRepositoryKt$operateDoorCard$1) {
            operateCardRepositoryKt$operateDoorCard$1 = (OperateCardRepositoryKt$operateDoorCard$1) continuation;
            int i = operateCardRepositoryKt$operateDoorCard$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                operateCardRepositoryKt$operateDoorCard$1.label = i - Integer.MIN_VALUE;
            } else {
                operateCardRepositoryKt$operateDoorCard$1 = new OperateCardRepositoryKt$operateDoorCard$1(continuation);
            }
        }
        OperateCardRepositoryKt$operateDoorCard$1 operateCardRepositoryKt$operateDoorCard$12 = operateCardRepositoryKt$operateDoorCard$1;
        Object objF = operateCardRepositoryKt$operateDoorCard$12.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = operateCardRepositoryKt$operateDoorCard$12.label;
        OperateCard.OperateCardResponse from = null;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objF);
            long jCurrentTimeMillis = System.currentTimeMillis();
            OperateCard.OperateCardRequest.Builder builderNewBuilder = OperateCard.OperateCardRequest.newBuilder();
            builderNewBuilder.setType(str);
            if (str2 != null) {
                builderNewBuilder.setUid(str2);
            }
            OperateCard.OperateCardRequest operateCardRequestBuild = builderNewBuilder.build();
            Intrinsics.checkNotNullExpressionValue(operateCardRequestBuild, "build(...)");
            OperateCard.OperateCardRequest operateCardRequest = operateCardRequestBuild;
            MessageEvent messageEvent = new MessageEvent(12, 46, operateCardRequest.toByteArray());
            y1b.b("OperateCardRepo", "operateDoorCard, config to send -> " + operateCardRequest);
            try {
                nn4 nn4Var = lo4.devicePrimary.callApi;
                operateCardRepositoryKt$operateDoorCard$12.L$0 = SpillingKt.nullOutSpilledVariable(str);
                operateCardRepositoryKt$operateDoorCard$12.L$1 = SpillingKt.nullOutSpilledVariable(str2);
                operateCardRepositoryKt$operateDoorCard$12.L$2 = SpillingKt.nullOutSpilledVariable(builderNewBuilder);
                operateCardRepositoryKt$operateDoorCard$12.L$3 = SpillingKt.nullOutSpilledVariable(operateCardRequest);
                operateCardRepositoryKt$operateDoorCard$12.L$4 = SpillingKt.nullOutSpilledVariable(messageEvent);
                operateCardRepositoryKt$operateDoorCard$12.J$0 = jCurrentTimeMillis;
                operateCardRepositoryKt$operateDoorCard$12.label = 1;
                objF = nn4.f(nn4Var, messageEvent, null, 10000L, 0, operateCardRepositoryKt$operateDoorCard$12, 10, null);
                if (objF == coroutine_suspended) {
                    return coroutine_suspended;
                }
                j = jCurrentTimeMillis;
            } catch (Exception e2) {
                e = e2;
                j = jCurrentTimeMillis;
                y1b.c("OperateCardRepo", "operateDoorCard,sth went wrong: " + e.getMessage() + " ");
                y1b.b("OperateCardRepo", "operateDoorCard: " + from + ", time cost: " + (System.currentTimeMillis() - j));
                return from;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j = operateCardRepositoryKt$operateDoorCard$12.J$0;
            try {
                ResultKt.throwOnFailure(objF);
            } catch (Exception e3) {
                e = e3;
                y1b.c("OperateCardRepo", "operateDoorCard,sth went wrong: " + e.getMessage() + " ");
                y1b.b("OperateCardRepo", "operateDoorCard: " + from + ", time cost: " + (System.currentTimeMillis() - j));
                return from;
            }
        }
        MessageEvent messageEvent2 = (MessageEvent) objF;
        from = OperateCard.OperateCardResponse.parseFrom(messageEvent2 != null ? messageEvent2.getData() : null);
        y1b.b("OperateCardRepo", "operateDoorCard: " + from + ", time cost: " + (System.currentTimeMillis() - j));
        return from;
    }

    @Nullable
    public static final Object k(@Nullable String str, @NotNull Continuation<? super RfFileDownloadRsp> continuation) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        y1b.b("OperateCardRepo", "Enter queryNfcFile");
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        HashMap map = new HashMap();
        map.put("model", str);
        ((bpc) k3h.c(bpc.class)).a(map).D0(pz8.a()).subscribe(new b(objectRef, cancellableContinuationImpl));
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    public static final void l(@Nullable ErrorResponse errorResponse) {
        b = errorResponse;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m(@Nullable SwipeIndexConfigProto.SwipeIndexConfig swipeIndexConfig, @NotNull Continuation<? super Boolean> continuation) {
        OperateCardRepositoryKt$setIndexParamsCfg$1 operateCardRepositoryKt$setIndexParamsCfg$1;
        long j;
        if (continuation instanceof OperateCardRepositoryKt$setIndexParamsCfg$1) {
            operateCardRepositoryKt$setIndexParamsCfg$1 = (OperateCardRepositoryKt$setIndexParamsCfg$1) continuation;
            int i = operateCardRepositoryKt$setIndexParamsCfg$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                operateCardRepositoryKt$setIndexParamsCfg$1.label = i - Integer.MIN_VALUE;
            } else {
                operateCardRepositoryKt$setIndexParamsCfg$1 = new OperateCardRepositoryKt$setIndexParamsCfg$1(continuation);
            }
        }
        OperateCardRepositoryKt$setIndexParamsCfg$1 operateCardRepositoryKt$setIndexParamsCfg$12 = operateCardRepositoryKt$setIndexParamsCfg$1;
        Object objF = operateCardRepositoryKt$setIndexParamsCfg$12.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = operateCardRepositoryKt$setIndexParamsCfg$12.label;
        boolean z = false;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(objF);
                long jCurrentTimeMillis = System.currentTimeMillis();
                MessageEvent messageEvent = new MessageEvent(12, 39, swipeIndexConfig != null ? swipeIndexConfig.toByteArray() : null);
                y1b.b("OperateCardRepo", "setIndexParamsCfg, config to send -> " + swipeIndexConfig);
                nn4 nn4Var = lo4.devicePrimary.callApi;
                operateCardRepositoryKt$setIndexParamsCfg$12.L$0 = SpillingKt.nullOutSpilledVariable(swipeIndexConfig);
                operateCardRepositoryKt$setIndexParamsCfg$12.L$1 = SpillingKt.nullOutSpilledVariable(messageEvent);
                operateCardRepositoryKt$setIndexParamsCfg$12.J$0 = jCurrentTimeMillis;
                operateCardRepositoryKt$setIndexParamsCfg$12.label = 1;
                objF = nn4.f(nn4Var, messageEvent, null, 5000L, 0, operateCardRepositoryKt$setIndexParamsCfg$12, 10, null);
                if (objF == coroutine_suspended) {
                    return coroutine_suspended;
                }
                j = jCurrentTimeMillis;
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                j = operateCardRepositoryKt$setIndexParamsCfg$12.J$0;
                ResultKt.throwOnFailure(objF);
            }
            MessageEvent messageEvent2 = (MessageEvent) objF;
            SwipeIndexConfigProto.SwipeIndexConfig from = SwipeIndexConfigProto.SwipeIndexConfig.parseFrom(messageEvent2 != null ? messageEvent2.getData() : null);
            y1b.b("OperateCardRepo", "setIndexParamsCfg: " + from + ", time cost: " + (System.currentTimeMillis() - j));
            if (from != null && from.getState() == 1) {
                z = true;
            }
            return Boxing.boxBoolean(z);
        } catch (Exception e2) {
            y1b.c("OperateCardRepo", "setIndexParamsCfg went wrong: " + e2.getMessage());
            return Boxing.boxBoolean(false);
        }
    }
}
