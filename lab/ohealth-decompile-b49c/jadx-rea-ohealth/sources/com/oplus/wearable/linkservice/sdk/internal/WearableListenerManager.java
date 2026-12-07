package com.oplus.wearable.linkservice.sdk.internal;

import android.text.TextUtils;
import com.oplus.aiunit.vision.ffa;
import com.oplus.aiunit.vision.r6p;
import com.oplus.aiunit.vision.yn7;
import com.oplus.wearable.linkservice.sdk.IWearableListener;
import com.oplus.wearable.linkservice.sdk.Node;
import com.oplus.wearable.linkservice.sdk.a;
import com.oplus.wearable.linkservice.sdk.b;
import com.oplus.wearable.linkservice.sdk.c;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import com.oplus.wearable.linkservice.sdk.internal.file.FileTransferTask;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;

/* loaded from: classes12.dex */
public class WearableListenerManager {

    public class WearableListener extends IWearableListener.Stub {
        final /* synthetic */ WearableListenerManager this$0;

        public WearableListener(WearableListenerManager wearableListenerManager) {
        }

        @Override // com.oplus.wearable.linkservice.sdk.IWearableListener
        public void checkFileInfo(FileTransferTask fileTransferTask) {
            r6p.a("WearableListenerManager", "checkFileInfo: ");
            String uri = fileTransferTask.getUri();
            if (TextUtils.isEmpty(uri)) {
                r6p.b("WearableListenerManager", "checkFileInfo: task uri is null");
                return;
            }
            ffa ffaVar = (ffa) WearableListenerManager.b(null).get(uri);
            if (ffaVar == null) {
                return;
            }
            ffaVar.checkFileInfo(fileTransferTask);
        }

        @Override // com.oplus.wearable.linkservice.sdk.IWearableListener
        public void onMessageReceived(String str, MessageEvent messageEvent) {
            r6p.a("WearableListenerManager", "onMessageReceived:");
            Iterator it = WearableListenerManager.c(null).iterator();
            while (it.hasNext()) {
                ((b.a) it.next()).onMessageReceived(str, messageEvent);
            }
        }

        @Override // com.oplus.wearable.linkservice.sdk.IWearableListener
        public void onPeerConnected(Node node) {
            r6p.a("WearableListenerManager", "onPeerConnected:");
            Iterator it = WearableListenerManager.d(null).iterator();
            while (it.hasNext()) {
                ((c.a) it.next()).onPeerConnected(node);
            }
        }

        @Override // com.oplus.wearable.linkservice.sdk.IWearableListener
        public void onPeerDisconnected(Node node) {
            r6p.a("WearableListenerManager", "onPeerDisconnected: ");
            Iterator it = WearableListenerManager.d(null).iterator();
            while (it.hasNext()) {
                ((c.a) it.next()).onPeerDisconnected(node);
            }
        }

        @Override // com.oplus.wearable.linkservice.sdk.IWearableListener
        public void onTransferComplete(FileTransferTask fileTransferTask) {
            r6p.a("WearableListenerManager", "onTransferComplete: ");
            String uri = fileTransferTask.getUri();
            if (TextUtils.isEmpty(uri)) {
                r6p.b("WearableListenerManager", "onTransferComplete: task uri is null");
                return;
            }
            ffa ffaVar = (ffa) WearableListenerManager.b(null).get(uri);
            if (ffaVar != null) {
                ffaVar.onTransferComplete(fileTransferTask);
            }
            yn7 fileTaskInfo = fileTransferTask.toFileTaskInfo();
            Iterator it = WearableListenerManager.a(null).iterator();
            while (it.hasNext()) {
                ((a.InterfaceC0602a) it.next()).b(fileTransferTask.getNodeId(), fileTaskInfo);
            }
        }

        @Override // com.oplus.wearable.linkservice.sdk.IWearableListener
        public void onTransferProgress(FileTransferTask fileTransferTask) {
            r6p.a("WearableListenerManager", "onTransferProgress: ");
            String uri = fileTransferTask.getUri();
            if (TextUtils.isEmpty(uri)) {
                r6p.b("WearableListenerManager", "onTransferProgress: task uri is null");
                return;
            }
            ffa ffaVar = (ffa) WearableListenerManager.b(null).get(uri);
            if (ffaVar != null) {
                ffaVar.onTransferProgress(fileTransferTask);
            }
            yn7 fileTaskInfo = fileTransferTask.toFileTaskInfo();
            Iterator it = WearableListenerManager.a(null).iterator();
            while (it.hasNext()) {
                ((a.InterfaceC0602a) it.next()).a(fileTransferTask.getNodeId(), fileTaskInfo);
            }
        }

        @Override // com.oplus.wearable.linkservice.sdk.IWearableListener
        public void onTransferRequested(FileTransferTask fileTransferTask) {
            r6p.a("WearableListenerManager", "onTransferRequested: ");
            String uri = fileTransferTask.getUri();
            if (TextUtils.isEmpty(uri)) {
                r6p.b("WearableListenerManager", "onTransferRequested: task uri is null");
                return;
            }
            ffa ffaVar = (ffa) WearableListenerManager.b(null).get(uri);
            if (ffaVar != null) {
                ffaVar.onTransferRequested(fileTransferTask);
            }
            yn7 fileTaskInfo = fileTransferTask.toFileTaskInfo();
            Iterator it = WearableListenerManager.a(null).iterator();
            while (it.hasNext()) {
                ((a.InterfaceC0602a) it.next()).c(fileTransferTask.getNodeId(), fileTaskInfo);
            }
        }
    }

    public static /* bridge */ /* synthetic */ Set a(WearableListenerManager wearableListenerManager) {
        throw null;
    }

    public static /* bridge */ /* synthetic */ ConcurrentHashMap b(WearableListenerManager wearableListenerManager) {
        throw null;
    }

    public static /* bridge */ /* synthetic */ CopyOnWriteArraySet c(WearableListenerManager wearableListenerManager) {
        throw null;
    }

    public static /* bridge */ /* synthetic */ CopyOnWriteArraySet d(WearableListenerManager wearableListenerManager) {
        throw null;
    }
}
