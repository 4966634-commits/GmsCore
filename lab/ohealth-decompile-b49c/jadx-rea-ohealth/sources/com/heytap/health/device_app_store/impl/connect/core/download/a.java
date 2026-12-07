package com.heytap.health.device_app_store.impl.connect.core.download;

import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.health.device_app_store.impl.connect.core.download.a;
import com.heytap.health.device_app_store.impl.connect.core.download.b;
import com.oplus.aiunit.vision.cro;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.function.BiFunction;
import java.util.function.Function;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\bÀ\u0002\u0018\u00002\u00020\u0001:\u00017B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\b¢\u0006\u0004\b\u0012\u0010\u0003J\u0013\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u0019\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ!\u0010\u001e\u001a\u00020\u00142\b\u0010\u001c\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u001d\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010 \u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b \u0010!J\u0017\u0010\"\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\"\u0010#J\u0017\u0010$\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b$\u0010#R&\u0010)\u001a\u0014\u0012\u0004\u0012\u00020\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140&0%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R \u0010+\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00140%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010(R\u001a\u0010/\u001a\b\u0012\u0004\u0012\u00020\b0,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u0018\u00102\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u001d\u00106\u001a\b\u0012\u0004\u0012\u00020\b0,8\u0006¢\u0006\f\n\u0004\b3\u0010.\u001a\u0004\b4\u00105¨\u00068"}, d2 = {"Lcom/heytap/health/device_app_store/impl/connect/core/download/a;", "", "<init>", "()V", "Lcom/heytap/health/device_app_store/impl/connect/core/download/AppInfo;", "appInfo", "Lcom/heytap/health/device_app_store/impl/connect/core/download/b;", "status", "", "g", "(Lcom/heytap/health/device_app_store/impl/connect/core/download/AppInfo;Lcom/heytap/health/device_app_store/impl/connect/core/download/b;)V", "", "packageName", "v", "(Ljava/lang/String;)V", "", "n", "()Z", "u", "", "Lcom/heytap/health/device_app_store/impl/connect/core/download/a$a;", "y", "()Ljava/util/List;", "q", "()Lcom/heytap/health/device_app_store/impl/connect/core/download/a$a;", "r", "x", "(Lcom/heytap/health/device_app_store/impl/connect/core/download/b;)Lcom/heytap/health/device_app_store/impl/connect/core/download/b;", "existing", "incoming", TtmlNode.TAG_P, "(Lcom/heytap/health/device_app_store/impl/connect/core/download/a$a;Lcom/heytap/health/device_app_store/impl/connect/core/download/a$a;)Lcom/heytap/health/device_app_store/impl/connect/core/download/a$a;", CmcdData.OBJECT_TYPE_MANIFEST, "(Ljava/lang/String;)Z", "o", "(Lcom/heytap/health/device_app_store/impl/connect/core/download/b;)Z", "w", "Ljava/util/concurrent/ConcurrentHashMap;", "Ljava/util/concurrent/ConcurrentLinkedQueue;", "b", "Ljava/util/concurrent/ConcurrentHashMap;", "progressQueues", "c", "immediateByKey", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "d", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "wakeFlow", "e", "Ljava/lang/String;", "lastProgressPackage", "f", CmcdData.STREAM_TYPE_LIVE, "()Lkotlinx/coroutines/flow/MutableSharedFlow;", "wakeSignal", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "device_app_store_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAppInstallStatusEmitter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AppInstallStatusEmitter.kt\ncom/heytap/health/device_app_store/impl/connect/core/download/AppInstallStatusEmitter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,159:1\n1761#2,3:160\n774#2:163\n865#2,2:164\n1563#2:166\n1634#2,3:167\n295#2,2:170\n536#3:172\n521#3,6:173\n*S KotlinDebug\n*F\n+ 1 AppInstallStatusEmitter.kt\ncom/heytap/health/device_app_store/impl/connect/core/download/AppInstallStatusEmitter\n*L\n67#1:160,3\n78#1:163\n78#1:164,2\n79#1:166\n79#1:167,3\n90#1:170,2\n97#1:172\n97#1:173,6\n*E\n"})
/* loaded from: classes10.dex */
public final class a {

