package com.heytap.health.wallet.entrance.vmodel;

import androidx.core.app.NotificationCompat;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.wallet.model.response.PayCardInfo;
import com.heytap.health.wallet.repository.OperateCardRepositoryKt;
import com.oplus.aiunit.vision.CreateCardError;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.jp4;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.y1b;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import com.oppo.lib.common.R;
import com.oppo.wear.wallet.proto.EditCard;
import com.oppo.wear.wallet.proto.OperateCard;
import com.oppo.wear.wallet.proto.OverSeasCardConstant;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b+\u0018\u0000 52\u00020\u00012\u00020\u0002:\u0001VB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0014¢\u0006\u0004\b\f\u0010\u0004J\r\u0010\r\u001a\u00020\t¢\u0006\u0004\b\r\u0010\u0004J\u0010\u0010\u000e\u001a\u00020\tH\u0086@¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\t¢\u0006\u0004\b\u0010\u0010\u0004J\u0017\u0010\u0012\u001a\u00020\t2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0014\u001a\u00020\t2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0005H\u0086@¢\u0006\u0004\b\u0014\u0010\u0015J!\u0010\u0017\u001a\u00020\t2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00052\b\u0010\u0016\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0017\u0010\u0018J$\u0010\u0019\u001a\u00020\t2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00052\b\u0010\u0016\u001a\u0004\u0018\u00010\u0005H\u0086@¢\u0006\u0004\b\u0019\u0010\u001aJ\r\u0010\u001b\u001a\u00020\t¢\u0006\u0004\b\u001b\u0010\u0004J\u0019\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001f\u0010 R\u001a\u0010%\u001a\b\u0012\u0004\u0012\u00020\"0!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u001d\u0010+\u001a\b\u0012\u0004\u0012\u00020\"0&8\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u001a\u0010.\u001a\b\u0012\u0004\u0012\u00020,0!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010$R\u001d\u00101\u001a\b\u0012\u0004\u0012\u00020,0&8\u0006¢\u0006\f\n\u0004\b/\u0010(\u001a\u0004\b0\u0010*R\u001a\u00103\u001a\b\u0012\u0004\u0012\u00020,0!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u0010$R\u001d\u00106\u001a\b\u0012\u0004\u0012\u00020,0&8\u0006¢\u0006\f\n\u0004\b4\u0010(\u001a\u0004\b5\u0010*R\u001c\u00108\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001e0!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u0010$R\u001f\u0010;\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001e0&8\u0006¢\u0006\f\n\u0004\b9\u0010(\u001a\u0004\b:\u0010*R\u001a\u0010=\u001a\b\u0012\u0004\u0012\u00020,0!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010$R\u001d\u0010@\u001a\b\u0012\u0004\u0012\u00020,0&8\u0006¢\u0006\f\n\u0004\b>\u0010(\u001a\u0004\b?\u0010*R\u001a\u0010A\u001a\b\u0012\u0004\u0012\u00020,0!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010$R\u001d\u0010C\u001a\b\u0012\u0004\u0012\u00020,0&8\u0006¢\u0006\f\n\u0004\b\u001f\u0010(\u001a\u0004\bB\u0010*R\"\u0010E\u001a\u0010\u0012\f\u0012\n D*\u0004\u0018\u00010,0,0!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010$R\"\u0010F\u001a\u0010\u0012\f\u0012\n D*\u0004\u0018\u00010,0,0!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010$R\"\u0010G\u001a\u0010\u0012\f\u0012\n D*\u0004\u0018\u00010,0,0!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010$R\u001a\u0010K\u001a\u00020\u00058\u0006X\u0086D¢\u0006\f\n\u0004\b\u0019\u0010H\u001a\u0004\bI\u0010JR\u001a\u0010N\u001a\u00020\u00058\u0006X\u0086D¢\u0006\f\n\u0004\bL\u0010H\u001a\u0004\bM\u0010JR\u001a\u0010P\u001a\u00020\u00058\u0006X\u0086D¢\u0006\f\n\u0004\b)\u0010H\u001a\u0004\bO\u0010JR\u0017\u0010R\u001a\b\u0012\u0004\u0012\u00020,0&8F¢\u0006\u0006\u001a\u0004\bQ\u0010*R\u0017\u0010T\u001a\b\u0012\u0004\u0012\u00020,0&8F¢\u0006\u0006\u001a\u0004\bS\u0010*R\u0017\u0010U\u001a\b\u0012\u0004\u0012\u00020,0&8F¢\u0006\u0006\u001a\u0004\bL\u0010*¨\u0006W"}, d2 = {"Lcom/heytap/health/wallet/entrance/vmodel/DoorIssueVm;", "Landroidx/lifecycle/ViewModel;", "Lcom/oplus/aiunit/vision/jp4$a;", "<init>", "()V", "", IDeviceEvent.FLAG_MAC, "Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", NotificationCompat.CATEGORY_EVENT, "", "onMessageReceived", "(Ljava/lang/String;Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;)V", "onCleared", "H", "G", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "L", "uid", "v", "(Ljava/lang/String;)V", "u", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "cardName", "w", "(Ljava/lang/String;Ljava/lang/String;)V", "x", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", CmcdData.STREAMING_FORMAT_SS, "Lcom/oppo/wear/wallet/proto/OverSeasCardConstant$PayCardInfo;", "device", "Lcom/heytap/health/wallet/model/response/PayCardInfo;", "t", "(Lcom/oppo/wear/wallet/proto/OverSeasCardConstant$PayCardInfo;)Lcom/heytap/health/wallet/model/response/PayCardInfo;", "Landroidx/lifecycle/MutableLiveData;", "Lcom/oplus/aiunit/vision/za4;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Landroidx/lifecycle/MutableLiveData;", "_createCardError", "Landroidx/lifecycle/LiveData;", "j", "Landroidx/lifecycle/LiveData;", "z", "()Landroidx/lifecycle/LiveData;", "createCardError", "", "k", "_deleteCardResult", CmcdData.STREAM_TYPE_LIVE, "B", "deleteCardResult", CmcdData.OBJECT_TYPE_MANIFEST, "_createCardResult", "n", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "createCardResult", "o", "_identifyResult", TtmlNode.TAG_P, ExifInterface.LONGITUDE_EAST, "identifyResult", "q", "_identifyCardResult", "r", "D", "identifyCardResult", "_editCardResult", "C", "editCardResult", "kotlin.jvm.PlatformType", "_isLoading", "_isEditLoading", "_cancelDetected", "Ljava/lang/String;", "getOPERATE_IDENTIFY_CARD", "()Ljava/lang/String;", "OPERATE_IDENTIFY_CARD", "y", UserInfo.SEX_FEMALE, "OPERATE_OPEN_CARD", "getOPERATE_DELETE_CARD", "OPERATE_DELETE_CARD", "K", "isLoading", "I", "isEditLoading", "cancelDetected", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "walletmain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDoorIssueVm.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DoorIssueVm.kt\ncom/heytap/health/wallet/entrance/vmodel/DoorIssueVm\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,217:1\n1#2:218\n*E\n"})
/* loaded from: classes10.dex */
public final class DoorIssueVm extends ViewModel implements jp4.a {

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<CreateCardError> _createCardError;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final LiveData<CreateCardError> createCardError;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<Boolean> _deleteCardResult;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final LiveData<Boolean> deleteCardResult;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<Boolean> _createCardResult;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final LiveData<Boolean> createCardResult;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<PayCardInfo> _identifyResult;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final LiveData<PayCardInfo> identifyResult;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<Boolean> _identifyCardResult;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public final LiveData<Boolean> identifyCardResult;

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<Boolean> _editCardResult;

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public final LiveData<Boolean> editCardResult;

    /* renamed from: u, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<Boolean> _isLoading;

    /* renamed from: v, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<Boolean> _isEditLoading;

    /* renamed from: w, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<Boolean> _cancelDetected;

    /* renamed from: x, reason: from kotlin metadata */
    @NotNull
    public final String OPERATE_IDENTIFY_CARD;

    /* renamed from: y, reason: from kotlin metadata */
    @NotNull
    public final String OPERATE_OPEN_CARD;

    /* renamed from: z, reason: from kotlin metadata */
    @NotNull
    public final String OPERATE_DELETE_CARD;

    public DoorIssueVm() {
        MutableLiveData<CreateCardError> mutableLiveData = new MutableLiveData<>();
        this._createCardError = mutableLiveData;
        this.createCardError = mutableLiveData;
        MutableLiveData<Boolean> mutableLiveData2 = new MutableLiveData<>();
        this._deleteCardResult = mutableLiveData2;
        this.deleteCardResult = mutableLiveData2;
        MutableLiveData<Boolean> mutableLiveData3 = new MutableLiveData<>();
        this._createCardResult = mutableLiveData3;
        this.createCardResult = mutableLiveData3;
        MutableLiveData<PayCardInfo> mutableLiveData4 = new MutableLiveData<>();
        this._identifyResult = mutableLiveData4;
        this.identifyResult = mutableLiveData4;
        MutableLiveData<Boolean> mutableLiveData5 = new MutableLiveData<>();
        this._identifyCardResult = mutableLiveData5;
        this.identifyCardResult = mutableLiveData5;
        MutableLiveData<Boolean> mutableLiveData6 = new MutableLiveData<>();
        this._editCardResult = mutableLiveData6;
        this.editCardResult = mutableLiveData6;
        Boolean bool = Boolean.FALSE;
        this._isLoading = new MutableLiveData<>(bool);
        this._isEditLoading = new MutableLiveData<>(bool);
        this._cancelDetected = new MutableLiveData<>(bool);
        this.OPERATE_IDENTIFY_CARD = "identify";
        this.OPERATE_OPEN_CARD = TtmlNode.TEXT_EMPHASIS_MARK_OPEN;
        this.OPERATE_DELETE_CARD = "delete";
        lo4.devicePrimary.messageApi.e(12, 18, this);
    }

    @NotNull
    public final LiveData<Boolean> A() {
        return this.createCardResult;
    }

    @NotNull
    public final LiveData<Boolean> B() {
        return this.deleteCardResult;
    }

    @NotNull
    public final LiveData<Boolean> C() {
        return this.editCardResult;
    }

    @NotNull
    public final LiveData<Boolean> D() {
        return this.identifyCardResult;
    }

    @NotNull
    public final LiveData<PayCardInfo> E() {
        return this.identifyResult;
    }

    @NotNull
    /* renamed from: F, reason: from getter */
    public final String getOPERATE_OPEN_CARD() {
        return this.OPERATE_OPEN_CARD;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object G(@NotNull Continuation<? super Unit> continuation) {
        DoorIssueVm$identifyCard$1 doorIssueVm$identifyCard$1;
        OverSeasCardConstant.PayCardInfo cardInfo;
        OverSeasCardConstant.State state;
        if (continuation instanceof DoorIssueVm$identifyCard$1) {
            doorIssueVm$identifyCard$1 = (DoorIssueVm$identifyCard$1) continuation;
            int i = doorIssueVm$identifyCard$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                doorIssueVm$identifyCard$1.label = i - Integer.MIN_VALUE;
            } else {
                doorIssueVm$identifyCard$1 = new DoorIssueVm$identifyCard$1(this, continuation);
            }
        }
        Object objJ = doorIssueVm$identifyCard$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = doorIssueVm$identifyCard$1.label;
        PayCardInfo payCardInfoT = null;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objJ);
            String str = this.OPERATE_IDENTIFY_CARD;
            doorIssueVm$identifyCard$1.label = 1;
            objJ = OperateCardRepositoryKt.j(str, null, doorIssueVm$identifyCard$1);
            if (objJ == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objJ);
        }
        OperateCard.OperateCardResponse operateCardResponse = (OperateCard.OperateCardResponse) objJ;
        OverSeasCardConstant.OperateErrorCode code = (operateCardResponse == null || (state = operateCardResponse.getState()) == null) ? null : state.getCode();
        y1b.d("DoorIssueVm", "identifyCard code = " + code + " ");
        if (code == OverSeasCardConstant.OperateErrorCode.OPERATE_ERROR_CODE_SUCCESS) {
            if (operateCardResponse != null && (cardInfo = operateCardResponse.getCardInfo()) != null) {
                payCardInfoT = t(cardInfo);
            }
            this._identifyResult.postValue(payCardInfoT);
            this._identifyCardResult.postValue(Boxing.boxBoolean(true));
        } else if (code == OverSeasCardConstant.OperateErrorCode.OPERATE_ERROR_IDENTIFY_NOT_SUPPORTED) {
            this._createCardResult.postValue(Boxing.boxBoolean(false));
            this._identifyCardResult.postValue(Boxing.boxBoolean(false));
            MutableLiveData<CreateCardError> mutableLiveData = this._createCardError;
            String string = jf8.b().getString(R.string.entrance_card_not_support_title);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String string2 = jf8.b().getString(R.string.entrance_card_not_support_desc);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            mutableLiveData.postValue(new CreateCardError(string, string2, 10001));
        } else {
            this._createCardResult.postValue(Boxing.boxBoolean(false));
            this._identifyCardResult.postValue(Boxing.boxBoolean(false));
            MutableLiveData<CreateCardError> mutableLiveData2 = this._createCardError;
            String string3 = jf8.b().getString(R.string.entrance_card_detect_fail_half);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            String string4 = jf8.b().getString(R.string.entrance_detect_fail_desc);
            Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
            mutableLiveData2.postValue(new CreateCardError(string3, string4, -1));
        }
        return Unit.INSTANCE;
    }

    public final void H() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new DoorIssueVm$identifyDoorCard$1(this, null), 3, null);
    }

    @NotNull
    public final LiveData<Boolean> I() {
        return this._isEditLoading;
    }

    @NotNull
    public final LiveData<Boolean> K() {
        return this._isLoading;
    }

    public final void L() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new DoorIssueVm$openDoorCard$1(this, null), 3, null);
    }

    @Override // androidx.lifecycle.ViewModel
    public void onCleared() {
        super.onCleared();
        lo4.devicePrimary.messageApi.r(12, 18, this);
    }

    @Override // com.oplus.aiunit.vision.jp4.a
    public void onMessageReceived(@NotNull String mac, @NotNull MessageEvent event) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        Intrinsics.checkNotNullParameter(event, "event");
        y1b.b("DoorIssueVm", "DoorIssueVm onMessageReceived mac = " + mac + " ,event = " + event);
        if (event.getCommandId() == 18) {
            this._cancelDetected.postValue(Boolean.TRUE);
        }
    }

    public final void s() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new DoorIssueVm$cancelReadCard$1(null), 3, null);
    }

    public final PayCardInfo t(OverSeasCardConstant.PayCardInfo device) {
        String uid = device.getUid();
        Intrinsics.checkNotNullExpressionValue(uid, "getUid(...)");
        String sak = device.getSak();
        Intrinsics.checkNotNullExpressionValue(sak, "getSak(...)");
        String atqa = device.getAtqa();
        Intrinsics.checkNotNullExpressionValue(atqa, "getAtqa(...)");
        String cardName = device.getCardName();
        Intrinsics.checkNotNullExpressionValue(cardName, "getCardName(...)");
        String cardStatus = device.getCardStatus();
        Intrinsics.checkNotNullExpressionValue(cardStatus, "getCardStatus(...)");
        String cardImg = device.getCardImg();
        Intrinsics.checkNotNullExpressionValue(cardImg, "getCardImg(...)");
        return new PayCardInfo(uid, sak, atqa, cardName, cardStatus, cardImg);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(@Nullable String str, @NotNull Continuation<? super Unit> continuation) {
        DoorIssueVm$deleteCard$1 doorIssueVm$deleteCard$1;
        OverSeasCardConstant.State state;
        if (continuation instanceof DoorIssueVm$deleteCard$1) {
            doorIssueVm$deleteCard$1 = (DoorIssueVm$deleteCard$1) continuation;
            int i = doorIssueVm$deleteCard$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                doorIssueVm$deleteCard$1.label = i - Integer.MIN_VALUE;
            } else {
                doorIssueVm$deleteCard$1 = new DoorIssueVm$deleteCard$1(this, continuation);
            }
        }
        Object objJ = doorIssueVm$deleteCard$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = doorIssueVm$deleteCard$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objJ);
            String str2 = this.OPERATE_DELETE_CARD;
            doorIssueVm$deleteCard$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
            doorIssueVm$deleteCard$1.label = 1;
            objJ = OperateCardRepositoryKt.j(str2, str, doorIssueVm$deleteCard$1);
            if (objJ == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objJ);
        }
        OperateCard.OperateCardResponse operateCardResponse = (OperateCard.OperateCardResponse) objJ;
        this._isLoading.postValue(Boxing.boxBoolean(false));
        if (((operateCardResponse == null || (state = operateCardResponse.getState()) == null) ? null : state.getCode()) == OverSeasCardConstant.OperateErrorCode.OPERATE_ERROR_CODE_SUCCESS) {
            y1b.d("DoorIssueVm", "deleteCard success");
            this._deleteCardResult.postValue(Boxing.boxBoolean(true));
        } else {
            this._deleteCardResult.postValue(Boxing.boxBoolean(false));
        }
        return Unit.INSTANCE;
    }

    public final void v(@Nullable String uid) {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new DoorIssueVm$deleteDoorCard$1(this, uid, null), 3, null);
    }

    public final void w(@Nullable String uid, @Nullable String cardName) {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new DoorIssueVm$editAccessCard$1(this, uid, cardName, null), 3, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object x(@Nullable String str, @Nullable String str2, @NotNull Continuation<? super Unit> continuation) {
        DoorIssueVm$editSusCard$1 doorIssueVm$editSusCard$1;
        OverSeasCardConstant.State state;
        if (continuation instanceof DoorIssueVm$editSusCard$1) {
            doorIssueVm$editSusCard$1 = (DoorIssueVm$editSusCard$1) continuation;
            int i = doorIssueVm$editSusCard$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                doorIssueVm$editSusCard$1.label = i - Integer.MIN_VALUE;
            } else {
                doorIssueVm$editSusCard$1 = new DoorIssueVm$editSusCard$1(this, continuation);
            }
        }
        Object objD = doorIssueVm$editSusCard$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = doorIssueVm$editSusCard$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objD);
            doorIssueVm$editSusCard$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
            doorIssueVm$editSusCard$1.L$1 = SpillingKt.nullOutSpilledVariable(str2);
            doorIssueVm$editSusCard$1.label = 1;
            objD = OperateCardRepositoryKt.d(str, str2, doorIssueVm$editSusCard$1);
            if (objD == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objD);
        }
        EditCard.EditCardResponse editCardResponse = (EditCard.EditCardResponse) objD;
        this._isEditLoading.postValue(Boxing.boxBoolean(false));
        if (((editCardResponse == null || (state = editCardResponse.getState()) == null) ? null : state.getCode()) == OverSeasCardConstant.OperateErrorCode.OPERATE_ERROR_CODE_SUCCESS) {
            y1b.d("DoorIssueVm", "editSusCard success");
            this._editCardResult.postValue(Boxing.boxBoolean(true));
        } else {
            this._editCardResult.postValue(Boxing.boxBoolean(false));
        }
        return Unit.INSTANCE;
    }

    @NotNull
    public final LiveData<Boolean> y() {
        return this._cancelDetected;
    }

    @NotNull
    public final LiveData<CreateCardError> z() {
        return this.createCardError;
    }
}
