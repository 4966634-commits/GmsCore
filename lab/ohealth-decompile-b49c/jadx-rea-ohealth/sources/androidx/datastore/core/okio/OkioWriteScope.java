package androidx.datastore.core.okio;

import androidx.datastore.core.WriteScope;
import androidx.exifinterface.media.ExifInterface;
import com.oplus.aiunit.vision.jae;
import com.oplus.aiunit.vision.sm7;
import com.oplus.aiunit.vision.x22;
import com.oplus.aiunit.vision.xed;
import com.oplus.aiunit.vision.xn7;
import java.io.Closeable;
import kotlin.ExceptionsKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\b\u0012\u0004\u0012\u00028\u00000\u0003B%\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\b¢\u0006\u0004\b\n\u0010\u000bJ\u0018\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00028\u0000H\u0096@¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Landroidx/datastore/core/okio/OkioWriteScope;", ExifInterface.GPS_DIRECTION_TRUE, "Landroidx/datastore/core/okio/OkioReadScope;", "Landroidx/datastore/core/WriteScope;", "Lcom/oplus/aiunit/vision/xn7;", "fileSystem", "Lcom/oplus/aiunit/vision/jae;", "path", "Landroidx/datastore/core/okio/OkioSerializer;", "serializer", "<init>", "(Lcom/oplus/aiunit/vision/xn7;Lcom/oplus/aiunit/vision/jae;Landroidx/datastore/core/okio/OkioSerializer;)V", "value", "", "writeData", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "datastore-core-okio"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOkioStorage.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OkioStorage.kt\nandroidx/datastore/core/okio/OkioWriteScope\n+ 2 Okio.kt\nokio/Okio__OkioKt\n*L\n1#1,225:1\n66#2:226\n52#2,5:227\n66#2:232\n52#2,21:233\n60#2,10:254\n57#2,2:264\n71#2,2:266\n*S KotlinDebug\n*F\n+ 1 OkioStorage.kt\nandroidx/datastore/core/okio/OkioWriteScope\n*L\n209#1:226\n209#1:227,5\n210#1:232\n210#1:233,21\n209#1:254,10\n209#1:264,2\n209#1:266,2\n*E\n"})
/* loaded from: classes5.dex */
public final class OkioWriteScope<T> extends OkioReadScope<T> implements WriteScope<T> {

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "androidx.datastore.core.okio.OkioWriteScope", f = "OkioStorage.kt", i = {0, 0, 0}, l = {211}, m = "writeData", n = {"$this$use$iv", "handle", "$this$use$iv"}, s = {"L$0", "L$1", "L$2"})
    /* renamed from: androidx.datastore.core.okio.OkioWriteScope$writeData$1, reason: invalid class name */
    public static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;
        final /* synthetic */ OkioWriteScope<T> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(OkioWriteScope<T> okioWriteScope, Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
            this.this$0 = okioWriteScope;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return this.this$0.writeData(null, this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OkioWriteScope(@NotNull xn7 fileSystem, @NotNull jae path, @NotNull OkioSerializer<T> serializer) {
        super(fileSystem, path, serializer);
        Intrinsics.checkNotNullParameter(fileSystem, "fileSystem");
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(serializer, "serializer");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0098 A[Catch: all -> 0x00a5, TRY_ENTER, TRY_LEAVE, TryCatch #3 {all -> 0x00a5, blocks: (B:44:0x0098, B:52:0x00a7, B:19:0x0054), top: B:69:0x0054 }] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00a7 A[Catch: all -> 0x00a5, TRY_ENTER, TRY_LEAVE, TryCatch #3 {all -> 0x00a5, blocks: (B:44:0x0098, B:52:0x00a7, B:19:0x0054), top: B:69:0x0054 }] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0087 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00aa A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r0v10, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    @Override // androidx.datastore.core.WriteScope
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object writeData(T t, @NotNull Continuation<? super Unit> continuation) throws Throwable {
        AnonymousClass1 anonymousClass1;
        ?? r02;
        Closeable closeable;
        sm7 sm7Var;
        Unit unit;
        Throwable th;
        Unit unit2;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(this, continuation);
            }
        }
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        Throwable th2 = null;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            checkClose();
            sm7 sm7VarM = getFileSystem().m(getPath());
            try {
                x22 x22VarC = xed.c(sm7.o0(sm7VarM, 0L, 1, null));
                try {
                    OkioSerializer<T> serializer = getSerializer();
                    anonymousClass1.L$0 = sm7VarM;
                    anonymousClass1.L$1 = sm7VarM;
                    anonymousClass1.L$2 = x22VarC;
                    anonymousClass1.label = 1;
                    if (serializer.writeTo(t, x22VarC, anonymousClass1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    sm7Var = sm7VarM;
                    r02 = sm7Var;
                    closeable = x22VarC;
                } catch (Throwable th3) {
                    th = th3;
                    r02 = sm7VarM;
                    closeable = x22VarC;
                    if (closeable != null) {
                        try {
                            closeable.close();
                        } catch (Throwable th4) {
                            try {
                                ExceptionsKt.addSuppressed(th, th4);
                            } catch (Throwable th5) {
                                th = th5;
                                sm7VarM = r02;
                                if (sm7VarM != null) {
                                    try {
                                        sm7VarM.close();
                                    } catch (Throwable th6) {
                                        ExceptionsKt.addSuppressed(th, th6);
                                    }
                                }
                                th2 = th;
                                unit = null;
                                if (th2 != null) {
                                }
                            }
                        }
                    }
                    th = th;
                    unit2 = null;
                    Closeable closeable2 = r02;
                    if (th == null) {
                    }
                }
            } catch (Throwable th7) {
                th = th7;
                if (sm7VarM != null) {
                }
                th2 = th;
                unit = null;
                if (th2 != null) {
                }
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            closeable = (Closeable) anonymousClass1.L$2;
            sm7Var = (sm7) anonymousClass1.L$1;
            r02 = (Closeable) anonymousClass1.L$0;
            try {
                ResultKt.throwOnFailure(obj);
                r02 = r02;
            } catch (Throwable th8) {
                th = th8;
                if (closeable != null) {
                }
                th = th;
                unit2 = null;
                Closeable closeable22 = r02;
                if (th == null) {
                }
            }
        }
        sm7Var.flush();
        unit2 = Unit.INSTANCE;
        if (closeable != null) {
            try {
                closeable.close();
                th = null;
            } catch (Throwable th9) {
                th = th9;
            }
            Closeable closeable222 = r02;
            if (th == null) {
                throw th;
            }
            Intrinsics.checkNotNull(unit2);
            unit = Unit.INSTANCE;
            if (closeable222 != null) {
                try {
                    closeable222.close();
                } catch (Throwable th10) {
                    th2 = th10;
                }
            }
        } else {
            th = null;
            Closeable closeable2222 = r02;
            if (th == null) {
            }
        }
        if (th2 != null) {
            throw th2;
        }
        Intrinsics.checkNotNull(unit);
        return Unit.INSTANCE;
    }
}
