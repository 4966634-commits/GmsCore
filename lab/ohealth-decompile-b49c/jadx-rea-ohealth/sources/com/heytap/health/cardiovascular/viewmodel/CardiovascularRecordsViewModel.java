package com.heytap.health.cardiovascular.viewmodel;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.model.AssessmentRecord;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.base.base.BaseViewModel;
import com.heytap.health.cardiovascular.adapter.CardiovascularItemAdapter;
import com.heytap.health.cardiovascular.bean.BottomUIState;
import com.heytap.health.cardiovascular.model.CardiovascularRepository;
import com.heytap.health.cardiovascular.util.CardiovascularUtil;
import com.heytap.health.cardiovascular.viewmodel.CardiovascularRecordsViewModel;
import com.oplus.aiunit.vision.eng;
import com.oplus.aiunit.vision.ey2;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.gng;
import com.oplus.aiunit.vision.gy2;
import com.oplus.aiunit.vision.ing;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.tbf;
import com.oplus.aiunit.vision.up9;
import com.oplus.aiunit.vision.vz2;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\u0006J\r\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\u0006J\u0010\u0010\n\u001a\u00020\tH\u0086@¢\u0006\u0004\b\n\u0010\u000bJ\u0018\u0010\u000e\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\fH\u0086@¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010H\u0086@¢\u0006\u0004\b\u0011\u0010\u000bJ\u0010\u0010\u0012\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b\u0012\u0010\u000bJ\u000f\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0016\u0010\u0006R\u001a\u0010\u001c\u001a\u00020\u00178\u0006X\u0086D¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001a\u0010\"\u001a\u00020\u001d8\u0006X\u0086D¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u001b\u0010&\u001a\u00020\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010\u0015R\u001b\u0010)\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b'\u0010$\u001a\u0004\b(\u0010\u0006R\u001b\u0010.\u001a\u00020*8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b+\u0010$\u001a\u0004\b,\u0010-R\u0016\u00101\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0018\u00104\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u001b\u00107\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b5\u0010$\u001a\u0004\b6\u0010\u0006¨\u00068"}, d2 = {"Lcom/heytap/health/cardiovascular/viewmodel/CardiovascularRecordsViewModel;", "Lcom/heytap/health/base/base/BaseViewModel;", "<init>", "()V", "", "B", "()Z", "D", "C", "Lcom/oplus/aiunit/vision/vz2;", UserInfo.SEX_FEMALE, "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/heytap/health/cardiovascular/adapter/CardiovascularItemAdapter;", "adapter", "G", "(Lcom/heytap/health/cardiovascular/adapter/CardiovascularItemAdapter;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/heytap/health/cardiovascular/bean/BottomUIState;", "u", "t", "Lcom/oplus/aiunit/vision/ey2;", "y", "()Lcom/oplus/aiunit/vision/ey2;", "z", "", "j", "Ljava/lang/String;", "getTAG", "()Ljava/lang/String;", "TAG", "", "k", "I", "getONR_PAGE_COUNT", "()I", "ONR_PAGE_COUNT", CmcdData.STREAM_TYPE_LIVE, "Lkotlin/Lazy;", "v", "curAbility", CmcdData.OBJECT_TYPE_MANIFEST, ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "isCurDeviceSupportFeature", "Lcom/heytap/health/cardiovascular/model/CardiovascularRepository;", "n", "w", "()Lcom/heytap/health/cardiovascular/model/CardiovascularRepository;", "repository", "o", "Z", "showMenu", TtmlNode.TAG_P, "Lcom/oplus/aiunit/vision/vz2;", "uiState", "q", "x", "support60sV2", "cardiovascular_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCardiovascularRecordsViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CardiovascularRecordsViewModel.kt\ncom/heytap/health/cardiovascular/viewmodel/CardiovascularRecordsViewModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,198:1\n1573#2:199\n1604#2,4:200\n1573#2:204\n1604#2,4:205\n*S KotlinDebug\n*F\n+ 1 CardiovascularRecordsViewModel.kt\ncom/heytap/health/cardiovascular/viewmodel/CardiovascularRecordsViewModel\n*L\n114#1:199\n114#1:200,4\n156#1:204\n156#1:205,4\n*E\n"})
/* loaded from: classes8.dex */
public final class CardiovascularRecordsViewModel extends BaseViewModel {

    /* renamed from: p, reason: from kotlin metadata */
    @Nullable
    public vz2 uiState;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final String TAG = "CVRecordsViewModel";

