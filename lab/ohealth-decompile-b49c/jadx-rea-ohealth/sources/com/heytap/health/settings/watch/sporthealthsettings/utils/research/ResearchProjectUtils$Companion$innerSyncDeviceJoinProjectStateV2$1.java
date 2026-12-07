package com.heytap.health.settings.watch.sporthealthsettings.utils.research;

import com.heytap.databaseengineservice.db.table.DBAssessmentRecord;
import com.heytap.health.base.text.GsonUtil;
import com.heytap.health.protocol.fitness.FitnessProto$JoinProjectItem;
import com.heytap.health.settings.watch.sporthealthsettings.utils.research.ResearchProjectUtils;
import com.oplus.aiunit.vision.f2b;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.settings.watch.sporthealthsettings.utils.research.ResearchProjectUtils$Companion$innerSyncDeviceJoinProjectStateV2$1", f = "ResearchProjectUtils.kt", i = {2, 2}, l = {150, 153, 165}, m = "invokeSuspend", n = {"deviceData", "disablePwv"}, s = {"L$0", "I$0"})
@SourceDebugExtension({"SMAP\nResearchProjectUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ResearchProjectUtils.kt\ncom/heytap/health/settings/watch/sporthealthsettings/utils/research/ResearchProjectUtils$Companion$innerSyncDeviceJoinProjectStateV2$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,561:1\n295#2,2:562\n295#2,2:564\n*S KotlinDebug\n*F\n+ 1 ResearchProjectUtils.kt\ncom/heytap/health/settings/watch/sporthealthsettings/utils/research/ResearchProjectUtils$Companion$innerSyncDeviceJoinProjectStateV2$1\n*L\n153#1:562,2\n191#1:564,2\n*E\n"})
/* loaded from: classes11.dex */
public final class ResearchProjectUtils$Companion$innerSyncDeviceJoinProjectStateV2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ long $delayTimeMillis;
    int I$0;
    Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ResearchProjectUtils$Companion$innerSyncDeviceJoinProjectStateV2$1(long j, Continuation<? super ResearchProjectUtils$Companion$innerSyncDeviceJoinProjectStateV2$1> continuation) {
        super(2, continuation);
        this.$delayTimeMillis = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ResearchProjectUtils$Companion$innerSyncDeviceJoinProjectStateV2$1(this.$delayTimeMillis, continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:20:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0181  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        List list;
        FitnessProto$JoinProjectItem fitnessProto$JoinProjectItem;
        int iBooleanValue;
        FitnessProto$JoinProjectItem fitnessProto$JoinProjectItem2;
        String extra;
        Boolean bool;
        Object next;
        SyncProjectBean syncProjectBeanN;
        List<SyncProjectResponseItem> data;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        SyncProjectResponseItem syncProjectResponseItem = null;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            long j = this.$delayTimeMillis;
            this.label = 1;
            if (DelayKt.delay(j, this) != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i == 1) {
            ResultKt.throwOnFailure(obj);
        } else {
            if (i != 2) {
                if (i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fitnessProto$JoinProjectItem2 = (FitnessProto$JoinProjectItem) this.L$0;
                ResultKt.throwOnFailure(obj);
                syncProjectBeanN = (SyncProjectBean) obj;
                ResearchProjectUtils.Companion companion = ResearchProjectUtils.INSTANCE;
                SyncProjectBean syncProjectBeanV = ResearchProjectUtils.Companion.v(companion, null, 1, null);
                f2b.c(companion.x(), "syncDeviceJoinProjectStateV2() deviceData = " + fitnessProto$JoinProjectItem2 + ", cloudState = " + syncProjectBeanN + ", spState = " + syncProjectBeanV);
                f2b.o(companion.x(), "syncDeviceJoinProjectStateV2() deviceData is null = " + (fitnessProto$JoinProjectItem2 != null) + ", cloudState is null = " + (syncProjectBeanN != null) + ", spState is null = " + (syncProjectBeanV == null));
                if (syncProjectBeanN == null && syncProjectBeanV != null) {
                    syncProjectBeanN = companion.n(syncProjectBeanN, syncProjectBeanV);
                } else if (syncProjectBeanN == null) {
                    syncProjectBeanN = syncProjectBeanV;
                }
                f2b.c(companion.x(), "syncDeviceJoinProjectStateV2() compareData = " + syncProjectBeanN);
                if (fitnessProto$JoinProjectItem2 != null) {
                    if (syncProjectBeanN != null && (data = syncProjectBeanN.getData()) != null) {
                        Iterator<T> it = data.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            Object next2 = it.next();
                            if (Intrinsics.areEqual(((SyncProjectResponseItem) next2).getProjectCode(), DBAssessmentRecord.PWV)) {
                                syncProjectResponseItem = next2;
                                break;
                            }
                        }
                        syncProjectResponseItem = syncProjectResponseItem;
                    }
                    if (syncProjectResponseItem != null) {
                        ResearchProjectUtils.Companion companion2 = ResearchProjectUtils.INSTANCE;
                        Integer state = syncProjectResponseItem.getState();
                        int iIntValue = state != null ? state.intValue() : -1;
                        Long updateTime = syncProjectResponseItem.getUpdateTime();
                        companion2.C(DBAssessmentRecord.PWV, iIntValue, updateTime != null ? updateTime.longValue() : 0L);
                    } else {
                        f2b.o(ResearchProjectUtils.INSTANCE.x(), "syncDeviceJoinProjectStateV2() all data is null return");
                    }
                } else if (syncProjectBeanN != null) {
                    Pair pairM = companion.m(syncProjectBeanN, fitnessProto$JoinProjectItem2);
                    companion.C(DBAssessmentRecord.PWV, ((Number) pairM.getSecond()).intValue(), ((Number) pairM.getFirst()).longValue());
                } else {
                    companion.C(DBAssessmentRecord.PWV, fitnessProto$JoinProjectItem2.getState(), fitnessProto$JoinProjectItem2.getModifierTime());
                }
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
            list = (List) obj;
            if (list == null) {
                Iterator it2 = list.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it2.next();
                    if (Intrinsics.areEqual(((FitnessProto$JoinProjectItem) next).getProjectCode(), DBAssessmentRecord.PWV)) {
                        break;
                    }
                }
                fitnessProto$JoinProjectItem = (FitnessProto$JoinProjectItem) next;
            } else {
                fitnessProto$JoinProjectItem = null;
            }
            ResearchProjectUtils.Companion companion3 = ResearchProjectUtils.INSTANCE;
            f2b.c(companion3.x(), "syncDeviceJoinProjectStateV2() device data = " + fitnessProto$JoinProjectItem);
            if (fitnessProto$JoinProjectItem != null && (extra = fitnessProto$JoinProjectItem.getExtra()) != null) {
                Map mapF = GsonUtil.f(extra);
                Object obj2 = mapF == null ? mapF.get("disablePwv") : null;
                bool = !(obj2 instanceof Boolean) ? (Boolean) obj2 : null;
                if (bool == null) {
                    iBooleanValue = bool.booleanValue();
                }
                if (iBooleanValue == 0) {
                    f2b.o(companion3.x(), "syncDeviceJoinProjectStateV2() device disablePwv return");
                    return Unit.INSTANCE;
                }
                this.L$0 = fitnessProto$JoinProjectItem;
                this.I$0 = iBooleanValue;
                this.label = 3;
                obj = companion3.q(this);
                if (obj != coroutine_suspended) {
                    fitnessProto$JoinProjectItem2 = fitnessProto$JoinProjectItem;
                    syncProjectBeanN = (SyncProjectBean) obj;
                    ResearchProjectUtils.Companion companion4 = ResearchProjectUtils.INSTANCE;
                    SyncProjectBean syncProjectBeanV2 = ResearchProjectUtils.Companion.v(companion4, null, 1, null);
                    f2b.c(companion4.x(), "syncDeviceJoinProjectStateV2() deviceData = " + fitnessProto$JoinProjectItem2 + ", cloudState = " + syncProjectBeanN + ", spState = " + syncProjectBeanV2);
                    if (fitnessProto$JoinProjectItem2 != null) {
                    }
                    if (syncProjectBeanN != null) {
                    }
                    if (syncProjectBeanV2 == null) {
                    }
                    f2b.o(companion4.x(), "syncDeviceJoinProjectStateV2() deviceData is null = " + (fitnessProto$JoinProjectItem2 != null) + ", cloudState is null = " + (syncProjectBeanN != null) + ", spState is null = " + (syncProjectBeanV2 == null));
                    if (syncProjectBeanN == null) {
                        if (syncProjectBeanN == null) {
                        }
                    }
                    f2b.c(companion4.x(), "syncDeviceJoinProjectStateV2() compareData = " + syncProjectBeanN);
                    if (fitnessProto$JoinProjectItem2 != null) {
                    }
                    return Unit.INSTANCE;
                }
                return coroutine_suspended;
            }
            iBooleanValue = 0;
            if (iBooleanValue == 0) {
            }
        }
        ResearchProjectUtils.Companion companion5 = ResearchProjectUtils.INSTANCE;
        this.label = 2;
        obj = companion5.s(this);
        if (obj != coroutine_suspended) {
            list = (List) obj;
            if (list == null) {
            }
            ResearchProjectUtils.Companion companion32 = ResearchProjectUtils.INSTANCE;
            f2b.c(companion32.x(), "syncDeviceJoinProjectStateV2() device data = " + fitnessProto$JoinProjectItem);
            if (fitnessProto$JoinProjectItem != null) {
                Map mapF2 = GsonUtil.f(extra);
                if (mapF2 == null) {
                }
                if (!(obj2 instanceof Boolean)) {
                }
                if (bool == null) {
                }
                if (iBooleanValue == 0) {
                }
            }
            iBooleanValue = 0;
            if (iBooleanValue == 0) {
            }
        }
        return coroutine_suspended;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ResearchProjectUtils$Companion$innerSyncDeviceJoinProjectStateV2$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
