package com.heytap.health.firebase;

import android.os.Bundle;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.alibaba.android.arouter.facade.template.IProvider;
import com.oplus.aiunit.vision.u1;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000fJ\u001f\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\b\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H&¢\u0006\u0004\b\b\u0010\u0007J!\u0010\f\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u00022\b\u0010\u000b\u001a\u0004\u0018\u00010\nH&¢\u0006\u0004\b\f\u0010\r¨\u0006\u0010À\u0006\u0003"}, d2 = {"Lcom/heytap/health/firebase/FirebaseApi;", "Lcom/alibaba/android/arouter/facade/template/IProvider;", "", "topic", "cache", "", "n1", "(Ljava/lang/String;Ljava/lang/String;)V", "u", "name", "Landroid/os/Bundle;", "param", "D2", "(Ljava/lang/String;Landroid/os/Bundle;)V", "K", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "firebase_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public interface FirebaseApi extends IProvider {

    /* renamed from: K, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.a;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\t\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"Lcom/heytap/health/firebase/FirebaseApi$a;", "", "<init>", "()V", "Lcom/heytap/health/firebase/FirebaseApi;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Lcom/heytap/health/firebase/FirebaseApi;", "b", "Lcom/heytap/health/firebase/FirebaseApi;", "instant", "firebase_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.firebase.FirebaseApi$a, reason: from kotlin metadata */
    public static final class Companion {
        public static final /* synthetic */ Companion a = new Companion();

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public static final FirebaseApi instant;

        static {
            Object objNavigation = u1.c().a("/firebase/router/path/fcm").navigation();
            Intrinsics.checkNotNull(objNavigation, "null cannot be cast to non-null type com.heytap.health.firebase.FirebaseApi");
            instant = (FirebaseApi) objNavigation;
        }

        @NotNull
        public final FirebaseApi a() {
            return instant;
        }
    }

    void D2(@NotNull String name, @Nullable Bundle param);

    void n1(@NotNull String topic, @NotNull String cache);

    void u(@NotNull String topic, @NotNull String cache);
}
