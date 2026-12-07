package com.heytap.health.connect.rawapi.impl.listener;

import android.content.Context;
import com.heytap.health.connect.rawapi.IHFileListener;
import com.heytap.health.connect.rawapi.impl.listener.LM4File;
import com.heytap.health.connect.rawapi.impl.listener.LM4File$mFileCallback$1;
import com.heytap.health.connect.rawapi.util.LockedHashSet;
import com.oplus.aiunit.vision.r6p;
import com.oplus.aiunit.vision.swa;
import com.oplus.aiunit.vision.yn7;
import com.oplus.wearable.linkservice.sdk.internal.file.FileTransferTask;
import java.util.ArrayList;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

@Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\b"}, d2 = {"com/heytap/health/connect/rawapi/impl/listener/LM4File$mFileCallback$1", "Lcom/heytap/health/connect/rawapi/IHFileListener$Stub;", "onTransferRequested", "", "task", "Lcom/oplus/wearable/linkservice/sdk/internal/file/FileTransferTask;", "onTransferProgress", "onTransferComplete", "lib_heytapconnect_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLM4File.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LM4File.kt\ncom/heytap/health/connect/rawapi/impl/listener/LM4File$mFileCallback$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,191:1\n774#2:192\n865#2,2:193\n1869#2,2:195\n774#2:197\n865#2,2:198\n1869#2,2:200\n774#2:202\n865#2,2:203\n1869#2,2:205\n*S KotlinDebug\n*F\n+ 1 LM4File.kt\ncom/heytap/health/connect/rawapi/impl/listener/LM4File$mFileCallback$1\n*L\n121#1:192\n121#1:193,2\n126#1:195,2\n137#1:197\n137#1:198,2\n142#1:200,2\n153#1:202\n153#1:203,2\n158#1:205,2\n*E\n"})
/* loaded from: classes8.dex */
public final class LM4File$mFileCallback$1 extends IHFileListener.Stub {
    final /* synthetic */ LM4File this$0;

