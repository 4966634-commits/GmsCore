package com.heytap.nearx.cloudconfig.impl;

import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.nearx.cloudconfig.CloudConfigCtrl;
import com.heytap.nearx.cloudconfig.observable.Observable;
import com.heytap.nearx.cloudconfig.observable.Scheduler;
import com.oplus.aiunit.vision.ConfigTrace;
import com.oplus.aiunit.vision.EntityQueryParams;
import com.oplus.aiunit.vision.l5f;
import com.oplus.aiunit.vision.mr3;
import com.oplus.aiunit.vision.n2b;
import com.oplus.aiunit.vision.pgd;
import com.oplus.aiunit.vision.sfd;
import com.oplus.aiunit.vision.vq9;
import java.io.File;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00032\u00020\u0006B\u0017\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0018\u0010\u000e\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u0004H\u0096\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ'\u0010\u0015\u001a\u0004\u0018\u00018\u0001\"\u0004\b\u0001\u0010\u00102\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010 \u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010$\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u001a\u0010(\u001a\b\u0012\u0004\u0012\u00020\t0%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*¨\u0006+"}, d2 = {"Lcom/heytap/nearx/cloudconfig/impl/ObservableQueryExecutor;", ExifInterface.GPS_DIRECTION_TRUE, "Lcom/oplus/aiunit/vision/l5f;", "Lkotlin/Function1;", "", "", "Lcom/oplus/aiunit/vision/sfd;", "Lcom/heytap/nearx/cloudconfig/CloudConfigCtrl;", "cloudConfig", "", "configCode", "<init>", "(Lcom/heytap/nearx/cloudconfig/CloudConfigCtrl;Ljava/lang/String;)V", "state", "k", "(I)V", "R", "Lcom/oplus/aiunit/vision/hy6;", "queryParams", "Lcom/oplus/aiunit/vision/vq9;", "adapter", "e", "(Lcom/oplus/aiunit/vision/hy6;Lcom/oplus/aiunit/vision/vq9;)Ljava/lang/Object;", "", "onError", "(Ljava/lang/Throwable;)V", "message", CmcdData.STREAM_TYPE_LIVE, "(Ljava/lang/String;)V", "Ljava/util/concurrent/atomic/AtomicBoolean;", "o", "Ljava/util/concurrent/atomic/AtomicBoolean;", "firedEvent", "Lcom/oplus/aiunit/vision/lr3;", TtmlNode.TAG_P, "Lcom/oplus/aiunit/vision/lr3;", "trace", "Lcom/heytap/nearx/cloudconfig/observable/Observable;", "q", "Lcom/heytap/nearx/cloudconfig/observable/Observable;", "observable", "r", "Lcom/heytap/nearx/cloudconfig/CloudConfigCtrl;", "com.heytap.nearx.cloudconfig"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes8.dex */
public final class ObservableQueryExecutor<T> extends l5f<T> implements Function1<Integer, Unit>, sfd {

    /* renamed from: o, reason: from kotlin metadata */
    public final AtomicBoolean firedEvent;

    /* renamed from: p, reason: from kotlin metadata */
    public final ConfigTrace trace;

    /* renamed from: q, reason: from kotlin metadata */
    public final Observable<String> observable;

    /* renamed from: r, reason: from kotlin metadata */
    public final CloudConfigCtrl cloudConfig;

