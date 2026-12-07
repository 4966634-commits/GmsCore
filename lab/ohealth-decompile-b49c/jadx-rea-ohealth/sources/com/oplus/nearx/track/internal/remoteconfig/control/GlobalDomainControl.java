package com.oplus.nearx.track.internal.remoteconfig.control;

import androidx.core.app.NotificationCompat;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.nearx.cloudconfig.AreaHostEntity;
import com.heytap.nearx.cloudconfig.observable.Scheduler;
import com.oplus.aiunit.vision.an0;
import com.oplus.aiunit.vision.cc6;
import com.oplus.aiunit.vision.jr3;
import com.oplus.aiunit.vision.upn;
import com.oplus.nearx.track.internal.utils.Logger;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0000\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001eB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J'\u0010\r\u001a\u00020\u000b2\u0018\u0010\f\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0004\u0012\u00020\u000b0\b¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0013\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00120\tH\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u001c\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001f"}, d2 = {"Lcom/oplus/nearx/track/internal/remoteconfig/control/GlobalDomainControl;", "Lcom/oplus/nearx/track/internal/remoteconfig/control/BaseControl;", "", "appId", "", "isTest", "<init>", "(JZ)V", "Lkotlin/Function1;", "", "Lcom/heytap/nearx/cloudconfig/AreaHostEntity;", "", "subscriber", CmcdData.OBJECT_TYPE_MANIFEST, "(Lkotlin/jvm/functions/Function1;)V", "Lcom/oplus/aiunit/vision/jr3;", "d", "()Lcom/oplus/aiunit/vision/jr3;", "Ljava/lang/Class;", "e", "()Ljava/util/List;", "Lcom/oplus/aiunit/vision/cc6;", "g", "Lcom/oplus/aiunit/vision/cc6;", "disposable", "", CmcdData.STREAMING_FORMAT_HLS, "Ljava/lang/String;", "configCode", CmcdData.OBJECT_TYPE_INIT_SEGMENT, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "core-statistics_release"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes12.dex */
public final class GlobalDomainControl extends BaseControl {

    /* renamed from: g, reason: from kotlin metadata */
    public cc6 disposable;

    /* renamed from: h, reason: from kotlin metadata */
    public final String configCode;

    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J'\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"com/oplus/nearx/track/internal/remoteconfig/control/GlobalDomainControl$b", "Lcom/oplus/aiunit/vision/jr3;", "Ljava/lang/Class;", NotificationCompat.CATEGORY_SERVICE, "Lkotlin/Pair;", "", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/Class;)Lkotlin/Pair;", "core-statistics_release"}, k = 1, mv = {1, 4, 0})
    public static final class b implements jr3 {
        public b() {
        }

        @Override // com.oplus.aiunit.vision.jr3
        @NotNull
        public Pair<String, Integer> a(@NotNull Class<?> service) {
            Intrinsics.checkParameterIsNotNull(service, "service");
            return new Pair<>(GlobalDomainControl.this.configCode, 1);
        }
    }

    public GlobalDomainControl(long j, boolean z) {
        String str;
        super(j, "global-domain_1281", false, 4, null);
        if (z) {
            str = String.format("BUSINESS_%s_DOMAIN_TEST", Arrays.copyOf(new Object[]{Long.valueOf(j)}, 1));
            Intrinsics.checkExpressionValueIsNotNull(str, "java.lang.String.format(this, *args)");
        } else {
            str = String.format("BUSINESS_%s_DOMAIN", Arrays.copyOf(new Object[]{Long.valueOf(j)}, 1));
            Intrinsics.checkExpressionValueIsNotNull(str, "java.lang.String.format(this, *args)");
        }
        this.configCode = str;
    }

    @Override // com.oplus.nearx.track.internal.remoteconfig.control.BaseControl
    @NotNull
    public jr3 d() {
        return new b();
    }

    @Override // com.oplus.nearx.track.internal.remoteconfig.control.BaseControl
    @NotNull
    public List<Class<?>> e() {
        return CollectionsKt.listOf(AreaHostEntity.class);
    }

    public final void m(@NotNull Function1<? super List<AreaHostEntity>, Unit> subscriber) {
        Intrinsics.checkParameterIsNotNull(subscriber, "subscriber");
        this.disposable = an0.a.a((an0) f().w(an0.class, this.configCode, 1), null, 1, null).l(Scheduler.INSTANCE.b()).j(subscriber, new Function1<Throwable, Unit>() { // from class: com.oplus.nearx.track.internal.remoteconfig.control.GlobalDomainControl$subscribeControl$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                invoke2(th);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull Throwable error) {
                Intrinsics.checkParameterIsNotNull(error, "error");
                Logger.b(upn.b(), "GlobalDomainControl", "subscribe error: " + error.getMessage(), null, null, 12, null);
            }
        });
    }
}
