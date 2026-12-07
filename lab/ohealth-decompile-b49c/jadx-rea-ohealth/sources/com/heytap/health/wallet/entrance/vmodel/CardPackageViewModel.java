package com.heytap.health.wallet.entrance.vmodel;

import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.wallet.bean.CardPackageListRspVo;
import com.heytap.health.wallet.model.response.PayCardInfo;
import com.oplus.aiunit.vision.fw8;
import com.oppo.wear.wallet.proto.OverSeasCardConstant;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0003J\r\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0003J\r\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\u0003J\u0019\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t*\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\r\u001a\b\u0012\u0004\u0012\u00020\n0\t*\u00020\bH\u0002¢\u0006\u0004\b\r\u0010\fJ#\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u000e2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0002¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0017\u001a\u00020\u00148\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u001c\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00190\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR$\u0010$\u001a\u0004\u0018\u00010\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u001c\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00110\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0017\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00190(8F¢\u0006\u0006\u001a\u0004\b)\u0010*¨\u0006,"}, d2 = {"Lcom/heytap/health/wallet/entrance/vmodel/CardPackageViewModel;", "Landroidx/lifecycle/ViewModel;", "<init>", "()V", "", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "w", "y", "Lkotlinx/coroutines/CoroutineScope;", "Lkotlinx/coroutines/Deferred;", "", "z", "(Lkotlinx/coroutines/CoroutineScope;)Lkotlinx/coroutines/Deferred;", "t", "", "Lcom/oppo/wear/wallet/proto/OverSeasCardConstant$PayCardInfo;", "deviceList", "Lcom/heytap/health/wallet/model/response/PayCardInfo;", "u", "(Ljava/util/List;)Ljava/util/List;", "", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Ljava/lang/String;", "TAG", "Landroidx/lifecycle/MutableLiveData;", "Lcom/heytap/health/wallet/entrance/vmodel/DevInfoState;", "j", "Landroidx/lifecycle/MutableLiveData;", "_initDevInfoState", "Lcom/heytap/health/wallet/bean/CardPackageListRspVo;", "k", "Lcom/heytap/health/wallet/bean/CardPackageListRspVo;", "v", "()Lcom/heytap/health/wallet/bean/CardPackageListRspVo;", "B", "(Lcom/heytap/health/wallet/bean/CardPackageListRspVo;)V", "cardPkg", CmcdData.STREAM_TYPE_LIVE, "Ljava/util/List;", "openedCardList", "Landroidx/lifecycle/LiveData;", "x", "()Landroidx/lifecycle/LiveData;", "initDevInfoState", "walletmain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCardPackageViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CardPackageViewModel.kt\ncom/heytap/health/wallet/entrance/vmodel/CardPackageViewModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,163:1\n1563#2:164\n1634#2,3:165\n774#2:168\n865#2,2:169\n1374#2:171\n1460#2,5:172\n*S KotlinDebug\n*F\n+ 1 CardPackageViewModel.kt\ncom/heytap/health/wallet/entrance/vmodel/CardPackageViewModel\n*L\n122#1:164\n122#1:165,3\n148#1:168\n148#1:169,2\n157#1:171\n157#1:172,5\n*E\n"})
/* loaded from: classes10.dex */
public final class CardPackageViewModel extends ViewModel {

    /* renamed from: k, reason: from kotlin metadata */
    @Nullable
    public CardPackageListRspVo cardPkg;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final String TAG = "CardPkgVM";

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public MutableLiveData<DevInfoState> _initDevInfoState = new MutableLiveData<>();

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public List<PayCardInfo> openedCardList = CollectionsKt.emptyList();

    public final void A() {
        this._initDevInfoState.setValue(DevInfoState.INIT);
    }

    public final void B(@Nullable CardPackageListRspVo cardPackageListRspVo) {
        this.cardPkg = cardPackageListRspVo;
    }

    public final Deferred<Boolean> t(CoroutineScope coroutineScope) {
        return BuildersKt__Builders_commonKt.async$default(coroutineScope, fw8.a.e(), null, new CardPackageViewModel$cardPkgAsync$1(this, null), 2, null);
    }

    public final List<PayCardInfo> u(List<OverSeasCardConstant.PayCardInfo> deviceList) {
        List<OverSeasCardConstant.PayCardInfo> list = deviceList;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (OverSeasCardConstant.PayCardInfo payCardInfo : list) {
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

    @Nullable
    /* renamed from: v, reason: from getter */
    public final CardPackageListRspVo getCardPkg() {
        return this.cardPkg;
    }

    public final void w() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new CardPackageViewModel$getData$1(this, null), 3, null);
    }

    @NotNull
    public final LiveData<DevInfoState> x() {
        return this._initDevInfoState;
    }

    public final void y() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new CardPackageViewModel$getNfcState$1(this, null), 3, null);
    }

    public final Deferred<Boolean> z(CoroutineScope coroutineScope) {
        return BuildersKt__Builders_commonKt.async$default(coroutineScope, fw8.a.e(), null, new CardPackageViewModel$nfcStateAsync$1(this, null), 2, null);
    }
}
