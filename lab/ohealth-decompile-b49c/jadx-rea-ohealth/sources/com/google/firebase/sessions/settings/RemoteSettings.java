package com.google.firebase.sessions.settings;

import android.os.Build;
import android.util.Log;
import androidx.datastore.core.DataStore;
import androidx.datastore.preferences.core.Preferences;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.google.firebase.sessions.InstallationId;
import com.oplus.aiunit.vision.ApplicationInfo;
import com.oplus.aiunit.vision.b8i;
import com.oplus.aiunit.vision.ds7;
import com.oplus.aiunit.vision.wa4;
import java.util.Arrays;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.Regex;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0003\b\u0000\u0018\u0000 \u00142\u00020\u0001:\u0001\u0016B5\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\r\u0010\u000eJ\u0013\u0010\u0010\u001a\u00020\u000fH\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0018R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u001b\u0010\"\u001a\u00020\u001d8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0014\u0010%\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010$R\u0016\u0010(\u001a\u0004\u0018\u00010&8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010'R\u001f\u0010+\u001a\u0004\u0018\u00010)8VX\u0096\u0004ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\u0006\u001a\u0004\b\u001b\u0010*R\u0016\u0010.\u001a\u0004\u0018\u00010,8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010-\u0082\u0002\u000f\n\u0002\b\u0019\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006/"}, d2 = {"Lcom/google/firebase/sessions/settings/RemoteSettings;", "Lcom/oplus/aiunit/vision/b8i;", "Lkotlin/coroutines/CoroutineContext;", "backgroundDispatcher", "Lcom/oplus/aiunit/vision/ds7;", "firebaseInstallationsApi", "Lcom/oplus/aiunit/vision/sl0;", "appInfo", "Lcom/oplus/aiunit/vision/wa4;", "configsFetcher", "Landroidx/datastore/core/DataStore;", "Landroidx/datastore/preferences/core/Preferences;", "dataStore", "<init>", "(Lkotlin/coroutines/CoroutineContext;Lcom/oplus/aiunit/vision/ds7;Lcom/oplus/aiunit/vision/sl0;Lcom/oplus/aiunit/vision/wa4;Landroidx/datastore/core/DataStore;)V", "", "b", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", CmcdData.STREAMING_FORMAT_SS, "g", "(Ljava/lang/String;)Ljava/lang/String;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lkotlin/coroutines/CoroutineContext;", "Lcom/oplus/aiunit/vision/ds7;", "c", "Lcom/oplus/aiunit/vision/sl0;", "d", "Lcom/oplus/aiunit/vision/wa4;", "Lcom/google/firebase/sessions/settings/SettingsCache;", "e", "Lkotlin/Lazy;", "f", "()Lcom/google/firebase/sessions/settings/SettingsCache;", "settingsCache", "Lkotlinx/coroutines/sync/Mutex;", "Lkotlinx/coroutines/sync/Mutex;", "fetchInProgress", "", "()Ljava/lang/Boolean;", "sessionEnabled", "Lkotlin/time/Duration;", "()Lkotlin/time/Duration;", "sessionRestartTimeout", "", "()Ljava/lang/Double;", "samplingRate", "com.google.firebase-firebase-sessions"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRemoteSettings.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RemoteSettings.kt\ncom/google/firebase/sessions/settings/RemoteSettings\n+ 2 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n*L\n1#1,164:1\n107#2,10:165\n*S KotlinDebug\n*F\n+ 1 RemoteSettings.kt\ncom/google/firebase/sessions/settings/RemoteSettings\n*L\n68#1:165,10\n*E\n"})
/* loaded from: classes4.dex */
public final class RemoteSettings implements b8i {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final CoroutineContext backgroundDispatcher;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final ds7 firebaseInstallationsApi;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final ApplicationInfo appInfo;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final wa4 configsFetcher;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final Lazy settingsCache;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final Mutex fetchInProgress;

