package com.google.firebase.sessions.settings;

import android.content.Context;
import android.util.Log;
import androidx.camera.video.AudioStats;
import androidx.datastore.core.CorruptionException;
import androidx.datastore.core.DataStore;
import androidx.datastore.core.handlers.ReplaceFileCorruptionHandler;
import androidx.datastore.preferences.PreferenceDataStoreDelegateKt;
import androidx.datastore.preferences.core.Preferences;
import androidx.datastore.preferences.core.PreferencesFactory;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.oplus.aiunit.vision.ApplicationInfo;
import com.oplus.aiunit.vision.b8i;
import com.oplus.aiunit.vision.ds7;
import com.oplus.aiunit.vision.hr7;
import com.oplus.aiunit.vision.nr7;
import com.oplus.aiunit.vision.os7;
import com.oplus.aiunit.vision.pya;
import com.oplus.aiunit.vision.sze;
import com.oplus.aiunit.vision.u4i;
import com.oplus.aiunit.vision.x4i;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference2Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\b\u0000\u0018\u0000 '2\u00020\u0001:\u0001 B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006B1\b\u0012\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0005\u0010\u0010B)\b\u0016\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u0005\u0010\u0013J\u0013\u0010\u0015\u001a\u00020\u0014H\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u001d\u0010\u001e\u001a\u00020\u00192\u0006\u0010\u001d\u001a\u00020\u001cH\u0002ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010!R\u0011\u0010%\u001a\u00020\u00198F¢\u0006\u0006\u001a\u0004\b#\u0010$R\u0011\u0010\u0018\u001a\u00020\u00178F¢\u0006\u0006\u001a\u0004\b\"\u0010&R\u001a\u0010\u001d\u001a\u00020\u001c8Fø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\u0006\u001a\u0004\b'\u0010(\u0082\u0002\u000f\n\u0002\b\u0019\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006)"}, d2 = {"Lcom/google/firebase/sessions/settings/SessionsSettings;", "", "Lcom/oplus/aiunit/vision/b8i;", "localOverrideSettings", "remoteSettings", "<init>", "(Lcom/oplus/aiunit/vision/b8i;Lcom/oplus/aiunit/vision/b8i;)V", "Landroid/content/Context;", "context", "Lkotlin/coroutines/CoroutineContext;", "blockingDispatcher", "backgroundDispatcher", "Lcom/oplus/aiunit/vision/ds7;", "firebaseInstallationsApi", "Lcom/oplus/aiunit/vision/sl0;", "appInfo", "(Landroid/content/Context;Lkotlin/coroutines/CoroutineContext;Lkotlin/coroutines/CoroutineContext;Lcom/oplus/aiunit/vision/ds7;Lcom/oplus/aiunit/vision/sl0;)V", "Lcom/oplus/aiunit/vision/nr7;", "firebaseApp", "(Lcom/oplus/aiunit/vision/nr7;Lkotlin/coroutines/CoroutineContext;Lkotlin/coroutines/CoroutineContext;Lcom/oplus/aiunit/vision/ds7;)V", "", "g", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "samplingRate", "", "e", "(D)Z", "Lkotlin/time/Duration;", "sessionRestartTimeout", "f", "(J)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/oplus/aiunit/vision/b8i;", "b", "d", "()Z", "sessionsEnabled", "()D", "c", "()J", "com.google.firebase-firebase-sessions"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class SessionsSettings {

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final ReadOnlyProperty<Context, DataStore<Preferences>> d = PreferenceDataStoreDelegateKt.preferencesDataStore$default(u4i.a.b(), new ReplaceFileCorruptionHandler(new Function1<CorruptionException, Preferences>() { // from class: com.google.firebase.sessions.settings.SessionsSettings$Companion$dataStore$2
        @Override // kotlin.jvm.functions.Function1
        @NotNull
        public final Preferences invoke(@NotNull CorruptionException ex) {
            Intrinsics.checkNotNullParameter(ex, "ex");
            Log.w("SessionsSettings", "CorruptionException in settings DataStore in " + sze.a.e() + '.', ex);
            return PreferencesFactory.createEmpty();
        }
    }), null, null, 12, null);

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final b8i localOverrideSettings;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final b8i remoteSettings;

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R%\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\n0\t*\u00020\b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/google/firebase/sessions/settings/SessionsSettings$a;", "", "<init>", "()V", "Lcom/google/firebase/sessions/settings/SessionsSettings;", "c", "()Lcom/google/firebase/sessions/settings/SessionsSettings;", "instance", "Landroid/content/Context;", "Landroidx/datastore/core/DataStore;", "Landroidx/datastore/preferences/core/Preferences;", "dataStore$delegate", "Lkotlin/properties/ReadOnlyProperty;", "b", "(Landroid/content/Context;)Landroidx/datastore/core/DataStore;", "dataStore", "", "TAG", "Ljava/lang/String;", "com.google.firebase-firebase-sessions"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* renamed from: com.google.firebase.sessions.settings.SessionsSettings$a, reason: from kotlin metadata */
    public static final class Companion {
        public static final /* synthetic */ KProperty<Object>[] a = {Reflection.property2(new PropertyReference2Impl(Companion.class, "dataStore", "getDataStore(Landroid/content/Context;)Landroidx/datastore/core/DataStore;", 0))};

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final DataStore<Preferences> b(Context context) {
            return (DataStore) SessionsSettings.d.getValue(context, a[0]);
        }

        @NotNull
        public final SessionsSettings c() {
            Object objJ = os7.a(hr7.a).j(SessionsSettings.class);
            Intrinsics.checkNotNullExpressionValue(objJ, "Firebase.app[SessionsSettings::class.java]");
            return (SessionsSettings) objJ;
        }

        public Companion() {
        }
    }

    public SessionsSettings(@NotNull b8i localOverrideSettings, @NotNull b8i remoteSettings) {
        Intrinsics.checkNotNullParameter(localOverrideSettings, "localOverrideSettings");
        Intrinsics.checkNotNullParameter(remoteSettings, "remoteSettings");
        this.localOverrideSettings = localOverrideSettings;
        this.remoteSettings = remoteSettings;
    }

    public final double b() {
        Double dA = this.localOverrideSettings.a();
        if (dA != null) {
            double dDoubleValue = dA.doubleValue();
            if (e(dDoubleValue)) {
                return dDoubleValue;
            }
        }
        Double dA2 = this.remoteSettings.a();
        if (dA2 == null) {
            return 1.0d;
        }
        double dDoubleValue2 = dA2.doubleValue();
        if (e(dDoubleValue2)) {
            return dDoubleValue2;
        }
        return 1.0d;
    }

    public final long c() {
        Duration durationD = this.localOverrideSettings.d();
        if (durationD != null) {
            long rawValue = durationD.getRawValue();
            if (f(rawValue)) {
                return rawValue;
            }
        }
        Duration durationD2 = this.remoteSettings.d();
        if (durationD2 != null) {
            long rawValue2 = durationD2.getRawValue();
            if (f(rawValue2)) {
                return rawValue2;
            }
        }
        Duration.Companion companion = Duration.INSTANCE;
        return DurationKt.toDuration(30, DurationUnit.MINUTES);
    }

    public final boolean d() {
        Boolean boolC = this.localOverrideSettings.c();
        if (boolC != null) {
            return boolC.booleanValue();
        }
        Boolean boolC2 = this.remoteSettings.c();
        if (boolC2 != null) {
            return boolC2.booleanValue();
        }
        return true;
    }

    public final boolean e(double samplingRate) {
        return AudioStats.AUDIO_AMPLITUDE_NONE <= samplingRate && samplingRate <= 1.0d;
    }

    public final boolean f(long sessionRestartTimeout) {
        return Duration.m6240isPositiveimpl(sessionRestartTimeout) && Duration.m6235isFiniteimpl(sessionRestartTimeout);
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0057, code lost:
    
        if (r5.b(r0) == r1) goto L21;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(@NotNull Continuation<? super Unit> continuation) {
        SessionsSettings$updateSettings$1 sessionsSettings$updateSettings$1;
        if (continuation instanceof SessionsSettings$updateSettings$1) {
            sessionsSettings$updateSettings$1 = (SessionsSettings$updateSettings$1) continuation;
            int i = sessionsSettings$updateSettings$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                sessionsSettings$updateSettings$1.label = i - Integer.MIN_VALUE;
            } else {
                sessionsSettings$updateSettings$1 = new SessionsSettings$updateSettings$1(this, continuation);
            }
        }
        Object obj = sessionsSettings$updateSettings$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = sessionsSettings$updateSettings$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            b8i b8iVar = this.localOverrideSettings;
            sessionsSettings$updateSettings$1.L$0 = this;
            sessionsSettings$updateSettings$1.label = 1;
            if (b8iVar.b(sessionsSettings$updateSettings$1) != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Unit.INSTANCE;
        }
        this = (SessionsSettings) sessionsSettings$updateSettings$1.L$0;
        ResultKt.throwOnFailure(obj);
        b8i b8iVar2 = this.remoteSettings;
        sessionsSettings$updateSettings$1.L$0 = null;
        sessionsSettings$updateSettings$1.label = 2;
    }

    public SessionsSettings(Context context, CoroutineContext coroutineContext, CoroutineContext coroutineContext2, ds7 ds7Var, ApplicationInfo applicationInfo) {
        this(new pya(context), new RemoteSettings(coroutineContext2, ds7Var, applicationInfo, new RemoteSettingsFetcher(applicationInfo, coroutineContext, null, 4, null), INSTANCE.b(context)));
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public SessionsSettings(@NotNull nr7 firebaseApp, @NotNull CoroutineContext blockingDispatcher, @NotNull CoroutineContext backgroundDispatcher, @NotNull ds7 firebaseInstallationsApi) {
        Intrinsics.checkNotNullParameter(firebaseApp, "firebaseApp");
        Intrinsics.checkNotNullParameter(blockingDispatcher, "blockingDispatcher");
        Intrinsics.checkNotNullParameter(backgroundDispatcher, "backgroundDispatcher");
        Intrinsics.checkNotNullParameter(firebaseInstallationsApi, "firebaseInstallationsApi");
        Context contextK = firebaseApp.k();
        Intrinsics.checkNotNullExpressionValue(contextK, "firebaseApp.applicationContext");
        this(contextK, blockingDispatcher, backgroundDispatcher, firebaseInstallationsApi, x4i.a.b(firebaseApp));
    }
}