    /* renamed from: k, reason: from kotlin metadata */
    public final int ONR_PAGE_COUNT = 15;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final Lazy curAbility = LazyKt.lazy(new CardiovascularRecordsViewModel$curAbility$2(this));

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final Lazy isCurDeviceSupportFeature = LazyKt.lazy(new CardiovascularRecordsViewModel$isCurDeviceSupportFeature$2(this));

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final Lazy repository = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.wz2
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return CardiovascularRecordsViewModel.E();
        }
    });

    /* renamed from: o, reason: from kotlin metadata */
    public boolean showMenu = true;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final Lazy support60sV2 = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.xz2
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Boolean.valueOf(CardiovascularRecordsViewModel.H());
        }
    });

    public static final CardiovascularRepository E() {
        return new CardiovascularRepository();
    }

    public static final boolean H() {
        return gy2.b(lo4.managerApi.getCurrActiveMac()).o();
    }

    public final boolean A() {
        return ((Boolean) this.isCurDeviceSupportFeature.getValue()).booleanValue();
    }

    public final boolean B() {
        return v().t3();
    }

    public final boolean C() {
        return this.uiState instanceof vz2.b;
    }

    /* renamed from: D, reason: from getter */
    public final boolean getShowMenu() {
        return this.showMenu;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object F(@NotNull Continuation<? super vz2> continuation) {
        CardiovascularRecordsViewModel$requestDefaultCardiovascularData$1 cardiovascularRecordsViewModel$requestDefaultCardiovascularData$1;
        List list;
        BottomUIState bottomUIState;
        int i;
        vz2 aVar;
        if (continuation instanceof CardiovascularRecordsViewModel$requestDefaultCardiovascularData$1) {
            cardiovascularRecordsViewModel$requestDefaultCardiovascularData$1 = (CardiovascularRecordsViewModel$requestDefaultCardiovascularData$1) continuation;
            int i2 = cardiovascularRecordsViewModel$requestDefaultCardiovascularData$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                cardiovascularRecordsViewModel$requestDefaultCardiovascularData$1.label = i2 - Integer.MIN_VALUE;
            } else {
                cardiovascularRecordsViewModel$requestDefaultCardiovascularData$1 = new CardiovascularRecordsViewModel$requestDefaultCardiovascularData$1(this, continuation);
            }
        }
        CardiovascularRecordsViewModel$requestDefaultCardiovascularData$1 cardiovascularRecordsViewModel$requestDefaultCardiovascularData$12 = cardiovascularRecordsViewModel$requestDefaultCardiovascularData$1;
        Object objC = cardiovascularRecordsViewModel$requestDefaultCardiovascularData$12.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = cardiovascularRecordsViewModel$requestDefaultCardiovascularData$12.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objC);
            CardiovascularRepository cardiovascularRepositoryW = w();
            int i4 = this.ONR_PAGE_COUNT;
            cardiovascularRecordsViewModel$requestDefaultCardiovascularData$12.label = 1;
            objC = CardiovascularRepository.c(cardiovascularRepositoryW, null, i4, cardiovascularRecordsViewModel$requestDefaultCardiovascularData$12, 1, null);
            if (objC != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i3 != 1) {
            if (i3 == 2) {
                List list2 = (List) cardiovascularRecordsViewModel$requestDefaultCardiovascularData$12.L$0;
                ResultKt.throwOnFailure(objC);
                list = list2;
                bottomUIState = (BottomUIState) objC;
                cardiovascularRecordsViewModel$requestDefaultCardiovascularData$12.L$0 = list;
                cardiovascularRecordsViewModel$requestDefaultCardiovascularData$12.L$1 = bottomUIState;
                cardiovascularRecordsViewModel$requestDefaultCardiovascularData$12.I$0 = 1;
                cardiovascularRecordsViewModel$requestDefaultCardiovascularData$12.label = 3;
                objC = t(cardiovascularRecordsViewModel$requestDefaultCardiovascularData$12);
                if (objC != coroutine_suspended) {
                    i = 1;
                    boolean zBooleanValue = ((Boolean) objC).booleanValue();
                    if (list.isEmpty()) {
                    }
                    f2b.o(this.TAG, "requestAllCardiovascularData() result = " + aVar);
                    this.uiState = aVar;
                    return aVar;
                }
                return coroutine_suspended;
            }
            if (i3 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i = cardiovascularRecordsViewModel$requestDefaultCardiovascularData$12.I$0;
            bottomUIState = (BottomUIState) cardiovascularRecordsViewModel$requestDefaultCardiovascularData$12.L$1;
            list = (List) cardiovascularRecordsViewModel$requestDefaultCardiovascularData$12.L$0;
            ResultKt.throwOnFailure(objC);
            boolean zBooleanValue2 = ((Boolean) objC).booleanValue();
            if (list.isEmpty()) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(new eng(zBooleanValue2));
                List list3 = list;
                ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
                int i5 = 0;
                for (Object obj : list3) {
                    int i6 = i5 + 1;
                    if (i5 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    arrayList2.add(new tbf(i5 == 0, (AssessmentRecord) obj));
                    i5 = i6;
                }
                arrayList.addAll(arrayList2);
                aVar = new vz2.b(arrayList, bottomUIState);
            } else {
                aVar = new vz2.a(i != 0, CollectionsKt.mutableListOf(new ing(false), new eng(zBooleanValue2), new gng(i != 0)), bottomUIState);
            }
            f2b.o(this.TAG, "requestAllCardiovascularData() result = " + aVar);
            this.uiState = aVar;
            return aVar;
        }
        ResultKt.throwOnFailure(objC);
        List list4 = (List) objC;
        this.showMenu = !list4.isEmpty() || A();
        cardiovascularRecordsViewModel$requestDefaultCardiovascularData$12.L$0 = list4;
        cardiovascularRecordsViewModel$requestDefaultCardiovascularData$12.label = 2;
        Object objU = u(cardiovascularRecordsViewModel$requestDefaultCardiovascularData$12);
        if (objU != coroutine_suspended) {
            list = list4;
            objC = objU;
            bottomUIState = (BottomUIState) objC;
            cardiovascularRecordsViewModel$requestDefaultCardiovascularData$12.L$0 = list;
            cardiovascularRecordsViewModel$requestDefaultCardiovascularData$12.L$1 = bottomUIState;
            cardiovascularRecordsViewModel$requestDefaultCardiovascularData$12.I$0 = 1;
            cardiovascularRecordsViewModel$requestDefaultCardiovascularData$12.label = 3;
            objC = t(cardiovascularRecordsViewModel$requestDefaultCardiovascularData$12);
            if (objC != coroutine_suspended) {
            }
        }
        return coroutine_suspended;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object G(@NotNull CardiovascularItemAdapter cardiovascularItemAdapter, @NotNull Continuation<? super Boolean> continuation) {
        CardiovascularRecordsViewModel$requestMoreListData$1 cardiovascularRecordsViewModel$requestMoreListData$1;
        List<up9> listB;
        Object objB;
        if (continuation instanceof CardiovascularRecordsViewModel$requestMoreListData$1) {
            cardiovascularRecordsViewModel$requestMoreListData$1 = (CardiovascularRecordsViewModel$requestMoreListData$1) continuation;
            int i = cardiovascularRecordsViewModel$requestMoreListData$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                cardiovascularRecordsViewModel$requestMoreListData$1.label = i - Integer.MIN_VALUE;
            } else {
                cardiovascularRecordsViewModel$requestMoreListData$1 = new CardiovascularRecordsViewModel$requestMoreListData$1(this, continuation);
            }
        }
        Object obj = cardiovascularRecordsViewModel$requestMoreListData$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = cardiovascularRecordsViewModel$requestMoreListData$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            vz2 vz2Var = this.uiState;
            if (!(vz2Var instanceof vz2.b)) {
                return Boxing.boxBoolean(true);
            }
            Intrinsics.checkNotNull(vz2Var, "null cannot be cast to non-null type com.heytap.health.cardiovascular.bean.CardiovascularRecordsUIResult.QuicklyCheckupList");
            listB = ((vz2.b) vz2Var).b();
            up9 up9Var = (up9) CollectionsKt.lastOrNull((List) listB);
            long startTimestamp = up9Var instanceof tbf ? ((tbf) up9Var).getRecordData().getStartTimestamp() - 1 : 0L;
            if (startTimestamp == 0) {
                return Boxing.boxBoolean(true);
            }
            CardiovascularRepository cardiovascularRepositoryW = w();
            Long lBoxLong = Boxing.boxLong(startTimestamp);
            int i3 = this.ONR_PAGE_COUNT;
            cardiovascularRecordsViewModel$requestMoreListData$1.L$0 = cardiovascularItemAdapter;
            cardiovascularRecordsViewModel$requestMoreListData$1.L$1 = listB;
            cardiovascularRecordsViewModel$requestMoreListData$1.L$2 = SpillingKt.nullOutSpilledVariable(up9Var);
            cardiovascularRecordsViewModel$requestMoreListData$1.J$0 = startTimestamp;
            cardiovascularRecordsViewModel$requestMoreListData$1.label = 1;
            objB = cardiovascularRepositoryW.b(lBoxLong, i3, cardiovascularRecordsViewModel$requestMoreListData$1);
            if (objB == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            List<up9> list = (List) cardiovascularRecordsViewModel$requestMoreListData$1.L$1;
            CardiovascularItemAdapter cardiovascularItemAdapter2 = (CardiovascularItemAdapter) cardiovascularRecordsViewModel$requestMoreListData$1.L$0;
            ResultKt.throwOnFailure(obj);
            listB = list;
            cardiovascularItemAdapter = cardiovascularItemAdapter2;
            objB = obj;
        }
        Iterable iterable = (Iterable) objB;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable, 10));
        int i4 = 0;
        for (Object obj2 : iterable) {
            int i5 = i4 + 1;
            if (i4 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            arrayList.add(new tbf(false, (AssessmentRecord) obj2));
            i4 = i5;
        }
        f2b.o(this.TAG, "requestMoreListData 60sDataList moredata size = " + arrayList.size());
        if (arrayList.isEmpty()) {
            return Boxing.boxBoolean(true);
        }
        listB.addAll(arrayList);
        cardiovascularItemAdapter.v().addAll(arrayList);
        cardiovascularItemAdapter.notifyDataSetChanged();
        return Boxing.boxBoolean(false);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object t(@NotNull Continuation<? super Boolean> continuation) {
        CardiovascularRecordsViewModel$checkShowActiveEcgTip$1 cardiovascularRecordsViewModel$checkShowActiveEcgTip$1;
        if (continuation instanceof CardiovascularRecordsViewModel$checkShowActiveEcgTip$1) {
            cardiovascularRecordsViewModel$checkShowActiveEcgTip$1 = (CardiovascularRecordsViewModel$checkShowActiveEcgTip$1) continuation;
            int i = cardiovascularRecordsViewModel$checkShowActiveEcgTip$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                cardiovascularRecordsViewModel$checkShowActiveEcgTip$1.label = i - Integer.MIN_VALUE;
            } else {
                cardiovascularRecordsViewModel$checkShowActiveEcgTip$1 = new CardiovascularRecordsViewModel$checkShowActiveEcgTip$1(this, continuation);
            }
        }
        Object objG = cardiovascularRecordsViewModel$checkShowActiveEcgTip$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = cardiovascularRecordsViewModel$checkShowActiveEcgTip$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objG);
            CardiovascularUtil cardiovascularUtil = CardiovascularUtil.a;
            if (cardiovascularUtil.e()) {
                cardiovascularRecordsViewModel$checkShowActiveEcgTip$1.label = 1;
                objG = cardiovascularUtil.g(cardiovascularRecordsViewModel$checkShowActiveEcgTip$1);
                if (objG == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            f2b.n("CardiovascularRecordsViewModel checkShowActiveEcgTip() result = " + z);
            return Boxing.boxBoolean(z);
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(objG);
        boolean z = ((Boolean) objG).booleanValue() && !CardiovascularUtil.a.d();
        f2b.n("CardiovascularRecordsViewModel checkShowActiveEcgTip() result = " + z);
        return Boxing.boxBoolean(z);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(@NotNull Continuation<? super BottomUIState> continuation) {
        CardiovascularRecordsViewModel$fetchBottomUIState$1 cardiovascularRecordsViewModel$fetchBottomUIState$1;
        if (continuation instanceof CardiovascularRecordsViewModel$fetchBottomUIState$1) {
            cardiovascularRecordsViewModel$fetchBottomUIState$1 = (CardiovascularRecordsViewModel$fetchBottomUIState$1) continuation;
            int i = cardiovascularRecordsViewModel$fetchBottomUIState$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                cardiovascularRecordsViewModel$fetchBottomUIState$1.label = i - Integer.MIN_VALUE;
            } else {
                cardiovascularRecordsViewModel$fetchBottomUIState$1 = new CardiovascularRecordsViewModel$fetchBottomUIState$1(this, continuation);
            }
        }
        Object objG = cardiovascularRecordsViewModel$fetchBottomUIState$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = cardiovascularRecordsViewModel$fetchBottomUIState$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objG);
            if (!A()) {
                return BottomUIState.None;
            }
            CardiovascularUtil cardiovascularUtil = CardiovascularUtil.a;
            cardiovascularRecordsViewModel$fetchBottomUIState$1.label = 1;
            objG = cardiovascularUtil.g(cardiovascularRecordsViewModel$fetchBottomUIState$1);
            if (objG == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objG);
        }
        boolean zBooleanValue = ((Boolean) objG).booleanValue();
        f2b.n("CardiovascularRecordsViewModel fetchPrepareState isPrepare = " + zBooleanValue);
        return zBooleanValue ? BottomUIState.Measure : BottomUIState.Prepare;
    }

    public final ey2 v() {
        return (ey2) this.curAbility.getValue();
    }

    public final CardiovascularRepository w() {
        return (CardiovascularRepository) this.repository.getValue();
    }

    public final boolean x() {
        return ((Boolean) this.support60sV2.getValue()).booleanValue();
    }

    public final ey2 y() {
        return gy2.b(lo4.managerApi.getCurrActiveMac());
    }

    public final boolean z() {
        if (!gy2.b(lo4.managerApi.getCurrActiveMac()).M0()) {
            return false;
        }
        f2b.n("initIsSupportFeature isSupportFeature = true");
        return true;
    }
}
