package com.heytap.wearable.watch.clock.model;

import android.content.Context;
import android.os.IBinder;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.google.gson.reflect.TypeToken;
import com.heytap.health.base.text.GsonUtil;
import com.heytap.wearable.watch.clock.IWorldClockMainApi;
import com.heytap.wearable.watch.clock.WorldClockRepository;
import com.heytap.wearable.watch.clock.model.WorldClockMainApi;
import com.oplus.aiunit.vision.fw8;
import com.oplus.aiunit.vision.o75;
import com.oplus.aiunit.vision.vo9;
import com.oplus.health.apiprovider.ClientManager;
import java.lang.reflect.Type;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u00132\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0014B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\f\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\f\u0010\u000bR\u001b\u0010\u0012\u001a\u00020\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0015"}, d2 = {"Lcom/heytap/wearable/watch/clock/model/WorldClockMainApi;", "Lcom/oplus/aiunit/vision/vo9;", "Lcom/heytap/wearable/watch/clock/IWorldClockMainApi;", "<init>", "()V", "g", "()Lcom/heytap/wearable/watch/clock/IWorldClockMainApi;", "Landroid/content/Context;", "context", "", "b", "(Landroid/content/Context;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/heytap/wearable/watch/clock/IWorldClockMainApi$Stub;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lkotlin/Lazy;", "f", "()Lcom/heytap/wearable/watch/clock/IWorldClockMainApi$Stub;", "binder", "j", "Companion", "interconnection_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class WorldClockMainApi implements vo9<IWorldClockMainApi> {

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final Lazy binder = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.zvp
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return WorldClockMainApi.e();
        }
    });

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0003J\u001d\u0010\t\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ\u0011\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/heytap/wearable/watch/clock/model/WorldClockMainApi$Companion;", "", "<init>", "()V", "", "f", "", "Lcom/heytap/wearable/watch/clock/model/WorldClockCityData;", "cities", "e", "(Ljava/util/List;)V", "Lcom/heytap/wearable/watch/clock/IWorldClockMainApi;", "c", "()Lcom/heytap/wearable/watch/clock/IWorldClockMainApi;", "", "TAG", "Ljava/lang/String;", "interconnection_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static final IWorldClockMainApi d(IBinder iBinder) {
            return IWorldClockMainApi.Stub.asInterface(iBinder);
        }

        public final IWorldClockMainApi c() {
            return (IWorldClockMainApi) ClientManager.getInstance().getBuildService("api_provider_world_clock_main", new ClientManager.a() { // from class: com.oplus.aiunit.vision.awp
                @Override // com.oplus.health.apiprovider.ClientManager.a
                public final Object a(IBinder iBinder) {
                    return WorldClockMainApi.Companion.d(iBinder);
                }
            });
        }

        @JvmStatic
        public final void e(@NotNull List<WorldClockCityData> cities) {
            Intrinsics.checkNotNullParameter(cities, "cities");
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(fw8.a.e()), null, null, new WorldClockMainApi$Companion$notifyWatchCityListUpdated$1(cities, null), 3, null);
        }

        @JvmStatic
        public final void f() {
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(fw8.a.e()), null, null, new WorldClockMainApi$Companion$notifyWatchSpUpdated$1(null), 3, null);
        }

        public Companion() {
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.heytap.wearable.watch.clock.model.WorldClockMainApi$binder$2$1] */
    public static final WorldClockMainApi$binder$2$1 e() {
        return new IWorldClockMainApi.Stub() { // from class: com.heytap.wearable.watch.clock.model.WorldClockMainApi$binder$2$1
            @Override // com.heytap.wearable.watch.clock.IWorldClockMainApi
            public void notifyWatchCityListUpdated(String cityListJson) {
                Integer numValueOf;
                List<WorldClockCityData> listEmptyList;
                if (cityListJson != null) {
                    try {
                        numValueOf = Integer.valueOf(cityListJson.length());
                    } catch (Exception e) {
                        o75.b("WorldClockMainApi", "notifyWatchCityListUpdated parse error " + e.getMessage());
                        listEmptyList = CollectionsKt.emptyList();
                    }
                } else {
                    numValueOf = null;
                }
                o75.a("WorldClockMainApi", "notifyWatchCityListUpdated list=" + numValueOf);
                Type type = new TypeToken<List<? extends WorldClockCityData>>() { // from class: com.heytap.wearable.watch.clock.model.WorldClockMainApi$binder$2$1$notifyWatchCityListUpdated$cityList$type$1
                }.getType();
                if (cityListJson == null) {
                    cityListJson = "";
                }
                listEmptyList = (List) GsonUtil.b(cityListJson, type);
                if (listEmptyList == null) {
                    listEmptyList = CollectionsKt.emptyList();
                }
                WorldClockRepository.a.h(listEmptyList);
            }

            @Override // com.heytap.wearable.watch.clock.IWorldClockMainApi
            public void notifyWatchSpUpdated() {
                WorldClockRepository.a.i();
            }
        };
    }

    @JvmStatic
    public static final void h(@NotNull List<WorldClockCityData> list) {
        INSTANCE.e(list);
    }

    @Override // com.oplus.aiunit.vision.vo9
    public void a(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.oplus.aiunit.vision.vo9
    public void b(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final IWorldClockMainApi.Stub f() {
        return (IWorldClockMainApi.Stub) this.binder.getValue();
    }

    @Override // com.oplus.aiunit.vision.vo9
    @NotNull
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public IWorldClockMainApi c() {
        return f();
    }
}