    @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J#\u0010\u0006\u001a\u00020\u00042\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00040\u0003H\u0016¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"com/heytap/nearx/cloudconfig/impl/ObservableQueryExecutor$a", "Lcom/oplus/aiunit/vision/pgd;", "", "Lkotlin/Function1;", "", "subscriber", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lkotlin/jvm/functions/Function1;)V", "com.heytap.nearx.cloudconfig"}, k = 1, mv = {1, 4, 0})
    public static final class a implements pgd<String> {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.pgd
        public void a(@NotNull Function1<? super String, Unit> subscriber) {
            Intrinsics.checkParameterIsNotNull(subscriber, "subscriber");
            int state = ObservableQueryExecutor.this.trace.getState();
            if (ObservableQueryExecutor.this.cloudConfig.R()) {
                if (mr3.a(state) || mr3.b(state)) {
                    ObservableQueryExecutor.this.l("onConfigSubscribed, fireEvent user localResult " + ConfigTrace.d(ObservableQueryExecutor.this.trace, false, 1, null));
                    return;
                }
                return;
            }
            if (!mr3.c(state) && !mr3.b(state)) {
                n2b.l(ObservableQueryExecutor.this.cloudConfig.getLogger(), ObservableQueryExecutor.this.getTAG(), "onConfigSubscribed, wait for Init ...", null, null, 12, null);
                return;
            }
            ObservableQueryExecutor.this.l("onConfigSubscribed, fireEvent with netResult " + state);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ObservableQueryExecutor(@NotNull CloudConfigCtrl cloudConfig, @NotNull String configCode) {
        super(cloudConfig, configCode);
        Intrinsics.checkParameterIsNotNull(cloudConfig, "cloudConfig");
        Intrinsics.checkParameterIsNotNull(configCode, "configCode");
        this.cloudConfig = cloudConfig;
        this.firedEvent = new AtomicBoolean(false);
        this.trace = cloudConfig.l0(configCode);
        this.observable = Observable.INSTANCE.b(new a(), new Function0<Unit>() { // from class: com.heytap.nearx.cloudconfig.impl.ObservableQueryExecutor$observable$2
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
                this.this$0.trace.u(this.this$0);
                n2b.l(this.this$0.cloudConfig.getLogger(), this.this$0.getTAG(), "onDisposed, unregister current observable ... ", null, null, 12, null);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.l5f
    @Nullable
    public <R> R e(@NotNull final EntityQueryParams queryParams, @NotNull final vq9 adapter) {
        Intrinsics.checkParameterIsNotNull(queryParams, "queryParams");
        Intrinsics.checkParameterIsNotNull(adapter, "adapter");
        this.trace.n(this);
        return this.observable.g(Scheduler.INSTANCE.b()).f(new Function1<String, Object>() { // from class: com.heytap.nearx.cloudconfig.impl.ObservableQueryExecutor$queryEntities$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            @Nullable
            public final Object invoke(@NotNull String it) {
                Intrinsics.checkParameterIsNotNull(it, "it");
                Object objG = this.this$0.g(queryParams, adapter);
                if (objG == null) {
                    this.this$0.onError(new IllegalStateException("未匹配到符合条件的数据"));
                    return null;
                }
                if (!(objG instanceof File)) {
                    return objG;
                }
                File file = (File) objG;
                String name = file.getName();
                if (name != null && name.length() != 0) {
                    return file;
                }
                this.this$0.onError(new IllegalStateException("未匹配到符合条件的文件"));
                return null;
            }
        });
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
        k(num.intValue());
        return Unit.INSTANCE;
    }

    public void k(int state) {
        if (mr3.c(state) || this.trace.l(state)) {
            l("onConfigChanged, fireEvent with state: " + ConfigTrace.d(this.trace, false, 1, null) + "...");
            return;
        }
        if (!this.cloudConfig.R() || this.firedEvent.get()) {
            n2b.l(this.cloudConfig.getLogger(), getTAG(), "onConfigStateChanged,  needn't fireEvent, state: " + ConfigTrace.d(this.trace, false, 1, null), null, null, 12, null);
            return;
        }
        if (mr3.a(state) && !this.cloudConfig.getFireUntilFetched()) {
            l("onConfigLoaded, fireEvent for first time, state: " + ConfigTrace.d(this.trace, false, 1, null));
            return;
        }
        if (mr3.b(state)) {
            l("onConfigFailed, fireEvent for first time, state: " + this.trace.c(true));
            return;
        }
        n2b.l(this.cloudConfig.getLogger(), getTAG(), "onConfigStateChanged,  need not fireEvent, state: " + ConfigTrace.d(this.trace, false, 1, null), null, null, 12, null);
    }

    public final void l(String message) {
        this.observable.e(getConfigCode());
        this.firedEvent.set(true);
        n2b.l(this.cloudConfig.getLogger(), getTAG(), message, null, null, 12, null);
    }

    @Override // com.oplus.aiunit.vision.sfd
    public void onError(@NotNull Throwable e) {
        Intrinsics.checkParameterIsNotNull(e, "e");
        this.observable.h(e);
    }
}
