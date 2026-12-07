package com.oplus.nearx.track;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.oplus.aiunit.vision.nv9;
import com.oplus.aiunit.vision.upn;
import com.oplus.aiunit.vision.vvg;
import com.oplus.nearx.track.TrackApi;
import com.oplus.nearx.track.internal.storage.db.TrackCommonDbManager;
import com.oplus.nearx.track.internal.storage.db.common.entity.AppIds;
import com.oplus.nearx.track.internal.utils.Logger;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, 16})
/* loaded from: classes12.dex */
public final class TrackApi$init$1 extends Lambda implements Function0<Unit> {
    final /* synthetic */ TrackApi.Config $config;
    final /* synthetic */ TrackApi this$0;

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"com/oplus/nearx/track/TrackApi$init$1$1", "Lcom/oplus/aiunit/vision/vvg;", "", "eventAppId", "", "b", "(J)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "core-statistics_release"}, k = 1, mv = {1, 4, 0})
    /* renamed from: com.oplus.nearx.track.TrackApi$init$1$1, reason: invalid class name */
    public static final class AnonymousClass1 implements vvg {
        public AnonymousClass1() {
        }

        @Override // com.oplus.aiunit.vision.vvg
        public void a(long eventAppId) {
            Logger.b(upn.b(), TrackApi.s, "appId=[" + TrackApi$init$1.this.this$0.getAppId() + "], eventAppId=[" + eventAppId + "] onEventRuleError", null, null, 12, null);
            upn.a(new Function0<Unit>() { // from class: com.oplus.nearx.track.TrackApi$init$1$1$onEventRuleError$1
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    TrackApi$init$1.this.this$0.x().i();
                }
            });
        }

        @Override // com.oplus.aiunit.vision.vvg
        public void b(long eventAppId) {
            Logger.b(upn.b(), TrackApi.s, "appId=[" + TrackApi$init$1.this.this$0.getAppId() + "], eventAppId=[" + TrackApi$init$1.this.this$0.getAppId() + "] onEventRuleSuccess", null, null, 12, null);
            upn.a(new Function0<Unit>() { // from class: com.oplus.nearx.track.TrackApi$init$1$1$onEventRuleSuccess$1
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    TrackApi$init$1.this.this$0.x().j();
                }
            });
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TrackApi$init$1(TrackApi trackApi, TrackApi.Config config) {
        super(0);
        this.this$0 = trackApi;
        this.$config = config;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        TrackCommonDbManager trackCommonDbManager = TrackCommonDbManager.f;
        trackCommonDbManager.e().c(this.$config.a(this.this$0.getAppId()));
        trackCommonDbManager.e().a(new AppIds(0L, this.this$0.getAppId(), 0L, 0L, 13, null));
        nv9.a.a(this.this$0.getRemoteConfigManager(), false, 1, null);
        this.this$0.getRemoteConfigManager().e(new AnonymousClass1());
        this.this$0.w().e().c();
    }
}
