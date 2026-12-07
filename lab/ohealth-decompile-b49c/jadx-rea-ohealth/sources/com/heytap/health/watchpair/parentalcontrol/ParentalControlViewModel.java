package com.heytap.health.watchpair.parentalcontrol;

import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.heytap.accessory.utils.XmlReader;
import com.heytap.health.base.base.BaseViewModel;
import com.heytap.health.devicemanager.util.DeviceUtilsKt;
import com.heytap.health.settings.watch.schoolmode.proto.SchoolModeProto$SchoolModeAllowedAppList;
import com.heytap.health.settings.watch.schoolmode.proto.SchoolModeProto$SchoolModeAppInfo;
import com.heytap.health.settings.watch.schoolmode.proto.SchoolModeProto$SchoolModeSet;
import com.oplus.aiunit.vision.ParentalControlsItemBean;
import com.oplus.aiunit.vision.ResultWrapper;
import com.oplus.aiunit.vision.d5c;
import com.oplus.aiunit.vision.gp4;
import com.oplus.aiunit.vision.lo4;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001#B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f0\u0007¢\u0006\u0004\b\u000e\u0010\u000bJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\tH\u0086@¢\u0006\u0004\b\u000f\u0010\u0010J\u0018\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\tH\u0086@¢\u0006\u0004\b\u0012\u0010\u0013J\u0018\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\fH\u0086@¢\u0006\u0004\b\u0014\u0010\u0010J\u001e\u0010\u0016\u001a\u00020\t2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0086@¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u0019R\u0014\u0010\u001c\u001a\u00020\u00028\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u001b\u0010\u0019R \u0010 \u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR \u0010\"\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f0\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\u001f¨\u0006$"}, d2 = {"Lcom/heytap/health/watchpair/parentalcontrol/ParentalControlViewModel;", "Lcom/heytap/health/base/base/BaseViewModel;", "", IDeviceEvent.FLAG_MAC, "model", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "Landroidx/lifecycle/LiveData;", "Lcom/oplus/aiunit/vision/y2h;", "", TtmlNode.TAG_P, "()Landroidx/lifecycle/LiveData;", "", "Lcom/oplus/aiunit/vision/k8e;", "o", CmcdData.STREAMING_FORMAT_SS, "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", XmlReader.VALUE_ENABLE, "u", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "r", "items", "t", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "j", "Ljava/lang/String;", "k", CmcdData.STREAM_TYPE_LIVE, "TAG", "Landroidx/lifecycle/MutableLiveData;", CmcdData.OBJECT_TYPE_MANIFEST, "Landroidx/lifecycle/MutableLiveData;", "enableStatusLiveData", "n", "appListLiveData", "ParentalControlViewModelFactory", "device_pair_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nParentalControlViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ParentalControlViewModel.kt\ncom/heytap/health/watchpair/parentalcontrol/ParentalControlViewModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,114:1\n1869#2,2:115\n*S KotlinDebug\n*F\n+ 1 ParentalControlViewModel.kt\ncom/heytap/health/watchpair/parentalcontrol/ParentalControlViewModel\n*L\n79#1:115,2\n*E\n"})
/* loaded from: classes2.dex */
public final class ParentalControlViewModel extends BaseViewModel {

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final String mac;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final String model;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final String TAG;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<ResultWrapper<Boolean>> enableStatusLiveData;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<List<ParentalControlsItemBean>> appListLiveData;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J'\u0010\u000b\u001a\u00028\u0000\"\b\b\u0000\u0010\b*\u00020\u00072\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\tH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u000e¨\u0006\u0010"}, d2 = {"Lcom/heytap/health/watchpair/parentalcontrol/ParentalControlViewModel$ParentalControlViewModelFactory;", "Landroidx/lifecycle/ViewModelProvider$Factory;", "", IDeviceEvent.FLAG_MAC, "model", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "Landroidx/lifecycle/ViewModel;", ExifInterface.GPS_DIRECTION_TRUE, "Ljava/lang/Class;", "modelClass", "create", "(Ljava/lang/Class;)Landroidx/lifecycle/ViewModel;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "b", "device_pair_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class ParentalControlViewModelFactory implements ViewModelProvider.Factory {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final String mac;

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public final String model;

        public ParentalControlViewModelFactory(@NotNull String mac, @NotNull String model) {
            Intrinsics.checkNotNullParameter(mac, "mac");
            Intrinsics.checkNotNullParameter(model, "model");
            this.mac = mac;
            this.model = model;
        }

