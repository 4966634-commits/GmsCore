package androidx.datastore.core.okio;

import androidx.datastore.core.ReadScope;
import androidx.exifinterface.media.ExifInterface;
import com.oplus.aiunit.vision.jae;
import com.oplus.aiunit.vision.xed;
import com.oplus.aiunit.vision.xn7;
import com.oplus.aiunit.vision.y22;
import java.io.Closeable;
import java.io.FileNotFoundException;
import kotlin.ExceptionsKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0010\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B%\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00028\u0000H\u0096@¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0004¢\u0006\u0004\b\u0010\u0010\u000fR\u001a\u0010\u0004\u001a\u00020\u00038\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0006\u001a\u00020\u00058\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R \u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00078\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\b\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001b\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Landroidx/datastore/core/okio/OkioReadScope;", ExifInterface.GPS_DIRECTION_TRUE, "Landroidx/datastore/core/ReadScope;", "Lcom/oplus/aiunit/vision/xn7;", "fileSystem", "Lcom/oplus/aiunit/vision/jae;", "path", "Landroidx/datastore/core/okio/OkioSerializer;", "serializer", "<init>", "(Lcom/oplus/aiunit/vision/xn7;Lcom/oplus/aiunit/vision/jae;Landroidx/datastore/core/okio/OkioSerializer;)V", "readData", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "close", "()V", "checkClose", "Lcom/oplus/aiunit/vision/xn7;", "getFileSystem", "()Lcom/oplus/aiunit/vision/xn7;", "Lcom/oplus/aiunit/vision/jae;", "getPath", "()Lcom/oplus/aiunit/vision/jae;", "Landroidx/datastore/core/okio/OkioSerializer;", "getSerializer", "()Landroidx/datastore/core/okio/OkioSerializer;", "Landroidx/datastore/core/okio/AtomicBoolean;", "closed", "Landroidx/datastore/core/okio/AtomicBoolean;", "datastore-core-okio"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOkioStorage.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OkioStorage.kt\nandroidx/datastore/core/okio/OkioReadScope\n+ 2 Okio.kt\nokio/Okio__OkioKt\n+ 3 FileSystem.kt\nokio/FileSystem\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,225:1\n66#2:226\n52#2,5:228\n60#2,10:234\n57#2,2:244\n71#2,2:246\n67#3:227\n68#3:233\n1#4:248\n*S KotlinDebug\n*F\n+ 1 OkioStorage.kt\nandroidx/datastore/core/okio/OkioReadScope\n*L\n177#1:226\n177#1:228,5\n177#1:234,10\n177#1:244,2\n177#1:246,2\n177#1:227\n177#1:233\n*E\n"})
/* loaded from: classes5.dex */
public class OkioReadScope<T> implements ReadScope<T> {

    @NotNull
    private final AtomicBoolean closed;

    @NotNull
    private final xn7 fileSystem;

    @NotNull
    private final jae path;