    public LM4File$mFileCallback$1(LM4File lM4File) {
        this.this$0 = lM4File;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onTransferComplete$lambda$8(LM4File lM4File, FileTransferTask fileTransferTask, yn7 yn7Var) {
        try {
            lM4File.mFileCallbackHolder.readLock();
            LockedHashSet lockedHashSet = lM4File.mFileCallbackHolder;
            ArrayList arrayList = new ArrayList();
            for (Object obj : lockedHashSet) {
                Intrinsics.checkNotNull(yn7Var);
                if (((LM4File.FileListenerW) obj).g(yn7Var)) {
                    arrayList.add(obj);
                }
            }
            Set<LM4File.FileListenerW> set = CollectionsKt.toSet(arrayList);
            lM4File.mFileCallbackHolder.readUnLock();
            r6p.d("ListenerManager", "onTransferCompleted:  " + fileTransferTask.getUri() + " " + fileTransferTask.getFileName() + " to " + set.size());
            for (LM4File.FileListenerW fileListenerW : set) {
                Context mContext = lM4File.getMContext();
                Intrinsics.checkNotNullExpressionValue(mContext, "<get-mContext>(...)");
                String nodeId = fileTransferTask.getNodeId();
                Intrinsics.checkNotNullExpressionValue(nodeId, "getNodeId(...)");
                Intrinsics.checkNotNull(yn7Var);
                fileListenerW.k(mContext, nodeId, yn7Var);
            }
        } catch (Throwable th) {
            lM4File.mFileCallbackHolder.readUnLock();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onTransferProgress$lambda$5(LM4File lM4File, FileTransferTask fileTransferTask, yn7 yn7Var) {
        try {
            lM4File.mFileCallbackHolder.readLock();
            LockedHashSet lockedHashSet = lM4File.mFileCallbackHolder;
            ArrayList arrayList = new ArrayList();
            for (Object obj : lockedHashSet) {
                Intrinsics.checkNotNull(yn7Var);
                if (((LM4File.FileListenerW) obj).g(yn7Var)) {
                    arrayList.add(obj);
                }
            }
            Set<LM4File.FileListenerW> set = CollectionsKt.toSet(arrayList);
            lM4File.mFileCallbackHolder.readUnLock();
            r6p.d("ListenerManager", "onProgressChanged:  " + fileTransferTask.getUri() + " " + fileTransferTask.getFileName() + " to " + set.size());
            for (LM4File.FileListenerW fileListenerW : set) {
                Context mContext = lM4File.getMContext();
                Intrinsics.checkNotNullExpressionValue(mContext, "<get-mContext>(...)");
                String nodeId = fileTransferTask.getNodeId();
                Intrinsics.checkNotNullExpressionValue(nodeId, "getNodeId(...)");
                Intrinsics.checkNotNull(yn7Var);
                fileListenerW.h(mContext, nodeId, yn7Var);
            }
        } catch (Throwable th) {
            lM4File.mFileCallbackHolder.readUnLock();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onTransferRequested$lambda$2(LM4File lM4File, FileTransferTask fileTransferTask, yn7 yn7Var) {
        try {
            lM4File.mFileCallbackHolder.readLock();
            LockedHashSet lockedHashSet = lM4File.mFileCallbackHolder;
            ArrayList arrayList = new ArrayList();
            for (Object obj : lockedHashSet) {
                Intrinsics.checkNotNull(yn7Var);
                if (((LM4File.FileListenerW) obj).g(yn7Var)) {
                    arrayList.add(obj);
                }
            }
            Set<LM4File.FileListenerW> set = CollectionsKt.toSet(arrayList);
            lM4File.mFileCallbackHolder.readUnLock();
            r6p.d("ListenerManager", "onTransferRequested: " + fileTransferTask.getUri() + " " + fileTransferTask.getFileName() + " to " + set.size());
            for (LM4File.FileListenerW fileListenerW : set) {
                Context mContext = lM4File.getMContext();
                Intrinsics.checkNotNullExpressionValue(mContext, "<get-mContext>(...)");
                String nodeId = fileTransferTask.getNodeId();
                Intrinsics.checkNotNullExpressionValue(nodeId, "getNodeId(...)");
                Intrinsics.checkNotNull(yn7Var);
                fileListenerW.n(mContext, nodeId, yn7Var);
            }
        } catch (Throwable th) {
            lM4File.mFileCallbackHolder.readUnLock();
            throw th;
        }
    }

    @Override // com.heytap.health.connect.rawapi.IHFileListener
    public void onTransferComplete(final FileTransferTask task) {
        Intrinsics.checkNotNullParameter(task, "task");
        final yn7 fileTaskInfo = task.toFileTaskInfo();
        swa mClientExecutor = this.this$0.getMClientExecutor();
        final LM4File lM4File = this.this$0;
        mClientExecutor.g(new Runnable() { // from class: com.oplus.aiunit.vision.zoa
            @Override // java.lang.Runnable
            public final void run() {
                LM4File$mFileCallback$1.onTransferComplete$lambda$8(lM4File, task, fileTaskInfo);
            }
        });
    }

    @Override // com.heytap.health.connect.rawapi.IHFileListener
    public void onTransferProgress(final FileTransferTask task) {
        Intrinsics.checkNotNullParameter(task, "task");
        final yn7 fileTaskInfo = task.toFileTaskInfo();
        swa mClientExecutor = this.this$0.getMClientExecutor();
        final LM4File lM4File = this.this$0;
        mClientExecutor.g(new Runnable() { // from class: com.oplus.aiunit.vision.bpa
            @Override // java.lang.Runnable
            public final void run() {
                LM4File$mFileCallback$1.onTransferProgress$lambda$5(lM4File, task, fileTaskInfo);
            }
        });
    }

    @Override // com.heytap.health.connect.rawapi.IHFileListener
    public void onTransferRequested(final FileTransferTask task) {
        Intrinsics.checkNotNullParameter(task, "task");
        final yn7 fileTaskInfo = task.toFileTaskInfo();
        swa mClientExecutor = this.this$0.getMClientExecutor();
        final LM4File lM4File = this.this$0;
        mClientExecutor.g(new Runnable() { // from class: com.oplus.aiunit.vision.apa
            @Override // java.lang.Runnable
            public final void run() {
                LM4File$mFileCallback$1.onTransferRequested$lambda$2(lM4File, task, fileTaskInfo);
            }
        });
    }
}