    @NotNull
    public static final a a = new a();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final ConcurrentHashMap<String, ConcurrentLinkedQueue<StatusEvent>> progressQueues = new ConcurrentHashMap<>();

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final ConcurrentHashMap<String, StatusEvent> immediateByKey = new ConcurrentHashMap<>();

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final MutableSharedFlow<Unit> wakeFlow;

    /* renamed from: e, reason: from kotlin metadata */
    @Nullable
    public static volatile String lastProgressPackage;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final MutableSharedFlow<Unit> wakeSignal;

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/heytap/health/device_app_store/impl/connect/core/download/a$a;", "", "Lcom/heytap/health/device_app_store/impl/connect/core/download/AppInfo;", "appInfo", "Lcom/heytap/health/device_app_store/impl/connect/core/download/b;", "status", "<init>", "(Lcom/heytap/health/device_app_store/impl/connect/core/download/AppInfo;Lcom/heytap/health/device_app_store/impl/connect/core/download/b;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/heytap/health/device_app_store/impl/connect/core/download/AppInfo;", "()Lcom/heytap/health/device_app_store/impl/connect/core/download/AppInfo;", "b", "Lcom/heytap/health/device_app_store/impl/connect/core/download/b;", "()Lcom/heytap/health/device_app_store/impl/connect/core/download/b;", "device_app_store_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.device_app_store.impl.connect.core.download.a$a, reason: collision with other inner class name and from toString */
    public static final /* data */ class StatusEvent {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final AppInfo appInfo;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final b status;

        public StatusEvent(@NotNull AppInfo appInfo, @NotNull b status) {
            Intrinsics.checkNotNullParameter(appInfo, "appInfo");
            Intrinsics.checkNotNullParameter(status, "status");
            this.appInfo = appInfo;
            this.status = status;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final AppInfo getAppInfo() {
            return this.appInfo;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final b getStatus() {
            return this.status;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof StatusEvent)) {
                return false;
            }
            StatusEvent statusEvent = (StatusEvent) other;
            return Intrinsics.areEqual(this.appInfo, statusEvent.appInfo) && Intrinsics.areEqual(this.status, statusEvent.status);
        }

        public int hashCode() {
            return (this.appInfo.hashCode() * 31) + this.status.hashCode();
        }

        @NotNull
        public String toString() {
            return "StatusEvent(appInfo=" + this.appInfo + ", status=" + this.status + ")";
        }
    }

    static {
        MutableSharedFlow<Unit> mutableSharedFlowMutableSharedFlow$default = SharedFlowKt.MutableSharedFlow$default(0, 1, BufferOverflow.DROP_OLDEST, 1, null);
        wakeFlow = mutableSharedFlowMutableSharedFlow$default;
        wakeSignal = mutableSharedFlowMutableSharedFlow$default;
    }

    public static final ConcurrentLinkedQueue h(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return new ConcurrentLinkedQueue();
    }

    public static final ConcurrentLinkedQueue i(Function1 function1, Object obj) {
        return (ConcurrentLinkedQueue) function1.invoke(obj);
    }

    public static final StatusEvent j(StatusEvent statusEvent, String str, StatusEvent statusEvent2) {
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        return a.p(statusEvent2, statusEvent);
    }

    public static final StatusEvent k(Function2 function2, Object obj, Object obj2) {
        return (StatusEvent) function2.invoke(obj, obj2);
    }

    public static final ConcurrentLinkedQueue s(Function2 function2, Object obj, Object obj2) {
        return (ConcurrentLinkedQueue) function2.invoke(obj, obj2);
    }

    public static final ConcurrentLinkedQueue t(ConcurrentLinkedQueue concurrentLinkedQueue, String str, ConcurrentLinkedQueue concurrentLinkedQueue2) {
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        if (concurrentLinkedQueue2 == concurrentLinkedQueue && concurrentLinkedQueue.isEmpty()) {
            return null;
        }
        return concurrentLinkedQueue2;
    }

    public final void g(@NotNull AppInfo appInfo, @NotNull b status) {
        Intrinsics.checkNotNullParameter(appInfo, "appInfo");
        Intrinsics.checkNotNullParameter(status, "status");
        String packageName = appInfo.getPackageName();
        final StatusEvent statusEvent = new StatusEvent(appInfo, x(status));
        if (!w(statusEvent.getStatus())) {
            if (o(statusEvent.getStatus()) || (statusEvent.getStatus() instanceof b.c)) {
                progressQueues.remove(packageName);
            }
            ConcurrentHashMap<String, StatusEvent> concurrentHashMap = immediateByKey;
            final Function2 function2 = new Function2() { // from class: com.oplus.aiunit.vision.yh0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return com.heytap.health.device_app_store.impl.connect.core.download.a.j(statusEvent, (String) obj, (a.StatusEvent) obj2);
                }
            };
            concurrentHashMap.compute(packageName, new BiFunction() { // from class: com.oplus.aiunit.vision.zh0
                @Override // java.util.function.BiFunction
                public final Object apply(Object obj, Object obj2) {
                    return com.heytap.health.device_app_store.impl.connect.core.download.a.k(function2, obj, obj2);
                }
            });
        } else {
            if (m(packageName)) {
                cro.a("AppInstallStatusEmitter", "drop progress, blocking immediate pending: " + packageName);
                return;
            }
            ConcurrentHashMap<String, ConcurrentLinkedQueue<StatusEvent>> concurrentHashMap2 = progressQueues;
            final Function1 function1 = new Function1() { // from class: com.oplus.aiunit.vision.wh0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return com.heytap.health.device_app_store.impl.connect.core.download.a.h((String) obj);
                }
            };
            concurrentHashMap2.computeIfAbsent(packageName, new Function() { // from class: com.oplus.aiunit.vision.xh0
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    return com.heytap.health.device_app_store.impl.connect.core.download.a.i(function1, obj);
                }
            }).add(statusEvent);
        }
        wakeFlow.tryEmit(Unit.INSTANCE);
        cro.a("AppInstallStatusEmitter", "enqueue " + packageName + " status:" + statusEvent.getStatus());
    }

    @NotNull
    public final MutableSharedFlow<Unit> l() {
        return wakeSignal;
    }

    public final boolean m(String packageName) {
        StatusEvent statusEvent = immediateByKey.get(packageName);
        if (statusEvent == null) {
            return false;
        }
        return o(statusEvent.getStatus()) || (statusEvent.getStatus() instanceof b.c);
    }

    public final boolean n() {
        if (!immediateByKey.isEmpty()) {
            return true;
        }
        Collection<ConcurrentLinkedQueue<StatusEvent>> collectionValues = progressQueues.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        Collection<ConcurrentLinkedQueue<StatusEvent>> collection = collectionValues;
        if (collection.isEmpty()) {
            return false;
        }
        Iterator<T> it = collection.iterator();
        while (it.hasNext()) {
            ConcurrentLinkedQueue concurrentLinkedQueue = (ConcurrentLinkedQueue) it.next();
            Intrinsics.checkNotNull(concurrentLinkedQueue);
            if (!concurrentLinkedQueue.isEmpty()) {
                return true;
            }
        }
        return false;
    }

    public final boolean o(b status) {
        return (status instanceof b.DownloadFail) || (status instanceof b.InstallFail) || Intrinsics.areEqual(status, b.e.a) || Intrinsics.areEqual(status, b.g.a) || (status instanceof b.a);
    }

    public final StatusEvent p(StatusEvent existing, StatusEvent incoming) {
        if (existing == null) {
            return incoming;
        }
        o(incoming.getStatus());
        return incoming;
    }

    @Nullable
    public final StatusEvent q() {
        Object next;
        Set<Map.Entry<String, StatusEvent>> setEntrySet = immediateByKey.entrySet();
        Intrinsics.checkNotNullExpressionValue(setEntrySet, "<get-entries>(...)");
        Iterator<T> it = setEntrySet.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (!a.o(((StatusEvent) ((Map.Entry) next).getValue()).getStatus())) {
                break;
            }
        }
        Map.Entry entry = (Map.Entry) next;
        if (entry == null) {
            return null;
        }
        Object value = entry.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-value>(...)");
        StatusEvent statusEvent = (StatusEvent) value;
        if (immediateByKey.remove(entry.getKey(), statusEvent)) {
            return statusEvent;
        }
        return null;
    }

    @Nullable
    public final StatusEvent r() {
        String str;
        StatusEvent statusEventPoll;
        ConcurrentHashMap<String, ConcurrentLinkedQueue<StatusEvent>> concurrentHashMap = progressQueues;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, ConcurrentLinkedQueue<StatusEvent>> entry : concurrentHashMap.entrySet()) {
            if (!entry.getValue().isEmpty()) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        List listSorted = CollectionsKt.sorted(linkedHashMap.keySet());
        if (listSorted.isEmpty()) {
            return null;
        }
        String str2 = lastProgressPackage;
        if (str2 == null) {
            str = (String) CollectionsKt.first(listSorted);
        } else {
            int iIndexOf = listSorted.indexOf(str2);
            str = (String) (iIndexOf < 0 ? CollectionsKt.first(listSorted) : listSorted.get((iIndexOf + 1) % listSorted.size()));
        }
        ConcurrentHashMap<String, ConcurrentLinkedQueue<StatusEvent>> concurrentHashMap2 = progressQueues;
        final ConcurrentLinkedQueue<StatusEvent> concurrentLinkedQueue = concurrentHashMap2.get(str);
        if (concurrentLinkedQueue == null || (statusEventPoll = concurrentLinkedQueue.poll()) == null) {
            return null;
        }
        final Function2 function2 = new Function2() { // from class: com.oplus.aiunit.vision.ai0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return com.heytap.health.device_app_store.impl.connect.core.download.a.t(concurrentLinkedQueue, (String) obj, (ConcurrentLinkedQueue) obj2);
            }
        };
        concurrentHashMap2.compute(str, new BiFunction() { // from class: com.oplus.aiunit.vision.bi0
            @Override // java.util.function.BiFunction
            public final Object apply(Object obj, Object obj2) {
                return com.heytap.health.device_app_store.impl.connect.core.download.a.s(function2, obj, obj2);
            }
        });
        lastProgressPackage = str;
        return statusEventPoll;
    }

    public final void u() {
        wakeFlow.tryEmit(Unit.INSTANCE);
    }

    public final void v(@NotNull String packageName) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        progressQueues.remove(packageName);
        immediateByKey.remove(packageName);
        if (Intrinsics.areEqual(lastProgressPackage, packageName)) {
            lastProgressPackage = null;
        }
        cro.a("AppInstallStatusEmitter", "revoke " + packageName);
    }

    public final boolean w(b status) {
        return (status instanceof b.Downloading) && ((b.Downloading) status).getProgress() > 0.0f;
    }

    public final b x(b status) {
        if (status instanceof b.Downloading) {
            return new b.Downloading(((b.Downloading) status).getProgress());
        }
        if (status instanceof b.a) {
            return new b.a(((b.a) status).getMd5());
        }
        if (!(status instanceof b.DownloadFail)) {
            return status instanceof b.InstallFail ? new b.InstallFail(((b.InstallFail) status).getMessage()) : status;
        }
        b.DownloadFail downloadFail = (b.DownloadFail) status;
        return new b.DownloadFail(downloadFail.getMessage(), downloadFail.getCode());
    }

    @NotNull
    public final List<StatusEvent> y() {
        ArrayList arrayList = new ArrayList();
        Set<Map.Entry<String, StatusEvent>> setEntrySet = immediateByKey.entrySet();
        Intrinsics.checkNotNullExpressionValue(setEntrySet, "<get-entries>(...)");
        ArrayList<Map.Entry> arrayList2 = new ArrayList();
        for (Object obj : setEntrySet) {
            if (a.o(((StatusEvent) ((Map.Entry) obj).getValue()).getStatus())) {
                arrayList2.add(obj);
            }
        }
        ArrayList<Pair> arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
        for (Map.Entry entry : arrayList2) {
            arrayList3.add(TuplesKt.to(entry.getKey(), entry.getValue()));
        }
        for (Pair pair : arrayList3) {
            Object objComponent1 = pair.component1();
            Intrinsics.checkNotNullExpressionValue(objComponent1, "component1(...)");
            Object objComponent2 = pair.component2();
            Intrinsics.checkNotNullExpressionValue(objComponent2, "component2(...)");
            StatusEvent statusEvent = (StatusEvent) objComponent2;
            immediateByKey.remove((String) objComponent1, statusEvent);
            arrayList.add(statusEvent);
        }
        return arrayList;
    }
}
