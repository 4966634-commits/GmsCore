package com.oplus.nearx.track.internal.remoteconfig.control;

import androidx.core.app.NotificationCompat;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.health.dataShare.StravaActivity;
import com.heytap.nearx.cloudconfig.observable.Scheduler;
import com.oplus.aiunit.vision.cc6;
import com.oplus.aiunit.vision.jr3;
import com.oplus.aiunit.vision.upn;
import com.oplus.nearx.track.internal.remoteconfig.cloudconfig.entity.AppConfigEntity;
import com.oplus.nearx.track.internal.remoteconfig.cloudconfig.entity.AppConfigFlexibleEntity;
import com.oplus.nearx.track.internal.remoteconfig.cloudconfig.entity.EventBlackEntity;
import com.oplus.nearx.track.internal.remoteconfig.cloudconfig.entity.EventRuleEntity;
import com.oplus.nearx.track.internal.utils.Logger;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\r\b\u0000\u0018\u0000 \u000f2\u00020\u0001:\u00016B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J!\u0010\f\u001a\u00020\n2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b¢\u0006\u0004\b\f\u0010\rJ!\u0010\u000f\u001a\u00020\n2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\n0\b¢\u0006\u0004\b\u000f\u0010\rJ'\u0010\u0012\u001a\u00020\n2\u0018\u0010\u000b\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u0010\u0012\u0004\u0012\u00020\n0\b¢\u0006\u0004\b\u0012\u0010\rJ;\u0010\u0016\u001a\u00020\n2\u0018\u0010\u000b\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u0010\u0012\u0004\u0012\u00020\n0\b2\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\n0\b¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0019\u0010\u001c\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u001b0\u0010H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001e\u0010\u001fR\u0014\u0010#\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010%\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010\"R\u0014\u0010'\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010\"R\u0014\u0010)\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010\"R\u0018\u0010,\u001a\u0004\u0018\u00010*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010+R\u0018\u0010.\u001a\u0004\u0018\u00010*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010+R\u0018\u00100\u001a\u0004\u0018\u00010*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u0010+R\u0018\u00102\u001a\u0004\u0018\u00010*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u0010+R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u00103\u001a\u0004\b4\u00105¨\u00067"}, d2 = {"Lcom/oplus/nearx/track/internal/remoteconfig/control/AppConfigControl;", "Lcom/oplus/nearx/track/internal/remoteconfig/control/BaseControl;", "", "appId", "", "isTest", "<init>", "(JZ)V", "Lkotlin/Function1;", "Lcom/oplus/nearx/track/internal/remoteconfig/cloudconfig/entity/AppConfigEntity;", "", "subscriber", "o", "(Lkotlin/jvm/functions/Function1;)V", "Lcom/oplus/nearx/track/internal/remoteconfig/cloudconfig/entity/AppConfigFlexibleEntity;", TtmlNode.TAG_P, "", "Lcom/oplus/nearx/track/internal/remoteconfig/cloudconfig/entity/EventBlackEntity;", "q", "Lcom/oplus/nearx/track/internal/remoteconfig/cloudconfig/entity/EventRuleEntity;", "", StravaActivity.ERROR, "r", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "Lcom/oplus/aiunit/vision/jr3;", "d", "()Lcom/oplus/aiunit/vision/jr3;", "Ljava/lang/Class;", "e", "()Ljava/util/List;", "k", "()V", "", "g", "Ljava/lang/String;", "appConfigConfigCode", CmcdData.STREAMING_FORMAT_HLS, "appFlexibleConfigConfigCode", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "blackEntityConfigCode", "j", "eventRuleEntityConfigCode", "Lcom/oplus/aiunit/vision/cc6;", "Lcom/oplus/aiunit/vision/cc6;", "appConfigDisposable", CmcdData.STREAM_TYPE_LIVE, "appFlexibleConfigDisposable", CmcdData.OBJECT_TYPE_MANIFEST, "blackEntityDisposable", "n", "eventRuleEntityDisposable", "J", "getAppId", "()J", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "core-statistics_release"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes12.dex */
public final class AppConfigControl extends BaseControl {

    /* renamed from: g, reason: from kotlin metadata */
    public final String appConfigConfigCode;

    /* renamed from: h, reason: from kotlin metadata */
    public final String appFlexibleConfigConfigCode;

    /* renamed from: i, reason: from kotlin metadata */
    public final String blackEntityConfigCode;

    /* renamed from: j, reason: from kotlin metadata */
    public final String eventRuleEntityConfigCode;

    /* renamed from: k, reason: from kotlin metadata */
    public cc6 appConfigDisposable;

    /* renamed from: l, reason: from kotlin metadata */
    public cc6 appFlexibleConfigDisposable;

    /* renamed from: m, reason: from kotlin metadata */
    public cc6 blackEntityDisposable;

    /* renamed from: n, reason: from kotlin metadata */
    public cc6 eventRuleEntityDisposable;

    /* renamed from: o, reason: from kotlin metadata */
    public final long appId;

    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J'\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"com/oplus/nearx/track/internal/remoteconfig/control/AppConfigControl$b", "Lcom/oplus/aiunit/vision/jr3;", "Ljava/lang/Class;", NotificationCompat.CATEGORY_SERVICE, "Lkotlin/Pair;", "", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/Class;)Lkotlin/Pair;", "core-statistics_release"}, k = 1, mv = {1, 4, 0})
    public static final class b implements jr3 {
        public b() {
        }

        @Override // com.oplus.aiunit.vision.jr3
        @NotNull
        public Pair<String, Integer> a(@NotNull Class<?> service) {
            Intrinsics.checkParameterIsNotNull(service, "service");
            return Intrinsics.areEqual(service, EventRuleEntity.class) ? new Pair<>(AppConfigControl.this.eventRuleEntityConfigCode, 1) : Intrinsics.areEqual(service, AppConfigEntity.class) ? new Pair<>(AppConfigControl.this.appConfigConfigCode, 1) : Intrinsics.areEqual(service, AppConfigFlexibleEntity.class) ? new Pair<>(AppConfigControl.this.appFlexibleConfigConfigCode, 1) : Intrinsics.areEqual(service, EventBlackEntity.class) ? new Pair<>(AppConfigControl.this.eventRuleEntityConfigCode, 1) : new Pair<>("", 1);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public AppConfigControl(long j, boolean z) {
        Object[] objArr = {Long.valueOf(j)};
        String str = z ? String.format("compass_%s_test", Arrays.copyOf(objArr, 1)) : String.format("compass_%s", Arrays.copyOf(objArr, 1));
        Intrinsics.checkExpressionValueIsNotNull(str, "java.lang.String.format(this, *args)");
        super(j, str, !z);
        this.appId = j;
        String str2 = String.format("BUSINESS_%s_CONFIG", Arrays.copyOf(new Object[]{Long.valueOf(j)}, 1));
        Intrinsics.checkExpressionValueIsNotNull(str2, "java.lang.String.format(this, *args)");
        this.appConfigConfigCode = str2;
        String str3 = String.format("BUSINESS_%s_CONFIG_FLEXIBLE", Arrays.copyOf(new Object[]{Long.valueOf(j)}, 1));
        Intrinsics.checkExpressionValueIsNotNull(str3, "java.lang.String.format(this, *args)");
        this.appFlexibleConfigConfigCode = str3;
        String str4 = String.format("BUSINESS_%s_BanList_V3", Arrays.copyOf(new Object[]{Long.valueOf(j)}, 1));
        Intrinsics.checkExpressionValueIsNotNull(str4, "java.lang.String.format(this, *args)");
        this.blackEntityConfigCode = str4;
        String str5 = String.format("BUSINESS_%s_EventRule_V3", Arrays.copyOf(new Object[]{Long.valueOf(j)}, 1));
        Intrinsics.checkExpressionValueIsNotNull(str5, "java.lang.String.format(this, *args)");
        this.eventRuleEntityConfigCode = str5;
    }

    @Override // com.oplus.nearx.track.internal.remoteconfig.control.BaseControl
    @NotNull
    public jr3 d() {
        return new b();
    }

    @Override // com.oplus.nearx.track.internal.remoteconfig.control.BaseControl
    @NotNull
    public List<Class<?>> e() {
        return CollectionsKt.listOf((Object[]) new Class[]{EventRuleEntity.class, AppConfigEntity.class, EventBlackEntity.class});
    }

    @Override // com.oplus.nearx.track.internal.remoteconfig.control.BaseControl
    public void k() {
        super.k();
        try {
            Result.Companion companion = Result.INSTANCE;
            cc6 cc6Var = this.appConfigDisposable;
            if (cc6Var != null) {
                cc6Var.dispose();
            }
            cc6 cc6Var2 = this.appFlexibleConfigDisposable;
            if (cc6Var2 != null) {
                cc6Var2.dispose();
            }
            cc6 cc6Var3 = this.blackEntityDisposable;
            if (cc6Var3 != null) {
                cc6Var3.dispose();
            }
            cc6 cc6Var4 = this.eventRuleEntityDisposable;
            if (cc6Var4 != null) {
                cc6Var4.dispose();
            }
            this.appConfigDisposable = null;
            this.appFlexibleConfigDisposable = null;
            this.blackEntityDisposable = null;
            this.eventRuleEntityDisposable = null;
            Result.m4889constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
    }

    public final void o(@NotNull Function1<? super AppConfigEntity, Unit> subscriber) {
        Intrinsics.checkParameterIsNotNull(subscriber, "subscriber");
        this.appConfigDisposable = f().E(this.appConfigConfigCode).b(new AppConfigEntity(0L, 0, false, 0L, false, 0L, null, 0L, 0L, 0L, 0, false, false, 8191, null)).c(AppConfigEntity.class).l(Scheduler.INSTANCE.b()).j(subscriber, new Function1<Throwable, Unit>() { // from class: com.oplus.nearx.track.internal.remoteconfig.control.AppConfigControl$subscribeAppConfigEntityControl$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                invoke2(th);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull Throwable error) {
                Intrinsics.checkParameterIsNotNull(error, "error");
                Logger.b(upn.b(), "AppConfigControl", "appConfig subscribe error: " + error.getMessage(), null, null, 12, null);
            }
        });
    }

    public final void p(@NotNull Function1<? super AppConfigFlexibleEntity, Unit> subscriber) {
        Intrinsics.checkParameterIsNotNull(subscriber, "subscriber");
        this.appFlexibleConfigDisposable = f().E(this.appFlexibleConfigConfigCode).b(new AppConfigFlexibleEntity(false, 1, null)).c(AppConfigFlexibleEntity.class).l(Scheduler.INSTANCE.b()).j(subscriber, new Function1<Throwable, Unit>() { // from class: com.oplus.nearx.track.internal.remoteconfig.control.AppConfigControl$subscribeAppConfigFlexibleEntityControl$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                invoke2(th);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull Throwable error) {
                Intrinsics.checkParameterIsNotNull(error, "error");
                Logger.b(upn.b(), "AppConfigControl", "appFlexibleConfig subscribe error: " + error.getMessage(), null, null, 12, null);
            }
        });
    }

    public final void q(@NotNull Function1<? super List<EventBlackEntity>, Unit> subscriber) {
        Intrinsics.checkParameterIsNotNull(subscriber, "subscriber");
        this.blackEntityDisposable = f().E(this.blackEntityConfigCode).b(CollectionsKt.emptyList()).d(EventBlackEntity.class).l(Scheduler.INSTANCE.b()).j(subscriber, new Function1<Throwable, Unit>() { // from class: com.oplus.nearx.track.internal.remoteconfig.control.AppConfigControl$subscribeBlackEntityControl$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                invoke2(th);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull Throwable error) {
                Intrinsics.checkParameterIsNotNull(error, "error");
                Logger.b(upn.b(), "AppConfigControl", "blackEntity subscribe error: " + error.getMessage(), null, null, 12, null);
            }
        });
    }

    public final void r(@NotNull Function1<? super List<EventRuleEntity>, Unit> subscriber, @NotNull Function1<? super Throwable, Unit> error) {
        Intrinsics.checkParameterIsNotNull(subscriber, "subscriber");
        Intrinsics.checkParameterIsNotNull(error, "error");
        this.eventRuleEntityDisposable = f().E(this.eventRuleEntityConfigCode).b(CollectionsKt.emptyList()).d(EventRuleEntity.class).l(Scheduler.INSTANCE.b()).j(subscriber, error);
    }
}
