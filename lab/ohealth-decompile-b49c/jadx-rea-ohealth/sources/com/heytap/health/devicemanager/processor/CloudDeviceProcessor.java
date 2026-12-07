package com.heytap.health.devicemanager.processor;

import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.heytap.health.devicemanager.processor.bean.UserDeviceInfo;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u000fB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\n\u001a\u00020\t2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u000e\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006H\u0007¢\u0006\u0004\b\n\u0010\u000bJ1\u0010\r\u001a\u00020\t2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\f\u001a\u0004\u0018\u00010\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0006H\u0007¢\u0006\u0004\b\r\u0010\u000eJ'\u0010\u000f\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0006H\u0007¢\u0006\u0004\b\u000f\u0010\u000bR\u0014\u0010\u0013\u001a\u00020\u00108\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, d2 = {"Lcom/heytap/health/devicemanager/processor/CloudDeviceProcessor;", "Lkotlinx/coroutines/CoroutineScope;", "<init>", "()V", "", IDeviceEvent.FLAG_MAC, "Lcom/heytap/health/devicemanager/processor/CloudDeviceProcessor$a;", "Lcom/heytap/health/devicemanager/processor/bean/UserDeviceInfo;", "callback", "", "b", "(Ljava/lang/String;Lcom/heytap/health/devicemanager/processor/CloudDeviceProcessor$a;)V", "deviceType", "c", "(Ljava/lang/String;Ljava/lang/String;Lcom/heytap/health/devicemanager/processor/CloudDeviceProcessor$a;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "coroutineContext", "device_manager_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class CloudDeviceProcessor implements CoroutineScope {

    @NotNull
    public static final CloudDeviceProcessor j = new CloudDeviceProcessor();
    public final /* synthetic */ CoroutineScope i = CoroutineScopeKt.CoroutineScope(Dispatchers.getIO());

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00028\u0000H&¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/heytap/health/devicemanager/processor/CloudDeviceProcessor$a;", ExifInterface.GPS_DIRECTION_TRUE, "", "result", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/Object;)V", "device_manager_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface a<T> {
        void a(T result);
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/heytap/health/devicemanager/processor/CloudDeviceProcessor$b", "Lcom/heytap/health/devicemanager/processor/CloudDeviceProcessor$a;", "Lcom/heytap/health/devicemanager/processor/bean/UserDeviceInfo;", "result", "", "b", "(Lcom/heytap/health/devicemanager/processor/bean/UserDeviceInfo;)V", "device_manager_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b implements a<UserDeviceInfo> {
        public final /* synthetic */ a<String> a;
        public final /* synthetic */ String b;

        public b(a<String> aVar, String str) {
            this.a = aVar;
            this.b = str;
        }

        @Override // com.heytap.health.devicemanager.processor.CloudDeviceProcessor.a
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(UserDeviceInfo result) {
            String name;
            if (result == null || (name = result.getName()) == null) {
                name = "";
            }
            if (name.length() > 0) {
                this.a.a(name);
            } else {
                CloudDeviceProcessor.a(this.b, this.a);
            }
        }
    }

    @JvmStatic
    public static final void a(@Nullable String deviceType, @NotNull a<String> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (deviceType == null || deviceType.length() == 0) {
            BuildersKt__Builders_commonKt.launch$default(j, Dispatchers.getMain(), null, new CloudDeviceProcessor$getDeviceNameByType$1(callback, null), 2, null);
        } else {
            BuildersKt__Builders_commonKt.launch$default(j, Dispatchers.getIO(), null, new CloudDeviceProcessor$getDeviceNameByType$2(deviceType, callback, null), 2, null);
        }
    }

    @JvmStatic
    public static final void b(@Nullable String mac, @NotNull a<UserDeviceInfo> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (mac == null || mac.length() == 0) {
            BuildersKt__Builders_commonKt.launch$default(j, Dispatchers.getMain(), null, new CloudDeviceProcessor$getHistoryDeviceInfo$1(callback, null), 2, null);
        } else {
            BuildersKt__Builders_commonKt.launch$default(j, Dispatchers.getIO(), null, new CloudDeviceProcessor$getHistoryDeviceInfo$2(mac, callback, null), 2, null);
        }
    }

    @JvmStatic
    public static final void c(@Nullable String mac, @Nullable String deviceType, @NotNull a<String> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        b(mac, new b(callback, deviceType));
    }

    @Override // kotlinx.coroutines.CoroutineScope
    @NotNull
    public CoroutineContext getCoroutineContext() {
        return this.i.getCoroutineContext();
    }
}
