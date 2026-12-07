package com.heytap.health.devicemanager.util;

import android.text.TextUtils;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.google.android.libraries.wear.common.result.SuccessOrFailure;
import com.google.android.libraries.wear.common.result.zza;
import com.google.android.libraries.wear.companion.init.CompanionSdk;
import com.google.android.libraries.wear.companion.watch.ConnectionState;
import com.google.android.libraries.wear.companion.watch.UnpairResult;
import com.google.android.libraries.wear.companion.watch.Watch;
import com.google.android.libraries.wear.companion.watch.WatchApi;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.heytap.health.base.task.ThreadUtils;
import com.heytap.health.devicemanager.api.DBAccountDeviceProcessorApi;
import com.heytap.health.devicemanager.client.params.DMPairParams;
import com.heytap.health.devicemanager.deviceability.DeviceModel;
import com.heytap.health.devicemanager.processor.bean.UserDeviceInfo;
import com.heytap.health.devicemanager.util.WearOsHelper;
import com.oplus.aiunit.vision.d7b;
import com.oplus.aiunit.vision.gp4;
import com.oplus.aiunit.vision.ip4;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.mvc;
import com.oplus.aiunit.vision.pp0;
import com.oplus.aiunit.vision.u1;
import com.oplus.aiunit.vision.ur5;
import com.oplus.aiunit.vision.yv0;
import com.oplus.aiunit.vision.yx1;
import com.oplus.aiunit.vision.z2h;
import com.oplus.wearable.linkservice.sdk.Node;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScopeKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\u0003J\u0019\u0010\f\u001a\u0004\u0018\u00010\u00052\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ'\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\b0\u000f2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0010\u0010\u0011J\u001b\u0010\u0013\u001a\u00020\b2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\nH\u0007¢\u0006\u0004\b\u0013\u0010\u0014J\u001c\u0010\u0015\u001a\u00020\b2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\nH\u0086@¢\u0006\u0004\b\u0015\u0010\u0016J\u0013\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u000f¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/heytap/health/devicemanager/util/WearOsHelper;", "", "<init>", "()V", "", "Lcom/google/android/libraries/wear/companion/watch/Watch;", TtmlNode.TAG_P, "()Ljava/util/List;", "", "r", "", IDeviceEvent.FLAG_MAC, "q", "(Ljava/lang/String;)Lcom/google/android/libraries/wear/companion/watch/Watch;", "model", "Lcom/oplus/aiunit/vision/pp0;", "v", "(Ljava/lang/String;Ljava/lang/String;)Lcom/oplus/aiunit/vision/pp0;", "filterMac", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Ljava/lang/String;)V", "o", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", CmcdData.STREAMING_FORMAT_SS, "()Lcom/oplus/aiunit/vision/pp0;", "device_manager_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nWearOsHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WearOsHelper.kt\ncom/heytap/health/devicemanager/util/WearOsHelper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,267:1\n774#2:268\n865#2,2:269\n1869#2,2:271\n*S KotlinDebug\n*F\n+ 1 WearOsHelper.kt\ncom/heytap/health/devicemanager/util/WearOsHelper\n*L\n165#1:268\n165#1:269,2\n109#1:271,2\n*E\n"})
/* loaded from: classes10.dex */
public final class WearOsHelper {

