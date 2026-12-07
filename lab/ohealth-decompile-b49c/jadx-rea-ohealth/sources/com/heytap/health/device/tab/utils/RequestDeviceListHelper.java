package com.heytap.health.device.tab.utils;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.devicemanager.api.DMLocalDeviceManagerApi;
import com.oplus.aiunit.vision.ebo;
import com.oplus.aiunit.vision.fw8;
import com.oplus.aiunit.vision.u1;
import com.oplus.aiunit.vision.vn0;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Job;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001:\u0004\u000e\u0011\u000b\u0017B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rH\u0082@¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0013\u001a\u00020\u00108\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u0015¨\u0006\u0018"}, d2 = {"Lcom/heytap/health/device/tab/utils/RequestDeviceListHelper;", "", "<init>", "()V", "Landroidx/lifecycle/LifecycleCoroutineScope;", "lifecycleCoroutineScope", "Lcom/heytap/health/device/tab/utils/RequestDeviceListHelper$c;", "requestType", "Lcom/heytap/health/device/tab/utils/RequestDeviceListHelper$b;", "callback", "", "d", "(Landroidx/lifecycle/LifecycleCoroutineScope;Lcom/heytap/health/device/tab/utils/RequestDeviceListHelper$c;Lcom/heytap/health/device/tab/utils/RequestDeviceListHelper$b;)V", "Lcom/heytap/health/device/tab/utils/RequestDeviceListHelper$a;", "c", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "b", "Ljava/lang/String;", "TAG", "Lkotlinx/coroutines/Job;", "Lkotlinx/coroutines/Job;", "requestJob", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "device_settings_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class RequestDeviceListHelper {

    /* renamed from: c, reason: from kotlin metadata */
    @Nullable
    public static Job requestJob;

    @NotNull
    public static final RequestDeviceListHelper a = new RequestDeviceListHelper();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final String TAG = "RequestDeviceListHelper";
    public static final int d = 8;

    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\b\u0087\b\u0018\u0000 \f2\u00020\u0001:\u0001\u0014B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\r\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0012\u001a\u00020\u000b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/heytap/health/device/tab/utils/RequestDeviceListHelper$a;", "", "Lcom/oplus/aiunit/vision/vn0;", "result", "Lcom/heytap/health/device/tab/utils/RequestDeviceListHelper$d;", "resultType", "<init>", "(Lcom/oplus/aiunit/vision/vn0;Lcom/heytap/health/device/tab/utils/RequestDeviceListHelper$d;)V", "", "toString", "()Ljava/lang/String;", "", "c", "()Z", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/oplus/aiunit/vision/vn0;", "()Lcom/oplus/aiunit/vision/vn0;", "b", "Lcom/heytap/health/device/tab/utils/RequestDeviceListHelper$d;", "()Lcom/heytap/health/device/tab/utils/RequestDeviceListHelper$d;", "device_settings_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.device.tab.utils.RequestDeviceListHelper$a, reason: from toString */
    public static final /* data */ class AssembleQueryResultWrapper {

        /* renamed from: c, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);
        public static final int d = 8;

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final vn0 result;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final d resultType;

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/heytap/health/device/tab/utils/RequestDeviceListHelper$a$a;", "", "<init>", "()V", "Lcom/heytap/health/device/tab/utils/RequestDeviceListHelper$a;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Lcom/heytap/health/device/tab/utils/RequestDeviceListHelper$a;", "device_settings_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        /* renamed from: com.heytap.health.device.tab.utils.RequestDeviceListHelper$a$a, reason: collision with other inner class name and from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @NotNull
            public final AssembleQueryResultWrapper a() {
                return new AssembleQueryResultWrapper(new vn0(), d.a.a);
            }

            public Companion() {
            }
        }

        public AssembleQueryResultWrapper(@NotNull vn0 result, @NotNull d resultType) {
            Intrinsics.checkNotNullParameter(result, "result");
            Intrinsics.checkNotNullParameter(resultType, "resultType");
            this.result = result;
            this.resultType = resultType;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final vn0 getResult() {
            return this.result;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final d getResultType() {
            return this.resultType;
        }

        public final boolean c() {
            return Intrinsics.areEqual(this.resultType, d.b.a);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AssembleQueryResultWrapper)) {
                return false;
            }
            AssembleQueryResultWrapper assembleQueryResultWrapper = (AssembleQueryResultWrapper) other;
            return Intrinsics.areEqual(this.result, assembleQueryResultWrapper.result) && Intrinsics.areEqual(this.resultType, assembleQueryResultWrapper.resultType);
        }

        public int hashCode() {
            return (this.result.hashCode() * 31) + this.resultType.hashCode();
        }

        @NotNull
        public String toString() {
            return "AssembleQueryResultWrapper(resultType=" + this.resultType + ")";
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0004J\u0018\u0010\b\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006H¦@¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0002H&¢\u0006\u0004\b\n\u0010\u0004¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lcom/heytap/health/device/tab/utils/RequestDeviceListHelper$b;", "", "", "onStart", "()V", "c", "Lcom/heytap/health/device/tab/utils/RequestDeviceListHelper$a;", "assembleQueryResult", "b", "(Lcom/heytap/health/device/tab/utils/RequestDeviceListHelper$a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "device_settings_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface b {
        void a();

        @Nullable
        Object b(@NotNull AssembleQueryResultWrapper assembleQueryResultWrapper, @NotNull Continuation<? super Unit> continuation);

        void c();

        void onStart();
    }

    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/heytap/health/device/tab/utils/RequestDeviceListHelper$c;", "", "<init>", "()V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "b", "c", "Lcom/heytap/health/device/tab/utils/RequestDeviceListHelper$c$a;", "Lcom/heytap/health/device/tab/utils/RequestDeviceListHelper$c$b;", "Lcom/heytap/health/device/tab/utils/RequestDeviceListHelper$c$c;", "device_settings_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class c {

        @StabilityInferred(parameters = 1)
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/heytap/health/device/tab/utils/RequestDeviceListHelper$c$a;", "Lcom/heytap/health/device/tab/utils/RequestDeviceListHelper$c;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "device_settings_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class a extends c {

            @NotNull
            public static final a a = new a();

            public a() {
                super(null);
            }

            @NotNull
            public String toString() {
                return "All";
            }
        }

        @StabilityInferred(parameters = 1)
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/heytap/health/device/tab/utils/RequestDeviceListHelper$c$b;", "Lcom/heytap/health/device/tab/utils/RequestDeviceListHelper$c;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "device_settings_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class b extends c {

            @NotNull
            public static final b a = new b();

            public b() {
                super(null);
            }

            @NotNull
            public String toString() {
                return "Cache";
            }
        }

        @StabilityInferred(parameters = 1)
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/heytap/health/device/tab/utils/RequestDeviceListHelper$c$c;", "Lcom/heytap/health/device/tab/utils/RequestDeviceListHelper$c;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "device_settings_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        /* renamed from: com.heytap.health.device.tab.utils.RequestDeviceListHelper$c$c, reason: collision with other inner class name */
        public static final class C0339c extends c {

            @NotNull
            public static final C0339c a = new C0339c();

            public C0339c() {
                super(null);
            }

            @NotNull
            public String toString() {
                return "Cloud";
            }
        }

        public /* synthetic */ c(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public c() {
        }
    }

    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/heytap/health/device/tab/utils/RequestDeviceListHelper$d;", "", "<init>", "()V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "b", "Lcom/heytap/health/device/tab/utils/RequestDeviceListHelper$d$a;", "Lcom/heytap/health/device/tab/utils/RequestDeviceListHelper$d$b;", "device_settings_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class d {

        @StabilityInferred(parameters = 1)
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/heytap/health/device/tab/utils/RequestDeviceListHelper$d$a;", "Lcom/heytap/health/device/tab/utils/RequestDeviceListHelper$d;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "device_settings_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class a extends d {

            @NotNull
            public static final a a = new a();

            public a() {
                super(null);
            }

            @NotNull
            public String toString() {
                return "Cache";
            }
        }

        @StabilityInferred(parameters = 1)
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/heytap/health/device/tab/utils/RequestDeviceListHelper$d$b;", "Lcom/heytap/health/device/tab/utils/RequestDeviceListHelper$d;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "device_settings_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class b extends d {

            @NotNull
            public static final b a = new b();

            public b() {
                super(null);
            }

            @NotNull
            public String toString() {
                return "Cloud";
            }
        }

        public /* synthetic */ d(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public d() {
        }
    }

    @JvmStatic
    public static final void d(@NotNull LifecycleCoroutineScope lifecycleCoroutineScope, @NotNull c requestType, @NotNull b callback) {
        Intrinsics.checkNotNullParameter(lifecycleCoroutineScope, "lifecycleCoroutineScope");
        Intrinsics.checkNotNullParameter(requestType, "requestType");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Job job = requestJob;
        if (job != null && !job.isCancelled()) {
            job.cancel(new CancellationException("Repeat request, cancel the pre"));
        }
        requestJob = BuildersKt__Builders_commonKt.launch$default(lifecycleCoroutineScope, fw8.a.e(), null, new RequestDeviceListHelper$requestDeviceList$2(requestType, callback, null), 2, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(Continuation<? super AssembleQueryResultWrapper> continuation) {
        RequestDeviceListHelper$getDeviceListByCache$1 requestDeviceListHelper$getDeviceListByCache$1;
        ebo<vn0> eboVarO;
        vn0 vn0Var;
        if (continuation instanceof RequestDeviceListHelper$getDeviceListByCache$1) {
            requestDeviceListHelper$getDeviceListByCache$1 = (RequestDeviceListHelper$getDeviceListByCache$1) continuation;
            int i = requestDeviceListHelper$getDeviceListByCache$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                requestDeviceListHelper$getDeviceListByCache$1.label = i - Integer.MIN_VALUE;
            } else {
                requestDeviceListHelper$getDeviceListByCache$1 = new RequestDeviceListHelper$getDeviceListByCache$1(this, continuation);
            }
        }
        Object objA = requestDeviceListHelper$getDeviceListByCache$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = requestDeviceListHelper$getDeviceListByCache$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objA);
            Object objNavigation = u1.c().a("/devicemanager/DMLocalDeviceManagerApi").navigation();
            DMLocalDeviceManagerApi dMLocalDeviceManagerApi = objNavigation instanceof DMLocalDeviceManagerApi ? (DMLocalDeviceManagerApi) objNavigation : null;
            if (dMLocalDeviceManagerApi != null && (eboVarO = dMLocalDeviceManagerApi.o()) != null) {
                requestDeviceListHelper$getDeviceListByCache$1.label = 1;
                objA = eboVarO.a(requestDeviceListHelper$getDeviceListByCache$1);
                if (objA == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            vn0Var = new vn0();
            return new AssembleQueryResultWrapper(vn0Var, d.a.a);
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(objA);
        vn0Var = (vn0) objA;
        if (vn0Var == null) {
            vn0Var = new vn0();
        }
        return new AssembleQueryResultWrapper(vn0Var, d.a.a);
    }
}
