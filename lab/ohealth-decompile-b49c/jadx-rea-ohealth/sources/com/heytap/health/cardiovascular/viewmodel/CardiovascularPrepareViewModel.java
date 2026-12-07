package com.heytap.health.cardiovascular.viewmodel;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.health.base.base.BaseViewModel;
import com.heytap.health.cardiovascular.model.CardiovascularRepository;
import com.heytap.health.cardiovascular.util.CardiovascularUtil;
import com.oplus.aiunit.vision.f2b;
import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeFormatter;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0003J\u0015\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0006H\u0082@¢\u0006\u0004\b\n\u0010\u000bR\u001d\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00060\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00060\f8\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u000e\u001a\u0004\b\u0013\u0010\u0010R\u001d\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00060\f8\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u000e\u001a\u0004\b\u0016\u0010\u0010R\u0017\u0010\u001d\u001a\u00020\u00188\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001d\u0010$\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u001d\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00060\f8\u0006¢\u0006\f\n\u0004\b%\u0010\u000e\u001a\u0004\b&\u0010\u0010¨\u0006("}, d2 = {"Lcom/heytap/health/cardiovascular/viewmodel/CardiovascularPrepareViewModel;", "Lcom/heytap/health/base/base/BaseViewModel;", "<init>", "()V", "", "x", "", "isPrepare", "w", "(Z)V", TtmlNode.TAG_P, "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/compose/runtime/MutableState;", "j", "Landroidx/compose/runtime/MutableState;", "v", "()Landroidx/compose/runtime/MutableState;", "userInfoPrepareState", "k", "r", "ecgPrepareState", CmcdData.STREAM_TYPE_LIVE, CmcdData.STREAMING_FORMAT_SS, "joinProjectPrepareState", "Lcom/heytap/health/cardiovascular/model/CardiovascularRepository;", CmcdData.OBJECT_TYPE_MANIFEST, "Lcom/heytap/health/cardiovascular/model/CardiovascularRepository;", "getRepository", "()Lcom/heytap/health/cardiovascular/model/CardiovascularRepository;", "repository", "Landroidx/lifecycle/MutableLiveData;", "", "n", "Landroidx/lifecycle/MutableLiveData;", "u", "()Landroidx/lifecycle/MutableLiveData;", "showAgeDialog", "o", "t", "needActiveEcg", "cardiovascular_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class CardiovascularPrepareViewModel extends BaseViewModel {

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final MutableState<Boolean> userInfoPrepareState;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final MutableState<Boolean> ecgPrepareState;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final MutableState<Boolean> joinProjectPrepareState;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final CardiovascularRepository repository;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<Integer> showAgeDialog;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final MutableState<Boolean> needActiveEcg;

    public CardiovascularPrepareViewModel() {
        Boolean bool = Boolean.FALSE;
        this.userInfoPrepareState = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(bool, null, 2, null);
        this.ecgPrepareState = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(bool, null, 2, null);
        this.joinProjectPrepareState = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(bool, null, 2, null);
        this.repository = new CardiovascularRepository();
        this.showAgeDialog = new MutableLiveData<>();
        this.needActiveEcg = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(bool, null, 2, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object p(Continuation<? super Boolean> continuation) {
        CardiovascularPrepareViewModel$checkUserInfo$1 cardiovascularPrepareViewModel$checkUserInfo$1;
        if (continuation instanceof CardiovascularPrepareViewModel$checkUserInfo$1) {
            cardiovascularPrepareViewModel$checkUserInfo$1 = (CardiovascularPrepareViewModel$checkUserInfo$1) continuation;
            int i = cardiovascularPrepareViewModel$checkUserInfo$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                cardiovascularPrepareViewModel$checkUserInfo$1.label = i - Integer.MIN_VALUE;
            } else {
                cardiovascularPrepareViewModel$checkUserInfo$1 = new CardiovascularPrepareViewModel$checkUserInfo$1(this, continuation);
            }
        }
        Object objE = cardiovascularPrepareViewModel$checkUserInfo$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = cardiovascularPrepareViewModel$checkUserInfo$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objE);
            CardiovascularRepository cardiovascularRepository = this.repository;
            cardiovascularPrepareViewModel$checkUserInfo$1.label = 1;
            objE = cardiovascularRepository.e(cardiovascularPrepareViewModel$checkUserInfo$1);
            if (objE == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objE);
        }
        Map map = (Map) objE;
        String str = (String) map.get(DBTableConstants.DBFamilyMemberInfoTable.HEIGHT);
        String str2 = (String) map.get("weight");
        String str3 = (String) map.get(DBTableConstants.DBFamilyMemberInfoTable.SEX);
        String str4 = (String) map.get("birth");
        if (str4 != null) {
            int years = Period.between(LocalDate.parse(str4, DateTimeFormatter.ofPattern("yyyy-MM-dd")), LocalDate.now()).getYears();
            f2b.n("getUserInfo() birth = " + str4 + "; age = " + years);
            if (years < 18) {
                MutableLiveData<Integer> mutableLiveData = this.showAgeDialog;
                Integer value = mutableLiveData.getValue();
                mutableLiveData.postValue(Boxing.boxInt((value != null ? value.intValue() : 0) + 1));
            }
        }
        return Boxing.boxBoolean((str == null || str2 == null || str3 == null || str4 == null) ? false : true);
    }

    @NotNull
    public final MutableState<Boolean> r() {
        return this.ecgPrepareState;
    }

    @NotNull
    public final MutableState<Boolean> s() {
        return this.joinProjectPrepareState;
    }

    @NotNull
    public final MutableState<Boolean> t() {
        return this.needActiveEcg;
    }

    @NotNull
    public final MutableLiveData<Integer> u() {
        return this.showAgeDialog;
    }

    @NotNull
    public final MutableState<Boolean> v() {
        return this.userInfoPrepareState;
    }

    public final void w(boolean isPrepare) {
        CardiovascularUtil.a.n(isPrepare);
    }

    public final void x() {
        f2b.n("CardiovascularPrepareViewModel syncState() 更新状态");
        MutableState<Boolean> mutableState = this.needActiveEcg;
        CardiovascularUtil cardiovascularUtil = CardiovascularUtil.a;
        mutableState.setValue(Boolean.valueOf(cardiovascularUtil.e()));
        if (this.needActiveEcg.getValue().booleanValue()) {
            this.ecgPrepareState.setValue(Boolean.valueOf(cardiovascularUtil.d()));
        }
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new CardiovascularPrepareViewModel$syncState$1(this, null), 3, null);
    }
}