    public RemoteSettings(@NotNull CoroutineContext backgroundDispatcher, @NotNull ds7 firebaseInstallationsApi, @NotNull ApplicationInfo appInfo, @NotNull wa4 configsFetcher, @NotNull final DataStore<Preferences> dataStore) {
        Intrinsics.checkNotNullParameter(backgroundDispatcher, "backgroundDispatcher");
        Intrinsics.checkNotNullParameter(firebaseInstallationsApi, "firebaseInstallationsApi");
        Intrinsics.checkNotNullParameter(appInfo, "appInfo");
        Intrinsics.checkNotNullParameter(configsFetcher, "configsFetcher");
        Intrinsics.checkNotNullParameter(dataStore, "dataStore");
        this.backgroundDispatcher = backgroundDispatcher;
        this.firebaseInstallationsApi = firebaseInstallationsApi;
        this.appInfo = appInfo;
        this.configsFetcher = configsFetcher;
        this.settingsCache = LazyKt.lazy(new Function0<SettingsCache>() { // from class: com.google.firebase.sessions.settings.RemoteSettings$settingsCache$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final SettingsCache invoke() {
                return new SettingsCache(dataStore);
            }
        });
        this.fetchInProgress = MutexKt.Mutex$default(false, 1, null);
    }

    @Override // com.oplus.aiunit.vision.b8i
    @Nullable
    public Double a() {
        return f().g();
    }

    /* JADX WARN: Code restructure failed: missing block: B:50:0x0149, code lost:
    
        if (r4.a(r13, r5, r2, r0) == r1) goto L51;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00c4 A[Catch: all -> 0x0037, TRY_LEAVE, TryCatch #0 {all -> 0x0037, blocks: (B:14:0x0032, B:52:0x014c, B:21:0x004a, B:44:0x00b6, B:46:0x00c4, B:49:0x00cf), top: B:57:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00cf A[Catch: all -> 0x0037, TRY_ENTER, TryCatch #0 {all -> 0x0037, blocks: (B:14:0x0032, B:52:0x014c, B:21:0x004a, B:44:0x00b6, B:46:0x00c4, B:49:0x00cf), top: B:57:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r12v0, types: [com.google.firebase.sessions.settings.RemoteSettings, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v1, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r12v14 */
    /* JADX WARN: Type inference failed for: r12v20 */
    /* JADX WARN: Type inference failed for: r12v3, types: [com.google.firebase.sessions.settings.RemoteSettings, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v5 */
    @Override // com.oplus.aiunit.vision.b8i
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object b(@NotNull Continuation<? super Unit> continuation) throws Throwable {
        RemoteSettings$updateSettings$1 remoteSettings$updateSettings$1;
        Mutex mutex;
        ?? r12;
        RemoteSettings remoteSettings;
        Mutex mutex2;
        String fid;
        if (continuation instanceof RemoteSettings$updateSettings$1) {
            remoteSettings$updateSettings$1 = (RemoteSettings$updateSettings$1) continuation;
            int i = remoteSettings$updateSettings$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                remoteSettings$updateSettings$1.label = i - Integer.MIN_VALUE;
            } else {
                remoteSettings$updateSettings$1 = new RemoteSettings$updateSettings$1(this, continuation);
            }
        }
        Object obj = remoteSettings$updateSettings$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = remoteSettings$updateSettings$1.label;
        try {
        } catch (Throwable th) {
            th = th;
        }
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                if (!this.fetchInProgress.isLocked() && !f().d()) {
                    return Unit.INSTANCE;
                }
                mutex = this.fetchInProgress;
                remoteSettings$updateSettings$1.L$0 = this;
                remoteSettings$updateSettings$1.L$1 = mutex;
                remoteSettings$updateSettings$1.label = 1;
                this = this;
                if (mutex.lock(null, remoteSettings$updateSettings$1) != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i2 == 1) {
                Mutex mutex3 = (Mutex) remoteSettings$updateSettings$1.L$1;
                RemoteSettings remoteSettings2 = (RemoteSettings) remoteSettings$updateSettings$1.L$0;
                ResultKt.throwOnFailure(obj);
                mutex = mutex3;
                r12 = remoteSettings2;
            } else {
                if (i2 != 2) {
                    if (i2 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    mutex2 = (Mutex) remoteSettings$updateSettings$1.L$0;
                    ResultKt.throwOnFailure(obj);
                    Unit unit = Unit.INSTANCE;
                    mutex2.unlock(null);
                    return Unit.INSTANCE;
                }
                mutex2 = (Mutex) remoteSettings$updateSettings$1.L$1;
                remoteSettings = (RemoteSettings) remoteSettings$updateSettings$1.L$0;
                ResultKt.throwOnFailure(obj);
                fid = ((InstallationId) obj).getFid();
                if (!Intrinsics.areEqual(fid, "")) {
                    Log.w("SessionConfigFetcher", "Error getting Firebase Installation ID. Skipping this Session Event.");
                    Unit unit2 = Unit.INSTANCE;
                    mutex2.unlock(null);
                    return unit2;
                }
                Pair pair = TuplesKt.to("X-Crashlytics-Installation-ID", fid);
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                String str = String.format("%s/%s", Arrays.copyOf(new Object[]{Build.MANUFACTURER, Build.MODEL}, 2));
                Intrinsics.checkNotNullExpressionValue(str, "format(format, *args)");
                Pair pair2 = TuplesKt.to("X-Crashlytics-Device-Model", remoteSettings.g(str));
                String INCREMENTAL = Build.VERSION.INCREMENTAL;
                Intrinsics.checkNotNullExpressionValue(INCREMENTAL, "INCREMENTAL");
                Pair pair3 = TuplesKt.to("X-Crashlytics-OS-Build-Version", remoteSettings.g(INCREMENTAL));
                String RELEASE = Build.VERSION.RELEASE;
                Intrinsics.checkNotNullExpressionValue(RELEASE, "RELEASE");
                Map<String, String> mapMapOf = MapsKt.mapOf(pair, pair2, pair3, TuplesKt.to("X-Crashlytics-OS-Display-Version", remoteSettings.g(RELEASE)), TuplesKt.to("X-Crashlytics-API-Client-Version", remoteSettings.appInfo.getSessionSdkVersion()));
                Log.d("SessionConfigFetcher", "Fetching settings from server.");
                wa4 wa4Var = remoteSettings.configsFetcher;
                RemoteSettings$updateSettings$2$1 remoteSettings$updateSettings$2$1 = new RemoteSettings$updateSettings$2$1(remoteSettings, null);
                RemoteSettings$updateSettings$2$2 remoteSettings$updateSettings$2$2 = new RemoteSettings$updateSettings$2$2(null);
                remoteSettings$updateSettings$1.L$0 = mutex2;
                remoteSettings$updateSettings$1.L$1 = null;
                remoteSettings$updateSettings$1.label = 3;
            }
            if (!r12.f().d()) {
                Log.d("SessionConfigFetcher", "Remote settings cache not expired. Using cached values.");
                Unit unit3 = Unit.INSTANCE;
                mutex.unlock(null);
                return unit3;
            }
            InstallationId.Companion companion = InstallationId.INSTANCE;
            ds7 ds7Var = r12.firebaseInstallationsApi;
            remoteSettings$updateSettings$1.L$0 = r12;
            remoteSettings$updateSettings$1.L$1 = mutex;
            remoteSettings$updateSettings$1.label = 2;
            Object objA = companion.a(ds7Var, remoteSettings$updateSettings$1);
            if (objA != coroutine_suspended) {
                remoteSettings = r12;
                mutex2 = mutex;
                obj = objA;
                fid = ((InstallationId) obj).getFid();
                if (!Intrinsics.areEqual(fid, "")) {
                }
            }
            return coroutine_suspended;
        } catch (Throwable th2) {
            Mutex mutex4 = mutex;
            th = th2;
            this = mutex4;
            this.unlock(null);
            throw th;
        }
    }

    @Override // com.oplus.aiunit.vision.b8i
    @Nullable
    public Boolean c() {
        return f().h();
    }

    @Override // com.oplus.aiunit.vision.b8i
    @Nullable
    public Duration d() {
        Integer numF = f().f();
        if (numF == null) {
            return null;
        }
        Duration.Companion companion = Duration.INSTANCE;
        return Duration.m6211boximpl(DurationKt.toDuration(numF.intValue(), DurationUnit.SECONDS));
    }

    public final SettingsCache f() {
        return (SettingsCache) this.settingsCache.getValue();
    }

    public final String g(String s) {
        return new Regex("/").replace(s, "");
    }
}
