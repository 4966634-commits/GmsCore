package androidx.room.guava;

import android.annotation.SuppressLint;
import android.os.CancellationSignal;
import androidx.annotation.RestrictTo;
import androidx.arch.core.executor.ArchTaskExecutor;
import androidx.concurrent.futures.ResolvableFuture;
import androidx.exifinterface.media.ExifInterface;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.guava.GuavaRoom;
import androidx.room.util.DBUtil;
import androidx.sqlite.SQLiteConnection;
import androidx.sqlite.db.SupportSQLiteQuery;
import com.oplus.aiunit.vision.dwa;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.guava.ListenableFutureKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000F\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\u001aE\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\t\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00032\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00028\u00000\u0006¢\u0006\u0004\b\n\u0010\u000b\u001a9\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\t\"\u0004\b\u0000\u0010\u00002\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\n\u0010\u0011\u001aA\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\t\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0012\u001a\u00020\u00012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\n\u0010\u0013\u001aI\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\t\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0012\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u00032\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\n\u0010\u0014\u001aS\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\t\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0012\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u00032\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u00032\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0007¢\u0006\u0004\b\n\u0010\u0017\u001aS\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\t\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0012\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u00032\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\f2\u0006\u0010\u000f\u001a\u00020\u00182\u0006\u0010\u0010\u001a\u00020\u00032\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0007¢\u0006\u0004\b\n\u0010\u0019\u001aK\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\t\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u001b\u001a\u00020\u001a2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\f2\u0006\u0010\u000f\u001a\u00020\u00182\u0006\u0010\u0010\u001a\u00020\u00032\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0004\b\n\u0010\u001c\u001a1\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\t\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0012\u001a\u00020\u00012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\fH\u0007¢\u0006\u0004\b\n\u0010\u001d\u001a9\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\t\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0012\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u00032\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\fH\u0007¢\u0006\u0004\b\n\u0010\u001e\u001a1\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\t\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u001b\u001a\u00020\u001a2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\fH\u0002¢\u0006\u0004\b\n\u0010\u001f\u001a\u001f\u0010!\u001a\u00020\u001a2\u0006\u0010 \u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0003H\u0002¢\u0006\u0004\b!\u0010\"\"\u0014\u0010#\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$¨\u0006%"}, d2 = {ExifInterface.GPS_DIRECTION_TRUE, "Landroidx/room/RoomDatabase;", "db", "", "isReadOnly", "inTransaction", "Lkotlin/Function1;", "Landroidx/sqlite/SQLiteConnection;", "block", "Lcom/oplus/aiunit/vision/dwa;", "createListenableFuture", "(Landroidx/room/RoomDatabase;ZZLkotlin/jvm/functions/Function1;)Lcom/oplus/aiunit/vision/dwa;", "Ljava/util/concurrent/Callable;", "callable", "Landroidx/room/RoomSQLiteQuery;", "query", "releaseQuery", "(Ljava/util/concurrent/Callable;Landroidx/room/RoomSQLiteQuery;Z)Lcom/oplus/aiunit/vision/dwa;", "roomDatabase", "(Landroidx/room/RoomDatabase;Ljava/util/concurrent/Callable;Landroidx/room/RoomSQLiteQuery;Z)Lcom/oplus/aiunit/vision/dwa;", "(Landroidx/room/RoomDatabase;ZLjava/util/concurrent/Callable;Landroidx/room/RoomSQLiteQuery;Z)Lcom/oplus/aiunit/vision/dwa;", "Landroid/os/CancellationSignal;", "cancellationSignal", "(Landroidx/room/RoomDatabase;ZLjava/util/concurrent/Callable;Landroidx/room/RoomSQLiteQuery;ZLandroid/os/CancellationSignal;)Lcom/oplus/aiunit/vision/dwa;", "Landroidx/sqlite/db/SupportSQLiteQuery;", "(Landroidx/room/RoomDatabase;ZLjava/util/concurrent/Callable;Landroidx/sqlite/db/SupportSQLiteQuery;ZLandroid/os/CancellationSignal;)Lcom/oplus/aiunit/vision/dwa;", "Ljava/util/concurrent/Executor;", "executor", "(Ljava/util/concurrent/Executor;Ljava/util/concurrent/Callable;Landroidx/sqlite/db/SupportSQLiteQuery;ZLandroid/os/CancellationSignal;)Lcom/oplus/aiunit/vision/dwa;", "(Landroidx/room/RoomDatabase;Ljava/util/concurrent/Callable;)Lcom/oplus/aiunit/vision/dwa;", "(Landroidx/room/RoomDatabase;ZLjava/util/concurrent/Callable;)Lcom/oplus/aiunit/vision/dwa;", "(Ljava/util/concurrent/Executor;Ljava/util/concurrent/Callable;)Lcom/oplus/aiunit/vision/dwa;", "database", "getExecutor", "(Landroidx/room/RoomDatabase;Z)Ljava/util/concurrent/Executor;", "directExecutor", "Ljava/util/concurrent/Executor;", "room-guava_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
@JvmName(name = "GuavaRoom")
/* loaded from: classes9.dex */
public final class GuavaRoom {

    @NotNull
    private static final Executor directExecutor = new Executor() { // from class: com.oplus.aiunit.vision.ok8
        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            runnable.run();
        }
    };

    /* JADX INFO: Add missing generic type declarations: [T] */
    @Metadata(d1 = {"\u0000\b\n\u0002\b\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", ExifInterface.GPS_DIRECTION_TRUE, "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "androidx.room.guava.GuavaRoom$createListenableFuture$1", f = "GuavaRoom.kt", i = {}, l = {50}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: androidx.room.guava.GuavaRoom$createListenableFuture$1, reason: invalid class name */
    public static final class AnonymousClass1<T> extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super T>, Object> {
        final /* synthetic */ Function1<SQLiteConnection, T> $block;
        final /* synthetic */ RoomDatabase $db;
        final /* synthetic */ boolean $inTransaction;
        final /* synthetic */ boolean $isReadOnly;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass1(RoomDatabase roomDatabase, boolean z, boolean z2, Function1<? super SQLiteConnection, ? extends T> function1, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$db = roomDatabase;
            this.$isReadOnly = z;
            this.$inTransaction = z2;
            this.$block = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$db, this.$isReadOnly, this.$inTransaction, this.$block, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            RoomDatabase roomDatabase = this.$db;
            boolean z = this.$isReadOnly;
            boolean z2 = this.$inTransaction;
            Function1<SQLiteConnection, T> function1 = this.$block;
            this.label = 1;
            Object objPerformSuspending = DBUtil.performSuspending(roomDatabase, z, z2, function1, this);
            return objPerformSuspending == coroutine_suspended ? coroutine_suspended : objPerformSuspending;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super T> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    @NotNull
    public static final <T> dwa<T> createListenableFuture(@NotNull RoomDatabase db, boolean z, boolean z2, @NotNull Function1<? super SQLiteConnection, ? extends T> block) {
        Intrinsics.checkNotNullParameter(db, "db");
        Intrinsics.checkNotNullParameter(block, "block");
        return ListenableFutureKt.future$default(db.getCoroutineScope(), null, null, new AnonymousClass1(db, z, z2, block, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void createListenableFuture$lambda$0(dwa dwaVar, CancellationSignal cancellationSignal) {
        if (dwaVar.isCancelled()) {
            cancellationSignal.cancel();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void createListenableFuture$lambda$1(SupportSQLiteQuery supportSQLiteQuery) {
        if (supportSQLiteQuery instanceof RoomSQLiteQuery) {
            ((RoomSQLiteQuery) supportSQLiteQuery).release();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void createListenableFuture$lambda$2(Callable callable, ResolvableFuture resolvableFuture) {
        try {
            resolvableFuture.set(callable.call());
        } catch (Throwable th) {
            resolvableFuture.setException(th);
        }
    }

    private static final Executor getExecutor(RoomDatabase roomDatabase, boolean z) {
        return z ? roomDatabase.getTransactionExecutor() : roomDatabase.getQueryExecutor();
    }

    @Deprecated(message = "No longer used by generated code.")
    @SuppressLint({"LambdaLast"})
    @NotNull
    public static final <T> dwa<T> createListenableFuture(@NotNull Callable<T> callable, @NotNull RoomSQLiteQuery query, boolean z) {
        Intrinsics.checkNotNullParameter(callable, "callable");
        Intrinsics.checkNotNullParameter(query, "query");
        Executor iOThreadExecutor = ArchTaskExecutor.getIOThreadExecutor();
        Intrinsics.checkNotNullExpressionValue(iOThreadExecutor, "getIOThreadExecutor()");
        return createListenableFuture(iOThreadExecutor, callable, query, z, (CancellationSignal) null);
    }

    @Deprecated(message = "No longer used by generated code.")
    @SuppressLint({"LambdaLast"})
    @NotNull
    public static final <T> dwa<T> createListenableFuture(@NotNull RoomDatabase roomDatabase, @NotNull Callable<T> callable, @NotNull RoomSQLiteQuery query, boolean z) {
        Intrinsics.checkNotNullParameter(roomDatabase, "roomDatabase");
        Intrinsics.checkNotNullParameter(callable, "callable");
        Intrinsics.checkNotNullParameter(query, "query");
        return createListenableFuture(roomDatabase.getQueryExecutor(), callable, query, z, (CancellationSignal) null);
    }

    @Deprecated(message = "No longer used by generated code.")
    @SuppressLint({"LambdaLast"})
    @NotNull
    public static final <T> dwa<T> createListenableFuture(@NotNull RoomDatabase roomDatabase, boolean z, @NotNull Callable<T> callable, @NotNull RoomSQLiteQuery query, boolean z2) {
        Intrinsics.checkNotNullParameter(roomDatabase, "roomDatabase");
        Intrinsics.checkNotNullParameter(callable, "callable");
        Intrinsics.checkNotNullParameter(query, "query");
        return createListenableFuture(getExecutor(roomDatabase, z), callable, query, z2, (CancellationSignal) null);
    }

    @Deprecated(message = "No longer used by generated code.")
    @SuppressLint({"LambdaLast"})
    @NotNull
    public static final <T> dwa<T> createListenableFuture(@NotNull RoomDatabase roomDatabase, boolean z, @NotNull Callable<T> callable, @NotNull RoomSQLiteQuery query, boolean z2, @Nullable CancellationSignal cancellationSignal) {
        Intrinsics.checkNotNullParameter(roomDatabase, "roomDatabase");
        Intrinsics.checkNotNullParameter(callable, "callable");
        Intrinsics.checkNotNullParameter(query, "query");
        return createListenableFuture(getExecutor(roomDatabase, z), callable, query, z2, cancellationSignal);
    }

    @Deprecated(message = "No longer used by generated code.")
    @SuppressLint({"LambdaLast"})
    @NotNull
    public static final <T> dwa<T> createListenableFuture(@NotNull RoomDatabase roomDatabase, boolean z, @NotNull Callable<T> callable, @NotNull SupportSQLiteQuery query, boolean z2, @Nullable CancellationSignal cancellationSignal) {
        Intrinsics.checkNotNullParameter(roomDatabase, "roomDatabase");
        Intrinsics.checkNotNullParameter(callable, "callable");
        Intrinsics.checkNotNullParameter(query, "query");
        return createListenableFuture(getExecutor(roomDatabase, z), callable, query, z2, cancellationSignal);
    }

    private static final <T> dwa<T> createListenableFuture(Executor executor, Callable<T> callable, final SupportSQLiteQuery supportSQLiteQuery, boolean z, final CancellationSignal cancellationSignal) {
        final dwa<T> dwaVarCreateListenableFuture = createListenableFuture(executor, callable);
        if (cancellationSignal != null) {
            dwaVarCreateListenableFuture.addListener(new Runnable() { // from class: com.oplus.aiunit.vision.pk8
                @Override // java.lang.Runnable
                public final void run() {
                    GuavaRoom.createListenableFuture$lambda$0(dwaVarCreateListenableFuture, cancellationSignal);
                }
            }, directExecutor);
        }
        if (z) {
            dwaVarCreateListenableFuture.addListener(new Runnable() { // from class: com.oplus.aiunit.vision.qk8
                @Override // java.lang.Runnable
                public final void run() {
                    GuavaRoom.createListenableFuture$lambda$1(supportSQLiteQuery);
                }
            }, directExecutor);
        }
        return dwaVarCreateListenableFuture;
    }

    @Deprecated(message = "No longer used by generated code.")
    @NotNull
    public static final <T> dwa<T> createListenableFuture(@NotNull RoomDatabase roomDatabase, @NotNull Callable<T> callable) {
        Intrinsics.checkNotNullParameter(roomDatabase, "roomDatabase");
        Intrinsics.checkNotNullParameter(callable, "callable");
        return createListenableFuture(getExecutor(roomDatabase, false), callable);
    }

    @Deprecated(message = "No longer used by generated code.")
    @NotNull
    public static final <T> dwa<T> createListenableFuture(@NotNull RoomDatabase roomDatabase, boolean z, @NotNull Callable<T> callable) {
        Intrinsics.checkNotNullParameter(roomDatabase, "roomDatabase");
        Intrinsics.checkNotNullParameter(callable, "callable");
        return createListenableFuture(getExecutor(roomDatabase, z), callable);
    }

    private static final <T> dwa<T> createListenableFuture(Executor executor, final Callable<T> callable) {
        final ResolvableFuture future = ResolvableFuture.create();
        executor.execute(new Runnable() { // from class: com.oplus.aiunit.vision.rk8
            @Override // java.lang.Runnable
            public final void run() {
                GuavaRoom.createListenableFuture$lambda$2(callable, future);
            }
        });
        Intrinsics.checkNotNullExpressionValue(future, "future");
        return future;
    }
}
