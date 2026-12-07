package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0096\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0006H\u0096\u0001¢\u0006\u0004\b\t\u0010\u0003J\u0010\u0010\n\u001a\u00020\u0006H\u0096\u0001¢\u0006\u0004\b\n\u0010\u0003J\u0010\u0010\u000b\u001a\u00020\u0006H\u0096\u0001¢\u0006\u0004\b\u000b\u0010\u0003J\u0010\u0010\f\u001a\u00020\u0006H\u0096\u0001¢\u0006\u0004\b\f\u0010\u0003J\u0010\u0010\r\u001a\u00020\u0006H\u0096\u0001¢\u0006\u0004\b\r\u0010\u0003J \u0010\u0011\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000fH\u0096\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013H\u0096\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0006H\u0096\u0001¢\u0006\u0004\b\u0016\u0010\u0003¨\u0006\u0017"}, d2 = {"Lcom/oplus/aiunit/vision/xv6;", "Lcom/oplus/aiunit/vision/pp9;", "<init>", "()V", "", IDeviceEvent.FLAG_MAC, "", "b", "(Ljava/lang/String;)V", "c", "g", "d", "f", "e", "nodeId", "Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", "messageEvent", "onMessageReceived", "(Ljava/lang/String;Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;)V", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Z", "onDestroy", "calendar_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class xv6 implements pp9 {

    @NotNull
    public static final xv6 j = new xv6();
    public final /* synthetic */ a i = new a();

    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\t\u0010\bJ\u000f\u0010\n\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\bJ\u000f\u0010\u000b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000b\u0010\bJ\u000f\u0010\f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\f\u0010\bJ\u001f\u0010\u0010\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0015\u0010\bR\u0014\u0010\u0018\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"com/oplus/aiunit/vision/xv6$a", "Lcom/oplus/aiunit/vision/pp9;", "", IDeviceEvent.FLAG_MAC, "", "b", "(Ljava/lang/String;)V", "c", "()V", "g", "d", "f", "e", "nodeId", "Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", "messageEvent", "onMessageReceived", "(Ljava/lang/String;Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;)V", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Z", "onDestroy", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Ljava/lang/String;", "TAG", "calendar_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a implements pp9 {

        /* renamed from: i, reason: from kotlin metadata */
        public final String TAG = "CalHealth.EmptyCalSync";

        @Override // com.oplus.aiunit.vision.pp9
        public boolean a() {
            return false;
        }

        @Override // com.oplus.aiunit.vision.pp9
        public void b(String mac) {
            Intrinsics.checkNotNullParameter(mac, "mac");
        }

        @Override // com.oplus.aiunit.vision.pp9
        public void c() {
        }

        @Override // com.oplus.aiunit.vision.pp9
        public void d() {
        }

        @Override // com.oplus.aiunit.vision.pp9
        public void e() {
            f2b.o(this.TAG, "onManagementSync");
        }

        @Override // com.oplus.aiunit.vision.pp9
        public void f() {
        }

        @Override // com.oplus.aiunit.vision.pp9
        public void g() {
        }

        @Override // com.oplus.aiunit.vision.pp9
        public void onDestroy() {
        }

        @Override // com.oplus.aiunit.vision.pp9
        public void onMessageReceived(String nodeId, MessageEvent messageEvent) {
            Intrinsics.checkNotNullParameter(nodeId, "nodeId");
            Intrinsics.checkNotNullParameter(messageEvent, "messageEvent");
            f2b.o(this.TAG, "onMessageReceived in emptyInstance!");
        }
    }

    @Override // com.oplus.aiunit.vision.pp9
    public boolean a() {
        return this.i.a();
    }

    @Override // com.oplus.aiunit.vision.pp9
    public void b(@NotNull String mac) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        this.i.b(mac);
    }

    @Override // com.oplus.aiunit.vision.pp9
    public void c() {
        this.i.c();
    }

    @Override // com.oplus.aiunit.vision.pp9
    public void d() {
        this.i.d();
    }

    @Override // com.oplus.aiunit.vision.pp9
    public void e() {
        this.i.e();
    }

    @Override // com.oplus.aiunit.vision.pp9
    public void f() {
        this.i.f();
    }

    @Override // com.oplus.aiunit.vision.pp9
    public void g() {
        this.i.g();
    }

    @Override // com.oplus.aiunit.vision.pp9
    public void onDestroy() {
        this.i.onDestroy();
    }

    @Override // com.oplus.aiunit.vision.pp9
    public void onMessageReceived(@NotNull String nodeId, @NotNull MessageEvent messageEvent) {
        Intrinsics.checkNotNullParameter(nodeId, "nodeId");
        Intrinsics.checkNotNullParameter(messageEvent, "messageEvent");
        this.i.onMessageReceived(nodeId, messageEvent);
    }
}
