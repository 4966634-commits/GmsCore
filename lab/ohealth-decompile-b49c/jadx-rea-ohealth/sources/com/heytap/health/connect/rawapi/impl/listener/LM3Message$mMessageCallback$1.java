package com.heytap.health.connect.rawapi.impl.listener;

import android.content.Context;
import androidx.core.app.NotificationCompat;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.heytap.health.connect.rawapi.IHMessageListener;
import com.heytap.health.connect.rawapi.impl.listener.LM3Message;
import com.heytap.health.connect.rawapi.impl.listener.LM3Message$mMessageCallback$1;
import com.heytap.health.connect.rawapi.util.LockedHashSet;
import com.oplus.aiunit.vision.r6p;
import com.oplus.aiunit.vision.swa;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import java.util.ArrayList;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

@Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\b"}, d2 = {"com/heytap/health/connect/rawapi/impl/listener/LM3Message$mMessageCallback$1", "Lcom/heytap/health/connect/rawapi/IHMessageListener$Stub;", "onMessageEvent", "", IDeviceEvent.FLAG_MAC, "", NotificationCompat.CATEGORY_EVENT, "Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", "lib_heytapconnect_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLM3Message.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LM3Message.kt\ncom/heytap/health/connect/rawapi/impl/listener/LM3Message$mMessageCallback$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,139:1\n774#2:140\n865#2,2:141\n1869#2,2:143\n*S KotlinDebug\n*F\n+ 1 LM3Message.kt\ncom/heytap/health/connect/rawapi/impl/listener/LM3Message$mMessageCallback$1\n*L\n94#1:140\n94#1:141,2\n99#1:143,2\n*E\n"})
/* loaded from: classes8.dex */
public final class LM3Message$mMessageCallback$1 extends IHMessageListener.Stub {
    final /* synthetic */ LM3Message this$0;

    public LM3Message$mMessageCallback$1(LM3Message lM3Message) {
        this.this$0 = lM3Message;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onMessageEvent$lambda$2(LM3Message lM3Message, MessageEvent messageEvent, String str) {
        try {
            lM3Message.mMessageCallbackHolder.readLock();
            LockedHashSet lockedHashSet = lM3Message.mMessageCallbackHolder;
            ArrayList arrayList = new ArrayList();
            for (Object obj : lockedHashSet) {
                if (((LM3Message.MessageListenerWrapper) obj).c(messageEvent)) {
                    arrayList.add(obj);
                }
            }
            Set<LM3Message.MessageListenerWrapper> set = CollectionsKt.toSet(arrayList);
            lM3Message.mMessageCallbackHolder.readUnLock();
            r6p.d("ListenerManager", "onMessageEvent: notify " + set.size() + " " + messageEvent);
            for (LM3Message.MessageListenerWrapper messageListenerWrapper : set) {
                Context mContext = lM3Message.getMContext();
                Intrinsics.checkNotNullExpressionValue(mContext, "<get-mContext>(...)");
                messageListenerWrapper.d(mContext, str, messageEvent);
            }
        } catch (Throwable th) {
            lM3Message.mMessageCallbackHolder.readUnLock();
            throw th;
        }
    }

    @Override // com.heytap.health.connect.rawapi.IHMessageListener
    public void onMessageEvent(final String mac, final MessageEvent event) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        Intrinsics.checkNotNullParameter(event, "event");
        swa mClientExecutor = this.this$0.getMClientExecutor();
        final LM3Message lM3Message = this.this$0;
        mClientExecutor.g(new Runnable() { // from class: com.oplus.aiunit.vision.ooa
            @Override // java.lang.Runnable
            public final void run() {
                LM3Message$mMessageCallback$1.onMessageEvent$lambda$2(lM3Message, event, mac);
            }
        });
    }
}