    @NotNull
    private final OkioSerializer<T> serializer;

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "androidx.datastore.core.okio.OkioReadScope", f = "OkioStorage.kt", i = {0, 0}, l = {180}, m = "readData$suspendImpl", n = {"$this", "$this$use$iv$iv"}, s = {"L$0", "L$1"})
    /* renamed from: androidx.datastore.core.okio.OkioReadScope$readData$1, reason: invalid class name */
    public static final class AnonymousClass1<T> extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;
        final /* synthetic */ OkioReadScope<T> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(OkioReadScope<T> okioReadScope, Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
            this.this$0 = okioReadScope;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return OkioReadScope.readData$suspendImpl(this.this$0, this);
        }
    }

    public OkioReadScope(@NotNull xn7 fileSystem, @NotNull jae path, @NotNull OkioSerializer<T> serializer) {
        Intrinsics.checkNotNullParameter(fileSystem, "fileSystem");
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(serializer, "serializer");
        this.fileSystem = fileSystem;
        this.path = path;
        this.serializer = serializer;
        this.closed = new AtomicBoolean(false);
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0082 A[Catch: FileNotFoundException -> 0x0086, TRY_ENTER, TryCatch #4 {FileNotFoundException -> 0x0086, blocks: (B:41:0x0082, B:44:0x008a, B:19:0x0042), top: B:58:0x0042 }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x008a A[Catch: FileNotFoundException -> 0x0086, TRY_LEAVE, TryCatch #4 {FileNotFoundException -> 0x0086, blocks: (B:41:0x0082, B:44:0x008a, B:19:0x0042), top: B:58:0x0042 }] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0071 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0063 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ <T> Object readData$suspendImpl(OkioReadScope<T> okioReadScope, Continuation<? super T> continuation) throws Throwable {
        AnonymousClass1 anonymousClass1;
        OkioReadScope<T> okioReadScope2;
        FileNotFoundException e;
        Closeable closeable;
        Throwable th;
        Object from;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(okioReadScope, continuation);
            }
        }
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        Throwable th2 = null;
        if (i2 != 0) {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            closeable = (Closeable) anonymousClass1.L$1;
            okioReadScope2 = (OkioReadScope) anonymousClass1.L$0;
            try {
                ResultKt.throwOnFailure(obj);
                if (closeable != null) {
                    try {
                        closeable.close();
                    } catch (Throwable th3) {
                        th2 = th3;
                    }
                }
            } catch (Throwable th4) {
                th = th4;
                if (closeable != null) {
                    try {
                        closeable.close();
                    } catch (Throwable th5) {
                        try {
                            ExceptionsKt.addSuppressed(th, th5);
                        } catch (FileNotFoundException e2) {
                            e = e2;
                            if (((OkioReadScope) okioReadScope2).fileSystem.g(((OkioReadScope) okioReadScope2).path)) {
                            }
                        }
                    }
                }
                th2 = th;
                obj = null;
                if (th2 == null) {
                }
            }
            if (th2 == null) {
                throw th2;
            }
            Intrinsics.checkNotNull(obj);
            return obj;
        }
        ResultKt.throwOnFailure(obj);
        okioReadScope.checkClose();
        try {
            y22 y22VarD = xed.d(((OkioReadScope) okioReadScope).fileSystem.o(((OkioReadScope) okioReadScope).path));
            try {
                OkioSerializer<T> okioSerializer = ((OkioReadScope) okioReadScope).serializer;
                anonymousClass1.L$0 = okioReadScope;
                anonymousClass1.L$1 = y22VarD;
                anonymousClass1.label = 1;
                from = okioSerializer.readFrom(y22VarD, anonymousClass1);
            } catch (Throwable th6) {
                okioReadScope2 = okioReadScope;
                closeable = y22VarD;
                th = th6;
                if (closeable != null) {
                }
                th2 = th;
                obj = null;
                if (th2 == null) {
                }
            }
            if (from == coroutine_suspended) {
                return coroutine_suspended;
            }
            okioReadScope2 = okioReadScope;
            closeable = y22VarD;
            obj = from;
            if (closeable != null) {
            }
            if (th2 == null) {
            }
        } catch (FileNotFoundException e3) {
            okioReadScope2 = okioReadScope;
            e = e3;
            if (((OkioReadScope) okioReadScope2).fileSystem.g(((OkioReadScope) okioReadScope2).path)) {
                return ((OkioReadScope) okioReadScope2).serializer.getDefaultValue();
            }
            throw e;
        }
    }

    public final void checkClose() {
        if (this.closed.get()) {
            throw new IllegalStateException("This scope has already been closed.");
        }
    }

    @Override // androidx.datastore.core.Closeable
    public void close() {
        this.closed.set(true);
    }

    @NotNull
    public final xn7 getFileSystem() {
        return this.fileSystem;
    }

    @NotNull
    public final jae getPath() {
        return this.path;
    }

    @NotNull
    public final OkioSerializer<T> getSerializer() {
        return this.serializer;
    }

    @Override // androidx.datastore.core.ReadScope
    @Nullable
    public Object readData(@NotNull Continuation<? super T> continuation) {
        return readData$suspendImpl(this, continuation);
    }
}
