package com.heytap.health.base.sp;

import android.content.Context;
import androidx.autofill.HintConstants;
import androidx.datastore.core.CorruptionException;
import androidx.datastore.core.DataMigration;
import androidx.datastore.core.DataStore;
import androidx.datastore.core.MultiProcessDataStoreFactory;
import androidx.datastore.core.handlers.ReplaceFileCorruptionHandler;
import androidx.datastore.preferences.core.Preferences;
import androidx.datastore.preferences.core.PreferencesFactory;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.health.base.sp.MultiProgressDataStoreRepository;
import com.heytap.health.base.task.ThreadUtils;
import com.oplus.aiunit.vision.c0f;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.fw8;
import com.oplus.aiunit.vision.iw8;
import com.oplus.aiunit.vision.ml0;
import com.oplus.aiunit.vision.pqc;
import com.oplus.aiunit.vision.v2b;
import java.io.File;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.function.Supplier;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineName;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.TimeoutCancellationException;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0014\u0018\u0000 ?2\u00020\u0001:\u00018B\u0019\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J)\u0010\r\u001a\u00020\f2\b\u0010\b\u001a\u0004\u0018\u00010\u00042\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tH\u0002¢\u0006\u0004\b\r\u0010\u000eJ/\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\n0\u000f2\b\u0010\b\u001a\u0004\u0018\u00010\u00042\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J@\u0010\u001c\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u00162'\u0010\u001b\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0018\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0019\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0017¢\u0006\u0002\b\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010\u001f\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u0004¢\u0006\u0004\b\u001f\u0010 J\u001d\u0010\"\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u00042\u0006\u0010!\u001a\u00020\u0004¢\u0006\u0004\b\"\u0010#J\u0015\u0010%\u001a\u00020$2\u0006\u0010\u001e\u001a\u00020\u0004¢\u0006\u0004\b%\u0010&J\u001d\u0010'\u001a\u00020$2\u0006\u0010\u001e\u001a\u00020\u00042\u0006\u0010!\u001a\u00020$¢\u0006\u0004\b'\u0010(J\u001d\u0010*\u001a\u00020)2\u0006\u0010\u001e\u001a\u00020\u00042\u0006\u0010!\u001a\u00020)¢\u0006\u0004\b*\u0010+J\u001d\u0010-\u001a\u00020,2\u0006\u0010\u001e\u001a\u00020\u00042\u0006\u0010!\u001a\u00020,¢\u0006\u0004\b-\u0010.J\u001f\u00100\u001a\u00020\f2\u0006\u0010\u001e\u001a\u00020\u00042\b\u0010/\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b0\u00101J\u001d\u00102\u001a\u00020\f2\u0006\u0010\u001e\u001a\u00020\u00042\u0006\u0010/\u001a\u00020,¢\u0006\u0004\b2\u00103J\u001d\u00104\u001a\u00020\f2\u0006\u0010\u001e\u001a\u00020\u00042\u0006\u0010/\u001a\u00020)¢\u0006\u0004\b4\u00105J\u001d\u00106\u001a\u00020\f2\u0006\u0010\u001e\u001a\u00020\u00042\u0006\u0010/\u001a\u00020$¢\u0006\u0004\b6\u00107R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;R\u001c\u0010>\u001a\b\u0012\u0004\u0012\u00020\n0\u000f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b<\u0010=¨\u0006@"}, d2 = {"Lcom/heytap/health/base/sp/MultiProgressDataStoreRepository;", "", "Landroid/content/Context;", "context", "", "spName", "<init>", "(Landroid/content/Context;Ljava/lang/String;)V", HintConstants.AUTOFILL_HINT_PASSWORD, "Landroidx/datastore/core/DataMigration;", "Landroidx/datastore/preferences/core/Preferences;", "migration", "", TtmlNode.TAG_P, "(Ljava/lang/String;Landroidx/datastore/core/DataMigration;)V", "Landroidx/datastore/core/DataStore;", "g", "(Ljava/lang/String;Landroidx/datastore/core/DataMigration;)Landroidx/datastore/core/DataStore;", "Landroidx/datastore/core/CorruptionException;", "ex", "u", "(Landroidx/datastore/core/CorruptionException;)V", ExifInterface.GPS_DIRECTION_TRUE, "Lkotlin/Function2;", "Lkotlinx/coroutines/CoroutineScope;", "Lkotlin/coroutines/Continuation;", "Lkotlin/ExtensionFunctionType;", "block", "v", "(Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;", "key", "n", "(Ljava/lang/String;)Ljava/lang/String;", "default", "o", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "", "k", "(Ljava/lang/String;)I", CmcdData.STREAM_TYPE_LIVE, "(Ljava/lang/String;I)I", "", CmcdData.OBJECT_TYPE_MANIFEST, "(Ljava/lang/String;J)J", "", "j", "(Ljava/lang/String;Z)Z", "value", "t", "(Ljava/lang/String;Ljava/lang/String;)V", "q", "(Ljava/lang/String;Z)V", CmcdData.STREAMING_FORMAT_SS, "(Ljava/lang/String;J)V", "r", "(Ljava/lang/String;I)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Landroid/content/Context;", "b", "Ljava/lang/String;", "c", "Landroidx/datastore/core/DataStore;", "dataStore", "d", "lib_base_overseasRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMultiProgressDataStoreRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MultiProgressDataStoreRepository.kt\ncom/heytap/health/base/sp/MultiProgressDataStoreRepository\n+ 2 CoroutineExceptionHandler.kt\nkotlinx/coroutines/CoroutineExceptionHandlerKt\n*L\n1#1,871:1\n48#2,4:872\n*S KotlinDebug\n*F\n+ 1 MultiProgressDataStoreRepository.kt\ncom/heytap/health/base/sp/MultiProgressDataStoreRepository\n*L\n634#1:872,4\n*E\n"})
/* loaded from: classes8.dex */
public final class MultiProgressDataStoreRepository {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static volatile Map<String, MultiProgressDataStoreRepository> e = new LinkedHashMap();