    @NotNull
    public static final WearOsHelper a = new WearOsHelper();

    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"com/heytap/health/devicemanager/util/WearOsHelper$a", "Lcom/oplus/aiunit/vision/yv0;", "", "result", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/Boolean;)V", "", "e", "onError", "(Ljava/lang/Throwable;)V", "device_manager_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a extends yv0<Boolean> {
        public final /* synthetic */ Function1<Result<Boolean>, Unit> i;

        /* JADX WARN: Multi-variable type inference failed */
        public a(Function1<? super Result<Boolean>, Unit> function1) {
            this.i = function1;
        }

        @Override // com.oplus.aiunit.vision.yv0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void next(Boolean result) {
            Function1<Result<Boolean>, Unit> function1 = this.i;
            Result.Companion companion = Result.INSTANCE;
            function1.invoke(Result.m4888boximpl(Result.m4889constructorimpl(Boolean.TRUE)));
        }

        @Override // com.oplus.aiunit.vision.yv0, com.oplus.aiunit.vision.bed
        public void onError(Throwable e) {
            Intrinsics.checkNotNullParameter(e, "e");
            super.onError(e);
            Function1<Result<Boolean>, Unit> function1 = this.i;
            Result.Companion companion = Result.INSTANCE;
            function1.invoke(Result.m4888boximpl(Result.m4889constructorimpl(Boolean.TRUE)));
        }
    }

    public static /* synthetic */ void j(WearOsHelper wearOsHelper, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = "";
        }
        wearOsHelper.i(str);
    }

    public static final void k(String str) {
        gp4.d("WearOsHelper", "clearAllDevices");
        List<Watch> listP = a.p();
        if (listP != null) {
            for (final Watch watch : listP) {
                if (TextUtils.isEmpty(str) || !TextUtils.equals(watch.getMacAddress().orNull(), str)) {
                    ConnectionState currentValue = watch.isConnected().getCurrentValue();
                    if (currentValue == null || !currentValue.getZza()) {
                        m(watch);
                    } else {
                        watch.disableConnection().subscribe(new Function1() { // from class: com.oplus.aiunit.vision.g5p
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return WearOsHelper.l(watch, (SuccessOrFailure) obj);
                            }
                        });
                    }
                } else {
                    gp4.d("WearOsHelper", "clearAllDevices filter " + d7b.a(str));
                }
            }
        }
    }

    public static final Unit l(Watch watch, SuccessOrFailure it) {
        Intrinsics.checkNotNullParameter(it, "it");
        gp4.d("WearOsHelper", d7b.a(watch.getMacAddress().orNull()) + " watch.disableConnection result:" + it);
        m(watch);
        return Unit.INSTANCE;
    }

    public static final void m(final Watch watch) {
        CompanionSdk.INSTANCE.getApiProvider().getWatchApi().unpairWatch(watch).subscribe(new Function1() { // from class: com.oplus.aiunit.vision.h5p
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WearOsHelper.n(watch, (UnpairResult) obj);
            }
        });
    }

    public static final Unit n(Watch watch, UnpairResult it) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        Intrinsics.checkNotNullParameter(it, "it");
        gp4.d("WearOsHelper", "clearAllDevices " + d7b.a(watch.getMacAddress().orNull()) + " result:" + it);
        if (!it.getWasBluetoothBondRemoved()) {
            yx1.a.m(watch.getMacAddress().orNull());
        }
        return Unit.INSTANCE;
    }

    public static final Unit t(final Function1 callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        UserDeviceInfo userDeviceInfoH = lo4.managerApi.h();
        if (userDeviceInfoH != null) {
            final String mac = userDeviceInfoH.getMac();
            final String model = userDeviceInfoH.getModel();
            a.v(mac, model).j(new Function1() { // from class: com.oplus.aiunit.vision.f5p
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return WearOsHelper.u(mac, model, callback, (z2h) obj);
                }
            });
        } else {
            Result.Companion companion = Result.INSTANCE;
            callback.invoke(Result.m4888boximpl(Result.m4889constructorimpl(Boolean.FALSE)));
        }
        return Unit.INSTANCE;
    }

    public static final Unit u(String str, String str2, Function1 function1, z2h it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ip4 ip4Var = lo4.managerApi;
        ip4Var.disconnectDeviceByMac(new DMPairParams(str, str2, "watch wearos error,removeDevice", 0, null, null, null, 120, null));
        ip4Var.deleteDeviceByMac(str);
        Node nodeByMac = ip4Var.getNodeByMac(str);
        if (nodeByMac != null) {
            ip4Var.a("watch wearos error,removeDevice", nodeByMac, mvc.j.e);
        }
        ip4Var.w(str, str2, "watch wearos error,removeDevice");
        Object objNavigation = u1.c().a("/devicemanager/DBAccountDeviceProcessorApi").navigation();
        Intrinsics.checkNotNull(objNavigation, "null cannot be cast to non-null type com.heytap.health.devicemanager.api.DBAccountDeviceProcessorApi");
        ((DBAccountDeviceProcessorApi) objNavigation).Y3(jf8.a(), str).subscribe(new a(function1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x005e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Unit w(String str, final String str2, final Function1 callback) {
        Watch watchQ;
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (!((Boolean) ur5.e(str).a(new Function1() { // from class: com.oplus.aiunit.vision.b5p
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(WearOsHelper.x((DeviceModel) obj));
            }
        })).booleanValue() || (watchQ = a.q(str2)) == null) {
            Result.Companion companion = Result.INSTANCE;
            callback.invoke(Result.m4888boximpl(Result.m4889constructorimpl(Unit.INSTANCE)));
        } else {
            gp4.d("WearOsHelper", "WatchObser unPairWatch watch:" + watchQ.isConnected().getCurrentValue() + " ");
            if (CompanionSdk.INSTANCE.getApiProvider().getWatchApi().unpairWatch(watchQ).subscribe(new Function1() { // from class: com.oplus.aiunit.vision.c5p
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return WearOsHelper.y(str2, callback, (UnpairResult) obj);
                }
            }) == null) {
            }
        }
        return Unit.INSTANCE;
    }

    public static final boolean x(DeviceModel applyMode) {
        Intrinsics.checkNotNullParameter(applyMode, "$this$applyMode");
        return applyMode.S5();
    }

    public static final Unit y(String str, Function1 function1, UnpairResult it) {
        Intrinsics.checkNotNullParameter(it, "it");
        gp4.d("WearOsHelper", "unPairWatch result:" + it);
        lo4.businessApi.s(str);
        Result.Companion companion = Result.INSTANCE;
        Unit unit = Unit.INSTANCE;
        function1.invoke(Result.m4888boximpl(Result.m4889constructorimpl(unit)));
        return unit;
    }

    @JvmOverloads
    public final void i(@Nullable final String filterMac) {
        ThreadUtils.doInBackground(new Runnable() { // from class: com.oplus.aiunit.vision.d5p
            @Override // java.lang.Runnable
            public final void run() {
                WearOsHelper.k(filterMac);
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object o(@Nullable String str, @NotNull Continuation<? super Unit> continuation) {
        WearOsHelper$clearAllWearosDevicesSync$1 wearOsHelper$clearAllWearosDevicesSync$1;
        List<Watch> listP;
        if (continuation instanceof WearOsHelper$clearAllWearosDevicesSync$1) {
            wearOsHelper$clearAllWearosDevicesSync$1 = (WearOsHelper$clearAllWearosDevicesSync$1) continuation;
            int i = wearOsHelper$clearAllWearosDevicesSync$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                wearOsHelper$clearAllWearosDevicesSync$1.label = i - Integer.MIN_VALUE;
            } else {
                wearOsHelper$clearAllWearosDevicesSync$1 = new WearOsHelper$clearAllWearosDevicesSync$1(this, continuation);
            }
        }
        Object obj = wearOsHelper$clearAllWearosDevicesSync$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = wearOsHelper$clearAllWearosDevicesSync$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            gp4.d("WearOsHelper", "clearAllWearosDevicesSync start");
            listP = p();
            if (listP != null) {
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : listP) {
                    Watch watch = (Watch) obj2;
                    if (TextUtils.isEmpty(str) || !TextUtils.equals(watch.getMacAddress().orNull(), str)) {
                        arrayList.add(obj2);
                    } else {
                        gp4.d("WearOsHelper", "clearAllDevices filter " + d7b.a(str));
                    }
                }
                gp4.d("WearOsHelper", "clearAllWearosDevicesSync found " + arrayList.size() + " devices to process, starting parallel execution");
                WearOsHelper$clearAllWearosDevicesSync$2$1 wearOsHelper$clearAllWearosDevicesSync$2$1 = new WearOsHelper$clearAllWearosDevicesSync$2$1(arrayList, null);
                wearOsHelper$clearAllWearosDevicesSync$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                wearOsHelper$clearAllWearosDevicesSync$1.L$1 = listP;
                wearOsHelper$clearAllWearosDevicesSync$1.L$2 = SpillingKt.nullOutSpilledVariable(listP);
                wearOsHelper$clearAllWearosDevicesSync$1.L$3 = SpillingKt.nullOutSpilledVariable(arrayList);
                wearOsHelper$clearAllWearosDevicesSync$1.I$0 = 0;
                wearOsHelper$clearAllWearosDevicesSync$1.label = 1;
                if (CoroutineScopeKt.coroutineScope(wearOsHelper$clearAllWearosDevicesSync$2$1, wearOsHelper$clearAllWearosDevicesSync$1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            gp4.d("WearOsHelper", "clearAllWearosDevicesSync no watches found");
            Unit unit = Unit.INSTANCE;
            return Unit.INSTANCE;
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        listP = (List) wearOsHelper$clearAllWearosDevicesSync$1.L$1;
        ResultKt.throwOnFailure(obj);
        if (listP == null) {
            gp4.d("WearOsHelper", "clearAllWearosDevicesSync no watches found");
            Unit unit2 = Unit.INSTANCE;
        }
        return Unit.INSTANCE;
    }

    @Nullable
    public final List<Watch> p() {
        try {
            WatchApi watchApi = CompanionSdk.INSTANCE.getApiProvider().getWatchApi();
            watchApi.refreshPairedWatches();
            com.google.android.libraries.wear.common.result.Result<List<Watch>, WatchApi.PairedWatchesError> currentValue = watchApi.getPairedWatches().getCurrentValue();
            if (currentValue == null) {
                return null;
            }
            Object zza = currentValue.getZza();
            if (zza instanceof zza) {
                zza = null;
            }
            return (List) zza;
        } catch (Exception e) {
            gp4.b("WearOsHelper", "getPairedWatches error:" + e.getMessage());
            return null;
        }
    }

    @Nullable
    public final Watch q(@Nullable String mac) {
        List<Watch> listP;
        if (mac == null || mac.length() == 0) {
            gp4.b("WearOsHelper", "getWearosWatch mac isNullOrEmpty");
            return null;
        }
        try {
            listP = p();
        } catch (Exception e) {
            gp4.b("WearOsHelper", "getWatchByMac error:" + e.getMessage());
        }
        if (listP == null) {
            gp4.b("WearOsHelper", "getWearosWatch watchs is null");
            return null;
        }
        gp4.d("WearOsHelper", "getWearosWatch start fore");
        for (Watch watch : listP) {
            String strOrNull = watch.getMacAddress().orNull();
            gp4.d("WearOsHelper", "watch:" + d7b.a(strOrNull) + " curr:" + d7b.a(mac));
            if (TextUtils.equals(strOrNull, mac)) {
                return watch;
            }
        }
        return null;
    }

    public final void r() {
        try {
            gp4.d("WearOsHelper", "refreshPairedWatches");
            CompanionSdk.INSTANCE.getApiProvider().getWatchApi().refreshPairedWatches();
        } catch (Exception e) {
            gp4.d("WearOsHelper", "refreshPairedWatches error:" + e.getMessage());
        }
    }

    @NotNull
    public final pp0<Boolean> s() {
        return new pp0<>(new Function1() { // from class: com.oplus.aiunit.vision.e5p
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WearOsHelper.t((Function1) obj);
            }
        });
    }

    @NotNull
    public final pp0<Unit> v(@Nullable final String mac, @Nullable final String model) {
        return new pp0<>(new Function1() { // from class: com.oplus.aiunit.vision.a5p
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WearOsHelper.w(model, mac, (Function1) obj);
            }
        });
    }
}
