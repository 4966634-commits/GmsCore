package com.heytap.sporthealth.blib.basic;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.SavedStateHandle;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.accessory.constant.Constants;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.base.task.ThreadUtils;
import com.heytap.health.base.view.exceptionview.DevicePageType;
import com.heytap.sporthealth.blib.basic.BasicStateViewModel;
import com.heytap.sporthealth.blib.helper.SilentUIStateException;
import com.oplus.aiunit.vision.UIState;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.fw8;
import com.oplus.aiunit.vision.r42;
import com.oplus.aiunit.vision.w0h;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000e\n\u0002\b\u0006\b'\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\tJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ8\u0010\u0013\u001a\u00020\u0007\"\u0004\b\u0001\u0010\u000e*\b\u0012\u0004\u0012\u00028\u00010\u000f2\u0017\u0010\u0012\u001a\u0013\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00010\u0010¢\u0006\u0002\b\u0011H\u0004¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0015\u0010\tJ\u0019\u0010\u0018\u001a\u00020\u00072\b\b\u0002\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001a\u001a\u0004\u0018\u00018\u00002\u0006\u0010\u0004\u001a\u00020\u0003H¦@¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0007H\u0004¢\u0006\u0004\b\u001c\u0010\tJ\u001f\u0010 \u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u001dH\u0004¢\u0006\u0004\b \u0010!J\u001f\u0010\"\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u001dH\u0004¢\u0006\u0004\b\"\u0010!J\u0017\u0010$\u001a\u00020\u00072\u0006\u0010#\u001a\u00028\u0000H\u0004¢\u0006\u0004\b$\u0010%J\u0019\u0010'\u001a\u00020\u00072\b\b\u0002\u0010&\u001a\u00020\u000bH\u0004¢\u0006\u0004\b'\u0010(J(\u0010)\u001a\u00020\u00072\u0017\u0010\u0012\u001a\u0013\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00000\u0010¢\u0006\u0002\b\u0011H\u0004¢\u0006\u0004\b)\u0010*J?\u00100\u001a\u00020\u00072\u0010\b\u0002\u0010,\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010+2\u001c\u0010/\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070-\u0012\u0006\u0012\u0004\u0018\u00010.0\u0010H\u0004¢\u0006\u0004\b0\u00101JH\u00102\u001a\u0004\u0018\u00018\u0001\"\u0004\b\u0001\u0010\u000e2\u0010\b\u0002\u0010,\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010+2\u001c\u0010/\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010-\u0012\u0006\u0012\u0004\u0018\u00010.0\u0010H\u0084@¢\u0006\u0004\b2\u00103J\u000f\u00104\u001a\u00020\u0007H\u0014¢\u0006\u0004\b4\u0010\tJ\r\u00105\u001a\u00028\u0000¢\u0006\u0004\b5\u00106J4\u00109\u001a\b\u0012\u0004\u0012\u00028\u000108\"\u0004\b\u0001\u0010\u00132\u0019\u00107\u001a\u0015\u0012\u0004\u0012\u00028\u0000\u0012\u0006\u0012\u0004\u0018\u00018\u00010\u0010¢\u0006\u0002\b\u0011¢\u0006\u0004\b9\u0010:R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>R4\u0010E\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00028\u0000 @*\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010?0?0\u000f8\u0004X\u0084\u0004¢\u0006\f\n\u0004\bA\u0010B\u001a\u0004\bC\u0010DR#\u0010J\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000?088\u0006¢\u0006\f\n\u0004\bF\u0010G\u001a\u0004\bH\u0010IR\"\u0010L\u001a\u0010\u0012\f\u0012\n @*\u0004\u0018\u00010\u00160\u00160\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010BR\u001d\u0010N\u001a\b\u0012\u0004\u0012\u00020\u0016088\u0006¢\u0006\f\n\u0004\bM\u0010G\u001a\u0004\b\u000e\u0010IR\u001a\u0010T\u001a\u00020O8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bP\u0010Q\u001a\u0004\bR\u0010S¨\u0006U"}, d2 = {"Lcom/heytap/sporthealth/blib/basic/BasicStateViewModel;", ExifInterface.GPS_DIRECTION_TRUE, "Landroidx/lifecycle/ViewModel;", "Landroidx/lifecycle/SavedStateHandle;", "stateHandle", "<init>", "(Landroidx/lifecycle/SavedStateHandle;)V", "", "U", "()V", "G", "Lcom/heytap/health/base/view/exceptionview/DevicePageType;", "H", "()Lcom/heytap/health/base/view/exceptionview/DevicePageType;", "D", "Landroidx/lifecycle/MutableLiveData;", "Lkotlin/Function1;", "Lkotlin/ExtensionFunctionType;", "change", "Y", "(Landroidx/lifecycle/MutableLiveData;Lkotlin/jvm/functions/Function1;)V", "K", "", "showLoading", "L", "(Z)V", "I", "(Landroidx/lifecycle/SavedStateHandle;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "S", "", "imgRes", "tips", UserInfo.SEX_OTHER, "(II)V", "M", "data", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "(Ljava/lang/Object;)V", "state", "P", "(Lcom/heytap/health/base/view/exceptionview/DevicePageType;)V", "Z", "(Lkotlin/jvm/functions/Function1;)V", "Lkotlin/Function0;", "onError", "Lkotlin/coroutines/Continuation;", "", Constants.EXTRA_INTENT_ACTION, "z", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;)V", "B", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onCleared", "X", "()Ljava/lang/Object;", "transform", "Landroidx/lifecycle/LiveData;", "x", "(Lkotlin/jvm/functions/Function1;)Landroidx/lifecycle/LiveData;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Landroidx/lifecycle/SavedStateHandle;", ExifInterface.LONGITUDE_EAST, "()Landroidx/lifecycle/SavedStateHandle;", "Lcom/oplus/aiunit/vision/txn;", "kotlin.jvm.PlatformType", "j", "Landroidx/lifecycle/MutableLiveData;", "get_uiLiveData", "()Landroidx/lifecycle/MutableLiveData;", "_uiLiveData", "k", "Landroidx/lifecycle/LiveData;", UserInfo.SEX_FEMALE, "()Landroidx/lifecycle/LiveData;", "uiState", CmcdData.STREAM_TYPE_LIVE, "_loadingLv", CmcdData.OBJECT_TYPE_MANIFEST, "loadingState", "", "n", "Ljava/lang/String;", "getMac", "()Ljava/lang/String;", IDeviceEvent.FLAG_MAC, "lib_ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public abstract class BasicStateViewModel<T> extends ViewModel {
    public static final int o = 8;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final SavedStateHandle stateHandle;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<UIState<T>> _uiLiveData;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final LiveData<UIState<T>> uiState;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<Boolean> _loadingLv;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final LiveData<Boolean> loadingState;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final String mac;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class a implements Observer, FunctionAdapter {
        public final /* synthetic */ Function1 i;

        public a(Function1 function) {
            Intrinsics.checkNotNullParameter(function, "function");
            this.i = function;
        }

        public final boolean equals(@Nullable Object obj) {
            if ((obj instanceof Observer) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        @NotNull
        public final Function<?> getFunctionDelegate() {
            return this.i;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.i.invoke(obj);
        }
    }

    public BasicStateViewModel(@NotNull SavedStateHandle stateHandle) {
        Intrinsics.checkNotNullParameter(stateHandle, "stateHandle");
        this.stateHandle = stateHandle;
        MutableLiveData<UIState<T>> mutableLiveData = new MutableLiveData<>(new UIState(H(), null, 2, null));
        this._uiLiveData = mutableLiveData;
        this.uiState = mutableLiveData;
        MutableLiveData<Boolean> mutableLiveData2 = new MutableLiveData<>(Boolean.FALSE);
        this._loadingLv = mutableLiveData2;
        this.loadingState = mutableLiveData2;
        String str = (String) stateHandle.get("settingsDeviceMac");
        if (str == null && (str = (String) stateHandle.get("currentMac")) == null) {
            str = "";
        }
        this.mac = str;
        ThreadUtils.doInBackground(new Runnable() { // from class: com.oplus.aiunit.vision.aj1
            @Override // java.lang.Runnable
            public final void run() {
                BasicStateViewModel.w(this.i);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void A(BasicStateViewModel basicStateViewModel, Function0 function0, Function1 function1, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: doWithLoadingDialog");
        }
        if ((i & 1) != 0) {
            function0 = null;
        }
        basicStateViewModel.z(function0, function1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object C(BasicStateViewModel basicStateViewModel, Function0 function0, Function1 function1, Continuation continuation, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: doWithLoadingDialogSuspend");
        }
        if ((i & 1) != 0) {
            function0 = null;
        }
        return basicStateViewModel.B(function0, function1, continuation);
    }

    private final void G() {
        this._loadingLv.postValue(Boolean.FALSE);
    }

    public static final UIState N(DevicePageType devicePageType, UIState uIState) {
        return UIState.b(uIState, devicePageType, null, 2, null);
    }

    public static /* synthetic */ void Q(BasicStateViewModel basicStateViewModel, DevicePageType devicePageType, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showError");
        }
        if ((i & 1) != 0) {
            devicePageType = DevicePageType.NETWORK_ERROR;
        }
        basicStateViewModel.P(devicePageType);
    }

    public static final UIState R(DevicePageType devicePageType, UIState uIState) {
        return UIState.b(uIState, devicePageType, null, 2, null);
    }

    public static final UIState T(UIState uIState) {
        return uIState.a(DevicePageType.LOADING, uIState.c());
    }

    private final void U() {
        this._loadingLv.postValue(Boolean.TRUE);
    }

    public static final UIState W(Object obj, UIState uIState) {
        return uIState.a(DevicePageType.NORMAL, obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void a0(MutableLiveData mutableLiveData, Function1 function1) {
        Object value = mutableLiveData.getValue();
        Intrinsics.checkNotNull(value);
        mutableLiveData.setValue(function1.invoke(value));
    }

    public static final UIState b0(BasicStateViewModel basicStateViewModel, Function1 function1, UIState uIState) {
        T tC;
        UIState<T> value = basicStateViewModel._uiLiveData.getValue();
        return UIState.b(uIState, null, (value == null || (tC = value.c()) == null) ? null : function1.invoke(tC), 1, null);
    }

    public static final void w(BasicStateViewModel basicStateViewModel) {
        basicStateViewModel.K();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit y(Function1 function1, MediatorLiveData mediatorLiveData, UIState uIState) {
        Object objC = uIState.c();
        Intrinsics.checkNotNull(objC);
        Object objInvoke = function1.invoke(objC);
        if (objInvoke != null && !Intrinsics.areEqual(objInvoke, mediatorLiveData.getValue())) {
            mediatorLiveData.setValue(objInvoke);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final <D> Object B(@Nullable Function0<Unit> function0, @NotNull Function1<? super Continuation<? super D>, ? extends Object> function1, @NotNull Continuation<? super D> continuation) {
        BasicStateViewModel$doWithLoadingDialogSuspend$1 basicStateViewModel$doWithLoadingDialogSuspend$1;
        if (continuation instanceof BasicStateViewModel$doWithLoadingDialogSuspend$1) {
            basicStateViewModel$doWithLoadingDialogSuspend$1 = (BasicStateViewModel$doWithLoadingDialogSuspend$1) continuation;
            int i = basicStateViewModel$doWithLoadingDialogSuspend$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                basicStateViewModel$doWithLoadingDialogSuspend$1.label = i - Integer.MIN_VALUE;
            } else {
                basicStateViewModel$doWithLoadingDialogSuspend$1 = new BasicStateViewModel$doWithLoadingDialogSuspend$1(this, continuation);
            }
        }
        Object objInvoke = basicStateViewModel$doWithLoadingDialogSuspend$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = basicStateViewModel$doWithLoadingDialogSuspend$1.label;
        try {
            try {
                if (i2 == 0) {
                    ResultKt.throwOnFailure(objInvoke);
                    U();
                    basicStateViewModel$doWithLoadingDialogSuspend$1.L$0 = function0;
                    basicStateViewModel$doWithLoadingDialogSuspend$1.L$1 = SpillingKt.nullOutSpilledVariable(function1);
                    basicStateViewModel$doWithLoadingDialogSuspend$1.label = 1;
                    objInvoke = function1.invoke(basicStateViewModel$doWithLoadingDialogSuspend$1);
                    if (objInvoke == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    function0 = (Function0) basicStateViewModel$doWithLoadingDialogSuspend$1.L$0;
                    ResultKt.throwOnFailure(objInvoke);
                }
                return objInvoke;
            } catch (Exception e) {
                r42.a(e);
                if (function0 != null) {
                    function0.invoke();
                }
                G();
                return null;
            }
        } finally {
            G();
        }
    }

    @NotNull
    public final LiveData<Boolean> D() {
        return this.loadingState;
    }

    @NotNull
    /* renamed from: E, reason: from getter */
    public final SavedStateHandle getStateHandle() {
        return this.stateHandle;
    }

    @NotNull
    public final LiveData<UIState<T>> F() {
        return this.uiState;
    }

    @NotNull
    public DevicePageType H() {
        return DevicePageType.LOADING;
    }

    @Nullable
    public abstract Object I(@NotNull SavedStateHandle savedStateHandle, @NotNull Continuation<? super T> continuation);

    public void K() {
        L(true);
    }

    public void L(boolean showLoading) {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), fw8.a.b("DevStateVM"), null, new BasicStateViewModel$request$1(showLoading, this, null), 2, null);
    }

    public final void M(int imgRes, int tips) {
        final DevicePageType devicePageType = DevicePageType.UI_EMPTY;
        devicePageType.setImgRes(imgRes);
        devicePageType.setMsg(w0h.j(tips));
        Y(this._uiLiveData, new Function1() { // from class: com.oplus.aiunit.vision.yi1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BasicStateViewModel.N(devicePageType, (UIState) obj);
            }
        });
    }

    public final void O(int imgRes, int tips) {
        DevicePageType devicePageType = DevicePageType.UI_EMPTY;
        devicePageType.setImgRes(imgRes);
        devicePageType.setMsg(w0h.j(tips));
        throw new SilentUIStateException(devicePageType, null, 2, null);
    }

    public final void P(@NotNull final DevicePageType state) {
        Intrinsics.checkNotNullParameter(state, "state");
        Y(this._uiLiveData, new Function1() { // from class: com.oplus.aiunit.vision.vi1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BasicStateViewModel.R(state, (UIState) obj);
            }
        });
    }

    public final void S() {
        Y(this._uiLiveData, new Function1() { // from class: com.oplus.aiunit.vision.wi1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BasicStateViewModel.T((UIState) obj);
            }
        });
    }

    public final void V(final T data) {
        Y(this._uiLiveData, new Function1() { // from class: com.oplus.aiunit.vision.xi1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BasicStateViewModel.W(data, (UIState) obj);
            }
        });
    }

    public final T X() {
        UIState<T> value = this.uiState.getValue();
        Intrinsics.checkNotNull(value);
        T tC = value.c();
        Intrinsics.checkNotNull(tC);
        return tC;
    }

    public final <D> void Y(@NotNull final MutableLiveData<D> mutableLiveData, @NotNull final Function1<? super D, ? extends D> change) {
        Intrinsics.checkNotNullParameter(mutableLiveData, "<this>");
        Intrinsics.checkNotNullParameter(change, "change");
        ThreadUtils.doInUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.bj1
            @Override // java.lang.Runnable
            public final void run() {
                BasicStateViewModel.a0(mutableLiveData, change);
            }
        });
    }

    public final void Z(@NotNull final Function1<? super T, ? extends T> change) {
        Intrinsics.checkNotNullParameter(change, "change");
        Y(this._uiLiveData, new Function1() { // from class: com.oplus.aiunit.vision.zi1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BasicStateViewModel.b0(this.i, change, (UIState) obj);
            }
        });
    }

    @Override // androidx.lifecycle.ViewModel
    public void onCleared() {
        super.onCleared();
        f2b.o("BasicStateViewModel", this + " onCleared ..");
    }

    @NotNull
    public final <Y> LiveData<Y> x(@NotNull final Function1<? super T, ? extends Y> transform) {
        Intrinsics.checkNotNullParameter(transform, "transform");
        final MediatorLiveData mediatorLiveData = new MediatorLiveData();
        mediatorLiveData.addSource(this.uiState, new a(new Function1() { // from class: com.oplus.aiunit.vision.cj1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BasicStateViewModel.y(transform, mediatorLiveData, (UIState) obj);
            }
        }));
        return mediatorLiveData;
    }

    public final void z(@Nullable Function0<Unit> onError, @NotNull Function1<? super Continuation<? super Unit>, ? extends Object> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new BasicStateViewModel$doWithLoadingDialog$1(this, onError, action, null), 3, null);
    }
}
