package com.oplus.nearx.track.internal.balance;

import androidx.core.app.NotificationCompat;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.oplus.nearx.track.internal.common.UploadType;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0010\t\n\u0002\b\t\b\u0000\u0018\u0000 \u001a2\u00020\u0001:\u0001\u0007B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0003R\"\u0010\t\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\"\u0010\u0014\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R*\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u000e\u0010\u0019\"\u0004\b\u001a\u0010\u001bR*\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019\"\u0004\b\u001d\u0010\u001b¨\u0006\u001f"}, d2 = {"Lcom/oplus/nearx/track/internal/balance/BalanceEvent;", "", "<init>", "()V", "", "e", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Z", "isRealTime", "()Z", "setRealTime", "(Z)V", "", "b", "I", "d", "()I", CmcdData.STREAMING_FORMAT_HLS, "(I)V", "uploadType", "", "", "c", "Ljava/util/List;", "()Ljava/util/List;", "f", "(Ljava/util/List;)V", "createList", "g", "uploadSuccessList", "core-statistics_release"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes12.dex */
public final class BalanceEvent {

    /* renamed from: a, reason: from kotlin metadata */
    public boolean isRealTime;

    /* renamed from: b, reason: from kotlin metadata */
    public int uploadType = UploadType.TIMING.getUploadType();

    /* renamed from: c, reason: from kotlin metadata */
    @Nullable
    public List<Long> createList = CollectionsKt.emptyList();

    /* renamed from: d, reason: from kotlin metadata */
    @Nullable
    public List<Long> uploadSuccessList = CollectionsKt.emptyList();

    /* renamed from: f, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final Lazy e = LazyKt.lazy(new Function0<ConcurrentLinkedQueue<BalanceEvent>>() { // from class: com.oplus.nearx.track.internal.balance.BalanceEvent$Companion$pool$2
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final ConcurrentLinkedQueue<BalanceEvent> invoke() {
            return new ConcurrentLinkedQueue<>();
        }
    });

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\u0007\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\u000bR!\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00040\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"Lcom/oplus/nearx/track/internal/balance/BalanceEvent$a;", "", "<init>", "()V", "Lcom/oplus/nearx/track/internal/balance/BalanceEvent;", "d", "()Lcom/oplus/nearx/track/internal/balance/BalanceEvent;", "b", NotificationCompat.CATEGORY_EVENT, "", "e", "(Lcom/oplus/nearx/track/internal/balance/BalanceEvent;)Z", "Ljava/util/concurrent/ConcurrentLinkedQueue;", "pool$delegate", "Lkotlin/Lazy;", "c", "()Ljava/util/concurrent/ConcurrentLinkedQueue;", "pool", "core-statistics_release"}, k = 1, mv = {1, 4, 0})
    /* renamed from: com.oplus.nearx.track.internal.balance.BalanceEvent$a, reason: from kotlin metadata */
    public static final class Companion {
        public static final /* synthetic */ KProperty[] a = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(Companion.class), "pool", "getPool()Ljava/util/concurrent/ConcurrentLinkedQueue;"))};

        public Companion() {
        }

        public final BalanceEvent b() {
            return c().poll();
        }

        public final ConcurrentLinkedQueue<BalanceEvent> c() {
            Lazy lazy = BalanceEvent.e;
            KProperty kProperty = a[0];
            return (ConcurrentLinkedQueue) lazy.getValue();
        }

        @NotNull
        public final BalanceEvent d() {
            BalanceEvent balanceEventB = b();
            return balanceEventB != null ? balanceEventB : new BalanceEvent();
        }

        public final boolean e(BalanceEvent event) {
            return c().offer(event);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Nullable
    public final List<Long> b() {
        return this.createList;
    }

    @Nullable
    public final List<Long> c() {
        return this.uploadSuccessList;
    }

    /* renamed from: d, reason: from getter */
    public final int getUploadType() {
        return this.uploadType;
    }

    public final synchronized void e() {
        this.isRealTime = false;
        this.createList = null;
        this.uploadSuccessList = null;
        INSTANCE.e(this);
    }

    public final void f(@Nullable List<Long> list) {
        this.createList = list;
    }

    public final void g(@Nullable List<Long> list) {
        this.uploadSuccessList = list;
    }

    public final void h(int i) {
        this.uploadType = i;
    }
}
