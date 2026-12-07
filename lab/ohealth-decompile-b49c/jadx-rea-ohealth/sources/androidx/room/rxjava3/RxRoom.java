package androidx.room.rxjava3;

import androidx.annotation.RestrictTo;
import androidx.exifinterface.media.ExifInterface;
import androidx.room.InvalidationTracker;
import androidx.room.RoomDatabase;
import androidx.room.coroutines.FlowUtil;
import androidx.room.rxjava3.RxRoom;
import androidx.room.util.DBUtil;
import androidx.sqlite.SQLiteConnection;
import com.oplus.aiunit.vision.add;
import com.oplus.aiunit.vision.f28;
import com.oplus.aiunit.vision.fqh;
import com.oplus.aiunit.vision.g98;
import com.oplus.aiunit.vision.gli;
import com.oplus.aiunit.vision.j28;
import com.oplus.aiunit.vision.ljb;
import com.oplus.aiunit.vision.lki;
import com.oplus.aiunit.vision.mqh;
import com.oplus.aiunit.vision.ocd;
import com.oplus.aiunit.vision.odd;
import com.oplus.aiunit.vision.q28;
import com.oplus.aiunit.vision.qr;
import com.oplus.aiunit.vision.sk3;
import com.oplus.aiunit.vision.vki;
import com.oplus.aiunit.vision.yib;
import io.reactivex.rxjava3.core.BackpressureStrategy;
import io.reactivex.rxjava3.disposables.a;
import java.util.Arrays;
import java.util.Set;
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
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.rx3.RxCompletableKt;
import kotlinx.coroutines.rx3.RxConvertKt;
import kotlinx.coroutines.rx3.RxMaybeKt;
import kotlinx.coroutines.rx3.RxSingleKt;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\u001aS\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\f\"\b\b\u0000\u0010\u0001*\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0014\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\tH\u0007¢\u0006\u0004\b\r\u0010\u000e\u001aS\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u000f\"\b\b\u0000\u0010\u0001*\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0014\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\tH\u0007¢\u0006\u0004\b\u0010\u0010\u0011\u001aM\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u0013\"\b\b\u0000\u0010\u0001*\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0014\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\tH\u0007¢\u0006\u0004\b\u0014\u0010\u0015\u001a;\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00160\tH\u0007¢\u0006\u0004\b\u0018\u0010\u0019\u001aM\u0010\u001b\u001a\b\u0012\u0004\u0012\u00028\u00000\u001a\"\b\b\u0000\u0010\u0001*\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0014\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\tH\u0007¢\u0006\u0004\b\u001b\u0010\u001c\u001a/\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00000\f2\u0006\u0010\u001d\u001a\u00020\u00022\u0012\u0010\b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00070\u0006\"\u00020\u0007¢\u0006\u0004\b\r\u0010\u001e\u001aM\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\f\"\b\b\u0000\u0010\u0001*\u00020\u00002\u0006\u0010\u001d\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u000e\u0010 \u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u001fH\u0007¢\u0006\u0004\b\r\u0010!\u001a/\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00000\u000f2\u0006\u0010\u001d\u001a\u00020\u00022\u0012\u0010\b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00070\u0006\"\u00020\u0007¢\u0006\u0004\b\u0010\u0010\"\u001aM\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u000f\"\b\b\u0000\u0010\u0001*\u00020\u00002\u0006\u0010\u001d\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u000e\u0010 \u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u001fH\u0007¢\u0006\u0004\b\u0010\u0010#\u001a/\u0010\u001b\u001a\b\u0012\u0004\u0012\u00028\u00000\u001a\"\b\b\u0000\u0010\u0001*\u00020\u00002\u000e\u0010 \u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u001fH\u0007¢\u0006\u0004\b\u001b\u0010$\u001a\u001f\u0010&\u001a\u00020%2\u0006\u0010\u001d\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b&\u0010'\"\u0014\u0010(\u001a\u00020\u00008\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b(\u0010)¨\u0006*"}, d2 = {"", ExifInterface.GPS_DIRECTION_TRUE, "Landroidx/room/RoomDatabase;", "db", "", "inTransaction", "", "", "tableNames", "Lkotlin/Function1;", "Landroidx/sqlite/SQLiteConnection;", "block", "Lcom/oplus/aiunit/vision/f28;", "createFlowable", "(Landroidx/room/RoomDatabase;Z[Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Lcom/oplus/aiunit/vision/f28;", "Lcom/oplus/aiunit/vision/ocd;", "createObservable", "(Landroidx/room/RoomDatabase;Z[Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Lcom/oplus/aiunit/vision/ocd;", "isReadOnly", "Lcom/oplus/aiunit/vision/yib;", "createMaybe", "(Landroidx/room/RoomDatabase;ZZLkotlin/jvm/functions/Function1;)Lcom/oplus/aiunit/vision/yib;", "", "Lcom/oplus/aiunit/vision/sk3;", "createCompletable", "(Landroidx/room/RoomDatabase;ZZLkotlin/jvm/functions/Function1;)Lcom/oplus/aiunit/vision/sk3;", "Lcom/oplus/aiunit/vision/lki;", "createSingle", "(Landroidx/room/RoomDatabase;ZZLkotlin/jvm/functions/Function1;)Lcom/oplus/aiunit/vision/lki;", "database", "(Landroidx/room/RoomDatabase;[Ljava/lang/String;)Lcom/oplus/aiunit/vision/f28;", "Ljava/util/concurrent/Callable;", "callable", "(Landroidx/room/RoomDatabase;Z[Ljava/lang/String;Ljava/util/concurrent/Callable;)Lcom/oplus/aiunit/vision/f28;", "(Landroidx/room/RoomDatabase;[Ljava/lang/String;)Lcom/oplus/aiunit/vision/ocd;", "(Landroidx/room/RoomDatabase;Z[Ljava/lang/String;Ljava/util/concurrent/Callable;)Lcom/oplus/aiunit/vision/ocd;", "(Ljava/util/concurrent/Callable;)Lcom/oplus/aiunit/vision/lki;", "Ljava/util/concurrent/Executor;", "getExecutor", "(Landroidx/room/RoomDatabase;Z)Ljava/util/concurrent/Executor;", "NOTHING", "Ljava/lang/Object;", "room-rxjava3_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
@JvmName(name = "RxRoom")
/* loaded from: classes9.dex */
public final class RxRoom {

    @JvmField
    @NotNull
    public static final Object NOTHING = new Object();

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.room.rxjava3.RxRoom$createCompletable$1", f = "RxRoom.kt", i = {}, l = {94}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: androidx.room.rxjava3.RxRoom$createCompletable$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function1<SQLiteConnection, Unit> $block;
        final /* synthetic */ RoomDatabase $db;
        final /* synthetic */ boolean $inTransaction;
        final /* synthetic */ boolean $isReadOnly;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass1(RoomDatabase roomDatabase, boolean z, boolean z2, Function1<? super SQLiteConnection, Unit> function1, Continuation<? super AnonymousClass1> continuation) {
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
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                RoomDatabase roomDatabase = this.$db;
                boolean z = this.$isReadOnly;
                boolean z2 = this.$inTransaction;
                Function1<SQLiteConnection, Unit> function1 = this.$block;
                this.label = 1;
                if (DBUtil.performSuspending(roomDatabase, z, z2, function1, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    @Metadata(d1 = {"\u0000\f\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u0001H\u0001\"\b\b\u0000\u0010\u0001*\u00020\u0002*\u00020\u0003H\n"}, d2 = {"<anonymous>", ExifInterface.GPS_DIRECTION_TRUE, "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.room.rxjava3.RxRoom$createMaybe$1", f = "RxRoom.kt", i = {}, l = {82}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: androidx.room.rxjava3.RxRoom$createMaybe$1, reason: invalid class name and case insensitive filesystem */
    public static final class C10651<T> extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super T>, Object> {
        final /* synthetic */ Function1<SQLiteConnection, T> $block;
        final /* synthetic */ RoomDatabase $db;
        final /* synthetic */ boolean $inTransaction;
        final /* synthetic */ boolean $isReadOnly;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C10651(RoomDatabase roomDatabase, boolean z, boolean z2, Function1<? super SQLiteConnection, ? extends T> function1, Continuation<? super C10651> continuation) {
            super(2, continuation);
            this.$db = roomDatabase;
            this.$isReadOnly = z;
            this.$inTransaction = z2;
            this.$block = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C10651(this.$db, this.$isReadOnly, this.$inTransaction, this.$block, continuation);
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
            return ((C10651) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    @Metadata(d1 = {"\u0000\f\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u0002H\u0001\"\b\b\u0000\u0010\u0001*\u00020\u0002*\u00020\u0003H\n"}, d2 = {"<anonymous>", ExifInterface.GPS_DIRECTION_TRUE, "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.room.rxjava3.RxRoom$createSingle$1", f = "RxRoom.kt", i = {}, l = {106}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: androidx.room.rxjava3.RxRoom$createSingle$1, reason: invalid class name and case insensitive filesystem */
    public static final class C10671<T> extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super T>, Object> {
        final /* synthetic */ Function1<SQLiteConnection, T> $block;
        final /* synthetic */ RoomDatabase $db;
        final /* synthetic */ boolean $inTransaction;
        final /* synthetic */ boolean $isReadOnly;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C10671(RoomDatabase roomDatabase, boolean z, boolean z2, Function1<? super SQLiteConnection, ? extends T> function1, Continuation<? super C10671> continuation) {
            super(2, continuation);
            this.$db = roomDatabase;
            this.$isReadOnly = z;
            this.$inTransaction = z2;
            this.$block = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C10671(this.$db, this.$isReadOnly, this.$inTransaction, this.$block, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                RoomDatabase roomDatabase = this.$db;
                boolean z = this.$isReadOnly;
                boolean z2 = this.$inTransaction;
                Function1<SQLiteConnection, T> function1 = this.$block;
                this.label = 1;
                obj = DBUtil.performSuspending(roomDatabase, z, z2, function1, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            if (obj != null) {
                return obj;
            }
            throw new EmptyResultSetException("Query returned empty result set.");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super T> continuation) {
            return ((C10671) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    @NotNull
    public static final sk3 createCompletable(@NotNull RoomDatabase db, boolean z, boolean z2, @NotNull Function1<? super SQLiteConnection, Unit> block) {
        Intrinsics.checkNotNullParameter(db, "db");
        Intrinsics.checkNotNullParameter(block, "block");
        return RxCompletableKt.rxCompletable(db.getQueryContext().minusKey(Job.INSTANCE), new AnonymousClass1(db, z, z2, block, null));
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    @NotNull
    public static final <T> f28<T> createFlowable(@NotNull RoomDatabase db, boolean z, @NotNull String[] tableNames, @NotNull Function1<? super SQLiteConnection, ? extends T> block) {
        Intrinsics.checkNotNullParameter(db, "db");
        Intrinsics.checkNotNullParameter(tableNames, "tableNames");
        Intrinsics.checkNotNullParameter(block, "block");
        f28<T> f28VarQ0 = createObservable(db, z, tableNames, block).Q0(BackpressureStrategy.LATEST);
        Intrinsics.checkNotNullExpressionValue(f28VarQ0, "toFlowable(...)");
        return f28VarQ0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [androidx.room.InvalidationTracker$Observer, androidx.room.rxjava3.RxRoom$createFlowable$1$observer$1] */
    public static final void createFlowable$lambda$1(final RoomDatabase roomDatabase, final String[] strArr, final j28 emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        final ?? r02 = new InvalidationTracker.Observer(strArr) { // from class: androidx.room.rxjava3.RxRoom$createFlowable$1$observer$1
            @Override // androidx.room.InvalidationTracker.Observer
            public void onInvalidated(Set<String> tables) {
                Intrinsics.checkNotNullParameter(tables, "tables");
                if (emitter.isCancelled()) {
                    return;
                }
                emitter.onNext(RxRoom.NOTHING);
            }
        };
        if (!emitter.isCancelled()) {
            roomDatabase.getInvalidationTracker().addObserver(r02);
            emitter.setDisposable(a.O(new qr() { // from class: com.oplus.aiunit.vision.sfh
                @Override // com.oplus.aiunit.vision.qr
                public final void run() {
                    RxRoom.createFlowable$lambda$1$lambda$0(roomDatabase, r02);
                }
            }));
        }
        if (emitter.isCancelled()) {
            return;
        }
        emitter.onNext(NOTHING);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void createFlowable$lambda$1$lambda$0(RoomDatabase roomDatabase, RxRoom$createFlowable$1$observer$1 rxRoom$createFlowable$1$observer$1) {
        roomDatabase.getInvalidationTracker().removeObserver(rxRoom$createFlowable$1$observer$1);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    @NotNull
    public static final <T> yib<T> createMaybe(@NotNull RoomDatabase db, boolean z, boolean z2, @NotNull Function1<? super SQLiteConnection, ? extends T> block) {
        Intrinsics.checkNotNullParameter(db, "db");
        Intrinsics.checkNotNullParameter(block, "block");
        return RxMaybeKt.rxMaybe(db.getQueryContext().minusKey(Job.INSTANCE), new C10651(db, z, z2, block, null));
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    @NotNull
    public static final <T> ocd<T> createObservable(@NotNull RoomDatabase db, boolean z, @NotNull String[] tableNames, @NotNull Function1<? super SQLiteConnection, ? extends T> block) {
        Intrinsics.checkNotNullParameter(db, "db");
        Intrinsics.checkNotNullParameter(tableNames, "tableNames");
        Intrinsics.checkNotNullParameter(block, "block");
        return RxConvertKt.asObservable(FlowKt.filterNotNull(FlowUtil.createFlow(db, z, tableNames, block)), db.getQueryContext());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [androidx.room.InvalidationTracker$Observer, androidx.room.rxjava3.RxRoom$createObservable$1$observer$1] */
    public static final void createObservable$lambda$3(final RoomDatabase roomDatabase, final String[] strArr, final add emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        final ?? r02 = new InvalidationTracker.Observer(strArr) { // from class: androidx.room.rxjava3.RxRoom$createObservable$1$observer$1
            @Override // androidx.room.InvalidationTracker.Observer
            public void onInvalidated(Set<String> tables) {
                Intrinsics.checkNotNullParameter(tables, "tables");
                emitter.onNext(RxRoom.NOTHING);
            }
        };
        roomDatabase.getInvalidationTracker().addObserver(r02);
        emitter.setDisposable(a.O(new qr() { // from class: com.oplus.aiunit.vision.ofh
            @Override // com.oplus.aiunit.vision.qr
            public final void run() {
                RxRoom.createObservable$lambda$3$lambda$2(roomDatabase, r02);
            }
        }));
        emitter.onNext(NOTHING);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void createObservable$lambda$3$lambda$2(RoomDatabase roomDatabase, RxRoom$createObservable$1$observer$1 rxRoom$createObservable$1$observer$1) {
        roomDatabase.getInvalidationTracker().removeObserver(rxRoom$createObservable$1$observer$1);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    @NotNull
    public static final <T> lki<T> createSingle(@NotNull RoomDatabase db, boolean z, boolean z2, @NotNull Function1<? super SQLiteConnection, ? extends T> block) {
        Intrinsics.checkNotNullParameter(db, "db");
        Intrinsics.checkNotNullParameter(block, "block");
        return RxSingleKt.rxSingle(db.getQueryContext().minusKey(Job.INSTANCE), new C10671(db, z, z2, block, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void createSingle$lambda$4(Callable callable, vki emitter) throws Exception {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        try {
            Object objCall = callable.call();
            if (objCall == null) {
                throw new EmptyResultSetException("Query returned empty result set.");
            }
            emitter.onSuccess(objCall);
        } catch (EmptyResultSetException e) {
            emitter.tryOnError(e);
        }
    }

    private static final Executor getExecutor(RoomDatabase roomDatabase, boolean z) {
        return z ? roomDatabase.getTransactionExecutor() : roomDatabase.getQueryExecutor();
    }

    @NotNull
    public static final f28<Object> createFlowable(@NotNull final RoomDatabase database, @NotNull final String... tableNames) {
        Intrinsics.checkNotNullParameter(database, "database");
        Intrinsics.checkNotNullParameter(tableNames, "tableNames");
        f28<Object> f28VarB = f28.b(new q28() { // from class: com.oplus.aiunit.vision.rfh
            @Override // com.oplus.aiunit.vision.q28
            public final void a(j28 j28Var) {
                RxRoom.createFlowable$lambda$1(database, tableNames, j28Var);
            }
        }, BackpressureStrategy.LATEST);
        Intrinsics.checkNotNullExpressionValue(f28VarB, "create(...)");
        return f28VarB;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    @NotNull
    public static final <T> lki<T> createSingle(@NotNull final Callable<? extends T> callable) {
        Intrinsics.checkNotNullParameter(callable, "callable");
        lki<T> lkiVarF = lki.f(new gli() { // from class: com.oplus.aiunit.vision.qfh
            @Override // com.oplus.aiunit.vision.gli
            public final void a(vki vkiVar) throws Exception {
                RxRoom.createSingle$lambda$4(callable, vkiVar);
            }
        });
        Intrinsics.checkNotNullExpressionValue(lkiVarF, "create(...)");
        return lkiVarF;
    }

    @NotNull
    public static final ocd<Object> createObservable(@NotNull final RoomDatabase database, @NotNull final String... tableNames) {
        Intrinsics.checkNotNullParameter(database, "database");
        Intrinsics.checkNotNullParameter(tableNames, "tableNames");
        ocd<Object> ocdVarQ = ocd.q(new odd() { // from class: com.oplus.aiunit.vision.pfh
            @Override // com.oplus.aiunit.vision.odd
            public final void a(add addVar) {
                RxRoom.createObservable$lambda$3(database, tableNames, addVar);
            }
        });
        Intrinsics.checkNotNullExpressionValue(ocdVarQ, "create(...)");
        return ocdVarQ;
    }

    @Deprecated(message = "No longer used by generated code.")
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    @NotNull
    public static final <T> f28<T> createFlowable(@NotNull RoomDatabase database, boolean z, @NotNull String[] tableNames, @NotNull Callable<? extends T> callable) {
        Intrinsics.checkNotNullParameter(database, "database");
        Intrinsics.checkNotNullParameter(tableNames, "tableNames");
        Intrinsics.checkNotNullParameter(callable, "callable");
        fqh fqhVarB = mqh.b(getExecutor(database, z));
        Intrinsics.checkNotNullExpressionValue(fqhVarB, "from(...)");
        final yib yibVarG = yib.g(callable);
        Intrinsics.checkNotNullExpressionValue(yibVarG, "fromCallable(...)");
        f28<T> f28Var = (f28<T>) createFlowable(database, (String[]) Arrays.copyOf(tableNames, tableNames.length)).y(fqhVarB).A(fqhVarB).n(fqhVarB).i(new g98() { // from class: androidx.room.rxjava3.RxRoom.createFlowable.2
            @Override // com.oplus.aiunit.vision.g98
            public final ljb<? extends T> apply(Object it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return yibVarG;
            }
        });
        Intrinsics.checkNotNullExpressionValue(f28Var, "flatMapMaybe(...)");
        return f28Var;
    }

    @Deprecated(message = "No longer used by generated code.")
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    @NotNull
    public static final <T> ocd<T> createObservable(@NotNull RoomDatabase database, boolean z, @NotNull String[] tableNames, @NotNull Callable<? extends T> callable) {
        Intrinsics.checkNotNullParameter(database, "database");
        Intrinsics.checkNotNullParameter(tableNames, "tableNames");
        Intrinsics.checkNotNullParameter(callable, "callable");
        fqh fqhVarB = mqh.b(getExecutor(database, z));
        Intrinsics.checkNotNullExpressionValue(fqhVarB, "from(...)");
        final yib yibVarG = yib.g(callable);
        Intrinsics.checkNotNullExpressionValue(yibVarG, "fromCallable(...)");
        ocd<T> ocdVar = (ocd<T>) createObservable(database, (String[]) Arrays.copyOf(tableNames, tableNames.length)).D0(fqhVarB).U0(fqhVarB).h0(fqhVarB).T(new g98() { // from class: androidx.room.rxjava3.RxRoom.createObservable.2
            @Override // com.oplus.aiunit.vision.g98
            public final ljb<? extends T> apply(Object it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return yibVarG;
            }
        });
        Intrinsics.checkNotNullExpressionValue(ocdVar, "flatMapMaybe(...)");
        return ocdVar;
    }
}
