package com.heytap.health.settings.watch.sporthealthsettings.utils.research;

import android.text.TextUtils;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.google.protobuf.InvalidProtocolBufferException;
import com.heytap.databaseengineservice.db.table.DBAssessmentRecord;
import com.heytap.health.base.text.GsonUtil;
import com.heytap.health.protocol.fitness.FitnessProto$JoinProjectItem;
import com.heytap.health.protocol.fitness.FitnessProto$JoinProjectStateReply;
import com.heytap.health.protocol.fitness.FitnessProto$JoinProjectStateRequest;
import com.heytap.health.settings.watch.sporthealthsettings.utils.research.ResearchProjectUtils;
import com.oplus.aiunit.vision.bm;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.hnh;
import com.oplus.aiunit.vision.jz0;
import com.oplus.aiunit.vision.kjc;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.ur5;
import com.oplus.aiunit.vision.uv5;
import com.oplus.aiunit.vision.zpl;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00022\u00020\u0001:\u0001\u0003¨\u0006\u0004"}, d2 = {"Lcom/heytap/health/settings/watch/sporthealthsettings/utils/research/ResearchProjectUtils;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Companion", "device_settings_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class ResearchProjectUtils {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final String b = "ResearchProjectUtils";

    @Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u000e\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\n\u001a\u00020\tH\u0086@¢\u0006\u0004\b\u000e\u0010\u000fJ)\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0013\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u000bH\u0086@¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\u0018\u0010\bJ\u0017\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\u0019\u0010\bJ\u001d\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b2\u0006\u0010\u0012\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\u001f\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u001aH\u0003¢\u0006\u0004\b\u001f\u0010 J\u001d\u0010\"\u001a\u0004\u0018\u00010\u001a2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u0006H\u0003¢\u0006\u0004\b$\u0010\u0003J\u0012\u0010%\u001a\u0004\u0018\u00010\u001aH\u0082@¢\u0006\u0004\b%\u0010\u0017J\u001f\u0010(\u001a\u00020\u00062\u0006\u0010&\u001a\u00020\u001a2\u0006\u0010'\u001a\u00020\u000bH\u0003¢\u0006\u0004\b(\u0010)J\u0018\u0010*\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u001bH\u0082@¢\u0006\u0004\b*\u0010\u0017J+\u0010.\u001a\b\u0012\u0004\u0012\u00020+0\u001b2\f\u0010,\u001a\b\u0012\u0004\u0012\u00020+0\u001b2\u0006\u0010-\u001a\u00020+H\u0002¢\u0006\u0004\b.\u0010/J\u001f\u00102\u001a\u00020\u001a2\u0006\u00100\u001a\u00020\u001a2\u0006\u00101\u001a\u00020\u001aH\u0002¢\u0006\u0004\b2\u00103J+\u00106\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0011052\u0006\u00100\u001a\u00020\u001a2\u0006\u00104\u001a\u00020\u001cH\u0002¢\u0006\u0004\b6\u00107J\u001f\u00109\u001a\u00020\u00062\u000e\u00108\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u001bH\u0002¢\u0006\u0004\b9\u0010:R\u001a\u0010;\u001a\u00020\t8\u0006X\u0086D¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>R$\u0010C\u001a\u00020\u00042\u0006\u0010?\u001a\u00020\u00048B@BX\u0082\u000e¢\u0006\f\u001a\u0004\b@\u0010A\"\u0004\bB\u0010\bR\u0014\u0010D\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\bD\u0010<¨\u0006E"}, d2 = {"Lcom/heytap/health/settings/watch/sporthealthsettings/utils/research/ResearchProjectUtils$Companion;", "", "<init>", "()V", "", "delayTimeMillis", "", "I", "(J)V", "", "code", "", "t", "(Ljava/lang/String;)Ljava/lang/Boolean;", TtmlNode.TAG_P, "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "projectCode", "", "state", "updateTime", "C", "(Ljava/lang/String;IJ)V", "r", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "y", "z", "Lcom/heytap/health/settings/watch/sporthealthsettings/utils/research/SyncProjectBean;", "", "Lcom/heytap/health/protocol/fitness/FitnessProto$JoinProjectItem;", "o", "(Lcom/heytap/health/settings/watch/sporthealthsettings/utils/research/SyncProjectBean;)Ljava/util/List;", "G", "(Lcom/heytap/health/settings/watch/sporthealthsettings/utils/research/SyncProjectBean;)V", "ssoid", "u", "(Ljava/lang/String;)Lcom/heytap/health/settings/watch/sporthealthsettings/utils/research/SyncProjectBean;", CmcdData.STREAM_TYPE_LIVE, "q", "projectState", "needLimit", "B", "(Lcom/heytap/health/settings/watch/sporthealthsettings/utils/research/SyncProjectBean;Z)V", CmcdData.STREAMING_FORMAT_SS, "Lcom/heytap/health/settings/watch/sporthealthsettings/utils/research/SyncProjectResponseItem;", "list", "item", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "(Ljava/util/List;Lcom/heytap/health/settings/watch/sporthealthsettings/utils/research/SyncProjectResponseItem;)Ljava/util/List;", "data1", "data2", "n", "(Lcom/heytap/health/settings/watch/sporthealthsettings/utils/research/SyncProjectBean;Lcom/heytap/health/settings/watch/sporthealthsettings/utils/research/SyncProjectBean;)Lcom/heytap/health/settings/watch/sporthealthsettings/utils/research/SyncProjectBean;", "deviceData", "Lkotlin/Pair;", CmcdData.OBJECT_TYPE_MANIFEST, "(Lcom/heytap/health/settings/watch/sporthealthsettings/utils/research/SyncProjectBean;Lcom/heytap/health/protocol/fitness/FitnessProto$JoinProjectItem;)Lkotlin/Pair;", "data", "D", "(Ljava/util/List;)V", "TAG", "Ljava/lang/String;", "x", "()Ljava/lang/String;", "value", "w", "()J", "H", "saveProjectStateToCloudTime", "JOIN_PROJECT_SETTING_KEY", "device_settings_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nResearchProjectUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ResearchProjectUtils.kt\ncom/heytap/health/settings/watch/sporthealthsettings/utils/research/ResearchProjectUtils$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,561:1\n295#2,2:562\n295#2,2:564\n1869#2,2:577\n1869#2,2:591\n295#2,2:593\n295#2,2:595\n295#2,2:597\n295#2,2:599\n1869#2,2:601\n351#3,11:566\n351#3,11:580\n1#4:579\n*S KotlinDebug\n*F\n+ 1 ResearchProjectUtils.kt\ncom/heytap/health/settings/watch/sporthealthsettings/utils/research/ResearchProjectUtils$Companion\n*L\n210#1:562,2\n223#1:564,2\n301#1:577,2\n466#1:591,2\n479#1:593,2\n480#1:595,2\n492#1:597,2\n493#1:599,2\n514#1:601,2\n266#1:566,11\n430#1:580,11\n*E\n"})
    public static final class Companion {

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nResearchProjectUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ResearchProjectUtils.kt\ncom/heytap/health/settings/watch/sporthealthsettings/utils/research/ResearchProjectUtils$Companion$getDeviceDisablePwv$2$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,561:1\n295#2,2:562\n*S KotlinDebug\n*F\n+ 1 ResearchProjectUtils.kt\ncom/heytap/health/settings/watch/sporthealthsettings/utils/research/ResearchProjectUtils$Companion$getDeviceDisablePwv$2$1\n*L\n279#1:562,2\n*E\n"})
        public static final class a implements kjc {
            public final /* synthetic */ boolean a;
            public final /* synthetic */ CancellableContinuation<Boolean> b;

            /* JADX WARN: Multi-variable type inference failed */
            public a(boolean z, CancellableContinuation<? super Boolean> cancellableContinuation) {
                this.a = z;
                this.b = cancellableContinuation;
            }

            @Override // com.oplus.aiunit.vision.kjc
            public final void a(kjc.a result) {
                Object next;
                boolean zBooleanValue;
                String extra;
                Intrinsics.checkNotNullParameter(result, "result");
                if (!result.d()) {
                    if (result.e()) {
                        f2b.o(ResearchProjectUtils.INSTANCE.x(), "get device JoinProjectState result type Time out");
                    } else {
                        f2b.o(ResearchProjectUtils.INSTANCE.x(), "get device JoinProjectState result type BT error");
                    }
                    CancellableContinuation<Boolean> cancellableContinuation = this.b;
                    Result.Companion companion = Result.INSTANCE;
                    cancellableContinuation.resumeWith(Result.m4889constructorimpl(Boolean.valueOf(this.a)));
                    return;
                }
                try {
                    FitnessProto$JoinProjectStateReply from = FitnessProto$JoinProjectStateReply.parseFrom(result.c().getData());
                    f2b.o(ResearchProjectUtils.INSTANCE.x(), "get device JoinProjectState result : " + from + "; listSize=" + from.getItemsCount());
                    List<FitnessProto$JoinProjectItem> itemsList = from.getItemsList();
                    Intrinsics.checkNotNullExpressionValue(itemsList, "getItemsList(...)");
                    Iterator<T> it = itemsList.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        } else {
                            next = it.next();
                            if (Intrinsics.areEqual(((FitnessProto$JoinProjectItem) next).getProjectCode(), DBAssessmentRecord.PWV)) {
                                break;
                            }
                        }
                    }
                    FitnessProto$JoinProjectItem fitnessProto$JoinProjectItem = (FitnessProto$JoinProjectItem) next;
                    if (fitnessProto$JoinProjectItem == null || (extra = fitnessProto$JoinProjectItem.getExtra()) == null) {
                        zBooleanValue = this.a;
                    } else {
                        zBooleanValue = this.a;
                        Map mapF = GsonUtil.f(extra);
                        Object obj = mapF != null ? mapF.get("disablePwv") : null;
                        Boolean bool = obj instanceof Boolean ? (Boolean) obj : null;
                        if (bool != null) {
                            zBooleanValue = bool.booleanValue();
                        }
                    }
                    CancellableContinuation<Boolean> cancellableContinuation2 = this.b;
                    Result.Companion companion2 = Result.INSTANCE;
                    cancellableContinuation2.resumeWith(Result.m4889constructorimpl(Boolean.valueOf(zBooleanValue)));
                } catch (InvalidProtocolBufferException e) {
                    f2b.o(ResearchProjectUtils.INSTANCE.x(), "get Parse JoinProjectState response msg fail=" + e);
                    CancellableContinuation<Boolean> cancellableContinuation3 = this.b;
                    Result.Companion companion3 = Result.INSTANCE;
                    cancellableContinuation3.resumeWith(Result.m4889constructorimpl(Boolean.valueOf(this.a)));
                }
            }
        }

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class b implements kjc {
            public final /* synthetic */ CancellableContinuation<List<FitnessProto$JoinProjectItem>> a;

            /* JADX WARN: Multi-variable type inference failed */
            public b(CancellableContinuation<? super List<FitnessProto$JoinProjectItem>> cancellableContinuation) {
                this.a = cancellableContinuation;
            }

            @Override // com.oplus.aiunit.vision.kjc
            public final void a(kjc.a result) {
                Intrinsics.checkNotNullParameter(result, "result");
                if (!result.d()) {
                    if (result.e()) {
                        f2b.o(ResearchProjectUtils.INSTANCE.x(), "get device JoinProjectState result type Time out");
                    } else {
                        f2b.o(ResearchProjectUtils.INSTANCE.x(), "get device JoinProjectState result type BT error");
                    }
                    this.a.resumeWith(Result.m4889constructorimpl(null));
                    return;
                }
                try {
                    FitnessProto$JoinProjectStateReply from = FitnessProto$JoinProjectStateReply.parseFrom(result.c().getData());
                    f2b.o(ResearchProjectUtils.INSTANCE.x(), "get device JoinProjectState result : " + from + "; listSize=" + from.getItemsCount());
                    CancellableContinuation<List<FitnessProto$JoinProjectItem>> cancellableContinuation = this.a;
                    Result.Companion companion = Result.INSTANCE;
                    cancellableContinuation.resumeWith(Result.m4889constructorimpl(from.getItemsList()));
                } catch (InvalidProtocolBufferException e) {
                    f2b.o(ResearchProjectUtils.INSTANCE.x(), "get Parse JoinProjectState response msg fail=" + e);
                    this.a.resumeWith(Result.m4889constructorimpl(null));
                }
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ void E(Companion companion, String str, int i, long j, int i2, Object obj) {
            if ((i2 & 4) != 0) {
                j = System.currentTimeMillis();
            }
            companion.C(str, i, j);
        }

        public static final void F(kjc.a result) {
            Intrinsics.checkNotNullParameter(result, "result");
            if (!result.d()) {
                if (result.e()) {
                    f2b.o(ResearchProjectUtils.INSTANCE.x(), "set device JoinProjectState result type Time out");
                    return;
                } else {
                    f2b.o(ResearchProjectUtils.INSTANCE.x(), "set device JoinProjectState result type BT error");
                    return;
                }
            }
            try {
                FitnessProto$JoinProjectStateReply from = FitnessProto$JoinProjectStateReply.parseFrom(result.c().getData());
                f2b.o(ResearchProjectUtils.INSTANCE.x(), "set device JoinProjectState result : " + from);
            } catch (InvalidProtocolBufferException e) {
                f2b.o(ResearchProjectUtils.INSTANCE.x(), "set Parse JoinProjectState response msg fail=" + e);
            }
        }

        public static final boolean J(uv5 applyInfo) {
            Intrinsics.checkNotNullParameter(applyInfo, "$this$applyInfo");
            return applyInfo.e8() || applyInfo.p8();
        }

        public static /* synthetic */ SyncProjectBean v(Companion companion, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = null;
            }
            return companion.u(str);
        }

        public final List<SyncProjectResponseItem> A(List<SyncProjectResponseItem> list, SyncProjectResponseItem item) {
            if (TextUtils.isEmpty(item.getProjectCode())) {
                return list;
            }
            if (list.isEmpty()) {
                return CollectionsKt.listOf(item);
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (SyncProjectResponseItem syncProjectResponseItem : list) {
                if (!TextUtils.isEmpty(syncProjectResponseItem.getProjectCode())) {
                    String projectCode = syncProjectResponseItem.getProjectCode();
                    Intrinsics.checkNotNull(projectCode);
                    linkedHashMap.put(projectCode, syncProjectResponseItem);
                }
            }
            String projectCode2 = item.getProjectCode();
            Intrinsics.checkNotNull(projectCode2);
            linkedHashMap.put(projectCode2, item);
            Collection collectionValues = linkedHashMap.values();
            Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
            return CollectionsKt.toList(collectionValues);
        }

        @JvmStatic
        public final void B(SyncProjectBean projectState, boolean needLimit) {
            if (!bm.a().isLogin()) {
                f2b.o(x(), "saveAccountResearchProjectStateToCloud() no login return");
                return;
            }
            boolean z = w() == 0 || System.currentTimeMillis() - w() > 259200000;
            if (!needLimit || z) {
                BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getIO()), null, null, new ResearchProjectUtils$Companion$saveAccountResearchProjectStateToCloud$1(projectState, null), 3, null);
            } else {
                f2b.o(x(), "saveAccountResearchProjectStateToCloud() no need to sync to cloud, return");
            }
        }

        @JvmStatic
        public final void C(@NotNull String projectCode, int state, long updateTime) {
            List<SyncProjectResponseItem> listEmptyList;
            Intrinsics.checkNotNullParameter(projectCode, "projectCode");
            if (state == -1) {
                f2b.c(x(), "setJoinProjectStateAndSync() state = -1 return");
                return;
            }
            SyncProjectResponseItem syncProjectResponseItem = new SyncProjectResponseItem(Long.valueOf(updateTime), projectCode, Integer.valueOf(state), Long.valueOf(updateTime));
            D(o(new SyncProjectBean(CollectionsKt.listOf(syncProjectResponseItem))));
            SyncProjectBean syncProjectBeanV = v(this, null, 1, null);
            if (syncProjectBeanV == null || (listEmptyList = syncProjectBeanV.getData()) == null) {
                listEmptyList = CollectionsKt.emptyList();
            }
            SyncProjectBean syncProjectBean = new SyncProjectBean(A(listEmptyList, syncProjectResponseItem));
            G(syncProjectBean);
            B(syncProjectBean, false);
        }

        public final void D(List<FitnessProto$JoinProjectItem> data) {
            if (data == null || !data.isEmpty()) {
                FitnessProto$JoinProjectStateRequest.Builder type = FitnessProto$JoinProjectStateRequest.newBuilder().setType(2);
                if (data != null) {
                    Iterator<T> it = data.iterator();
                    while (it.hasNext()) {
                        type.addItems((FitnessProto$JoinProjectItem) it.next());
                    }
                }
                jz0.n().B(new MessageEvent(5, 162, type.build().toByteArray()), new kjc() { // from class: com.oplus.aiunit.vision.zzg
                    @Override // com.oplus.aiunit.vision.kjc
                    public final void a(kjc.a aVar) {
                        ResearchProjectUtils.Companion.F(aVar);
                    }
                });
            }
        }

        @JvmStatic
        public final void G(SyncProjectBean state) {
            f2b.c(x(), "setResearchProjectStateSp() value=" + state);
            hnh.m("research_project_state").B(zpl.d(bm.a().getSsoid() + "AccountProjectState"), GsonUtil.e(state));
        }

        public final void H(long j) {
            hnh.m("research_project_state").A(bm.a().getSsoid() + "SP_SAVE_TO_CLOUD", j);
        }

        @JvmStatic
        public final void I(long delayTimeMillis) {
            if (!jz0.n().t()) {
                f2b.g(x(), "syncDeviceJoinProjectState() fail bt no connect");
            } else if (((Boolean) ur5.d(lo4.managerApi.getCurrActiveMac()).a(new Function1() { // from class: com.oplus.aiunit.vision.a0h
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(ResearchProjectUtils.Companion.J((uv5) obj));
                }
            })).booleanValue()) {
                z(delayTimeMillis);
            } else {
                y(delayTimeMillis);
            }
        }

        @JvmStatic
        public final void l() {
            SyncProjectBean syncProjectBeanU;
            f2b.c(x(), "checkProjectStateNoLoginToLoginSp()");
            if (bm.a().isLogin() && v(this, null, 1, null) == null && (syncProjectBeanU = u("13579000")) != null) {
                f2b.c(x(), "checkProjectStateNoLoginToLoginSp() noLoginStateSP not null, used to current account");
                G(syncProjectBeanU);
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:18:0x0039  */
        /* JADX WARN: Removed duplicated region for block: B:34:0x0071  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Pair<Long, Integer> m(SyncProjectBean data1, FitnessProto$JoinProjectItem deviceData) {
            int iIntValue;
            long jLongValue;
            List<SyncProjectResponseItem> data;
            Long updateTime;
            List<SyncProjectResponseItem> data2;
            Object next;
            Integer state;
            Object obj = null;
            if (data1 == null || (data2 = data1.getData()) == null) {
                iIntValue = -1;
            } else {
                Iterator<T> it = data2.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    if (Intrinsics.areEqual(((SyncProjectResponseItem) next).getProjectCode(), DBAssessmentRecord.PWV)) {
                        break;
                    }
                }
                SyncProjectResponseItem syncProjectResponseItem = (SyncProjectResponseItem) next;
                if (syncProjectResponseItem != null && (state = syncProjectResponseItem.getState()) != null) {
                    iIntValue = state.intValue();
                }
            }
            if (data1 == null || (data = data1.getData()) == null) {
                jLongValue = 0;
            } else {
                Iterator<T> it2 = data.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    Object next2 = it2.next();
                    if (Intrinsics.areEqual(((SyncProjectResponseItem) next2).getProjectCode(), DBAssessmentRecord.PWV)) {
                        obj = next2;
                        break;
                    }
                }
                SyncProjectResponseItem syncProjectResponseItem2 = (SyncProjectResponseItem) obj;
                if (syncProjectResponseItem2 != null && (updateTime = syncProjectResponseItem2.getUpdateTime()) != null) {
                    jLongValue = updateTime.longValue();
                }
            }
            int state2 = deviceData.getState();
            long modifierTime = deviceData.getModifierTime();
            if (modifierTime != 0 && jLongValue <= modifierTime) {
                return TuplesKt.to(Long.valueOf(modifierTime), Integer.valueOf(state2));
            }
            return TuplesKt.to(Long.valueOf(jLongValue), Integer.valueOf(iIntValue));
        }

        /* JADX WARN: Removed duplicated region for block: B:18:0x003b  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final SyncProjectBean n(SyncProjectBean data1, SyncProjectBean data2) {
            long jLongValue;
            List<SyncProjectResponseItem> data;
            Long updateTime;
            List<SyncProjectResponseItem> data3;
            Object next;
            Long updateTime2;
            long jLongValue2 = 0;
            Object obj = null;
            if (data1 == null || (data3 = data1.getData()) == null) {
                jLongValue = 0;
            } else {
                Iterator<T> it = data3.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    if (Intrinsics.areEqual(((SyncProjectResponseItem) next).getProjectCode(), DBAssessmentRecord.PWV)) {
                        break;
                    }
                }
                SyncProjectResponseItem syncProjectResponseItem = (SyncProjectResponseItem) next;
                if (syncProjectResponseItem != null && (updateTime2 = syncProjectResponseItem.getUpdateTime()) != null) {
                    jLongValue = updateTime2.longValue();
                }
            }
            if (data2 != null && (data = data2.getData()) != null) {
                Iterator<T> it2 = data.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    Object next2 = it2.next();
                    if (Intrinsics.areEqual(((SyncProjectResponseItem) next2).getProjectCode(), DBAssessmentRecord.PWV)) {
                        obj = next2;
                        break;
                    }
                }
                SyncProjectResponseItem syncProjectResponseItem2 = (SyncProjectResponseItem) obj;
                if (syncProjectResponseItem2 != null && (updateTime = syncProjectResponseItem2.getUpdateTime()) != null) {
                    jLongValue2 = updateTime.longValue();
                }
            }
            return jLongValue > jLongValue2 ? data1 : data2;
        }

        public final List<FitnessProto$JoinProjectItem> o(SyncProjectBean state) {
            ArrayList arrayList = new ArrayList();
            List<SyncProjectResponseItem> data = state.getData();
            if (data != null) {
                for (SyncProjectResponseItem syncProjectResponseItem : data) {
                    if (TextUtils.isEmpty(syncProjectResponseItem.getProjectCode()) || syncProjectResponseItem.getState() == null) {
                        f2b.g(ResearchProjectUtils.INSTANCE.x(), "convertProjectData() projectCode or state is empty");
                    } else {
                        FitnessProto$JoinProjectItem.Builder builderNewBuilder = FitnessProto$JoinProjectItem.newBuilder();
                        builderNewBuilder.setProjectCode(syncProjectResponseItem.getProjectCode());
                        Long updateTime = syncProjectResponseItem.getUpdateTime();
                        builderNewBuilder.setModifierTime(updateTime != null ? updateTime.longValue() : 0L);
                        builderNewBuilder.setState(syncProjectResponseItem.getState().intValue());
                        FitnessProto$JoinProjectItem fitnessProto$JoinProjectItemBuild = builderNewBuilder.build();
                        Intrinsics.checkNotNullExpressionValue(fitnessProto$JoinProjectItemBuild, "build(...)");
                        arrayList.add(fitnessProto$JoinProjectItemBuild);
                    }
                }
            }
            return arrayList;
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object p(@NotNull String str, @NotNull Continuation<? super Boolean> continuation) {
            ResearchProjectUtils$Companion$getAndSyncResearchProjectIsJoinFromCloud$1 researchProjectUtils$Companion$getAndSyncResearchProjectIsJoinFromCloud$1;
            Object next;
            if (continuation instanceof ResearchProjectUtils$Companion$getAndSyncResearchProjectIsJoinFromCloud$1) {
                researchProjectUtils$Companion$getAndSyncResearchProjectIsJoinFromCloud$1 = (ResearchProjectUtils$Companion$getAndSyncResearchProjectIsJoinFromCloud$1) continuation;
                int i = researchProjectUtils$Companion$getAndSyncResearchProjectIsJoinFromCloud$1.label;
                if ((i & Integer.MIN_VALUE) != 0) {
                    researchProjectUtils$Companion$getAndSyncResearchProjectIsJoinFromCloud$1.label = i - Integer.MIN_VALUE;
                } else {
                    researchProjectUtils$Companion$getAndSyncResearchProjectIsJoinFromCloud$1 = new ResearchProjectUtils$Companion$getAndSyncResearchProjectIsJoinFromCloud$1(this, continuation);
                }
            }
            Object objQ = researchProjectUtils$Companion$getAndSyncResearchProjectIsJoinFromCloud$1.result;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i2 = researchProjectUtils$Companion$getAndSyncResearchProjectIsJoinFromCloud$1.label;
            if (i2 == 0) {
                ResultKt.throwOnFailure(objQ);
                researchProjectUtils$Companion$getAndSyncResearchProjectIsJoinFromCloud$1.L$0 = str;
                researchProjectUtils$Companion$getAndSyncResearchProjectIsJoinFromCloud$1.label = 1;
                objQ = q(researchProjectUtils$Companion$getAndSyncResearchProjectIsJoinFromCloud$1);
                if (objQ == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str = (String) researchProjectUtils$Companion$getAndSyncResearchProjectIsJoinFromCloud$1.L$0;
                ResultKt.throwOnFailure(objQ);
            }
            SyncProjectBean syncProjectBean = (SyncProjectBean) objQ;
            if ((syncProjectBean != null ? syncProjectBean.getData() : null) != null) {
                f2b.c(x(), "getAndSyncResearchProjectIsJoinFromCloud() cloud data = " + syncProjectBean);
                G(syncProjectBean);
                Iterator<T> it = syncProjectBean.getData().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    if (Intrinsics.areEqual(str, ((SyncProjectResponseItem) next).getProjectCode())) {
                        break;
                    }
                }
                SyncProjectResponseItem syncProjectResponseItem = (SyncProjectResponseItem) next;
                Integer state = syncProjectResponseItem != null ? syncProjectResponseItem.getState() : null;
                if (state != null) {
                    return Boxing.boxBoolean(state.intValue() == 1);
                }
            }
            return null;
        }

        public final Object q(Continuation<? super SyncProjectBean> continuation) {
            return BuildersKt.withContext(Dispatchers.getIO(), new ResearchProjectUtils$Companion$getCloudProjectState$2(null), continuation);
        }

        @Nullable
        public final Object r(@NotNull Continuation<? super Boolean> continuation) {
            CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
            cancellableContinuationImpl.initCancellability();
            jz0.n().B(new MessageEvent(5, 162, FitnessProto$JoinProjectStateRequest.newBuilder().setType(1).build().toByteArray()), new a(false, cancellableContinuationImpl));
            Object result = cancellableContinuationImpl.getResult();
            if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(continuation);
            }
            return result;
        }

        public final Object s(Continuation<? super List<FitnessProto$JoinProjectItem>> continuation) {
            CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
            cancellableContinuationImpl.initCancellability();
            jz0.n().B(new MessageEvent(5, 162, FitnessProto$JoinProjectStateRequest.newBuilder().setType(1).build().toByteArray()), new b(cancellableContinuationImpl));
            Object result = cancellableContinuationImpl.getResult();
            if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(continuation);
            }
            return result;
        }

        @JvmStatic
        @Nullable
        public final Boolean t(@NotNull String code) {
            List<SyncProjectResponseItem> data;
            Integer state;
            Intrinsics.checkNotNullParameter(code, "code");
            Object obj = null;
            SyncProjectBean syncProjectBeanV = v(this, null, 1, null);
            if (syncProjectBeanV == null || (data = syncProjectBeanV.getData()) == null) {
                return null;
            }
            f2b.c(x(), "getResearchProjectIsJoinFromSp() sp data = " + data);
            Iterator<T> it = data.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (Intrinsics.areEqual(code, ((SyncProjectResponseItem) next).getProjectCode())) {
                    obj = next;
                    break;
                }
            }
            SyncProjectResponseItem syncProjectResponseItem = (SyncProjectResponseItem) obj;
            return Boolean.valueOf((syncProjectResponseItem == null || (state = syncProjectResponseItem.getState()) == null || state.intValue() != 1) ? false : true);
        }

        public final SyncProjectBean u(String ssoid) {
            if (ssoid == null) {
                ssoid = bm.a().getSsoid();
            }
            String strD = zpl.d(ssoid + "AccountProjectState");
            boolean zE = hnh.m("research_project_state").e(strD);
            String strT = zE ? hnh.m("research_project_state").t(strD) : null;
            f2b.o(x(), "getResearchProjectStateSp() hasSp=" + zE + "; result=" + strT);
            if (strT != null) {
                return (SyncProjectBean) GsonUtil.a(strT, SyncProjectBean.class);
            }
            return null;
        }

        public final long w() {
            hnh hnhVarM = hnh.m("research_project_state");
            String str = bm.a().getSsoid() + "SP_SAVE_TO_CLOUD";
            if (!hnhVarM.e(str)) {
                return 0L;
            }
            long jR = hnhVarM.r(str, 0L);
            f2b.o(x(), "saveProjectStateToCloudTime get() " + jR);
            return jR;
        }

        @NotNull
        public final String x() {
            return ResearchProjectUtils.b;
        }

        @JvmStatic
        public final void y(long delayTimeMillis) {
            l();
            if (!jz0.n().t()) {
                f2b.g(x(), "syncDeviceJoinProjectState() fail bt no connect");
                return;
            }
            if (lo4.businessApi.getVirtualAccountData(lo4.managerApi.getCurrentConnectId()) != null) {
                f2b.g(x(), "syncDeviceJoinProjectState() family device, don't sync");
            } else {
                BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getIO()), null, null, new ResearchProjectUtils$Companion$innerSyncDeviceJoinProjectState$1(delayTimeMillis, null), 3, null);
            }
        }

        @JvmStatic
        public final void z(long delayTimeMillis) {
            l();
            if (!jz0.n().t()) {
                f2b.g(x(), "syncDeviceJoinProjectStateV2() fail bt no connect");
                return;
            }
            if (lo4.businessApi.getVirtualAccountData(lo4.managerApi.getCurrentConnectId()) != null) {
                f2b.g(x(), "syncDeviceJoinProjectStateV2() family device, don't sync");
            } else {
                BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getIO()), null, null, new ResearchProjectUtils$Companion$innerSyncDeviceJoinProjectStateV2$1(delayTimeMillis, null), 3, null);
            }
        }

        public Companion() {
        }
    }

    @JvmStatic
    public static final void b(long j) {
        INSTANCE.I(j);
    }
}
