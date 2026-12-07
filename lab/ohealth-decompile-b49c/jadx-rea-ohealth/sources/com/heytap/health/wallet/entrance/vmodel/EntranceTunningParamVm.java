package com.heytap.health.wallet.entrance.vmodel;

import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.wallet.model.response.ErrorResponse;
import com.heytap.health.wallet.repository.OperateCardRepositoryKt;
import com.oplus.aiunit.vision.d26;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.un4;
import com.oplus.aiunit.vision.y1b;
import com.oplus.aiunit.vision.yn7;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u0000 @2\u00020\u0001:\u0001AB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\n\u001a\u00020\t2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u00042\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ)\u0010\f\u001a\u00020\t2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u00042\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\f\u0010\u000bJ!\u0010\r\u001a\u00020\t2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u000f\u001a\u00020\t2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u000f\u0010\u000eJ\r\u0010\u0010\u001a\u00020\t¢\u0006\u0004\b\u0010\u0010\u0003J\u0019\u0010\u0012\u001a\u00020\t2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0012\u0010\u0013R\"\u0010\u0019\u001a\u0010\u0012\f\u0012\n \u0016*\u0004\u0018\u00010\u00150\u00150\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\"\u0010\u001b\u001a\u0010\u0012\f\u0012\n \u0016*\u0004\u0018\u00010\u00150\u00150\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u0018R\"\u0010\u001d\u001a\u0010\u0012\f\u0012\n \u0016*\u0004\u0018\u00010\u00150\u00150\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u0018R\u001e\u0010 \u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001e0\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010\u0018R\u001a\u0010%\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u001a\u0010(\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b&\u0010\"\u001a\u0004\b'\u0010$R\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010\"R\u001c\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00070\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010\u0018R\u0018\u0010-\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010\"R\u0018\u0010/\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010\"R\u0014\u00103\u001a\u0002008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u0017\u00107\u001a\b\u0012\u0004\u0012\u00020\u0015048F¢\u0006\u0006\u001a\u0004\b5\u00106R\u0017\u00109\u001a\b\u0012\u0004\u0012\u00020\u0015048F¢\u0006\u0006\u001a\u0004\b8\u00106R\u0017\u0010;\u001a\b\u0012\u0004\u0012\u00020\u0015048F¢\u0006\u0006\u001a\u0004\b:\u00106R\u0019\u0010=\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001e048F¢\u0006\u0006\u001a\u0004\b<\u00106R\u0017\u0010?\u001a\b\u0012\u0004\u0012\u00020\u0007048F¢\u0006\u0006\u001a\u0004\b>\u00106¨\u0006B"}, d2 = {"Lcom/heytap/health/wallet/entrance/vmodel/EntranceTunningParamVm;", "Landroidx/lifecycle/ViewModel;", "<init>", "()V", "", "aid", "appCode", "", "index", "", "K", "(Ljava/lang/String;Ljava/lang/String;I)V", "H", "y", "(Ljava/lang/String;Ljava/lang/String;)V", "B", "x", "fileName", "I", "(Ljava/lang/String;)V", "Landroidx/lifecycle/MutableLiveData;", "", "kotlin.jvm.PlatformType", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Landroidx/lifecycle/MutableLiveData;", "innerSetCloudIndexSuccess", "j", "innerRestoreIndexSuccess", "k", "innerLoading", "Lcom/heytap/health/wallet/model/response/ErrorResponse;", CmcdData.STREAM_TYPE_LIVE, "innerErrorResponse", CmcdData.OBJECT_TYPE_MANIFEST, "Ljava/lang/String;", ExifInterface.LONGITUDE_EAST, "()Ljava/lang/String;", "sendToWatchError", "n", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "getFromWatchError", "o", TtmlNode.TAG_P, "innerTotalIndex", "q", "innerAid", "r", "innerAppCode", "Lcom/oplus/aiunit/vision/un4$a;", CmcdData.STREAMING_FORMAT_SS, "Lcom/oplus/aiunit/vision/un4$a;", "filTransferListener", "Landroidx/lifecycle/LiveData;", UserInfo.SEX_FEMALE, "()Landroidx/lifecycle/LiveData;", "setCloudIndexSuccess", "D", "restoreIndexSuccess", "C", "loading", "z", "errorMsg", "G", "totalIndex", "t", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "walletmain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class EntranceTunningParamVm extends ViewModel {

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<Boolean> innerSetCloudIndexSuccess;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<Boolean> innerRestoreIndexSuccess;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<Boolean> innerLoading;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public MutableLiveData<ErrorResponse> innerErrorResponse;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final String sendToWatchError;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final String getFromWatchError;

    /* renamed from: o, reason: from kotlin metadata */
    @Nullable
    public String fileName;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public MutableLiveData<Integer> innerTotalIndex;

    /* renamed from: q, reason: from kotlin metadata */
    @Nullable
    public String innerAid;

    /* renamed from: r, reason: from kotlin metadata */
    @Nullable
    public String innerAppCode;

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public final un4.a filTransferListener;

    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\t\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\t\u0010\bJ\u001f\u0010\n\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\b¨\u0006\u000b"}, d2 = {"com/heytap/health/wallet/entrance/vmodel/EntranceTunningParamVm$b", "Lcom/oplus/aiunit/vision/un4$a;", "", "macAddress", "Lcom/oplus/aiunit/vision/yn7;", "fileTaskInfo", "", "c", "(Ljava/lang/String;Lcom/oplus/aiunit/vision/yn7;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "b", "walletmain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b implements un4.a {
        public b() {
        }

        @Override // com.oplus.aiunit.vision.un4.a
        public void a(String macAddress, yn7 fileTaskInfo) {
            Intrinsics.checkNotNullParameter(macAddress, "macAddress");
            Intrinsics.checkNotNullParameter(fileTaskInfo, "fileTaskInfo");
            f2b.o("TunningParamVm", "file transfer onProgressChanged!");
        }

        @Override // com.oplus.aiunit.vision.un4.a
        public void b(String macAddress, yn7 fileTaskInfo) {
            Intrinsics.checkNotNullParameter(macAddress, "macAddress");
            Intrinsics.checkNotNullParameter(fileTaskInfo, "fileTaskInfo");
            f2b.o("TunningParamVm", "file transfer completed! aid = " + EntranceTunningParamVm.this.innerAid);
            EntranceTunningParamVm entranceTunningParamVm = EntranceTunningParamVm.this;
            entranceTunningParamVm.B(entranceTunningParamVm.innerAid, EntranceTunningParamVm.this.innerAppCode);
            lo4.devicePrimary.fileApi.i("conf", this);
        }

        @Override // com.oplus.aiunit.vision.un4.a
        public void c(String macAddress, yn7 fileTaskInfo) {
            Intrinsics.checkNotNullParameter(macAddress, "macAddress");
            Intrinsics.checkNotNullParameter(fileTaskInfo, "fileTaskInfo");
            f2b.o("TunningParamVm", "file transfer onTransferRequested!");
        }
    }

    public EntranceTunningParamVm() {
        Boolean bool = Boolean.FALSE;
        this.innerSetCloudIndexSuccess = new MutableLiveData<>(bool);
        this.innerRestoreIndexSuccess = new MutableLiveData<>(bool);
        this.innerLoading = new MutableLiveData<>(bool);
        this.innerErrorResponse = new MutableLiveData<>();
        this.sendToWatchError = "sendToWatchError";
        this.getFromWatchError = "getFromWatchError";
        this.innerTotalIndex = new MutableLiveData<>();
        this.filTransferListener = new b();
    }

    @NotNull
    /* renamed from: A, reason: from getter */
    public final String getGetFromWatchError() {
        return this.getFromWatchError;
    }

    public final void B(@Nullable String aid, @Nullable String appCode) {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new EntranceTunningParamVm$getIndexPatamCfgFromDevice$1(aid, appCode, this, null), 3, null);
    }

    @NotNull
    public final LiveData<Boolean> C() {
        return this.innerLoading;
    }

    @NotNull
    public final LiveData<Boolean> D() {
        return this.innerRestoreIndexSuccess;
    }

    @NotNull
    /* renamed from: E, reason: from getter */
    public final String getSendToWatchError() {
        return this.sendToWatchError;
    }

    @NotNull
    public final LiveData<Boolean> F() {
        return this.innerSetCloudIndexSuccess;
    }

    @NotNull
    public final LiveData<Integer> G() {
        return this.innerTotalIndex;
    }

    public final void H(@Nullable String aid, @Nullable String appCode, int index) {
        y1b.b("TunningParamVm", "restoreParamIndex setSwipeParamIndex aid = " + aid + " ,index = " + index);
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new EntranceTunningParamVm$restoreParamIndex$1(this, aid, appCode, index, null), 3, null);
    }

    public final void I(String fileName) {
        d26 d26Var = lo4.devicePrimary;
        d26Var.fileApi.l("conf", this.filTransferListener);
        d26Var.fileApi.a(lo4.managerApi.getCurrActiveMac(), "conf", 12, OperateCardRepositoryKt.i() + fileName);
    }

    public final void K(@Nullable String aid, @Nullable String appCode, int index) {
        y1b.b("TunningParamVm", "setSwipeParamIndex aid = " + aid + ",index = " + index);
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new EntranceTunningParamVm$setSwipeParamIndex$1(this, aid, appCode, index, null), 3, null);
    }

    public final void x() {
        this.innerErrorResponse.setValue(null);
    }

    public final void y(@Nullable String aid, @Nullable String appCode) {
        this.innerAid = aid;
        this.innerAppCode = appCode;
        y1b.b("TunningParamVm", "getAndSendRfFile");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new EntranceTunningParamVm$getAndSendRfFile$1(this, null), 3, null);
    }

    @NotNull
    public final LiveData<ErrorResponse> z() {
        return this.innerErrorResponse;
    }
}
