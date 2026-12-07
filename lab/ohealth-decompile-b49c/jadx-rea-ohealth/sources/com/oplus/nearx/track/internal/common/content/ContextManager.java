package com.oplus.nearx.track.internal.common.content;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.oplus.nearx.track.TrackApi;
import com.oplus.nearx.track.internal.storage.db.TrackCommonDbManager;
import com.oplus.nearx.track.internal.storage.db.common.entity.AppConfig;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0007\u0010\bJ-\u0010\r\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0014\u0010\f\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\n\u0012\u0004\u0012\u00020\u000b0\tH\u0000¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u000fH\u0000¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0012\u0010\bR \u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00060\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0014¨\u0006\u0016"}, d2 = {"Lcom/oplus/nearx/track/internal/common/content/ContextManager;", "", "<init>", "()V", "", "appId", "Lcom/oplus/nearx/track/TrackApi;", "b", "(J)Lcom/oplus/nearx/track/TrackApi;", "Lkotlin/Function1;", "Lcom/oplus/nearx/track/internal/storage/db/common/entity/AppConfig;", "", "callback", "c", "(JLkotlin/jvm/functions/Function1;)V", "", "d", "()[Ljava/lang/Long;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/util/concurrent/ConcurrentHashMap;", "Ljava/util/concurrent/ConcurrentHashMap;", "trackApiMap", "core-statistics_release"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes12.dex */
public final class ContextManager {
    public static final ContextManager b = new ContextManager();

    /* renamed from: a, reason: from kotlin metadata */
    public static final ConcurrentHashMap<Long, TrackApi> trackApiMap = new ConcurrentHashMap<>();

    public final synchronized TrackApi a(long appId) {
        TrackApi trackApi;
        try {
            ConcurrentHashMap<Long, TrackApi> concurrentHashMap = trackApiMap;
            if (concurrentHashMap.get(Long.valueOf(appId)) == null) {
                concurrentHashMap.putIfAbsent(Long.valueOf(appId), new TrackApi(appId));
            }
            trackApi = concurrentHashMap.get(Long.valueOf(appId));
            if (trackApi == null) {
                Intrinsics.throwNpe();
            }
        } catch (Throwable th) {
            throw th;
        }
        return trackApi;
    }

    @NotNull
    public final TrackApi b(long appId) {
        TrackApi trackApi = trackApiMap.get(Long.valueOf(appId));
        return trackApi != null ? trackApi : a(appId);
    }

    public final void c(long appId, @NotNull final Function1<? super AppConfig, Unit> callback) {
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        b(appId).n(new Function1<AppConfig, Unit>() { // from class: com.oplus.nearx.track.internal.common.content.ContextManager$getTrackApiConfig$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(AppConfig appConfig) {
                invoke2(appConfig);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@Nullable AppConfig appConfig) {
                callback.invoke(appConfig);
            }
        });
    }

    @Nullable
    public final Long[] d() {
        return TrackCommonDbManager.f.e().b();
    }
}
