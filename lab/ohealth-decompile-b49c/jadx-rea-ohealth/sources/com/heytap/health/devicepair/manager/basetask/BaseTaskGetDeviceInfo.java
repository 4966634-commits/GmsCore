package com.heytap.health.devicepair.manager.basetask;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.heytap.health.devicemanager.deviceability.DeviceModel;
import com.heytap.health.devicepair.manager.PairContext;
import com.heytap.health.devicepair.manager.ResultData;
import com.heytap.health.manager.DeviceIdManager;
import com.heytap.health.watchpair.watchconnect.devicenocloud.DetailDeviceInfoHelper;
import com.heytap.wearable.support.watchface.common.Constants;
import com.oplus.aiunit.vision.er5;
import com.oplus.aiunit.vision.fr9;
import com.oplus.aiunit.vision.gp4;
import com.oplus.aiunit.vision.hnh;
import com.oplus.aiunit.vision.ikm;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.m3a;
import com.oplus.aiunit.vision.mqh;
import com.oplus.aiunit.vision.mr5;
import com.oplus.aiunit.vision.o06;
import com.oplus.aiunit.vision.syg;
import com.oplus.aiunit.vision.tp5;
import com.oplus.aiunit.vision.ur5;
import com.oplus.aiunit.vision.yv0;
import com.oplus.aiunit.vision.zwg;
import com.oplus.wearable.linkservice.sdk.Node;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0011\b&\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006H\u0096@¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH¤@¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0006H\u0082@¢\u0006\u0004\b\r\u0010\bJ\u0010\u0010\u000e\u001a\u00020\u0006H\u0082@¢\u0006\u0004\b\u000e\u0010\bJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0018\u001a\u00020\t8\u0016X\u0096D¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001a\u0010\u001b\u001a\u00020\t8\u0004X\u0084D¢\u0006\f\n\u0004\b\u0019\u0010\u0015\u001a\u0004\b\u001a\u0010\u0017R\u001a\u0010\u001e\u001a\u00020\t8\u0004X\u0084D¢\u0006\f\n\u0004\b\u001c\u0010\u0015\u001a\u0004\b\u001d\u0010\u0017R\u001a\u0010!\u001a\u00020\t8\u0004X\u0084D¢\u0006\f\n\u0004\b\u001f\u0010\u0015\u001a\u0004\b \u0010\u0017¨\u0006\""}, d2 = {"Lcom/heytap/health/devicepair/manager/basetask/BaseTaskGetDeviceInfo;", "Lcom/heytap/health/devicepair/manager/a;", "Lcom/heytap/health/devicepair/manager/PairContext;", "pairContext", "<init>", "(Lcom/heytap/health/devicepair/manager/PairContext;)V", "Lcom/heytap/health/devicepair/manager/ResultData;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "number", "u", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "x", "v", "Lcom/oplus/aiunit/vision/o06$b;", "modelSku", "", "y", "(Lcom/oplus/aiunit/vision/o06$b;)V", CmcdData.OBJECT_TYPE_MANIFEST, "Ljava/lang/String;", CmcdData.STREAMING_FORMAT_HLS, "()Ljava/lang/String;", "TAG", "n", "t", "DEFAULT_VALUE", "o", "w", "EMPTY_VALUE", TtmlNode.TAG_P, CmcdData.STREAMING_FORMAT_SS, "DEFAULT_OS_VERSION", "device_pair_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBaseTaskGetDeviceInfo.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseTaskGetDeviceInfo.kt\ncom/heytap/health/devicepair/manager/basetask/BaseTaskGetDeviceInfo\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,206:1\n351#2,11:207\n*S KotlinDebug\n*F\n+ 1 BaseTaskGetDeviceInfo.kt\ncom/heytap/health/devicepair/manager/basetask/BaseTaskGetDeviceInfo\n*L\n57#1:207,11\n*E\n"})
/* loaded from: classes10.dex */
public abstract class BaseTaskGetDeviceInfo extends com.heytap.health.devicepair.manager.a {

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final String TAG;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final String DEFAULT_VALUE;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final String EMPTY_VALUE;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final String DEFAULT_OS_VERSION;

    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\u0010\u000e\n\u0002\b\t*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\n\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\r\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\b¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u0002¢\u0006\u0004\b\u0010\u0010\u0006¨\u0006\u0011"}, d2 = {"com/heytap/health/devicepair/manager/basetask/BaseTaskGetDeviceInfo$a", "Lcom/oplus/aiunit/vision/mr5;", "Lcom/oplus/aiunit/vision/o06;", "deviceModelDetailRsp", "", "e", "(Lcom/oplus/aiunit/vision/o06;)V", "", "", "errMsg", "b", "(Ljava/lang/Throwable;Ljava/lang/String;)V", "errorMsg", "d", "(Ljava/lang/String;)V", "rsp", "f", "device_pair_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a extends mr5<o06> {
        public final /* synthetic */ Continuation<ResultData> b;

        @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"com/heytap/health/devicepair/manager/basetask/BaseTaskGetDeviceInfo$a$a", "Lcom/oplus/aiunit/vision/yv0;", "Lcom/oplus/aiunit/vision/o06;", "result", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/o06;)V", "", "e", "onError", "(Ljava/lang/Throwable;)V", "device_pair_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        /* renamed from: com.heytap.health.devicepair.manager.basetask.BaseTaskGetDeviceInfo$a$a, reason: collision with other inner class name */
        public static final class C0348a extends yv0<o06> {
            public final /* synthetic */ Continuation<ResultData> j;
            public final /* synthetic */ BaseTaskGetDeviceInfo k;
            public final /* synthetic */ String l;

            /* JADX WARN: Multi-variable type inference failed */
            public C0348a(Continuation<? super ResultData> continuation, BaseTaskGetDeviceInfo baseTaskGetDeviceInfo, String str) {
                this.j = continuation;
                this.k = baseTaskGetDeviceInfo;
                this.l = str;
            }

            @Override // com.oplus.aiunit.vision.yv0
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void next(o06 result) {
                Intrinsics.checkNotNullParameter(result, "result");
                a.this.f(result);
            }

            @Override // com.oplus.aiunit.vision.yv0, com.oplus.aiunit.vision.bed
            public void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                super.onError(e);
                Continuation<ResultData> continuation = this.j;
                Result.Companion companion = Result.INSTANCE;
                continuation.resumeWith(Result.m4889constructorimpl(com.heytap.health.devicepair.manager.a.c(this.k, 0, ResultData.PairFailType.CLOUND, "get cache fail" + e.getMessage() + ",and " + this.l, 1, null)));
            }
        }

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class b implements Function1<DeviceModel, Boolean> {
            public static final b i = new b();

            @Override // kotlin.jvm.functions.Function1
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(DeviceModel applyMode) {
                Intrinsics.checkNotNullParameter(applyMode, "$this$applyMode");
                return Boolean.valueOf(applyMode.M());
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public a(Continuation<? super ResultData> continuation) {
            this.b = continuation;
        }

        @Override // com.oplus.aiunit.vision.mr5
        public void b(Throwable e, String errMsg) {
            Intrinsics.checkNotNullParameter(e, "e");
            Intrinsics.checkNotNullParameter(errMsg, "errMsg");
            super.b(e, errMsg);
            d("getBindDeviceInfoFromCloud faile:" + e.getMessage());
        }

        public final void d(String errorMsg) {
            Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
            if (er5.a.d()) {
                DetailDeviceInfoHelper.b(BaseTaskGetDeviceInfo.this.getPairContext().getContext(), BaseTaskGetDeviceInfo.this.getPairContext().getPairParams().getModel()).D0(mqh.d()).subscribe(new C0348a(this.b, BaseTaskGetDeviceInfo.this, errorMsg));
                return;
            }
            Continuation<ResultData> continuation = this.b;
            Result.Companion companion = Result.INSTANCE;
            continuation.resumeWith(Result.m4889constructorimpl(com.heytap.health.devicepair.manager.a.c(BaseTaskGetDeviceInfo.this, 0, ResultData.PairFailType.CLOUND, errorMsg, 1, null)));
        }

        @Override // com.oplus.aiunit.vision.mr5
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public void c(o06 deviceModelDetailRsp) {
            super.c(deviceModelDetailRsp);
            gp4.d(BaseTaskGetDeviceInfo.this.getTAG(), "get bind device info success");
            List<o06.b> listB = deviceModelDetailRsp != null ? deviceModelDetailRsp.b() : null;
            if (listB == null || listB.isEmpty()) {
                d("getBindDeviceInfoFromCloud and cache: skulist is null");
            } else {
                f(deviceModelDetailRsp);
            }
        }

        public final void f(o06 rsp) {
            String str;
            String displayName;
            Intrinsics.checkNotNullParameter(rsp, "rsp");
            String strA = rsp.a();
            List<o06.b> listB = rsp.b();
            gp4.a(BaseTaskGetDeviceInfo.this.getTAG(), "[getBindDeviceInfoFromCloud] deviceName: " + strA);
            BaseTaskGetDeviceInfo.this.getPairContext().getDeviceInfoReq().r(strA);
            int size = listB.size();
            o06.b bVar = null;
            int i = 0;
            while (true) {
                str = "";
                if (i >= size) {
                    break;
                }
                o06.b bVar2 = listB.get(i);
                if (TextUtils.equals(bVar2.c(), BaseTaskGetDeviceInfo.this.getPairContext().getDeviceInfoReq().l())) {
                    gp4.a(BaseTaskGetDeviceInfo.this.getTAG(), "set skuDesc:" + bVar2.d() + ", skuCode:" + bVar2.c());
                    zwg deviceInfoReq = BaseTaskGetDeviceInfo.this.getPairContext().getDeviceInfoReq();
                    String strD = bVar2.d();
                    if (strD == null) {
                        strD = "";
                    }
                    deviceInfoReq.F(strD);
                    zwg deviceInfoReq2 = BaseTaskGetDeviceInfo.this.getPairContext().getDeviceInfoReq();
                    String strC = bVar2.c();
                    if (strC == null) {
                        strC = "";
                    }
                    deviceInfoReq2.G(strC);
                    BaseTaskGetDeviceInfo baseTaskGetDeviceInfo = BaseTaskGetDeviceInfo.this;
                    Intrinsics.checkNotNull(bVar2);
                    baseTaskGetDeviceInfo.y(bVar2);
                } else {
                    if (bVar2.a() == 1) {
                        bVar = bVar2;
                    }
                    i++;
                }
            }
            if (bVar != null && TextUtils.isEmpty(BaseTaskGetDeviceInfo.this.getPairContext().getDeviceInfoReq().k())) {
                gp4.a(BaseTaskGetDeviceInfo.this.getTAG(), "set defuelt skuDesc:" + bVar.d() + ", skuCode:" + bVar.c());
                zwg deviceInfoReq3 = BaseTaskGetDeviceInfo.this.getPairContext().getDeviceInfoReq();
                String strD2 = bVar.d();
                if (strD2 == null) {
                    strD2 = "";
                }
                deviceInfoReq3.F(strD2);
                zwg deviceInfoReq4 = BaseTaskGetDeviceInfo.this.getPairContext().getDeviceInfoReq();
                String strC2 = bVar.c();
                if (strC2 == null) {
                    strC2 = "";
                }
                deviceInfoReq4.G(strC2);
                BaseTaskGetDeviceInfo.this.y(bVar);
            }
            if (((Boolean) ur5.e(BaseTaskGetDeviceInfo.this.getPairContext().getPairParams().getModel()).a(b.i)).booleanValue()) {
                Node nodeByMac = lo4.managerApi.getNodeByMac(BaseTaskGetDeviceInfo.this.getPairContext().getPairParams().getId());
                if (nodeByMac != null && (displayName = nodeByMac.getDisplayName()) != null) {
                    str = displayName;
                }
                if (str.length() > 0) {
                    BaseTaskGetDeviceInfo.this.getPairContext().getDeviceInfoReq().r(str);
                }
            }
            Continuation<ResultData> continuation = this.b;
            Result.Companion companion = Result.INSTANCE;
            continuation.resumeWith(Result.m4889constructorimpl(ResultData.Companion.d(ResultData.INSTANCE, 0, "getBindDeviceInfoFromCloud success", 1, null)));
        }
    }

    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\u000b\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"com/heytap/health/devicepair/manager/basetask/BaseTaskGetDeviceInfo$b", "Lcom/oplus/aiunit/vision/mr5;", "", "object", "", "c", "(Ljava/lang/Object;)V", "", "e", "", "errMsg", "b", "(Ljava/lang/Throwable;Ljava/lang/String;)V", "device_pair_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b extends mr5<Object> {
        public final /* synthetic */ CancellableContinuation<ResultData> b;

        /* JADX WARN: Multi-variable type inference failed */
        public b(CancellableContinuation<? super ResultData> cancellableContinuation) {
            this.b = cancellableContinuation;
        }

        @Override // com.oplus.aiunit.vision.mr5
        public void b(Throwable e, String errMsg) {
            Intrinsics.checkNotNullParameter(e, "e");
            Intrinsics.checkNotNullParameter(errMsg, "errMsg");
            CancellableContinuation<ResultData> cancellableContinuation = this.b;
            Result.Companion companion = Result.INSTANCE;
            cancellableContinuation.resumeWith(Result.m4889constructorimpl(com.heytap.health.devicepair.manager.a.c(BaseTaskGetDeviceInfo.this, 0, ResultData.PairFailType.OTHER, "getDeviceInfoByDevice error:" + errMsg, 1, null)));
        }

        @Override // com.oplus.aiunit.vision.mr5
        public void c(Object object) {
            Intrinsics.checkNotNullParameter(object, "object");
            String str = (String) object;
            gp4.a(BaseTaskGetDeviceInfo.this.getTAG(), "connectSuccess & request device info " + str);
            CancellableContinuation<ResultData> cancellableContinuation = this.b;
            Result.Companion companion = Result.INSTANCE;
            ResultData resultDataD = ResultData.Companion.d(ResultData.INSTANCE, 0, "connectSuccess & request device info " + str, 1, null);
            resultDataD.i(str);
            cancellableContinuation.resumeWith(Result.m4889constructorimpl(resultDataD));
        }
    }

    @Metadata(d1 = {"\u0000/\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J9\u0010\u000b\u001a\u00020\t2\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ?\u0010\u0010\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00072\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"com/heytap/health/devicepair/manager/basetask/BaseTaskGetDeviceInfo$c", "Lcom/oplus/aiunit/vision/syg;", "Landroid/graphics/drawable/Drawable;", "Lcom/bumptech/glide/load/engine/GlideException;", "e", "", "model", "Lcom/oplus/aiunit/vision/ikm;", TypedValues.AttributesType.S_TARGET, "", "isFirstResource", "b", "(Lcom/bumptech/glide/load/engine/GlideException;Ljava/lang/Object;Lcom/oplus/aiunit/vision/ikm;Z)Z", "resource", "Lcom/bumptech/glide/load/DataSource;", "dataSource", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/graphics/drawable/Drawable;Ljava/lang/Object;Lcom/oplus/aiunit/vision/ikm;Lcom/bumptech/glide/load/DataSource;Z)Z", "device_pair_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class c implements syg<Drawable> {
        public final /* synthetic */ String j;

        public c(String str) {
            this.j = str;
        }

        @Override // com.oplus.aiunit.vision.syg
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public boolean e(Drawable resource, Object model, ikm<Drawable> target, DataSource dataSource, boolean isFirstResource) {
            Intrinsics.checkNotNullParameter(resource, "resource");
            Intrinsics.checkNotNullParameter(model, "model");
            Intrinsics.checkNotNullParameter(dataSource, "dataSource");
            gp4.a(BaseTaskGetDeviceInfo.this.getTAG(), "end load url:" + this.j);
            DeviceIdManager deviceIdManager = DeviceIdManager.a;
            String id = BaseTaskGetDeviceInfo.this.getPairContext().getPairParams().getId();
            Intrinsics.checkNotNull(id);
            String str = this.j;
            Intrinsics.checkNotNull(str);
            deviceIdManager.j(id, str);
            return true;
        }

        @Override // com.oplus.aiunit.vision.syg
        public boolean b(GlideException e, Object model, ikm<Drawable> target, boolean isFirstResource) {
            Intrinsics.checkNotNullParameter(target, "target");
            return true;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseTaskGetDeviceInfo(@NotNull PairContext pairContext) {
        super(pairContext);
        Intrinsics.checkNotNullParameter(pairContext, "pairContext");
        this.TAG = "TaskGetDeviceInfo";
        this.DEFAULT_VALUE = "unknown";
        this.EMPTY_VALUE = "";
        this.DEFAULT_OS_VERSION = Constants.HeyBuildVersion.V1_0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x009d, code lost:
    
        if (r7 == r1) goto L30;
     */
    /* JADX WARN: Removed duplicated region for block: B:28:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ Object r(BaseTaskGetDeviceInfo baseTaskGetDeviceInfo, Continuation<? super ResultData> continuation) throws Throwable {
        BaseTaskGetDeviceInfo$execute$1 baseTaskGetDeviceInfo$execute$1;
        ResultData resultData;
        if (continuation instanceof BaseTaskGetDeviceInfo$execute$1) {
            baseTaskGetDeviceInfo$execute$1 = (BaseTaskGetDeviceInfo$execute$1) continuation;
            int i = baseTaskGetDeviceInfo$execute$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                baseTaskGetDeviceInfo$execute$1.label = i - Integer.MIN_VALUE;
            } else {
                baseTaskGetDeviceInfo$execute$1 = new BaseTaskGetDeviceInfo$execute$1(baseTaskGetDeviceInfo, continuation);
            }
        }
        Object objX = baseTaskGetDeviceInfo$execute$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = baseTaskGetDeviceInfo$execute$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objX);
            gp4.a(baseTaskGetDeviceInfo.getTAG(), "executor->get deviceinfo");
            baseTaskGetDeviceInfo$execute$1.L$0 = baseTaskGetDeviceInfo;
            baseTaskGetDeviceInfo$execute$1.label = 1;
            objX = baseTaskGetDeviceInfo.x(baseTaskGetDeviceInfo$execute$1);
            if (objX != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                baseTaskGetDeviceInfo = (BaseTaskGetDeviceInfo) baseTaskGetDeviceInfo$execute$1.L$0;
                ResultKt.throwOnFailure(objX);
                resultData = (ResultData) objX;
                return baseTaskGetDeviceInfo.o(resultData);
            }
            baseTaskGetDeviceInfo = (BaseTaskGetDeviceInfo) baseTaskGetDeviceInfo$execute$1.L$0;
            ResultKt.throwOnFailure(objX);
            resultData = (ResultData) objX;
            if (resultData.b()) {
                baseTaskGetDeviceInfo$execute$1.L$0 = baseTaskGetDeviceInfo;
                baseTaskGetDeviceInfo$execute$1.L$1 = SpillingKt.nullOutSpilledVariable(resultData);
                baseTaskGetDeviceInfo$execute$1.label = 3;
                objX = baseTaskGetDeviceInfo.v(baseTaskGetDeviceInfo$execute$1);
            }
            return baseTaskGetDeviceInfo.o(resultData);
        }
        baseTaskGetDeviceInfo = (BaseTaskGetDeviceInfo) baseTaskGetDeviceInfo$execute$1.L$0;
        ResultKt.throwOnFailure(objX);
        resultData = (ResultData) objX;
        if (resultData.b()) {
            String number = resultData.getNumber();
            baseTaskGetDeviceInfo$execute$1.L$0 = baseTaskGetDeviceInfo;
            baseTaskGetDeviceInfo$execute$1.L$1 = SpillingKt.nullOutSpilledVariable(resultData);
            baseTaskGetDeviceInfo$execute$1.label = 2;
            objX = baseTaskGetDeviceInfo.u(number, baseTaskGetDeviceInfo$execute$1);
            if (objX != coroutine_suspended) {
                resultData = (ResultData) objX;
                if (resultData.b()) {
                }
            }
            return coroutine_suspended;
        }
        return baseTaskGetDeviceInfo.o(resultData);
    }

    @Override // com.heytap.health.devicepair.manager.a
    @Nullable
    public Object a(@NotNull Continuation<? super ResultData> continuation) {
        return r(this, continuation);
    }

    @Override // com.heytap.health.devicepair.manager.a
    @NotNull
    /* renamed from: h, reason: from getter */
    public String getTAG() {
        return this.TAG;
    }

    @NotNull
    /* renamed from: s, reason: from getter */
    public final String getDEFAULT_OS_VERSION() {
        return this.DEFAULT_OS_VERSION;
    }

    @NotNull
    /* renamed from: t, reason: from getter */
    public final String getDEFAULT_VALUE() {
        return this.DEFAULT_VALUE;
    }

    @Nullable
    public abstract Object u(@NotNull String str, @NotNull Continuation<? super ResultData> continuation);

    public final Object v(Continuation<? super ResultData> continuation) throws Throwable {
        SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt.intercepted(continuation));
        fr9 fr9VarA = tp5.a();
        Context context = getPairContext().getContext();
        String model = getPairContext().getPairParams().getModel();
        String strF = getPairContext().getDeviceInfoReq().f();
        Intrinsics.checkNotNullExpressionValue(strF, "getDeviceType(...)");
        fr9VarA.c(context, model, Integer.parseInt(strF), new a(safeContinuation));
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }

    @NotNull
    /* renamed from: w, reason: from getter */
    public final String getEMPTY_VALUE() {
        return this.EMPTY_VALUE;
    }

    public final Object x(Continuation<? super ResultData> continuation) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        tp5.a().b(getPairContext().getContext(), new b(cancellableContinuationImpl));
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    public final void y(o06.b modelSku) {
        List<o06.a> listB = modelSku.b();
        if (listB != null) {
            List<o06.a> list = listB;
            if (list.isEmpty()) {
                return;
            }
            int size = list.size();
            for (int i = 0; i < size; i++) {
                o06.a aVar = listB.get(i);
                if (TextUtils.equals(aVar.a(), "picture_id")) {
                    String strB = aVar.b();
                    hnh.l().B("picture_id", strB);
                    gp4.a(getTAG(), "start load url:" + strB);
                    m3a.b(jf8.a(), strB, 5000, new c(strB));
                }
            }
        }
    }
}
