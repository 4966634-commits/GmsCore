package com.heytap.health.settings.me.google.account;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.google.android.libraries.wear.common.result.Result;
import com.google.android.libraries.wear.common.stream.SingleValueStream;
import com.google.android.libraries.wear.companion.accounts.AccountsTransferResult;
import com.google.android.libraries.wear.companion.accounts.GetAccountsError;
import com.google.android.libraries.wear.companion.accounts.GoogleAccount;
import com.google.android.libraries.wear.companion.accounts.GoogleAccountsModel;
import com.google.android.libraries.wear.companion.watch.Watch;
import com.heytap.health.base.base.BaseViewModel;
import com.heytap.health.base.view.exceptionview.DevicePageType;
import com.heytap.health.devicemanager.processor.bean.UserDeviceInfo;
import com.heytap.health.devicemanager.util.WearOsHelper;
import com.heytap.health.settings.me.google.account.WearosGoogleAccountViewModel;
import com.oplus.aiunit.vision.gp4;
import com.oplus.aiunit.vision.lo4;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0013\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0004¢\u0006\u0004\b\t\u0010\u0007J\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\u0003R\u0014\u0010\u000f\u001a\u00020\f8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00050\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u001d\u0010\u0019\u001a\u0004\u0018\u00010\u00148BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R3\u0010 \u001a\u001a\u0012\u0016\u0012\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0\u001b\u0012\u0004\u0012\u00020\u001d0\u001a0\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010\u0016\u001a\u0004\b\u001f\u0010\u0007R\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020\b0\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\u0012¨\u0006#"}, d2 = {"Lcom/heytap/health/settings/me/google/account/WearosGoogleAccountViewModel;", "Lcom/heytap/health/base/base/BaseViewModel;", "<init>", "()V", "Landroidx/lifecycle/LiveData;", "Lcom/heytap/health/base/view/exceptionview/DevicePageType;", "u", "()Landroidx/lifecycle/LiveData;", "Lcom/google/android/libraries/wear/companion/accounts/AccountsTransferResult$Result;", "y", "", "r", "", "j", "Ljava/lang/String;", "TAG", "Landroidx/lifecycle/MutableLiveData;", "k", "Landroidx/lifecycle/MutableLiveData;", "mDeviceStateLiveData", "Lcom/google/android/libraries/wear/companion/watch/Watch;", CmcdData.STREAM_TYPE_LIVE, "Lkotlin/Lazy;", "w", "()Lcom/google/android/libraries/wear/companion/watch/Watch;", "watch", "Lcom/google/android/libraries/wear/common/result/Result;", "", "Lcom/google/android/libraries/wear/companion/accounts/GoogleAccount;", "Lcom/google/android/libraries/wear/companion/accounts/GetAccountsError;", CmcdData.OBJECT_TYPE_MANIFEST, "v", "googleAccountLiveData", "n", "transferGoogleAccountsLiveData", "settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class WearosGoogleAccountViewModel extends BaseViewModel {

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final String TAG = "WearosGoogleAccountViewModel";

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<DevicePageType> mDeviceStateLiveData = new MutableLiveData<>();

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final Lazy watch = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.p8p
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return WearosGoogleAccountViewModel.z();
        }
    });

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final Lazy googleAccountLiveData = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.q8p
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return WearosGoogleAccountViewModel.x(this.i);
        }
    });

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<AccountsTransferResult.Result> transferGoogleAccountsLiveData = new MutableLiveData<>();

    public static final LiveData x(WearosGoogleAccountViewModel wearosGoogleAccountViewModel) {
        LiveData<Result<List<GoogleAccount>, GetAccountsError>> liveData;
        Watch watchW = wearosGoogleAccountViewModel.w();
        return (watchW == null || (liveData = watchW.getGoogleAccountsModel().getGoogleAccounts().toLiveData()) == null) ? new MutableLiveData() : liveData;
    }

    public static final Watch z() {
        return WearOsHelper.a.q(lo4.managerApi.getCurrActiveMac());
    }

    public final void r() {
        GoogleAccountsModel googleAccountsModel;
        Watch watchW = w();
        if (watchW == null || (googleAccountsModel = watchW.getGoogleAccountsModel()) == null) {
            return;
        }
        googleAccountsModel.abortTransfer();
    }

    @NotNull
    public final LiveData<DevicePageType> u() {
        UserDeviceInfo userDeviceInfoH = lo4.managerApi.h();
        if (userDeviceInfoH == null || !userDeviceInfoH.isConnect()) {
            this.mDeviceStateLiveData.postValue(DevicePageType.DEVICE_CONNECT_ERROR);
        } else if (userDeviceInfoH.isConnectBLE()) {
            this.mDeviceStateLiveData.postValue(DevicePageType.ON_STUB_MODULE);
        } else {
            this.mDeviceStateLiveData.postValue(DevicePageType.NORMAL);
        }
        return this.mDeviceStateLiveData;
    }

    @NotNull
    public final LiveData<Result<List<GoogleAccount>, GetAccountsError>> v() {
        return (LiveData) this.googleAccountLiveData.getValue();
    }

    public final Watch w() {
        return (Watch) this.watch.getValue();
    }

    @NotNull
    public final LiveData<AccountsTransferResult.Result> y() {
        Object objM4889constructorimpl;
        GoogleAccountsModel googleAccountsModel;
        SingleValueStream<AccountsTransferResult> singleValueStreamTransferGoogleAccounts;
        this.mDeviceStateLiveData.postValue(DevicePageType.LOADING);
        try {
            Result.Companion companion = kotlin.Result.INSTANCE;
            Watch watchW = w();
            SingleValueStream<AccountsTransferResult> singleValueStream = null;
            if (watchW != null && (googleAccountsModel = watchW.getGoogleAccountsModel()) != null && (singleValueStreamTransferGoogleAccounts = googleAccountsModel.transferGoogleAccounts()) != null) {
                BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new WearosGoogleAccountViewModel$transferGoogleAccounts$1$1$1(singleValueStreamTransferGoogleAccounts, this, null), 3, null);
                singleValueStream = singleValueStreamTransferGoogleAccounts;
            }
            objM4889constructorimpl = kotlin.Result.m4889constructorimpl(singleValueStream);
        } catch (Throwable th) {
            Result.Companion companion2 = kotlin.Result.INSTANCE;
            objM4889constructorimpl = kotlin.Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM4892exceptionOrNullimpl = kotlin.Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
        if (thM4892exceptionOrNullimpl != null) {
            gp4.b(this.TAG, "transferGoogleAccounts fail " + thM4892exceptionOrNullimpl.getMessage());
            this.mDeviceStateLiveData.postValue(DevicePageType.NORMAL);
            this.transferGoogleAccountsLiveData.postValue(AccountsTransferResult.Result.UNKNOWN_ERROR);
        }
        return this.transferGoogleAccountsLiveData;
    }
}
