package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.google.protobuf.InvalidProtocolBufferException;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.heytap.databaseengine.api.SportHealthDataAPI;
import com.heytap.databaseengine.model.CommonBackBean;
import com.heytap.databaseengine.model.wristtemperature.WristTemperatureStat;
import com.heytap.databaseengine.option.DataReadOption;
import com.heytap.health.devicemanager.client.call.DMCallException;
import com.heytap.health.protocol.fitness.FitnessProto$IntRequest;
import com.heytap.health.protocol.fitness.FitnessProto$WristTempPhoneCount;
import com.heytap.health.protocol.fitness.FitnessProto$WristTempPhoneCounts;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/bro;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "device_data_sync_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class bro {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    public static volatile io.reactivex.rxjava3.disposables.a b;

    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ#\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\f\u0010\rJ%\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/oplus/aiunit/vision/bro$a;", "", "<init>", "()V", "", IDeviceEvent.FLAG_MAC, "", "e", "(Ljava/lang/String;)V", "Lcom/oplus/aiunit/vision/ocd;", "", "Lcom/heytap/databaseengine/model/wristtemperature/WristTemperatureStat;", "c", "(Ljava/lang/String;)Lcom/oplus/aiunit/vision/ocd;", "listData", "f", "(Ljava/lang/String;Ljava/util/List;)V", "", "d", "(Ljava/lang/String;)Z", "TAG", "Ljava/lang/String;", "Lio/reactivex/rxjava3/disposables/a;", "sendDisposable", "Lio/reactivex/rxjava3/disposables/a;", "device_data_sync_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nWTTOOBEUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WTTOOBEUtil.kt\ncom/heytap/device/data/utils/WTTOOBEUtil$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,144:1\n1869#2,2:145\n*S KotlinDebug\n*F\n+ 1 WTTOOBEUtil.kt\ncom/heytap/device/data/utils/WTTOOBEUtil$Companion\n*L\n106#1:145,2\n*E\n"})
    /* renamed from: com.oplus.aiunit.vision.bro$a, reason: from kotlin metadata */
    public static final class Companion {

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nWTTOOBEUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WTTOOBEUtil.kt\ncom/heytap/device/data/utils/WTTOOBEUtil$Companion$fetch180DaysData$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,144:1\n1563#2:145\n1634#2,3:146\n*S KotlinDebug\n*F\n+ 1 WTTOOBEUtil.kt\ncom/heytap/device/data/utils/WTTOOBEUtil$Companion$fetch180DaysData$1\n*L\n96#1:145\n96#1:146,3\n*E\n"})
        /* renamed from: com.oplus.aiunit.vision.bro$a$a, reason: collision with other inner class name */
        public static final class C0513a<T, R> implements g98 {
            public static final C0513a<T, R> i = new C0513a<>();

            @Override // com.oplus.aiunit.vision.g98
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final List<WristTemperatureStat> apply(CommonBackBean result) {
                Intrinsics.checkNotNullParameter(result, "result");
                f2b.o("WTTOOBEUtil", "DB read resultCode = " + result.getErrorCode());
                if (result.getErrorCode() != 0) {
                    return new ArrayList();
                }
                Object obj = result.getObj();
                List list = obj instanceof List ? (List) obj : null;
                if (list == null) {
                    return new ArrayList();
                }
                List list2 = list;
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
                for (T t : list2) {
                    Intrinsics.checkNotNull(t, "null cannot be cast to non-null type com.heytap.databaseengine.model.wristtemperature.WristTemperatureStat");
                    arrayList.add((WristTemperatureStat) t);
                }
                return arrayList;
            }
        }

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        /* renamed from: com.oplus.aiunit.vision.bro$a$b */
        public static final class b<T, R> implements g98 {
            public static final b<T, R> i = new b<>();

            @Override // com.oplus.aiunit.vision.g98
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final List<WristTemperatureStat> apply(Throwable th) {
                f2b.o("WTTOOBEUtil", " read wtt data in DB failed " + th);
                return new ArrayList();
            }
        }

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        /* renamed from: com.oplus.aiunit.vision.bro$a$c */
        public static final class c<T> implements a04 {
            public final /* synthetic */ String i;

            public c(String str) {
                this.i = str;
            }

            @Override // com.oplus.aiunit.vision.a04
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final void accept(List<WristTemperatureStat> listData) {
                Intrinsics.checkNotNullParameter(listData, "listData");
                if (listData.isEmpty()) {
                    f2b.o("WTTOOBEUtil", "wtt data size is 0, unnecessary to send device");
                    return;
                }
                Companion companion = bro.INSTANCE;
                if (companion.d(this.i)) {
                    companion.f(this.i, listData);
                } else {
                    f2b.o("WTTOOBEUtil", "target device disconnected before send, abort");
                }
            }
        }

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        /* renamed from: com.oplus.aiunit.vision.bro$a$d */
        public static final class d<T> implements a04 {
            public static final d<T> i = new d<>();

            @Override // com.oplus.aiunit.vision.a04
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final void accept(Throwable throwable) {
                Intrinsics.checkNotNullParameter(throwable, "throwable");
                f2b.o("WTTOOBEUtil", "read wtt data task failed:" + throwable);
            }
        }

        @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"com/oplus/aiunit/vision/bro$a$e", "Lcom/oplus/aiunit/vision/kp4;", "", IDeviceEvent.FLAG_MAC, "Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", "response", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;)V", "Lcom/heytap/health/devicemanager/client/call/DMCallException;", "throwable", "b", "(Lcom/heytap/health/devicemanager/client/call/DMCallException;)V", "device_data_sync_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        /* renamed from: com.oplus.aiunit.vision.bro$a$e */
        public static final class e implements kp4 {
            @Override // com.oplus.aiunit.vision.kp4
            public void a(String mac, MessageEvent response) throws InvalidProtocolBufferException {
                Intrinsics.checkNotNullParameter(mac, "mac");
                Intrinsics.checkNotNullParameter(response, "response");
                FitnessProto$IntRequest from = FitnessProto$IntRequest.parseFrom(response.getData());
                Intrinsics.checkNotNullExpressionValue(from, "parseFrom(...)");
                f2b.o("WTTOOBEUtil", "send to device response:" + from.getValue());
            }

            @Override // com.oplus.aiunit.vision.kp4
            public void b(DMCallException throwable) {
                Intrinsics.checkNotNullParameter(throwable, "throwable");
                f2b.o("WTTOOBEUtil", "send to device failure");
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final ocd<List<WristTemperatureStat>> c(String mac) {
            DataReadOption dataReadOption = new DataReadOption();
            dataReadOption.setSsoid(bm.a().getSsoid());
            dataReadOption.setDeviceUniqueId(mac);
            dataReadOption.setStartTime(h55.r(System.currentTimeMillis()) - 15465600000L);
            dataReadOption.setEndTime(System.currentTimeMillis());
            dataReadOption.setSortOrder(0);
            dataReadOption.setDataTable(1064);
            f2b.o("WTTOOBEUtil", "start...");
            ocd<List<WristTemperatureStat>> ocdVarN0 = SportHealthDataAPI.getInstance().readSportHealthData(dataReadOption).e0(C0513a.i).n0(b.i);
            Intrinsics.checkNotNullExpressionValue(ocdVarN0, "onErrorReturn(...)");
            return ocdVarN0;
        }

        public final boolean d(String mac) {
            ip4 ip4Var = lo4.managerApi;
            return ip4Var.isCurrentConnected() && Intrinsics.areEqual(mac, ip4Var.getCurrentConnectId());
        }

        @JvmStatic
        public final void e(@NotNull String mac) {
            Intrinsics.checkNotNullParameter(mac, "mac");
            if (StringsKt.isBlank(mac)) {
                f2b.o("WTTOOBEUtil", "mac is empty, unnecessary to send device");
                return;
            }
            if (!d(mac)) {
                f2b.o("WTTOOBEUtil", "target device is disconnected, skip send");
                return;
            }
            io.reactivex.rxjava3.disposables.a aVar = bro.b;
            if (aVar != null) {
                aVar.dispose();
            }
            bro.b = c(mac).D0(mqh.d()).b(new c(mac), d.i);
        }

        public final void f(String mac, List<WristTemperatureStat> listData) {
            FitnessProto$WristTempPhoneCounts.Builder builderNewBuilder = FitnessProto$WristTempPhoneCounts.newBuilder();
            for (WristTemperatureStat wristTemperatureStat : listData) {
                FitnessProto$WristTempPhoneCount.Builder builderNewBuilder2 = FitnessProto$WristTempPhoneCount.newBuilder();
                builderNewBuilder2.setTimestamp((int) (h55.a(wristTemperatureStat.getDate()) / 1000));
                builderNewBuilder2.setTypicalValue(wristTemperatureStat.getWristTemperature());
                builderNewBuilder2.setConfidence(wristTemperatureStat.getConfidence());
                builderNewBuilder2.setBaselineDay(wristTemperatureStat.getDayBaseLineWristTemperature());
                builderNewBuilder.addData(builderNewBuilder2);
            }
            f2b.o("WTTOOBEUtil", "send to device, size:" + builderNewBuilder.getDataList().size() + ", data:" + o1e.c(builderNewBuilder.getDataList()));
            nn4.m(lo4.devicePrimary.callApi, mac, new MessageEvent(5, 230, builderNewBuilder.build().toByteArray()), new e(), null, 0L, 0, 56, null);
        }

        public Companion() {
        }
    }

    @JvmStatic
    public static final void c(@NotNull String str) {
        INSTANCE.e(str);
    }
}
