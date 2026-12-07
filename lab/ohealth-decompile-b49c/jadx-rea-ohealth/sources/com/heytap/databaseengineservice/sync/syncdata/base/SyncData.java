package com.heytap.databaseengineservice.sync.syncdata.base;

import android.R;
import android.os.PowerManager;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.databaseengineservice.sync.network.DBBaseResponse;
import com.heytap.databaseengineservice.sync.responsebean.PullHealthDataVersionParamsNew;
import com.heytap.databaseengineservice.sync.responsebean.ResponseVersionsData;
import com.heytap.databaseengineservice.sync.responsebean.VersionListRspBodyNewModify;
import com.oplus.aiunit.vision.l80;
import com.oplus.aiunit.vision.n2m;
import com.oplus.aiunit.vision.ocd;
import com.oplus.aiunit.vision.q42;
import com.oplus.aiunit.vision.qeh;
import com.oplus.aiunit.vision.v8;
import com.oplus.aiunit.vision.wm4;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineName;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.YieldKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u000e\b&\u0018\u0000 1*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003:\u00012B\u0011\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0093\u0001\u0010\u0018\u001a\u00020\u00122\u0006\u0010\t\u001a\u00020\b2\u001e\u0010\u000f\u001a\u001a\u0012\u0004\u0012\u00020\u000b\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\f0\n2$\u0010\u0011\u001a \u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\r0\f0\u00102\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00120\n2\u0018\u0010\u0015\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00140\n2\b\b\u0002\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ>\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\b0\u00142\u0006\u0010\t\u001a\u00020\b2\u001e\u0010\u000f\u001a\u001a\u0012\u0004\u0012\u00020\u000b\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\f0\nH\u0082@¢\u0006\u0004\b\u001c\u0010\u001dJ3\u0010 \u001a\u00020\u00122\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\b0\u00142\u0006\u0010\u0017\u001a\u00020\u00162\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0000H\u0002¢\u0006\u0004\b \u0010!Jd\u0010\"\u001a\u00020\u00122$\u0010\u0011\u001a \u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\r0\f0\u00102\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00120\n2\u0018\u0010\u0015\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00140\nH\u0082@¢\u0006\u0004\b\"\u0010#Jd\u0010$\u001a\u00020\u00122$\u0010\u0011\u001a \u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\r0\f0\u00102\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00120\n2\u0018\u0010\u0015\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00140\nH\u0082@¢\u0006\u0004\b$\u0010#R8\u0010)\u001a&\u0012\f\u0012\n &*\u0004\u0018\u00010\b0\b &*\u0012\u0012\f\u0012\n &*\u0004\u0018\u00010\b0\b\u0018\u00010%0%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\"\u00100\u001a\u00020\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/¨\u00063"}, d2 = {"Lcom/heytap/databaseengineservice/sync/syncdata/base/SyncData;", "", ExifInterface.GPS_DIRECTION_TRUE, "Lcom/oplus/aiunit/vision/v8;", "", "ssoid", "<init>", "(Ljava/lang/String;)V", "", "version", "Lkotlin/Function1;", "Lcom/heytap/databaseengineservice/sync/responsebean/PullHealthDataVersionParamsNew;", "Lcom/oplus/aiunit/vision/ocd;", "Lcom/heytap/databaseengineservice/sync/network/DBBaseResponse;", "Lcom/heytap/databaseengineservice/sync/responsebean/VersionListRspBodyNewModify;", "queryVersionList", "Lkotlin/Function2;", "servicePullData", "", "saveData", "", "syncDoneVersion", "", "supportLazyLoad", "L", "(JLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Z)V", "J", "()V", "P", "(JLkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "modifiedTimeVersions", "syncData", "Q", "(Ljava/util/List;ZLcom/heytap/databaseengineservice/sync/syncdata/base/SyncData;)V", "N", "(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", UserInfo.SEX_OTHER, "Ljava/util/concurrent/CopyOnWriteArrayList;", "kotlin.jvm.PlatformType", "f", "Ljava/util/concurrent/CopyOnWriteArrayList;", "mVersions", "g", "Z", "K", "()Z", "R", "(Z)V", "supportVersions", CmcdData.STREAMING_FORMAT_HLS, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSyncData.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SyncData.kt\ncom/heytap/databaseengineservice/sync/syncdata/base/SyncData\n+ 2 CoroutineExceptionHandler.kt\nkotlinx/coroutines/CoroutineExceptionHandlerKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,316:1\n46#2,4:317\n1869#3,2:321\n1869#3,2:323\n*S KotlinDebug\n*F\n+ 1 SyncData.kt\ncom/heytap/databaseengineservice/sync/syncdata/base/SyncData\n*L\n122#1:317,4\n199#1:321,2\n242#1:323,2\n*E\n"})
/* loaded from: classes8.dex */
public abstract class SyncData<T> extends v8 {

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    @NotNull
    public static final CompletableJob i;
    public static int j;

    @NotNull
    public static CoroutineScope k;

    /* renamed from: f, reason: from kotlin metadata */
    public final CopyOnWriteArrayList<Long> mVersions;