    @NotNull
    public static final ExecutorService f;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Context context;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final String spName;

    /* renamed from: c, reason: from kotlin metadata */
    public DataStore<Preferences> dataStore;

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ5\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u00062\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f¢\u0006\u0004\b\u000f\u0010\u0010R\"\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\b0\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/heytap/health/base/sp/MultiProgressDataStoreRepository$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "spName", "Lcom/heytap/health/base/sp/MultiProgressDataStoreRepository;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/content/Context;Ljava/lang/String;)Lcom/heytap/health/base/sp/MultiProgressDataStoreRepository;", HintConstants.AUTOFILL_HINT_PASSWORD, "Landroidx/datastore/core/DataMigration;", "Landroidx/datastore/preferences/core/Preferences;", "migration", "b", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Landroidx/datastore/core/DataMigration;)Lcom/heytap/health/base/sp/MultiProgressDataStoreRepository;", "", "mCache", "Ljava/util/Map;", "lib_base_overseasRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.base.sp.MultiProgressDataStoreRepository$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final MultiProgressDataStoreRepository a(@NotNull Context context, @NotNull String spName) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(spName, "spName");
            return b(context, spName, "", null);
        }

        @NotNull
        public final MultiProgressDataStoreRepository b(@NotNull Context context, @NotNull String spName, @NotNull String password, @Nullable DataMigration<Preferences> migration) {
            Object obj;
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(spName, "spName");
            Intrinsics.checkNotNullParameter(password, "password");
            Object obj2 = MultiProgressDataStoreRepository.e.get(spName);
            if (obj2 == null) {
                synchronized (MultiProgressDataStoreRepository.class) {
                    try {
                        Object obj3 = MultiProgressDataStoreRepository.e.get(spName);
                        obj = obj3;
                        if (obj3 == null) {
                            MultiProgressDataStoreRepository multiProgressDataStoreRepository = new MultiProgressDataStoreRepository(context, spName, null);
                            multiProgressDataStoreRepository.p(password, migration);
                            MultiProgressDataStoreRepository.e.put(spName, multiProgressDataStoreRepository);
                            obj = multiProgressDataStoreRepository;
                        }
                        Unit unit = Unit.INSTANCE;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                obj2 = obj;
            }
            return (MultiProgressDataStoreRepository) obj2;
        }

        public Companion() {
        }
    }

    @Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u00012\u00020\u0002J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n¸\u0006\u0000"}, d2 = {"kotlinx/coroutines/CoroutineExceptionHandlerKt$CoroutineExceptionHandler$1", "Lkotlin/coroutines/AbstractCoroutineContextElement;", "Lkotlinx/coroutines/CoroutineExceptionHandler;", "Lkotlin/coroutines/CoroutineContext;", "context", "", "exception", "", "handleException", "(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Throwable;)V", "kotlinx-coroutines-core"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nCoroutineExceptionHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CoroutineExceptionHandler.kt\nkotlinx/coroutines/CoroutineExceptionHandlerKt$CoroutineExceptionHandler$1\n+ 2 MultiProgressDataStoreRepository.kt\ncom/heytap/health/base/sp/MultiProgressDataStoreRepository\n*L\n1#1,110:1\n635#2,9:111\n*E\n"})
    public static final class b extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
        public final /* synthetic */ Object i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(CoroutineExceptionHandler.Companion companion, Object obj) {
            super(companion);
            this.i = obj;
        }

        @Override // kotlinx.coroutines.CoroutineExceptionHandler
        public void handleException(@NotNull CoroutineContext context, @NotNull Throwable exception) {
            f2b.g("DataStoreRepository", "CoroutineExceptionHandler got " + exception);
            synchronized (this.i) {
                this.i.notifyAll();
                Unit unit = Unit.INSTANCE;
            }
            if (!ml0.p()) {
                throw new RuntimeException(exception.getMessage(), exception);
            }
        }
    }

    static {
        ExecutorService executorServiceD = iw8.d("DataStore");
        Intrinsics.checkNotNullExpressionValue(executorServiceD, "newSingleAliveThreadExecutor(...)");
        f = executorServiceD;
    }

    public /* synthetic */ MultiProgressDataStoreRepository(Context context, String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, str);
    }

    public static final Preferences h(MultiProgressDataStoreRepository multiProgressDataStoreRepository, CorruptionException ex) {
        Intrinsics.checkNotNullParameter(ex, "ex");
        f2b.h("DataStoreRepository", "produceNewData", ex);
        multiProgressDataStoreRepository.u(ex);
        if (ml0.p()) {
            return PreferencesFactory.createMutable(new Preferences.Pair[0]);
        }
        throw new RuntimeException(ex.getMessage(), ex);
    }

    public static final File i(MultiProgressDataStoreRepository multiProgressDataStoreRepository) {
        String str = multiProgressDataStoreRepository.context.getFilesDir().getPath() + "/datastore/" + multiProgressDataStoreRepository.spName + ".preferences_pb";
        File file = new File(str);
        f2b.o("DataStoreRepository", "produceFile path is " + str + ", length " + file.length());
        return file;
    }

    public static final Object w(Function2 function2) {
        try {
            return BuildersKt__BuildersKt.runBlocking$default(null, new MultiProgressDataStoreRepository$runBlockingInner$future$1$1(function2, null), 1, null);
        } catch (Exception e2) {
            f2b.h("DataStoreRepository", "runBlockingInner e " + e2, e2);
            v2b.c("DataStoreRepository", "runBlockingInner\n" + f2b.m(e2));
            return null;
        }
    }

    public final DataStore<Preferences> g(String password, DataMigration<Preferences> migration) {
        ArrayList arrayList = new ArrayList();
        if (migration != null) {
            arrayList.add(migration);
        }
        return MultiProcessDataStoreFactory.create$default(MultiProcessDataStoreFactory.INSTANCE, new EncryptedPreferenceSerializer(password), new ReplaceFileCorruptionHandler(new Function1() { // from class: com.oplus.aiunit.vision.clc
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MultiProgressDataStoreRepository.h(this.i, (CorruptionException) obj);
            }
        }), arrayList, null, new Function0() { // from class: com.oplus.aiunit.vision.dlc
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return MultiProgressDataStoreRepository.i(this.i);
            }
        }, 8, null);
    }

    public final boolean j(@NotNull String key, boolean z) {
        Intrinsics.checkNotNullParameter(key, "key");
        Boolean bool = (Boolean) v(new MultiProgressDataStoreRepository$getBoolean$value$1(this, key, null));
        return bool != null ? bool.booleanValue() : z;
    }

    public final int k(@NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return l(key, -1);
    }

    public final int l(@NotNull String key, int i) {
        Intrinsics.checkNotNullParameter(key, "key");
        Integer num = (Integer) v(new MultiProgressDataStoreRepository$getInt$value$1(this, key, null));
        return num != null ? num.intValue() : i;
    }

    public final long m(@NotNull String key, long j) {
        Intrinsics.checkNotNullParameter(key, "key");
        Long l = (Long) v(new MultiProgressDataStoreRepository$getLong$value$1(this, key, null));
        return l != null ? l.longValue() : j;
    }

    @NotNull
    public final String n(@NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return o(key, "");
    }

    @NotNull
    public final String o(@NotNull String key, @NotNull String str) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(str, "default");
        String str2 = (String) v(new MultiProgressDataStoreRepository$getString$value$1(this, key, null));
        return str2 == null ? str : str2;
    }

    public final void p(String password, DataMigration<Preferences> migration) {
        this.dataStore = g(password, migration);
    }

    public final void q(@NotNull String key, boolean value) {
        Intrinsics.checkNotNullParameter(key, "key");
        v(new MultiProgressDataStoreRepository$putBoolean$1(this, key, value, null));
    }

    public final void r(@NotNull String key, int value) {
        Intrinsics.checkNotNullParameter(key, "key");
        v(new MultiProgressDataStoreRepository$putInt$1(this, key, value, null));
    }

    public final void s(@NotNull String key, long value) {
        Intrinsics.checkNotNullParameter(key, "key");
        v(new MultiProgressDataStoreRepository$putLong$1(this, key, value, null));
    }

    public final void t(@NotNull String key, @Nullable String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        v(new MultiProgressDataStoreRepository$putString$1(this, value, key, null));
    }

    public final void u(CorruptionException ex) {
        f2b.h("DataStoreRepository", "reportCorruptionError " + ex.getMessage(), ex);
        pqc.c().a("type", "DataStoreCorruptionError").a("process", c0f.a()).a("message", ex.getMessage()).b();
    }

    public final <T> T v(final Function2<? super CoroutineScope, ? super Continuation<? super T>, ? extends Object> block) {
        if (ThreadUtils.isMainThread()) {
            CompletableFuture completableFutureSupplyAsync = CompletableFuture.supplyAsync(new Supplier() { // from class: com.oplus.aiunit.vision.blc
                @Override // java.util.function.Supplier
                public final Object get() {
                    return MultiProgressDataStoreRepository.w(block);
                }
            }, f);
            try {
                return (T) completableFutureSupplyAsync.get(ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS, TimeUnit.MILLISECONDS);
            } catch (TimeoutException unused) {
                completableFutureSupplyAsync.cancel(true);
                f2b.v("DataStoreRepository", "DataStore operation timeout after 2000ms");
                return null;
            } catch (Exception e2) {
                f2b.h("DataStoreRepository", "DataStore operation error: " + e2, e2);
                return null;
            }
        }
        try {
            return (T) BuildersKt__BuildersKt.runBlocking$default(null, new MultiProgressDataStoreRepository$runBlockingInner$1(block, null), 1, null);
        } catch (Exception e3) {
            f2b.h("DataStoreRepository", "runBlockingInner e " + e3, e3);
            v2b.c("DataStoreRepository", "runBlockingInner\n" + f2b.m(e3));
            if (e3 instanceof TimeoutCancellationException) {
                f2b.o("DataStoreRepository", "runBlockingInner timeout");
            } else if (!ml0.p()) {
                throw new RuntimeException(e3.getMessage(), e3);
            }
            Object obj = new Object();
            CoroutineScope CoroutineScope = CoroutineScopeKt.CoroutineScope(fw8.a.e().plus(new CoroutineName("DataStoreRepository")).plus(new b(CoroutineExceptionHandler.INSTANCE, obj)));
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            try {
                BuildersKt__Builders_commonKt.launch$default(CoroutineScope, null, null, new MultiProgressDataStoreRepository$runBlockingInner$2(objectRef, block, obj, null), 3, null);
                synchronized (obj) {
                    f2b.o("DataStoreRepository", "runBlockingInner wait");
                    obj.wait(1000L);
                    f2b.o("DataStoreRepository", "runBlockingInner wakeup");
                    Unit unit = Unit.INSTANCE;
                    CoroutineScopeKt.cancel$default(CoroutineScope, null, 1, null);
                    return objectRef.element;
                }
            } catch (Throwable th) {
                CoroutineScopeKt.cancel$default(CoroutineScope, null, 1, null);
                throw th;
            }
        }
    }

    public MultiProgressDataStoreRepository(Context context, String str) {
        this.context = context;
        this.spName = str;
    }
}
