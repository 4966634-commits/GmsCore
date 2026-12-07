package com.heytap.health.watch.music;

import android.os.Bundle;
import android.view.View;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.google.protobuf.InvalidProtocolBufferException;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.devicemanager.client.call.DMCallException;
import com.heytap.wearable.music.proto.MusicProto;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.kp4;
import com.oplus.aiunit.vision.kq4;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.nn4;
import com.oplus.aiunit.vision.oea;
import com.oplus.aiunit.vision.ulc;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\r\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0004¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\n\u001a\u00020\u0006H\u0004¢\u0006\u0004\b\n\u0010\u0003J\u0017\u0010\r\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000bH$¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\u0010\u0010\u000eR\u0014\u0010\u0014\u001a\u00020\u00118\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R$\u0010\u001a\u001a\u0004\u0018\u00010\u00118\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0013\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001d\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, d2 = {"Lcom/heytap/health/watch/music/BaseMusicActivity;", "Lcom/heytap/health/base/base/BaseActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "qa", "pa", "", "installed", "sa", "(Z)V", "hasPermission", "ta", "", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Ljava/lang/String;", "tag", "j", "ra", "()Ljava/lang/String;", "setMMac", "(Ljava/lang/String;)V", "mMac", "k", "Z", "mInstallStatus", "music_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public abstract class BaseMusicActivity extends BaseActivity {

    /* renamed from: j, reason: from kotlin metadata */
    @Nullable
    public String mMac;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final String tag = "BaseMusicActivity";

    /* renamed from: k, reason: from kotlin metadata */
    public boolean mInstallStatus = true;

    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"com/heytap/health/watch/music/BaseMusicActivity$a", "Lcom/oplus/aiunit/vision/kp4;", "", IDeviceEvent.FLAG_MAC, "Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", "response", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;)V", "Lcom/heytap/health/devicemanager/client/call/DMCallException;", "throwable", "b", "(Lcom/heytap/health/devicemanager/client/call/DMCallException;)V", "music_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a implements kp4 {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.kp4
        public void a(String mac, MessageEvent response) {
            Intrinsics.checkNotNullParameter(mac, "mac");
            Intrinsics.checkNotNullParameter(response, "response");
            try {
                BaseMusicActivity.this.ta(MusicProto.RspPermissionStatus.parseFrom(response.getData()).getHasStoragePer());
            } catch (InvalidProtocolBufferException e) {
                f2b.g(BaseMusicActivity.this.tag, "checkDeviceMusicPermission error: " + e.getMessage());
                BaseMusicActivity.this.ta(false);
            }
        }

        @Override // com.oplus.aiunit.vision.kp4
        public void b(DMCallException throwable) {
            Intrinsics.checkNotNullParameter(throwable, "throwable");
            f2b.g(BaseMusicActivity.this.tag, "checkDeviceMusicPermission error: " + throwable.getErrorCode() + " " + throwable.getMessage());
            if (ulc.a(BaseMusicActivity.this.getMMac()).M5()) {
                BaseMusicActivity.this.ta(false);
            }
        }
    }

    @Override // com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.mMac = oea.h(getIntent(), "currentMac");
    }

    public final void pa() {
        if (!ulc.a(this.mMac).q3()) {
            ta(true);
            return;
        }
        MessageEvent messageEvent = new MessageEvent(8, 18, null);
        nn4 nn4Var = lo4.devicePrimary.callApi;
        String str = this.mMac;
        Intrinsics.checkNotNull(str);
        nn4Var.h(str, messageEvent, new a(), kq4.c.a, 10000L, 0);
    }

    public final void qa() {
        boolean zM5 = ulc.a(this.mMac).M5();
        this.mInstallStatus = zM5;
        sa(zM5);
    }

    @Nullable
    /* renamed from: ra, reason: from getter */
    public final String getMMac() {
        return this.mMac;
    }

    public abstract void sa(boolean installed);

    public void ta(boolean hasPermission) {
    }
}