    /* renamed from: g, reason: from kotlin metadata */
    public boolean supportVersions;

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0012\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0012\u0010\u0011R\u0014\u0010\u0013\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0013\u0010\u0011R\u0014\u0010\u0014\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0014\u0010\u0011R\u0014\u0010\u0016\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0016\u0010\u0018\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/heytap/databaseengineservice/sync/syncdata/base/SyncData$a;", "", "<init>", "()V", "", "parallelism", "Lkotlinx/coroutines/CoroutineScope;", "c", "(I)Lkotlinx/coroutines/CoroutineScope;", "d", "()Lkotlinx/coroutines/CoroutineScope;", "e", "()I", "", "TAG", "Ljava/lang/String;", "SP_WRITE_BATCH_SIZE", "I", "PARALLELISM_SCREEN_ON", "PARALLELISM_SCREEN_OFF", "PARALLELISM_POWER_SAVE", "Lkotlinx/coroutines/CompletableJob;", "supervisorJob", "Lkotlinx/coroutines/CompletableJob;", "mCoroutineScope", "Lkotlinx/coroutines/CoroutineScope;", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.databaseengineservice.sync.syncdata.base.SyncData$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final synchronized CoroutineScope c(int parallelism) {
            SyncData.j = parallelism;
            wm4.c("SyncBaseStat", "createScope parallelism=" + parallelism);
            return CoroutineScopeKt.CoroutineScope(new CoroutineName("SyncBaseStat").plus(CoroutineDispatcher.limitedParallelism$default(Dispatchers.getIO(), parallelism, null, 2, null)).plus(SyncData.i));
        }

        public final synchronized CoroutineScope d() {
            try {
                int iE = e();
                if (iE != SyncData.j) {
                    SyncData.k = c(iE);
                }
            } catch (Throwable th) {
                throw th;
            }
            return SyncData.k;
        }

        public final int e() {
            try {
                Object systemService = q42.a.b().c().getSystemService("power");
                PowerManager powerManager = systemService instanceof PowerManager ? (PowerManager) systemService : null;
                if (powerManager == null || !powerManager.isPowerSaveMode()) {
                    return powerManager != null ? powerManager.isInteractive() : true ? 5 : 3;
                }
                return 2;
            } catch (Exception e) {
                wm4.b("SyncBaseStat", "resolveParallelism error: " + e.getMessage());
                return 3;
            }
        }

        public Companion() {
        }
    }

    @Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u00012\u00020\u0002J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n¸\u0006\u0000"}, d2 = {"kotlinx/coroutines/CoroutineExceptionHandlerKt$CoroutineExceptionHandler$1", "Lkotlin/coroutines/AbstractCoroutineContextElement;", "Lkotlinx/coroutines/CoroutineExceptionHandler;", "Lkotlin/coroutines/CoroutineContext;", "context", "", "exception", "", "handleException", "(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Throwable;)V", "kotlinx-coroutines-core"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nCoroutineExceptionHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CoroutineExceptionHandler.kt\nkotlinx/coroutines/CoroutineExceptionHandlerKt$CoroutineExceptionHandler$1\n+ 2 SyncData.kt\ncom/heytap/databaseengineservice/sync/syncdata/base/SyncData\n*L\n1#1,48:1\n123#2,5:49\n*E\n"})
    public static final class b extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
        public final /* synthetic */ SyncData i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(CoroutineExceptionHandler.Companion companion, SyncData syncData) {
            super(companion);
            this.i = syncData;
        }

        @Override // kotlinx.coroutines.CoroutineExceptionHandler
        public void handleException(CoroutineContext context, Throwable exception) {
            SyncData syncData = this.i;
            wm4.b("SyncBaseStat", syncData.m() + " " + exception);
            syncData.s();
        }
    }

    static {
        Companion companion = new Companion(null);
        INSTANCE = companion;
        i = SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null);
        k = companion.c(3);
    }

    public SyncData(@Nullable String str) {
        super(str);
        this.mVersions = n();
    }

    public static /* synthetic */ void M(SyncData syncData, long j2, Function1 function1, Function2 function2, Function1 function12, Function1 function13, boolean z, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: pullData");
        }
        syncData.L(j2, function1, function2, function12, function13, (i2 & 32) != 0 ? false : z);
    }

    public final void J() {
        n2m.b(m(), CollectionsKt.emptyList(), this.b);
    }

    /* renamed from: K, reason: from getter */
    public final boolean getSupportVersions() {
        return this.supportVersions;
    }

    public final void L(long version, @NotNull Function1<? super PullHealthDataVersionParamsNew, ? extends ocd<DBBaseResponse<VersionListRspBodyNewModify>>> queryVersionList, @NotNull Function2<? super Long, ? super Long, ? extends ocd<DBBaseResponse<T>>> servicePullData, @NotNull Function1<? super T, Unit> saveData, @NotNull Function1<? super T, ? extends List<Long>> syncDoneVersion, boolean supportLazyLoad) {
        Intrinsics.checkNotNullParameter(queryVersionList, "queryVersionList");
        Intrinsics.checkNotNullParameter(servicePullData, "servicePullData");
        Intrinsics.checkNotNullParameter(saveData, "saveData");
        Intrinsics.checkNotNullParameter(syncDoneVersion, "syncDoneVersion");
        BuildersKt__Builders_commonKt.launch$default(INSTANCE.d(), new b(CoroutineExceptionHandler.INSTANCE, this), null, new SyncData$pullData$1(this, version, queryVersionList, supportLazyLoad, servicePullData, saveData, syncDoneVersion, null), 2, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x011b -> B:27:0x0123). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object N(Function2<? super Long, ? super Long, ? extends ocd<DBBaseResponse<T>>> function2, Function1<? super T, Unit> function1, Function1<? super T, ? extends List<Long>> function12, Continuation<? super Unit> continuation) {
        SyncData$requestContentByVersion$1 syncData$requestContentByVersion$1;
        SyncData$requestContentByVersion$1 syncData$requestContentByVersion$12;
        Iterable iterable;
        int i2;
        Iterator<T> it;
        Function1<? super T, Unit> function13;
        Function1<? super T, ? extends List<Long>> function14;
        Ref.IntRef intRef;
        Function2<? super Long, ? super Long, ? extends ocd<DBBaseResponse<T>>> function22;
        Function1<? super T, Unit> function15;
        Function1<? super T, ? extends List<Long>> function16;
        Iterable iterable2;
        Object obj;
        Ref.IntRef intRef2;
        Long l;
        Iterator<T> it2;
        Function2<? super Long, ? super Long, ? extends ocd<DBBaseResponse<T>>> function23;
        int i3;
        int i4;
        Object objC;
        int i5;
        if (continuation instanceof SyncData$requestContentByVersion$1) {
            syncData$requestContentByVersion$1 = (SyncData$requestContentByVersion$1) continuation;
            int i6 = syncData$requestContentByVersion$1.label;
            if ((i6 & Integer.MIN_VALUE) != 0) {
                syncData$requestContentByVersion$1.label = i6 - Integer.MIN_VALUE;
            } else {
                syncData$requestContentByVersion$1 = new SyncData$requestContentByVersion$1(this, continuation);
            }
        }
        Object obj2 = syncData$requestContentByVersion$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i7 = syncData$requestContentByVersion$1.label;
        int i8 = 0;
        if (i7 == 0) {
            ResultKt.throwOnFailure(obj2);
            Ref.IntRef intRef3 = new Ref.IntRef();
            CopyOnWriteArrayList<Long> mVersions = this.mVersions;
            Intrinsics.checkNotNullExpressionValue(mVersions, "mVersions");
            syncData$requestContentByVersion$12 = syncData$requestContentByVersion$1;
            iterable = mVersions;
            i2 = 0;
            it = mVersions.iterator();
            function13 = function1;
            function14 = function12;
            intRef = intRef3;
            function22 = function2;
            if (it.hasNext()) {
            }
        } else {
            if (i7 == 1) {
                int i9 = syncData$requestContentByVersion$1.I$1;
                int i10 = syncData$requestContentByVersion$1.I$0;
                l = (Long) syncData$requestContentByVersion$1.L$7;
                Object obj3 = syncData$requestContentByVersion$1.L$6;
                Iterator<T> it3 = (Iterator) syncData$requestContentByVersion$1.L$5;
                iterable2 = (Iterable) syncData$requestContentByVersion$1.L$4;
                Ref.IntRef intRef4 = (Ref.IntRef) syncData$requestContentByVersion$1.L$3;
                function16 = (Function1) syncData$requestContentByVersion$1.L$2;
                function15 = (Function1) syncData$requestContentByVersion$1.L$1;
                function23 = (Function2) syncData$requestContentByVersion$1.L$0;
                ResultKt.throwOnFailure(obj2);
                i4 = i9;
                i3 = i10;
                it2 = it3;
                obj = obj3;
                intRef2 = intRef4;
                Intrinsics.checkNotNull(l);
                ocd<DBBaseResponse<T>> ocdVarInvoke = function23.invoke(l, l);
                syncData$requestContentByVersion$1.L$0 = function23;
                syncData$requestContentByVersion$1.L$1 = function15;
                syncData$requestContentByVersion$1.L$2 = function16;
                syncData$requestContentByVersion$1.L$3 = intRef2;
                syncData$requestContentByVersion$1.L$4 = SpillingKt.nullOutSpilledVariable(iterable2);
                syncData$requestContentByVersion$1.L$5 = it2;
                syncData$requestContentByVersion$1.L$6 = SpillingKt.nullOutSpilledVariable(obj);
                syncData$requestContentByVersion$1.L$7 = SpillingKt.nullOutSpilledVariable(l);
                syncData$requestContentByVersion$1.I$0 = i3;
                syncData$requestContentByVersion$1.I$1 = i4;
                syncData$requestContentByVersion$1.label = 2;
                objC = qeh.c(ocdVarInvoke, syncData$requestContentByVersion$1);
                if (objC != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i7 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i11 = syncData$requestContentByVersion$1.I$0;
            Iterator<T> it4 = (Iterator) syncData$requestContentByVersion$1.L$5;
            iterable = (Iterable) syncData$requestContentByVersion$1.L$4;
            Ref.IntRef intRef5 = (Ref.IntRef) syncData$requestContentByVersion$1.L$3;
            Function1<? super T, ? extends List<Long>> function17 = (Function1) syncData$requestContentByVersion$1.L$2;
            Function1<? super T, Unit> function18 = (Function1) syncData$requestContentByVersion$1.L$1;
            Function2<? super Long, ? super Long, ? extends ocd<DBBaseResponse<T>>> function24 = (Function2) syncData$requestContentByVersion$1.L$0;
            ResultKt.throwOnFailure(obj2);
            i2 = i11;
            function14 = function17;
            objC = obj2;
            intRef = intRef5;
            it = it4;
            syncData$requestContentByVersion$12 = syncData$requestContentByVersion$1;
            function13 = function18;
            Intrinsics.checkNotNullExpressionValue(objC, "awaitOnce(...)");
            DBBaseResponse dBBaseResponse = (DBBaseResponse) objC;
            if (dBBaseResponse.getErrorCode() == 0 && dBBaseResponse.getBody() != null) {
                wm4.c("SyncBaseStat", m() + " pullData saveDownloadData enter!");
                R.attr attrVar = (Object) dBBaseResponse.getBody();
                Intrinsics.checkNotNullExpressionValue(attrVar, "getBody(...)");
                function13.invoke(attrVar);
                ArrayList arrayList = new ArrayList();
                R.attr attrVar2 = (Object) dBBaseResponse.getBody();
                Intrinsics.checkNotNullExpressionValue(attrVar2, "getBody(...)");
                arrayList.addAll(function14.invoke(attrVar2));
                this.mVersions.removeAll(CollectionsKt.toSet(arrayList));
                i5 = intRef.element + 1;
                intRef.element = i5;
                if (i5 % 5 == 0) {
                    n2m.b(m(), this.mVersions, this.b);
                }
            }
            function22 = function24;
            i8 = 0;
            if (it.hasNext()) {
                Object next = it.next();
                Long l2 = (Long) next;
                syncData$requestContentByVersion$12.L$0 = function22;
                syncData$requestContentByVersion$12.L$1 = function13;
                syncData$requestContentByVersion$12.L$2 = function14;
                syncData$requestContentByVersion$12.L$3 = intRef;
                syncData$requestContentByVersion$12.L$4 = SpillingKt.nullOutSpilledVariable(iterable);
                syncData$requestContentByVersion$12.L$5 = it;
                syncData$requestContentByVersion$12.L$6 = SpillingKt.nullOutSpilledVariable(next);
                syncData$requestContentByVersion$12.L$7 = l2;
                syncData$requestContentByVersion$12.I$0 = i2;
                syncData$requestContentByVersion$12.I$1 = i8;
                syncData$requestContentByVersion$12.label = 1;
                if (YieldKt.yield(syncData$requestContentByVersion$12) != coroutine_suspended) {
                    function15 = function13;
                    function16 = function14;
                    syncData$requestContentByVersion$1 = syncData$requestContentByVersion$12;
                    it2 = it;
                    i3 = i2;
                    obj = next;
                    intRef2 = intRef;
                    iterable2 = iterable;
                    l = l2;
                    function23 = function22;
                    i4 = i8;
                    Intrinsics.checkNotNull(l);
                    ocd<DBBaseResponse<T>> ocdVarInvoke2 = function23.invoke(l, l);
                    syncData$requestContentByVersion$1.L$0 = function23;
                    syncData$requestContentByVersion$1.L$1 = function15;
                    syncData$requestContentByVersion$1.L$2 = function16;
                    syncData$requestContentByVersion$1.L$3 = intRef2;
                    syncData$requestContentByVersion$1.L$4 = SpillingKt.nullOutSpilledVariable(iterable2);
                    syncData$requestContentByVersion$1.L$5 = it2;
                    syncData$requestContentByVersion$1.L$6 = SpillingKt.nullOutSpilledVariable(obj);
                    syncData$requestContentByVersion$1.L$7 = SpillingKt.nullOutSpilledVariable(l);
                    syncData$requestContentByVersion$1.I$0 = i3;
                    syncData$requestContentByVersion$1.I$1 = i4;
                    syncData$requestContentByVersion$1.label = 2;
                    objC = qeh.c(ocdVarInvoke2, syncData$requestContentByVersion$1);
                    if (objC != coroutine_suspended) {
                        i2 = i3;
                        function24 = function23;
                        intRef = intRef2;
                        iterable = iterable2;
                        function14 = function16;
                        it = it2;
                        syncData$requestContentByVersion$12 = syncData$requestContentByVersion$1;
                        function13 = function15;
                        Intrinsics.checkNotNullExpressionValue(objC, "awaitOnce(...)");
                        DBBaseResponse dBBaseResponse2 = (DBBaseResponse) objC;
                        if (dBBaseResponse2.getErrorCode() == 0) {
                            wm4.c("SyncBaseStat", m() + " pullData saveDownloadData enter!");
                            R.attr attrVar3 = (Object) dBBaseResponse2.getBody();
                            Intrinsics.checkNotNullExpressionValue(attrVar3, "getBody(...)");
                            function13.invoke(attrVar3);
                            ArrayList arrayList2 = new ArrayList();
                            R.attr attrVar22 = (Object) dBBaseResponse2.getBody();
                            Intrinsics.checkNotNullExpressionValue(attrVar22, "getBody(...)");
                            arrayList2.addAll(function14.invoke(attrVar22));
                            this.mVersions.removeAll(CollectionsKt.toSet(arrayList2));
                            i5 = intRef.element + 1;
                            intRef.element = i5;
                            if (i5 % 5 == 0) {
                            }
                        }
                        function22 = function24;
                        i8 = 0;
                        if (it.hasNext()) {
                            n2m.b(m(), this.mVersions, this.b);
                            return Unit.INSTANCE;
                        }
                    }
                }
                return coroutine_suspended;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:75:0x04c9, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r3.element, r4) != false) goto L76;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x0513, code lost:
    
        if ((r6 - ((java.lang.Number) r0).longValue()) <= r19) goto L86;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Path cross not found for [B:55:0x03bf, B:57:0x03c5], limit reached: 94 */
    /* JADX WARN: Removed duplicated region for block: B:25:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0236  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0245  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x02c2  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x02d4  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x030e  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0310  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x036d  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0554  */
    /* JADX WARN: Removed duplicated region for block: B:94:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r15v15, types: [java.lang.Long] */
    /* JADX WARN: Type inference failed for: r2v18, types: [java.lang.Long] */
    /* JADX WARN: Type inference failed for: r9v16, types: [java.lang.Long] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x025a -> B:87:0x0543). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:52:0x036d -> B:53:0x0383). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object O(Function2<? super Long, ? super Long, ? extends ocd<DBBaseResponse<T>>> function2, Function1<? super T, Unit> function1, Function1<? super T, ? extends List<Long>> function12, Continuation<? super Unit> continuation) {
        SyncData$requestContentByVersions$1 syncData$requestContentByVersions$1;
        Iterator<T> it;
        long j2;
        Ref.ObjectRef objectRef;
        Ref.ObjectRef objectRef2;
        Ref.IntRef intRef;
        Function1<? super T, ? extends List<Long>> function13;
        List list;
        SyncData$requestContentByVersions$1 syncData$requestContentByVersions$12;
        Function2<? super Long, ? super Long, ? extends ocd<DBBaseResponse<T>>> function22;
        Function1<? super T, Unit> function14;
        Object obj;
        int i2;
        Object obj2;
        Object obj3;
        long j3;
        Object obj4;
        String str;
        Ref.IntRef intRef2;
        T t;
        Iterator<T> it2;
        int i3;
        T t2;
        int i4;
        Function1<? super T, ? extends List<Long>> function15;
        SyncData$requestContentByVersions$1 syncData$requestContentByVersions$13;
        int i5;
        Function1<? super T, Unit> function16;
        List list2;
        Function2<? super Long, ? super Long, ? extends ocd<DBBaseResponse<T>>> function23;
        Ref.ObjectRef objectRef3;
        Ref.ObjectRef objectRef4;
        int i6;
        Object objC;
        Object obj5;
        int i7;
        Object obj6;
        Object obj7;
        long j4;
        Ref.IntRef intRef3;
        T t3;
        Ref.ObjectRef objectRef5;
        long jLongValue;
        T element;
        int i8;
        Object obj8;
        Function1<? super T, Unit> function17;
        List list3;
        int i9;
        Function2<? super Long, ? super Long, ? extends ocd<DBBaseResponse<T>>> function24;
        Object obj9;
        Object obj10;
        Object obj11;
        Ref.ObjectRef objectRef6;
        SyncData<T> syncData;
        Function1<? super T, Unit> function18;
        Object obj12;
        int hasMore;
        SyncData<T> syncData2 = this;
        if (continuation instanceof SyncData$requestContentByVersions$1) {
            syncData$requestContentByVersions$1 = (SyncData$requestContentByVersions$1) continuation;
            int i10 = syncData$requestContentByVersions$1.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                syncData$requestContentByVersions$1.label = i10 - Integer.MIN_VALUE;
            } else {
                syncData$requestContentByVersions$1 = new SyncData$requestContentByVersions$1(syncData2, continuation);
            }
        }
        Object obj13 = syncData$requestContentByVersions$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = syncData$requestContentByVersions$1.label;
        String str2 = "SyncBaseStat";
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj13);
            if (syncData2.mVersions.isEmpty()) {
                wm4.c("SyncBaseStat", "type:" + syncData2.m() + ", mVersions is empty");
                return Unit.INSTANCE;
            }
            CopyOnWriteArrayList<Long> mVersions = syncData2.mVersions;
            Intrinsics.checkNotNullExpressionValue(mVersions, "mVersions");
            List listAsReversedMutable = CollectionsKt.asReversedMutable(mVersions);
            wm4.c("SyncBaseStat", "versions:" + listAsReversedMutable);
            Ref.ObjectRef objectRef7 = new Ref.ObjectRef();
            objectRef7.element = (T) listAsReversedMutable.get(0);
            Ref.ObjectRef objectRef8 = new Ref.ObjectRef();
            objectRef8.element = objectRef7.element;
            Ref.IntRef intRef4 = new Ref.IntRef();
            List list4 = listAsReversedMutable;
            it = list4.iterator();
            j2 = 8640000000L;
            objectRef = objectRef7;
            objectRef2 = objectRef8;
            intRef = intRef4;
            function13 = function12;
            list = listAsReversedMutable;
            syncData$requestContentByVersions$12 = syncData$requestContentByVersions$1;
            function22 = function2;
            function14 = function1;
            obj = list4;
            i2 = 0;
            if (it.hasNext()) {
            }
        } else if (i11 == 1) {
            int i12 = syncData$requestContentByVersions$1.I$1;
            int i13 = syncData$requestContentByVersions$1.I$0;
            long j5 = syncData$requestContentByVersions$1.J$0;
            Long l = (Long) syncData$requestContentByVersions$1.L$10;
            obj10 = syncData$requestContentByVersions$1.L$9;
            Iterator<T> it3 = (Iterator) syncData$requestContentByVersions$1.L$8;
            Object obj14 = (Iterable) syncData$requestContentByVersions$1.L$7;
            Ref.IntRef intRef5 = (Ref.IntRef) syncData$requestContentByVersions$1.L$6;
            Ref.ObjectRef objectRef9 = (Ref.ObjectRef) syncData$requestContentByVersions$1.L$5;
            Ref.ObjectRef objectRef10 = (Ref.ObjectRef) syncData$requestContentByVersions$1.L$4;
            List list5 = (List) syncData$requestContentByVersions$1.L$3;
            Function1<? super T, ? extends List<Long>> function19 = (Function1) syncData$requestContentByVersions$1.L$2;
            function17 = (Function1) syncData$requestContentByVersions$1.L$1;
            Function2<? super Long, ? super Long, ? extends ocd<DBBaseResponse<T>>> function25 = (Function2) syncData$requestContentByVersions$1.L$0;
            ResultKt.throwOnFailure(obj13);
            objectRef5 = objectRef9;
            obj9 = obj14;
            list3 = list5;
            i9 = i12;
            function24 = function25;
            objectRef6 = objectRef10;
            intRef2 = intRef5;
            it2 = it3;
            j2 = j5;
            obj11 = (T) l;
            syncData$requestContentByVersions$12 = syncData$requestContentByVersions$1;
            i2 = i13;
            function13 = function19;
            if (Intrinsics.areEqual(obj11, CollectionsKt.last(list3))) {
            }
            Function1<? super T, ? extends List<Long>> function110 = function13;
            if (Intrinsics.areEqual(objectRef6.element, objectRef5.element)) {
                objectRef5.element = (T) obj11;
            }
            i7 = i9;
            list2 = list3;
            obj6 = coroutine_suspended;
            obj3 = obj10;
            function15 = function110;
            function23 = function24;
            str = str2;
            obj7 = obj9;
            intRef3 = intRef2;
            j4 = j2;
            t2 = obj11;
            i3 = i2;
            function16 = function17;
            syncData$requestContentByVersions$13 = syncData$requestContentByVersions$12;
            t3 = (Long) objectRef5.element;
            objectRef3 = objectRef6;
            jLongValue = ((Number) objectRef5.element).longValue();
            element = objectRef3.element;
            Intrinsics.checkNotNullExpressionValue(element, "element");
            if (jLongValue - ((Number) element).longValue() > j4) {
            }
            syncData$requestContentByVersions$13.L$0 = function23;
            syncData$requestContentByVersions$13.L$1 = function16;
            syncData$requestContentByVersions$13.L$2 = function15;
            syncData$requestContentByVersions$13.L$3 = list2;
            syncData$requestContentByVersions$13.L$4 = objectRef3;
            syncData$requestContentByVersions$13.L$5 = objectRef5;
            syncData$requestContentByVersions$13.L$6 = intRef3;
            Ref.ObjectRef objectRef11 = objectRef5;
            syncData$requestContentByVersions$13.L$7 = SpillingKt.nullOutSpilledVariable(obj7);
            syncData$requestContentByVersions$13.L$8 = it2;
            syncData$requestContentByVersions$13.L$9 = SpillingKt.nullOutSpilledVariable(obj3);
            syncData$requestContentByVersions$13.L$10 = t2;
            syncData$requestContentByVersions$13.L$11 = t3;
            syncData$requestContentByVersions$13.J$0 = j4;
            syncData$requestContentByVersions$13.I$0 = i3;
            syncData$requestContentByVersions$13.I$1 = i7;
            syncData$requestContentByVersions$13.I$2 = i8;
            syncData$requestContentByVersions$13.label = 2;
            int i14 = i8;
            obj8 = obj6;
            if (YieldKt.yield(syncData$requestContentByVersions$13) == obj8) {
            }
        } else if (i11 == 2) {
            int i15 = syncData$requestContentByVersions$1.I$2;
            int i16 = syncData$requestContentByVersions$1.I$1;
            int i17 = syncData$requestContentByVersions$1.I$0;
            long j6 = syncData$requestContentByVersions$1.J$0;
            ?? r9 = (Long) syncData$requestContentByVersions$1.L$11;
            t2 = (T) ((Long) syncData$requestContentByVersions$1.L$10);
            Object obj15 = syncData$requestContentByVersions$1.L$9;
            it2 = (Iterator) syncData$requestContentByVersions$1.L$8;
            Object obj16 = (Iterable) syncData$requestContentByVersions$1.L$7;
            intRef2 = (Ref.IntRef) syncData$requestContentByVersions$1.L$6;
            Ref.ObjectRef objectRef12 = (Ref.ObjectRef) syncData$requestContentByVersions$1.L$5;
            Ref.ObjectRef objectRef13 = (Ref.ObjectRef) syncData$requestContentByVersions$1.L$4;
            List list6 = (List) syncData$requestContentByVersions$1.L$3;
            Function1<? super T, ? extends List<Long>> function111 = (Function1) syncData$requestContentByVersions$1.L$2;
            Function1<? super T, Unit> function112 = (Function1) syncData$requestContentByVersions$1.L$1;
            Function2<? super Long, ? super Long, ? extends ocd<DBBaseResponse<T>>> function26 = (Function2) syncData$requestContentByVersions$1.L$0;
            ResultKt.throwOnFailure(obj13);
            objectRef4 = objectRef12;
            j3 = j6;
            obj3 = obj15;
            i5 = i15;
            syncData$requestContentByVersions$13 = syncData$requestContentByVersions$1;
            i3 = i17;
            str = "SyncBaseStat";
            function16 = function112;
            objectRef3 = objectRef13;
            i4 = i16;
            obj2 = obj16;
            list2 = list6;
            t = r9;
            function15 = function111;
            obj4 = coroutine_suspended;
            function23 = function26;
            Object element2 = (T) objectRef3.element;
            Intrinsics.checkNotNullExpressionValue(element2, "element");
            i6 = i5;
            Object element3 = (T) objectRef4.element;
            Intrinsics.checkNotNullExpressionValue(element3, "element");
            ocd<DBBaseResponse<T>> ocdVarInvoke = function23.invoke(element2, element3);
            syncData$requestContentByVersions$13.L$0 = function23;
            syncData$requestContentByVersions$13.L$1 = function16;
            syncData$requestContentByVersions$13.L$2 = function15;
            syncData$requestContentByVersions$13.L$3 = list2;
            syncData$requestContentByVersions$13.L$4 = objectRef3;
            syncData$requestContentByVersions$13.L$5 = objectRef4;
            syncData$requestContentByVersions$13.L$6 = intRef2;
            syncData$requestContentByVersions$13.L$7 = SpillingKt.nullOutSpilledVariable(obj2);
            syncData$requestContentByVersions$13.L$8 = it2;
            syncData$requestContentByVersions$13.L$9 = SpillingKt.nullOutSpilledVariable(obj3);
            syncData$requestContentByVersions$13.L$10 = t2;
            syncData$requestContentByVersions$13.L$11 = t;
            Ref.ObjectRef objectRef14 = objectRef3;
            Function2<? super Long, ? super Long, ? extends ocd<DBBaseResponse<T>>> function27 = function23;
            long j7 = j3;
            syncData$requestContentByVersions$13.J$0 = j7;
            syncData$requestContentByVersions$13.I$0 = i3;
            syncData$requestContentByVersions$13.I$1 = i4;
            Ref.ObjectRef objectRef15 = objectRef4;
            syncData$requestContentByVersions$13.I$2 = i6;
            syncData$requestContentByVersions$13.label = 3;
            objC = qeh.c(ocdVarInvoke, syncData$requestContentByVersions$13);
            obj5 = obj4;
            if (objC != obj5) {
            }
        } else {
            if (i11 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i18 = syncData$requestContentByVersions$1.I$2;
            int i19 = syncData$requestContentByVersions$1.I$1;
            i3 = syncData$requestContentByVersions$1.I$0;
            long j8 = syncData$requestContentByVersions$1.J$0;
            ?? r15 = (Long) syncData$requestContentByVersions$1.L$11;
            Long l2 = (Long) syncData$requestContentByVersions$1.L$10;
            Object obj17 = syncData$requestContentByVersions$1.L$9;
            Iterator<T> it4 = (Iterator) syncData$requestContentByVersions$1.L$8;
            Object obj18 = (Iterable) syncData$requestContentByVersions$1.L$7;
            Ref.IntRef intRef6 = (Ref.IntRef) syncData$requestContentByVersions$1.L$6;
            Ref.ObjectRef objectRef16 = (Ref.ObjectRef) syncData$requestContentByVersions$1.L$5;
            Ref.ObjectRef objectRef17 = (Ref.ObjectRef) syncData$requestContentByVersions$1.L$4;
            List list7 = (List) syncData$requestContentByVersions$1.L$3;
            Function1<? super T, ? extends List<Long>> function113 = (Function1) syncData$requestContentByVersions$1.L$2;
            Function1<? super T, Unit> function114 = (Function1) syncData$requestContentByVersions$1.L$1;
            Function2<? super Long, ? super Long, ? extends ocd<DBBaseResponse<T>>> function28 = (Function2) syncData$requestContentByVersions$1.L$0;
            ResultKt.throwOnFailure(obj13);
            Object obj19 = coroutine_suspended;
            Object obj20 = obj18;
            int i20 = i19;
            Function1<? super T, Unit> function115 = function114;
            Ref.ObjectRef objectRef18 = objectRef17;
            t2 = (T) l2;
            List list8 = list7;
            str = "SyncBaseStat";
            Function1<? super T, ? extends List<Long>> function116 = function113;
            long j9 = j8;
            t = r15;
            intRef2 = intRef6;
            it2 = it4;
            SyncData$requestContentByVersions$1 syncData$requestContentByVersions$14 = syncData$requestContentByVersions$1;
            Object obj21 = obj13;
            i6 = i18;
            Function2<? super Long, ? super Long, ? extends ocd<DBBaseResponse<T>>> function29 = function28;
            Ref.ObjectRef objectRef19 = objectRef16;
            Intrinsics.checkNotNullExpressionValue(obj21, "awaitOnce(...)");
            DBBaseResponse dBBaseResponse = (DBBaseResponse) obj21;
            Function2<? super Long, ? super Long, ? extends ocd<DBBaseResponse<T>>> function210 = function29;
            List list9 = list8;
            String str3 = str;
            wm4.c(str3, m() + " startTime:" + objectRef18.element + ", endTime:" + objectRef19.element);
            if (dBBaseResponse.getErrorCode() == 0 || dBBaseResponse.getBody() == null) {
                syncData = this;
                function18 = function115;
                objectRef18.element = objectRef19.element;
                objectRef19.element = t2;
            } else {
                Object body = dBBaseResponse.getBody();
                Intrinsics.checkNotNull(body, "null cannot be cast to non-null type com.heytap.databaseengineservice.sync.responsebean.ResponseVersionsData<*>");
                if (((ResponseVersionsData) body).getDataList().isEmpty()) {
                    objectRef18.element = objectRef19.element;
                    objectRef19.element = t;
                    syncData = this;
                    obj12 = obj17;
                    function18 = function115;
                    hasMore = i6;
                } else {
                    Object obj22 = (Object) dBBaseResponse.getBody();
                    Intrinsics.checkNotNullExpressionValue(obj22, "getBody(...)");
                    function115.invoke(obj22);
                    LinkedHashSet linkedHashSet = new LinkedHashSet();
                    obj12 = obj17;
                    Object obj23 = (Object) dBBaseResponse.getBody();
                    Intrinsics.checkNotNullExpressionValue(obj23, "getBody(...)");
                    linkedHashSet.addAll(function116.invoke(obj23));
                    wm4.c(str3, m() + " sync done versions :" + linkedHashSet);
                    syncData = this;
                    syncData.mVersions.removeAll(CollectionsKt.toSet(linkedHashSet));
                    int i21 = intRef2.element + 1;
                    intRef2.element = i21;
                    if (i21 % 5 == 0) {
                        function18 = function115;
                        n2m.b(syncData.m(), syncData.mVersions, syncData.b);
                    } else {
                        function18 = function115;
                    }
                    wm4.c(str3, syncData.m() + " mVersions :" + syncData.mVersions);
                    wm4.c(str3, syncData.m() + " sp versions :" + syncData.n());
                    if (dBBaseResponse.getBody() instanceof ResponseVersionsData) {
                        Object body2 = dBBaseResponse.getBody();
                        Intrinsics.checkNotNull(body2, "null cannot be cast to non-null type com.heytap.databaseengineservice.sync.responsebean.ResponseVersionsData<*>");
                        hasMore = ((ResponseVersionsData) body2).getHasMore();
                        Long l3 = (Long) CollectionsKt.minOrNull((Iterable) linkedHashSet);
                        if (l3 != null) {
                            long jLongValue2 = l3.longValue();
                            if (hasMore == 1) {
                                T t4 = (T) Boxing.boxLong(jLongValue2);
                                objectRef19.element = t4;
                            } else {
                                objectRef18.element = objectRef19.element;
                                objectRef19.element = t2;
                            }
                        }
                    } else {
                        objectRef18.element = objectRef19.element;
                        objectRef19.element = t2;
                        hasMore = i6;
                    }
                    wm4.c(str3, syncData.m() + " hasMore:" + hasMore);
                }
                if (hasMore != 1) {
                    long jLongValue3 = ((Number) objectRef19.element).longValue();
                    T element4 = objectRef18.element;
                    Intrinsics.checkNotNullExpressionValue(element4, "element");
                }
                list2 = list9;
                objectRef5 = objectRef19;
                syncData$requestContentByVersions$13 = syncData$requestContentByVersions$14;
                function15 = function116;
                t3 = t;
                intRef3 = intRef2;
                obj3 = obj12;
                j4 = j9;
                obj7 = obj20;
                i7 = i20;
                obj6 = obj19;
                function16 = function18;
                str = str3;
                objectRef3 = objectRef18;
                function23 = function210;
                jLongValue = ((Number) objectRef5.element).longValue();
                element = objectRef3.element;
                Intrinsics.checkNotNullExpressionValue(element, "element");
                if (jLongValue - ((Number) element).longValue() > j4) {
                    objectRef5.element = (T) Boxing.boxLong(((Number) objectRef3.element).longValue() + j4);
                    i8 = 1;
                } else {
                    i8 = 0;
                }
                syncData$requestContentByVersions$13.L$0 = function23;
                syncData$requestContentByVersions$13.L$1 = function16;
                syncData$requestContentByVersions$13.L$2 = function15;
                syncData$requestContentByVersions$13.L$3 = list2;
                syncData$requestContentByVersions$13.L$4 = objectRef3;
                syncData$requestContentByVersions$13.L$5 = objectRef5;
                syncData$requestContentByVersions$13.L$6 = intRef3;
                Ref.ObjectRef objectRef112 = objectRef5;
                syncData$requestContentByVersions$13.L$7 = SpillingKt.nullOutSpilledVariable(obj7);
                syncData$requestContentByVersions$13.L$8 = it2;
                syncData$requestContentByVersions$13.L$9 = SpillingKt.nullOutSpilledVariable(obj3);
                syncData$requestContentByVersions$13.L$10 = t2;
                syncData$requestContentByVersions$13.L$11 = t3;
                syncData$requestContentByVersions$13.J$0 = j4;
                syncData$requestContentByVersions$13.I$0 = i3;
                syncData$requestContentByVersions$13.I$1 = i7;
                syncData$requestContentByVersions$13.I$2 = i8;
                syncData$requestContentByVersions$13.label = 2;
                int i142 = i8;
                obj8 = obj6;
                if (YieldKt.yield(syncData$requestContentByVersions$13) == obj8) {
                    return obj8;
                }
                obj4 = obj8;
                j3 = j4;
                obj2 = obj7;
                objectRef4 = objectRef112;
                t = t3;
                intRef2 = intRef3;
                i4 = i7;
                i5 = i142;
                Object element22 = (T) objectRef3.element;
                Intrinsics.checkNotNullExpressionValue(element22, "element");
                i6 = i5;
                Object element32 = (T) objectRef4.element;
                Intrinsics.checkNotNullExpressionValue(element32, "element");
                ocd<DBBaseResponse<T>> ocdVarInvoke2 = function23.invoke(element22, element32);
                syncData$requestContentByVersions$13.L$0 = function23;
                syncData$requestContentByVersions$13.L$1 = function16;
                syncData$requestContentByVersions$13.L$2 = function15;
                syncData$requestContentByVersions$13.L$3 = list2;
                syncData$requestContentByVersions$13.L$4 = objectRef3;
                syncData$requestContentByVersions$13.L$5 = objectRef4;
                syncData$requestContentByVersions$13.L$6 = intRef2;
                syncData$requestContentByVersions$13.L$7 = SpillingKt.nullOutSpilledVariable(obj2);
                syncData$requestContentByVersions$13.L$8 = it2;
                syncData$requestContentByVersions$13.L$9 = SpillingKt.nullOutSpilledVariable(obj3);
                syncData$requestContentByVersions$13.L$10 = t2;
                syncData$requestContentByVersions$13.L$11 = t;
                Ref.ObjectRef objectRef142 = objectRef3;
                Function2<? super Long, ? super Long, ? extends ocd<DBBaseResponse<T>>> function272 = function23;
                long j72 = j3;
                syncData$requestContentByVersions$13.J$0 = j72;
                syncData$requestContentByVersions$13.I$0 = i3;
                syncData$requestContentByVersions$13.I$1 = i4;
                Ref.ObjectRef objectRef152 = objectRef4;
                syncData$requestContentByVersions$13.I$2 = i6;
                syncData$requestContentByVersions$13.label = 3;
                objC = qeh.c(ocdVarInvoke2, syncData$requestContentByVersions$13);
                obj5 = obj4;
                if (objC != obj5) {
                    return obj5;
                }
                objectRef18 = objectRef142;
                j9 = j72;
                obj19 = obj5;
                obj21 = objC;
                i20 = i4;
                objectRef19 = objectRef152;
                obj20 = obj2;
                function116 = function15;
                syncData$requestContentByVersions$14 = syncData$requestContentByVersions$13;
                function115 = function16;
                list8 = list2;
                function29 = function272;
                obj17 = obj3;
                Intrinsics.checkNotNullExpressionValue(obj21, "awaitOnce(...)");
                DBBaseResponse dBBaseResponse2 = (DBBaseResponse) obj21;
                Function2<? super Long, ? super Long, ? extends ocd<DBBaseResponse<T>>> function2102 = function29;
                List list92 = list8;
                String str32 = str;
                wm4.c(str32, m() + " startTime:" + objectRef18.element + ", endTime:" + objectRef19.element);
                if (dBBaseResponse2.getErrorCode() == 0) {
                }
                syncData = this;
                function18 = function115;
                objectRef18.element = objectRef19.element;
                objectRef19.element = t2;
            }
            List list10 = list92;
            syncData$requestContentByVersions$12 = syncData$requestContentByVersions$14;
            i2 = i3;
            it = it2;
            j2 = j9;
            obj9 = obj20;
            objectRef = objectRef18;
            Ref.ObjectRef objectRef20 = objectRef19;
            function22 = function2102;
            SyncData<T> syncData3 = syncData;
            list = list10;
            syncData2 = syncData3;
            function13 = function116;
            obj = obj9;
            intRef = intRef2;
            str2 = str32;
            objectRef2 = objectRef20;
            coroutine_suspended = obj19;
            function14 = function18;
            if (it.hasNext()) {
                Object next = it.next();
                Long l4 = (Long) next;
                syncData$requestContentByVersions$12.L$0 = function22;
                syncData$requestContentByVersions$12.L$1 = function14;
                syncData$requestContentByVersions$12.L$2 = function13;
                syncData$requestContentByVersions$12.L$3 = list;
                syncData$requestContentByVersions$12.L$4 = objectRef;
                syncData$requestContentByVersions$12.L$5 = objectRef2;
                syncData$requestContentByVersions$12.L$6 = intRef;
                function24 = function22;
                syncData$requestContentByVersions$12.L$7 = SpillingKt.nullOutSpilledVariable(obj);
                syncData$requestContentByVersions$12.L$8 = it;
                syncData$requestContentByVersions$12.L$9 = SpillingKt.nullOutSpilledVariable(next);
                syncData$requestContentByVersions$12.L$10 = l4;
                syncData$requestContentByVersions$12.L$11 = null;
                syncData$requestContentByVersions$12.J$0 = j2;
                syncData$requestContentByVersions$12.I$0 = i2;
                syncData$requestContentByVersions$12.I$1 = 0;
                syncData$requestContentByVersions$12.label = 1;
                if (YieldKt.yield(syncData$requestContentByVersions$12) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                function17 = function14;
                list3 = list;
                objectRef6 = objectRef;
                obj11 = (T) l4;
                it2 = it;
                objectRef5 = objectRef2;
                obj10 = next;
                intRef2 = intRef;
                obj9 = obj;
                i9 = 0;
                if (Intrinsics.areEqual(obj11, CollectionsKt.last(list3))) {
                    long jLongValue4 = ((Long) obj11).longValue();
                    T element5 = objectRef6.element;
                    Intrinsics.checkNotNullExpressionValue(element5, "element");
                    if (jLongValue4 - ((Number) element5).longValue() < j2) {
                        objectRef5.element = (T) obj11;
                        syncData = this;
                        function18 = function17;
                        obj19 = coroutine_suspended;
                        str32 = str2;
                        it = it2;
                        objectRef20 = objectRef5;
                        objectRef = objectRef6;
                        function116 = function13;
                        function22 = function24;
                        list10 = list3;
                        SyncData<T> syncData32 = syncData;
                        list = list10;
                        syncData2 = syncData32;
                        function13 = function116;
                        obj = obj9;
                        intRef = intRef2;
                        str2 = str32;
                        objectRef2 = objectRef20;
                        coroutine_suspended = obj19;
                        function14 = function18;
                        if (it.hasNext()) {
                            SyncData<T> syncData4 = syncData2;
                            n2m.b(syncData4.m(), syncData4.mVersions, syncData4.b);
                            wm4.c(str2, syncData4.m() + " request content finish");
                            return Unit.INSTANCE;
                        }
                    }
                } else {
                    objectRef5.element = (T) Boxing.boxLong(((Long) obj11).longValue() + 1);
                }
                Function1<? super T, ? extends List<Long>> function1102 = function13;
                if (Intrinsics.areEqual(objectRef6.element, objectRef5.element) && ((Number) objectRef6.element).longValue() < ((Long) obj11).longValue()) {
                    objectRef5.element = (T) obj11;
                }
                i7 = i9;
                list2 = list3;
                obj6 = coroutine_suspended;
                obj3 = obj10;
                function15 = function1102;
                function23 = function24;
                str = str2;
                obj7 = obj9;
                intRef3 = intRef2;
                j4 = j2;
                t2 = obj11;
                i3 = i2;
                function16 = function17;
                syncData$requestContentByVersions$13 = syncData$requestContentByVersions$12;
                t3 = (Long) objectRef5.element;
                objectRef3 = objectRef6;
                jLongValue = ((Number) objectRef5.element).longValue();
                element = objectRef3.element;
                Intrinsics.checkNotNullExpressionValue(element, "element");
                if (jLongValue - ((Number) element).longValue() > j4) {
                }
                syncData$requestContentByVersions$13.L$0 = function23;
                syncData$requestContentByVersions$13.L$1 = function16;
                syncData$requestContentByVersions$13.L$2 = function15;
                syncData$requestContentByVersions$13.L$3 = list2;
                syncData$requestContentByVersions$13.L$4 = objectRef3;
                syncData$requestContentByVersions$13.L$5 = objectRef5;
                syncData$requestContentByVersions$13.L$6 = intRef3;
                Ref.ObjectRef objectRef1122 = objectRef5;
                syncData$requestContentByVersions$13.L$7 = SpillingKt.nullOutSpilledVariable(obj7);
                syncData$requestContentByVersions$13.L$8 = it2;
                syncData$requestContentByVersions$13.L$9 = SpillingKt.nullOutSpilledVariable(obj3);
                syncData$requestContentByVersions$13.L$10 = t2;
                syncData$requestContentByVersions$13.L$11 = t3;
                syncData$requestContentByVersions$13.J$0 = j4;
                syncData$requestContentByVersions$13.I$0 = i3;
                syncData$requestContentByVersions$13.I$1 = i7;
                syncData$requestContentByVersions$13.I$2 = i8;
                syncData$requestContentByVersions$13.label = 2;
                int i1422 = i8;
                obj8 = obj6;
                if (YieldKt.yield(syncData$requestContentByVersions$13) == obj8) {
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0073 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r14v4, types: [java.util.List] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x0074 -> B:19:0x0078). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object P(long j2, Function1<? super PullHealthDataVersionParamsNew, ? extends ocd<DBBaseResponse<VersionListRspBodyNewModify>>> function1, Continuation<? super List<Long>> continuation) {
        SyncData$requestVersions$1 syncData$requestVersions$1;
        long[] jArr;
        PullHealthDataVersionParamsNew pullHealthDataVersionParamsNew;
        ArrayList arrayList;
        int i2;
        Object objC;
        if (continuation instanceof SyncData$requestVersions$1) {
            syncData$requestVersions$1 = (SyncData$requestVersions$1) continuation;
            int i3 = syncData$requestVersions$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                syncData$requestVersions$1.label = i3 - Integer.MIN_VALUE;
            } else {
                syncData$requestVersions$1 = new SyncData$requestVersions$1(this, continuation);
            }
        }
        Object obj = syncData$requestVersions$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i4 = syncData$requestVersions$1.label;
        if (i4 != 0) {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j2 = syncData$requestVersions$1.J$0;
            ?? r14 = (List) syncData$requestVersions$1.L$3;
            pullHealthDataVersionParamsNew = (PullHealthDataVersionParamsNew) syncData$requestVersions$1.L$2;
            long[] jArr2 = (long[]) syncData$requestVersions$1.L$1;
            Function1<? super PullHealthDataVersionParamsNew, ? extends ocd<DBBaseResponse<VersionListRspBodyNewModify>>> function12 = (Function1) syncData$requestVersions$1.L$0;
            ResultKt.throwOnFailure(obj);
            ArrayList arrayList2 = r14;
            function1 = function12;
            Intrinsics.checkNotNullExpressionValue(obj, "awaitOnce(...)");
            DBBaseResponse dBBaseResponse = (DBBaseResponse) obj;
            if (dBBaseResponse.getBody() != null && !l80.b(((VersionListRspBodyNewModify) dBBaseResponse.getBody()).getModifiedTimestampList())) {
                int hasMore = ((VersionListRspBodyNewModify) dBBaseResponse.getBody()).getHasMore();
                List<Long> modifiedTimestampList = ((VersionListRspBodyNewModify) dBBaseResponse.getBody()).getModifiedTimestampList();
                Intrinsics.checkNotNullExpressionValue(modifiedTimestampList, "getModifiedTimestampList(...)");
                Object objMaxOrNull = CollectionsKt.maxOrNull((Iterable<? extends Object>) modifiedTimestampList);
                Intrinsics.checkNotNull(objMaxOrNull);
                jArr2[0] = ((Number) objMaxOrNull).longValue();
                arrayList2.addAll(modifiedTimestampList);
                if (hasMore == 1) {
                    pullHealthDataVersionParamsNew.setModifiedTimestamp(jArr2[0]);
                }
                if (hasMore == 1) {
                    jArr = jArr2;
                    arrayList = arrayList2;
                    i2 = hasMore;
                    ocd<DBBaseResponse<VersionListRspBodyNewModify>> ocdVarInvoke = function1.invoke(pullHealthDataVersionParamsNew);
                    syncData$requestVersions$1.L$0 = function1;
                    syncData$requestVersions$1.L$1 = jArr;
                    syncData$requestVersions$1.L$2 = pullHealthDataVersionParamsNew;
                    syncData$requestVersions$1.L$3 = arrayList;
                    syncData$requestVersions$1.J$0 = j2;
                    syncData$requestVersions$1.I$0 = i2;
                    syncData$requestVersions$1.label = 1;
                    objC = qeh.c(ocdVarInvoke, syncData$requestVersions$1);
                    if (objC != coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    ArrayList arrayList3 = arrayList;
                    jArr2 = jArr;
                    obj = objC;
                    arrayList2 = arrayList3;
                    Intrinsics.checkNotNullExpressionValue(obj, "awaitOnce(...)");
                    DBBaseResponse dBBaseResponse2 = (DBBaseResponse) obj;
                    if (dBBaseResponse2.getBody() != null) {
                        int hasMore2 = ((VersionListRspBodyNewModify) dBBaseResponse2.getBody()).getHasMore();
                        List<Long> modifiedTimestampList2 = ((VersionListRspBodyNewModify) dBBaseResponse2.getBody()).getModifiedTimestampList();
                        Intrinsics.checkNotNullExpressionValue(modifiedTimestampList2, "getModifiedTimestampList(...)");
                        Object objMaxOrNull2 = CollectionsKt.maxOrNull((Iterable<? extends Object>) modifiedTimestampList2);
                        Intrinsics.checkNotNull(objMaxOrNull2);
                        jArr2[0] = ((Number) objMaxOrNull2).longValue();
                        arrayList2.addAll(modifiedTimestampList2);
                        if (hasMore2 == 1) {
                        }
                        if (hasMore2 == 1) {
                        }
                    }
                }
            }
            wm4.c("SyncBaseStat", "type " + m() + ": modifiedTimeVersions " + arrayList2);
            return arrayList2;
        }
        ResultKt.throwOnFailure(obj);
        jArr = new long[]{j2};
        pullHealthDataVersionParamsNew = new PullHealthDataVersionParamsNew(j2, 0);
        arrayList = new ArrayList();
        i2 = 0;
        ocd<DBBaseResponse<VersionListRspBodyNewModify>> ocdVarInvoke2 = function1.invoke(pullHealthDataVersionParamsNew);
        syncData$requestVersions$1.L$0 = function1;
        syncData$requestVersions$1.L$1 = jArr;
        syncData$requestVersions$1.L$2 = pullHealthDataVersionParamsNew;
        syncData$requestVersions$1.L$3 = arrayList;
        syncData$requestVersions$1.J$0 = j2;
        syncData$requestVersions$1.I$0 = i2;
        syncData$requestVersions$1.label = 1;
        objC = qeh.c(ocdVarInvoke2, syncData$requestVersions$1);
        if (objC != coroutine_suspended) {
        }
    }

    public final void Q(List<Long> modifiedTimeVersions, boolean supportLazyLoad, SyncData<T> syncData) {
        if (l80.b(modifiedTimeVersions)) {
            return;
        }
        wm4.c("SyncBaseStat", "saveVersions mVersions:" + this.mVersions);
        l(modifiedTimeVersions, this.mVersions);
        if (supportLazyLoad) {
            this.c.e(this.mVersions, syncData, this.b);
        } else {
            n2m.b(m(), this.mVersions, this.b);
        }
    }

    public final void R(boolean z) {
        this.supportVersions = z;
    }
}
