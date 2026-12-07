package okio.internal;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.oplus.aiunit.vision.cn7;
import com.oplus.aiunit.vision.jae;
import com.oplus.aiunit.vision.xn7;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.SequenceScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001b\u0010\u0007\u001a\u00020\u0006*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a#\u0010\f\u001a\u00020\u000b*\u00020\u00002\u0006\u0010\t\u001a\u00020\u00012\u0006\u0010\n\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\f\u0010\r\u001aK\u0010\u0014\u001a\u00020\u000b*\b\u0012\u0004\u0012\u00020\u00010\u000e2\u0006\u0010\u000f\u001a\u00020\u00002\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00010\u00102\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0006H\u0080@ø\u0001\u0000¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u001d\u0010\u0016\u001a\u0004\u0018\u00010\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0016\u0010\u0017\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0018"}, d2 = {"Lcom/oplus/aiunit/vision/xn7;", "Lcom/oplus/aiunit/vision/jae;", "path", "Lcom/oplus/aiunit/vision/cn7;", "d", "(Lcom/oplus/aiunit/vision/xn7;Lcom/oplus/aiunit/vision/jae;)Lcom/oplus/aiunit/vision/cn7;", "", "c", "(Lcom/oplus/aiunit/vision/xn7;Lcom/oplus/aiunit/vision/jae;)Z", "dir", "mustCreate", "", "b", "(Lcom/oplus/aiunit/vision/xn7;Lcom/oplus/aiunit/vision/jae;Z)V", "Lkotlin/sequences/SequenceScope;", "fileSystem", "Lkotlin/collections/ArrayDeque;", "stack", "followSymlinks", "postorder", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lkotlin/sequences/SequenceScope;Lcom/oplus/aiunit/vision/xn7;Lkotlin/collections/ArrayDeque;Lcom/oplus/aiunit/vision/jae;ZZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "e", "(Lcom/oplus/aiunit/vision/xn7;Lcom/oplus/aiunit/vision/jae;)Lcom/oplus/aiunit/vision/jae;", "okio"}, k = 2, mv = {1, 8, 0}, xi = 48)
@JvmName(name = "-FileSystem")
@SourceDebugExtension({"SMAP\nFileSystem.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FileSystem.kt\nokio/internal/-FileSystem\n+ 2 Okio.kt\nokio/Okio__OkioKt\n*L\n1#1,155:1\n52#2,5:156\n52#2,21:161\n60#2,10:182\n57#2,2:192\n71#2,2:194\n*S KotlinDebug\n*F\n+ 1 FileSystem.kt\nokio/internal/-FileSystem\n*L\n65#1:156,5\n66#1:161,21\n65#1:182,10\n65#1:192,2\n65#1:194,2\n*E\n"})
/* renamed from: okio.internal.-FileSystem, reason: invalid class name */
/* loaded from: classes12.dex */
public final class FileSystem {
    /* JADX WARN: Code restructure failed: missing block: B:26:0x009d, code lost:
    
        if (r15.yield(r1, r4) == r5) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00e4, code lost:
    
        if (r0 != false) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00e6, code lost:
    
        if (r7 != 0) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00e8, code lost:
    
        r6.addLast(r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00eb, code lost:
    
        r3 = r3.iterator();
        r3 = r1;
        r1 = r2;
        r2 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0136, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0137, code lost:
    
        r7 = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x015d, code lost:
    
        if (r11.yield(r1, r4) == r5) goto L68;
     */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00f9 A[Catch: all -> 0x0136, TRY_LEAVE, TryCatch #2 {all -> 0x0136, blocks: (B:48:0x00f3, B:50:0x00f9, B:47:0x00eb), top: B:77:0x00eb }] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:56:0x012e -> B:19:0x005e). Please report as a decompilation issue!!! */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(@NotNull SequenceScope<? super jae> sequenceScope, @NotNull xn7 xn7Var, @NotNull ArrayDeque<jae> arrayDeque, @NotNull jae jaeVar, boolean z, boolean z2, @NotNull Continuation<? super Unit> continuation) throws Throwable {
        FileSystem$collectRecursively$1 fileSystem$collectRecursively$1;
        xn7 xn7Var2;
        ArrayDeque<jae> arrayDeque2;
        boolean z3;
        xn7 xn7Var3;
        boolean z4;
        SequenceScope<? super jae> sequenceScope2;
        boolean z5;
        boolean z6;
        FileSystem$collectRecursively$1 fileSystem$collectRecursively$12;
        ArrayDeque<jae> arrayDeque3;
        xn7 xn7Var4;
        SequenceScope<? super jae> sequenceScope3;
        jae jaeVar2 = jaeVar;
        boolean z7 = z2;
        if (continuation instanceof FileSystem$collectRecursively$1) {
            fileSystem$collectRecursively$1 = (FileSystem$collectRecursively$1) continuation;
            int i = fileSystem$collectRecursively$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                fileSystem$collectRecursively$1.label = i - Integer.MIN_VALUE;
            } else {
                fileSystem$collectRecursively$1 = new FileSystem$collectRecursively$1(continuation);
            }
        }
        Object obj = fileSystem$collectRecursively$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = fileSystem$collectRecursively$1.label;
        int i3 = 0;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            if (z7) {
                xn7Var2 = xn7Var;
                arrayDeque2 = arrayDeque;
                z3 = z;
            } else {
                fileSystem$collectRecursively$1.L$0 = sequenceScope;
                xn7Var2 = xn7Var;
                fileSystem$collectRecursively$1.L$1 = xn7Var2;
                arrayDeque2 = arrayDeque;
                fileSystem$collectRecursively$1.L$2 = arrayDeque2;
                fileSystem$collectRecursively$1.L$3 = jaeVar2;
                z3 = z;
                fileSystem$collectRecursively$1.Z$0 = z3;
                fileSystem$collectRecursively$1.Z$1 = z7;
                fileSystem$collectRecursively$1.label = 1;
            }
            xn7Var3 = xn7Var2;
            z4 = z3;
            sequenceScope2 = sequenceScope;
        } else if (i2 == 1) {
            boolean z8 = fileSystem$collectRecursively$1.Z$1;
            boolean z9 = fileSystem$collectRecursively$1.Z$0;
            jae jaeVar3 = (jae) fileSystem$collectRecursively$1.L$3;
            arrayDeque2 = (ArrayDeque) fileSystem$collectRecursively$1.L$2;
            xn7Var3 = (xn7) fileSystem$collectRecursively$1.L$1;
            sequenceScope2 = (SequenceScope) fileSystem$collectRecursively$1.L$0;
            ResultKt.throwOnFailure(obj);
            z7 = z8;
            z4 = z9;
            jaeVar2 = jaeVar3;
        } else {
            if (i2 != 2) {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
            boolean z10 = fileSystem$collectRecursively$1.Z$1;
            boolean z11 = fileSystem$collectRecursively$1.Z$0;
            Iterator<jae> it = (Iterator) fileSystem$collectRecursively$1.L$4;
            jae jaeVar4 = (jae) fileSystem$collectRecursively$1.L$3;
            ArrayDeque<jae> arrayDeque4 = (ArrayDeque) fileSystem$collectRecursively$1.L$2;
            xn7Var3 = (xn7) fileSystem$collectRecursively$1.L$1;
            sequenceScope2 = (SequenceScope) fileSystem$collectRecursively$1.L$0;
            try {
                ResultKt.throwOnFailure(obj);
                boolean z12 = z10;
                z4 = z11;
                jae jaeVar5 = jaeVar4;
                arrayDeque2 = arrayDeque4;
                if (!it.hasNext()) {
                    try {
                        jae next = it.next();
                        fileSystem$collectRecursively$1.L$0 = sequenceScope2;
                        fileSystem$collectRecursively$1.L$1 = xn7Var3;
                        fileSystem$collectRecursively$1.L$2 = arrayDeque2;
                        fileSystem$collectRecursively$1.L$3 = jaeVar5;
                        fileSystem$collectRecursively$1.L$4 = it;
                        fileSystem$collectRecursively$1.Z$0 = z4;
                        fileSystem$collectRecursively$1.Z$1 = z12;
                        fileSystem$collectRecursively$1.label = 2;
                        Object objA = a(sequenceScope3, xn7Var4, arrayDeque3, next, z5, z6, fileSystem$collectRecursively$12);
                        sequenceScope2 = sequenceScope3;
                        xn7Var3 = xn7Var4;
                        arrayDeque4 = arrayDeque3;
                        z12 = z6;
                        if (objA != coroutine_suspended) {
                            z4 = z5;
                            fileSystem$collectRecursively$1 = fileSystem$collectRecursively$12;
                            arrayDeque2 = arrayDeque4;
                            if (!it.hasNext()) {
                                arrayDeque2.removeLast();
                                z7 = z12;
                                jaeVar2 = jaeVar5;
                                if (z7) {
                                    return Unit.INSTANCE;
                                }
                                fileSystem$collectRecursively$1.L$0 = null;
                                fileSystem$collectRecursively$1.L$1 = null;
                                fileSystem$collectRecursively$1.L$2 = null;
                                fileSystem$collectRecursively$1.L$3 = null;
                                fileSystem$collectRecursively$1.L$4 = null;
                                fileSystem$collectRecursively$1.label = 3;
                            }
                        }
                        return coroutine_suspended;
                    } catch (Throwable th) {
                        th = th;
                        arrayDeque4 = arrayDeque3;
                        arrayDeque4.removeLast();
                        throw th;
                    }
                    z5 = z4;
                    z6 = z12;
                    fileSystem$collectRecursively$12 = fileSystem$collectRecursively$1;
                    arrayDeque3 = arrayDeque2;
                    xn7Var4 = xn7Var3;
                    sequenceScope3 = sequenceScope2;
                }
            } catch (Throwable th2) {
                th = th2;
                arrayDeque4.removeLast();
                throw th;
            }
        }
        List<jae> listI = xn7Var3.i(jaeVar2);
        if (listI == null) {
            listI = CollectionsKt.emptyList();
        }
        if (!listI.isEmpty()) {
            jae jaeVar6 = jaeVar2;
            while (true) {
                if (z4 && arrayDeque2.contains(jaeVar6)) {
                    throw new IOException("symlink cycle at " + jaeVar2);
                }
                jae jaeVarE = e(xn7Var3, jaeVar6);
                if (jaeVarE == null) {
                    break;
                }
                i3++;
                jaeVar6 = jaeVarE;
            }
        }
        if (z7) {
        }
    }

    public static final void b(@NotNull xn7 xn7Var, @NotNull jae dir, boolean z) throws IOException {
        Intrinsics.checkNotNullParameter(xn7Var, "<this>");
        Intrinsics.checkNotNullParameter(dir, "dir");
        ArrayDeque arrayDeque = new ArrayDeque();
        for (jae jaeVarM = dir; jaeVarM != null && !xn7Var.g(jaeVarM); jaeVarM = jaeVarM.m()) {
            arrayDeque.addFirst(jaeVarM);
        }
        if (z && arrayDeque.isEmpty()) {
            throw new IOException(dir + " already exist.");
        }
        Iterator<E> it = arrayDeque.iterator();
        while (it.hasNext()) {
            xn7Var.c((jae) it.next());
        }
    }

    public static final boolean c(@NotNull xn7 xn7Var, @NotNull jae path) throws IOException {
        Intrinsics.checkNotNullParameter(xn7Var, "<this>");
        Intrinsics.checkNotNullParameter(path, "path");
        return xn7Var.k(path) != null;
    }

    @NotNull
    public static final cn7 d(@NotNull xn7 xn7Var, @NotNull jae path) throws IOException {
        Intrinsics.checkNotNullParameter(xn7Var, "<this>");
        Intrinsics.checkNotNullParameter(path, "path");
        cn7 cn7VarK = xn7Var.k(path);
        if (cn7VarK != null) {
            return cn7VarK;
        }
        throw new FileNotFoundException("no such file: " + path);
    }

    @Nullable
    public static final jae e(@NotNull xn7 xn7Var, @NotNull jae path) throws IOException {
        Intrinsics.checkNotNullParameter(xn7Var, "<this>");
        Intrinsics.checkNotNullParameter(path, "path");
        jae symlinkTarget = xn7Var.j(path).getSymlinkTarget();
        if (symlinkTarget == null) {
            return null;
        }
        jae jaeVarM = path.m();
        Intrinsics.checkNotNull(jaeVarM);
        return jaeVarM.o(symlinkTarget);
    }
}
