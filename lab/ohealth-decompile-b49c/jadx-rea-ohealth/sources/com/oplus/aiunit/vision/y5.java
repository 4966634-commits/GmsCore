package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.device_settings.health.SportHealthSetting;
import com.heytap.health.settings.watch.sporthealthsettings.bean.SettingMergeResult;
import com.heytap.health.settings.watch.sporthealthsettings2.SHSettingManager;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000f\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\fH&¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\u0017\u0010\u0018J'\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0019\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u001bH&¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0000H&¢\u0006\u0004\b \u0010!J\u0017\u0010\"\u001a\u00020\u001d2\u0006\u0010\u0010\u001a\u00020\rH\u0004¢\u0006\u0004\b\"\u0010#J\u0017\u0010$\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0004¢\u0006\u0004\b$\u0010%J\u0017\u0010&\u001a\u00020\u001d2\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b&\u0010'R\u001a\u0010,\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R \u00100\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020.0-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010/¨\u00061"}, d2 = {"Lcom/oplus/aiunit/vision/y5;", "", "<init>", "()V", "", "deviceModel", "Lcom/oplus/aiunit/vision/jhh;", "dbRepository", "Lcom/oplus/aiunit/vision/pp0;", "", "f", "(Ljava/lang/String;Lcom/oplus/aiunit/vision/jhh;)Lcom/oplus/aiunit/vision/pp0;", "", "Lcom/heytap/health/device_settings/health/SportHealthSetting;", "d", "()Ljava/util/List;", "item", "Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", "b", "(Lcom/heytap/health/device_settings/health/SportHealthSetting;Ljava/lang/String;)Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", "Lcom/oplus/aiunit/vision/c36;", "deviceSettings", "Lcom/heytap/health/settings/watch/sporthealthsettings/bean/SettingMergeResult;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Lcom/oplus/aiunit/vision/c36;Lcom/oplus/aiunit/vision/jhh;)Lcom/heytap/health/settings/watch/sporthealthsettings/bean/SettingMergeResult;", "settings", "value", "", "modifyTime", "", CmcdData.STREAM_TYPE_LIVE, "(Lcom/heytap/health/device_settings/health/SportHealthSetting;Ljava/lang/String;I)V", "j", "()Lcom/oplus/aiunit/vision/y5;", "c", "(Lcom/heytap/health/device_settings/health/SportHealthSetting;)V", CmcdData.STREAMING_FORMAT_HLS, "(Ljava/lang/String;)Z", "k", "(Lcom/oplus/aiunit/vision/jhh;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "e", "()Ljava/lang/String;", "TAG", "", "Lio/reactivex/rxjava3/disposables/a;", "Ljava/util/Map;", "loadDisposableMap", "settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAbsBaseSettingItem.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AbsBaseSettingItem.kt\ncom/heytap/health/settings/watch/sporthealthsettings/bean/AbsBaseSettingItem\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,135:1\n1869#2,2:136\n1563#2:138\n1634#2,3:139\n1869#2,2:142\n*S KotlinDebug\n*F\n+ 1 AbsBaseSettingItem.kt\ncom/heytap/health/settings/watch/sporthealthsettings/bean/AbsBaseSettingItem\n*L\n123#1:136,2\n41#1:138\n41#1:139,3\n42#1:142,2\n*E\n"})
/* loaded from: classes11.dex */
public abstract class y5 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final String TAG = "SHS-SHSettingManager";

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Map<SportHealthSetting, io.reactivex.rxjava3.disposables.a> loadDisposableMap = new LinkedHashMap();

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class a<T> implements a04 {
        public final /* synthetic */ SportHealthSetting j;
        public final /* synthetic */ long k;
        public final /* synthetic */ List<String> l;
        public final /* synthetic */ String m;
        public final /* synthetic */ CountDownLatch n;
        public final /* synthetic */ Function1<Result<Boolean>, Unit> o;

        /* JADX WARN: Multi-variable type inference failed */
        public a(SportHealthSetting sportHealthSetting, long j, List<String> list, String str, CountDownLatch countDownLatch, Function1<? super Result<Boolean>, Unit> function1) {
            this.j = sportHealthSetting;
            this.k = j;
            this.l = list;
            this.m = str;
            this.n = countDownLatch;
            this.o = function1;
        }

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(bgh result) {
            Intrinsics.checkNotNullParameter(result, "result");
            f2b.o(y5.this.getTAG(), "Read preference name=" + this.j.name() + " Success, cost=" + (System.currentTimeMillis() - this.k));
            y5.this.c(this.j);
            String strB = result.b();
            Intrinsics.checkNotNullExpressionValue(strB, "getValue(...)");
            if (this.j == SportHealthSetting.HEART_RATE_TYPE && !this.l.contains(result.b())) {
                strB = bbo.p(this.j, this.m);
                Intrinsics.checkNotNullExpressionValue(strB, "getDefaultValue(...)");
            }
            y5.this.l(this.j, strB, result.a());
            this.n.countDown();
            if (this.n.getCount() == 0) {
                Function1<Result<Boolean>, Unit> function1 = this.o;
                Result.Companion companion = Result.INSTANCE;
                function1.invoke(Result.m4888boximpl(Result.m4889constructorimpl(Boolean.TRUE)));
            }
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class b<T> implements a04 {
        public final /* synthetic */ SportHealthSetting j;
        public final /* synthetic */ String k;
        public final /* synthetic */ CountDownLatch l;
        public final /* synthetic */ Function1<Result<Boolean>, Unit> m;
        public final /* synthetic */ long n;

        /* JADX WARN: Multi-variable type inference failed */
        public b(SportHealthSetting sportHealthSetting, String str, CountDownLatch countDownLatch, Function1<? super Result<Boolean>, Unit> function1, long j) {
            this.j = sportHealthSetting;
            this.k = str;
            this.l = countDownLatch;
            this.m = function1;
            this.n = j;
        }

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(Throwable throwable) {
            Intrinsics.checkNotNullParameter(throwable, "throwable");
            y5.this.c(this.j);
            y5 y5Var = y5.this;
            SportHealthSetting sportHealthSetting = this.j;
            String strP = bbo.p(sportHealthSetting, this.k);
            Intrinsics.checkNotNullExpressionValue(strP, "getDefaultValue(...)");
            y5Var.l(sportHealthSetting, strP, 0);
            this.l.countDown();
            if (this.l.getCount() == 0) {
                Function1<Result<Boolean>, Unit> function1 = this.m;
                Result.Companion companion = Result.INSTANCE;
                function1.invoke(Result.m4888boximpl(Result.m4889constructorimpl(Boolean.TRUE)));
            }
            f2b.g(y5.this.getTAG(), "Read preference error, name=" + this.j.name() + ", cost=" + (System.currentTimeMillis() - this.n) + ", error=" + throwable);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class c<T> implements a04 {
        public final /* synthetic */ SportHealthSetting j;

        public c(SportHealthSetting sportHealthSetting) {
            this.j = sportHealthSetting;
        }

        public final void a(boolean z) {
            f2b.o(y5.this.getTAG(), "Reset sport health setting result=" + z + ", item=" + this.j.name());
        }

        @Override // com.oplus.aiunit.vision.a04
        public /* bridge */ /* synthetic */ void accept(Object obj) {
            a(((Boolean) obj).booleanValue());
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class d<T> implements a04 {
        public final /* synthetic */ SportHealthSetting j;

        public d(SportHealthSetting sportHealthSetting) {
            this.j = sportHealthSetting;
        }

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(Throwable throwable) {
            Intrinsics.checkNotNullParameter(throwable, "throwable");
            f2b.o(y5.this.getTAG(), "Reset sport health setting fail=" + throwable + ", item=" + this.j.name());
        }
    }

    public static final Unit g(y5 y5Var, jhh jhhVar, String str, Function1 block) {
        Intrinsics.checkNotNullParameter(block, "block");
        List<SportHealthSetting> listD = y5Var.d();
        CountDownLatch countDownLatch = new CountDownLatch(listD.size());
        List<HeartRateSettingBean> listQ0 = apk.a(lo4.managerApi.getCurrActiveMac()).q0();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listQ0, 10));
        Iterator<T> it = listQ0.iterator();
        while (it.hasNext()) {
            arrayList.add(String.valueOf(((HeartRateSettingBean) it.next()).getType()));
        }
        for (SportHealthSetting sportHealthSetting : listD) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            CountDownLatch countDownLatch2 = countDownLatch;
            countDownLatch = countDownLatch2;
            io.reactivex.rxjava3.disposables.a aVarB = jhhVar.S(sportHealthSetting, khh.INSTANCE.b(sportHealthSetting)).b(y5Var.new a(sportHealthSetting, jCurrentTimeMillis, arrayList, str, countDownLatch2, block), y5Var.new b(sportHealthSetting, str, countDownLatch, block, jCurrentTimeMillis));
            Intrinsics.checkNotNullExpressionValue(aVarB, "subscribe(...)");
            y5Var.loadDisposableMap.put(sportHealthSetting, aVarB);
            arrayList = arrayList;
        }
        return Unit.INSTANCE;
    }

    @Nullable
    public abstract MessageEvent b(@NotNull SportHealthSetting item, @NotNull String deviceModel);

    public final synchronized void c(@NotNull SportHealthSetting item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (this.loadDisposableMap.isEmpty()) {
            return;
        }
        io.reactivex.rxjava3.disposables.a aVarRemove = this.loadDisposableMap.remove(item);
        if (aVarRemove != null) {
            aVarRemove.dispose();
        }
    }

    @NotNull
    public abstract List<SportHealthSetting> d();

    @NotNull
    /* renamed from: e, reason: from getter */
    public final String getTAG() {
        return this.TAG;
    }

    @SuppressLint({"CheckResult"})
    @NotNull
    public final pp0<Boolean> f(@NotNull final String deviceModel, @NotNull final jhh dbRepository) {
        Intrinsics.checkNotNullParameter(deviceModel, "deviceModel");
        Intrinsics.checkNotNullParameter(dbRepository, "dbRepository");
        this.loadDisposableMap.clear();
        return new pp0<>(new Function1() { // from class: com.oplus.aiunit.vision.x5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return y5.g(this.i, dbRepository, deviceModel, (Function1) obj);
            }
        });
    }

    public final boolean h(@NotNull String deviceModel) {
        Intrinsics.checkNotNullParameter(deviceModel, "deviceModel");
        return z36.a(deviceModel).D2();
    }

    @NotNull
    public abstract SettingMergeResult i(@NotNull c36 deviceSettings, @NotNull jhh dbRepository);

    @NotNull
    public abstract y5 j();

    @SuppressLint({"CheckResult"})
    public final void k(@NotNull jhh dbRepository) {
        jhh jhhVar;
        Intrinsics.checkNotNullParameter(dbRepository, "dbRepository");
        for (SportHealthSetting sportHealthSetting : d()) {
            if (SHSettingManager.INSTANCE.c(sportHealthSetting)) {
                jhhVar = dbRepository;
            } else {
                jhhVar = dbRepository;
                jhhVar.a0(sportHealthSetting, "", 0L, false).b(new c(sportHealthSetting), new d(sportHealthSetting));
            }
            dbRepository = jhhVar;
        }
    }

    public abstract void l(@NotNull SportHealthSetting settings, @NotNull String value, int modifyTime);
}