        @Override // androidx.lifecycle.ViewModelProvider.Factory
        @NotNull
        public <T extends ViewModel> T create(@NotNull Class<T> cls, @NotNull CreationExtras creationExtras) {
            return (T) super.create(cls, creationExtras);
        }

        @Override // androidx.lifecycle.ViewModelProvider.Factory
        @NotNull
        public <T extends ViewModel> T create(@NotNull KClass<T> kClass, @NotNull CreationExtras creationExtras) {
            return (T) super.create(kClass, creationExtras);
        }

        @Override // androidx.lifecycle.ViewModelProvider.Factory
        @NotNull
        public <T extends ViewModel> T create(@NotNull Class<T> modelClass) {
            Intrinsics.checkNotNullParameter(modelClass, "modelClass");
            return new ParentalControlViewModel(this.mac, this.model);
        }
    }

    public ParentalControlViewModel(@NotNull String mac, @NotNull String model) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        Intrinsics.checkNotNullParameter(model, "model");
        this.mac = mac;
        this.model = model;
        this.TAG = "ParentalControlViewModel";
        this.enableStatusLiveData = new MutableLiveData<>();
        this.appListLiveData = new MutableLiveData<>();
    }

    @NotNull
    public final LiveData<List<ParentalControlsItemBean>> o() {
        return this.appListLiveData;
    }

    @NotNull
    public final LiveData<ResultWrapper<Boolean>> p() {
        return this.enableStatusLiveData;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object r(@NotNull Continuation<? super List<ParentalControlsItemBean>> continuation) {
        ParentalControlViewModel$getParentalControlAppList$1 parentalControlViewModel$getParentalControlAppList$1;
        Object objM4889constructorimpl;
        if (continuation instanceof ParentalControlViewModel$getParentalControlAppList$1) {
            parentalControlViewModel$getParentalControlAppList$1 = (ParentalControlViewModel$getParentalControlAppList$1) continuation;
            int i = parentalControlViewModel$getParentalControlAppList$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                parentalControlViewModel$getParentalControlAppList$1.label = i - Integer.MIN_VALUE;
            } else {
                parentalControlViewModel$getParentalControlAppList$1 = new ParentalControlViewModel$getParentalControlAppList$1(this, continuation);
            }
        }
        ParentalControlViewModel$getParentalControlAppList$1 parentalControlViewModel$getParentalControlAppList$12 = parentalControlViewModel$getParentalControlAppList$1;
        Object objE = parentalControlViewModel$getParentalControlAppList$12.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = parentalControlViewModel$getParentalControlAppList$12.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(objE);
                Result.Companion companion = Result.INSTANCE;
                String str = this.mac;
                MessageEvent messageEventO = d5c.O();
                Intrinsics.checkNotNullExpressionValue(messageEventO, "getParentalControlAppList(...)");
                ParentalControlViewModel$getParentalControlAppList$2$allowedAppList$1 parentalControlViewModel$getParentalControlAppList$2$allowedAppList$1 = ParentalControlViewModel$getParentalControlAppList$2$allowedAppList$1.INSTANCE;
                parentalControlViewModel$getParentalControlAppList$12.I$0 = 0;
                parentalControlViewModel$getParentalControlAppList$12.label = 1;
                objE = DeviceUtilsKt.e(str, messageEventO, parentalControlViewModel$getParentalControlAppList$2$allowedAppList$1, null, 10000L, 1, parentalControlViewModel$getParentalControlAppList$12, 8, null);
                if (objE == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objE);
            }
            ArrayList arrayList = new ArrayList();
            List<SchoolModeProto$SchoolModeAppInfo> appListList = ((SchoolModeProto$SchoolModeAllowedAppList) objE).getAppListList();
            Intrinsics.checkNotNullExpressionValue(appListList, "getAppListList(...)");
            for (SchoolModeProto$SchoolModeAppInfo schoolModeProto$SchoolModeAppInfo : appListList) {
                String appName = schoolModeProto$SchoolModeAppInfo.getAppName();
                Intrinsics.checkNotNullExpressionValue(appName, "getAppName(...)");
                String packageName = schoolModeProto$SchoolModeAppInfo.getPackageName();
                Intrinsics.checkNotNullExpressionValue(packageName, "getPackageName(...)");
                arrayList.add(new ParentalControlsItemBean(appName, packageName, schoolModeProto$SchoolModeAppInfo.getItemEnable(), schoolModeProto$SchoolModeAppInfo.getAvailable()));
            }
            gp4.d(this.TAG, "getParentalControlAppList size:" + arrayList.size());
            gp4.a(this.TAG, "getParentalControlAppList data:" + arrayList);
            this.appListLiveData.postValue(arrayList);
            objM4889constructorimpl = Result.m4889constructorimpl(arrayList);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
        if (thM4892exceptionOrNullimpl == null) {
            return objM4889constructorimpl;
        }
        gp4.b(this.TAG, "getParentalControlAppList fail " + thM4892exceptionOrNullimpl.getMessage());
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object s(@NotNull Continuation<? super Boolean> continuation) {
        ParentalControlViewModel$getParentalControlEnableStatus$1 parentalControlViewModel$getParentalControlEnableStatus$1;
        Object objM4889constructorimpl;
        if (continuation instanceof ParentalControlViewModel$getParentalControlEnableStatus$1) {
            parentalControlViewModel$getParentalControlEnableStatus$1 = (ParentalControlViewModel$getParentalControlEnableStatus$1) continuation;
            int i = parentalControlViewModel$getParentalControlEnableStatus$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                parentalControlViewModel$getParentalControlEnableStatus$1.label = i - Integer.MIN_VALUE;
            } else {
                parentalControlViewModel$getParentalControlEnableStatus$1 = new ParentalControlViewModel$getParentalControlEnableStatus$1(this, continuation);
            }
        }
        ParentalControlViewModel$getParentalControlEnableStatus$1 parentalControlViewModel$getParentalControlEnableStatus$12 = parentalControlViewModel$getParentalControlEnableStatus$1;
        Object objE = parentalControlViewModel$getParentalControlEnableStatus$12.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = parentalControlViewModel$getParentalControlEnableStatus$12.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(objE);
                Result.Companion companion = Result.INSTANCE;
                String str = this.mac;
                MessageEvent messageEventP = d5c.P();
                Intrinsics.checkNotNullExpressionValue(messageEventP, "getParentalControlEnableStatus(...)");
                ParentalControlViewModel$getParentalControlEnableStatus$2$enable$1 parentalControlViewModel$getParentalControlEnableStatus$2$enable$1 = ParentalControlViewModel$getParentalControlEnableStatus$2$enable$1.INSTANCE;
                parentalControlViewModel$getParentalControlEnableStatus$12.I$0 = 0;
                parentalControlViewModel$getParentalControlEnableStatus$12.label = 1;
                objE = DeviceUtilsKt.e(str, messageEventP, parentalControlViewModel$getParentalControlEnableStatus$2$enable$1, null, 10000L, 1, parentalControlViewModel$getParentalControlEnableStatus$12, 8, null);
                if (objE == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objE);
            }
            int enable = ((SchoolModeProto$SchoolModeSet) objE).getEnable();
            boolean z = enable == 1;
            lo4.businessApi.j(this.mac, z);
            gp4.d(this.TAG, "getParentalControlEnableStatus " + enable);
            this.enableStatusLiveData.postValue(new ResultWrapper<>(Boxing.boxBoolean(z)));
            objM4889constructorimpl = Result.m4889constructorimpl(Boxing.boxBoolean(z));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
        if (thM4892exceptionOrNullimpl == null) {
            return objM4889constructorimpl;
        }
        gp4.b(this.TAG, "getParentalControlEnableStatus fail " + thM4892exceptionOrNullimpl.getMessage());
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object t(@NotNull List<ParentalControlsItemBean> list, @NotNull Continuation<? super Boolean> continuation) {
        ParentalControlViewModel$updateParentalControlAppList$1 parentalControlViewModel$updateParentalControlAppList$1;
        Object objM4889constructorimpl;
        if (continuation instanceof ParentalControlViewModel$updateParentalControlAppList$1) {
            parentalControlViewModel$updateParentalControlAppList$1 = (ParentalControlViewModel$updateParentalControlAppList$1) continuation;
            int i = parentalControlViewModel$updateParentalControlAppList$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                parentalControlViewModel$updateParentalControlAppList$1.label = i - Integer.MIN_VALUE;
            } else {
                parentalControlViewModel$updateParentalControlAppList$1 = new ParentalControlViewModel$updateParentalControlAppList$1(this, continuation);
            }
        }
        ParentalControlViewModel$updateParentalControlAppList$1 parentalControlViewModel$updateParentalControlAppList$12 = parentalControlViewModel$updateParentalControlAppList$1;
        Object obj = parentalControlViewModel$updateParentalControlAppList$12.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = parentalControlViewModel$updateParentalControlAppList$12.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                Result.Companion companion = Result.INSTANCE;
                gp4.a(this.TAG, "updateParentalControlAppList " + list);
                String str = this.mac;
                MessageEvent messageEventS0 = d5c.s0(list);
                Intrinsics.checkNotNullExpressionValue(messageEventS0, "updateParentalControlAppList(...)");
                ParentalControlViewModel$updateParentalControlAppList$2$1 parentalControlViewModel$updateParentalControlAppList$2$1 = ParentalControlViewModel$updateParentalControlAppList$2$1.INSTANCE;
                parentalControlViewModel$updateParentalControlAppList$12.L$0 = SpillingKt.nullOutSpilledVariable(list);
                parentalControlViewModel$updateParentalControlAppList$12.I$0 = 0;
                parentalControlViewModel$updateParentalControlAppList$12.label = 1;
                if (DeviceUtilsKt.e(str, messageEventS0, parentalControlViewModel$updateParentalControlAppList$2$1, null, 10000L, 1, parentalControlViewModel$updateParentalControlAppList$12, 8, null) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            objM4889constructorimpl = Result.m4889constructorimpl(Boxing.boxBoolean(true));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
        if (thM4892exceptionOrNullimpl == null) {
            return objM4889constructorimpl;
        }
        gp4.b(this.TAG, "updateParentalControlAppList fail " + thM4892exceptionOrNullimpl.getMessage());
        return Boxing.boxBoolean(false);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(boolean z, @NotNull Continuation<? super Boolean> continuation) {
        ParentalControlViewModel$updateParentalControlEnableStatus$1 parentalControlViewModel$updateParentalControlEnableStatus$1;
        Object objM4889constructorimpl;
        if (continuation instanceof ParentalControlViewModel$updateParentalControlEnableStatus$1) {
            parentalControlViewModel$updateParentalControlEnableStatus$1 = (ParentalControlViewModel$updateParentalControlEnableStatus$1) continuation;
            int i = parentalControlViewModel$updateParentalControlEnableStatus$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                parentalControlViewModel$updateParentalControlEnableStatus$1.label = i - Integer.MIN_VALUE;
            } else {
                parentalControlViewModel$updateParentalControlEnableStatus$1 = new ParentalControlViewModel$updateParentalControlEnableStatus$1(this, continuation);
            }
        }
        ParentalControlViewModel$updateParentalControlEnableStatus$1 parentalControlViewModel$updateParentalControlEnableStatus$12 = parentalControlViewModel$updateParentalControlEnableStatus$1;
        Object obj = parentalControlViewModel$updateParentalControlEnableStatus$12.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = parentalControlViewModel$updateParentalControlEnableStatus$12.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                Result.Companion companion = Result.INSTANCE;
                gp4.a(this.TAG, "updateParentalControlEnableStatus " + z);
                String str = this.mac;
                MessageEvent messageEventT0 = d5c.t0(z);
                Intrinsics.checkNotNullExpressionValue(messageEventT0, "updateParentalControlStatus(...)");
                ParentalControlViewModel$updateParentalControlEnableStatus$2$1 parentalControlViewModel$updateParentalControlEnableStatus$2$1 = ParentalControlViewModel$updateParentalControlEnableStatus$2$1.INSTANCE;
                parentalControlViewModel$updateParentalControlEnableStatus$12.Z$0 = z;
                parentalControlViewModel$updateParentalControlEnableStatus$12.I$0 = 0;
                parentalControlViewModel$updateParentalControlEnableStatus$12.label = 1;
                if (DeviceUtilsKt.e(str, messageEventT0, parentalControlViewModel$updateParentalControlEnableStatus$2$1, null, 10000L, 1, parentalControlViewModel$updateParentalControlEnableStatus$12, 8, null) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                z = parentalControlViewModel$updateParentalControlEnableStatus$12.Z$0;
                ResultKt.throwOnFailure(obj);
            }
            lo4.businessApi.j(this.mac, z);
            objM4889constructorimpl = Result.m4889constructorimpl(Boxing.boxBoolean(true));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
        if (thM4892exceptionOrNullimpl == null) {
            return objM4889constructorimpl;
        }
        gp4.b(this.TAG, "updateParentalControlEnableStatus fail " + thM4892exceptionOrNullimpl.getMessage());
        return Boxing.boxBoolean(false);
    }
}
